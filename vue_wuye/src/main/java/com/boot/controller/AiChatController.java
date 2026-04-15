package com.boot.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.boot.entity.AiConfig;
import com.boot.entity.Users;
import com.boot.service.AiConfigService;
import com.boot.service.UsersService;
import com.boot.util.VeDate;

@RestController
@RequestMapping(value = "/ai", produces = "application/json; charset=utf-8")
@CrossOrigin
public class AiChatController extends BaseController {

	private static final String SYSTEM_PROMPT = "你现在是本智慧社区的专属 AI 物业管家。请用专业、热情的语气回答问题。本社区物业费 2.5元/平米。" +
		"当用户询问涉及系统功能操作时，请主动在回复中直接嵌入操作按钮链接，格式为标准 Markdown 链接，例如 [去提交报修](addrepair.html)。" +
		"以下是本系统的功能路由表，请严格按此提供链接：" +
		"报修/设施故障，请提供：[立即去报修](addrepair.html)；" +
		"查看报修记录，请提供：[查看我的报修](myrepair.html)；" +
		"缴纳物业费/查看缴费记录，请提供：[立即去缴费](mycharge.html)；" +
		"停车位查询/车位管理，请提供：[查看我的车位](myparks.html)；" +
		"投诉/意见建议，请提供：[填写投诉建议](addcomplains.html)；" +
		"查看个人信息/我的档案，请提供：[查看个人信息](userinfo.html)；" +
		"修改登录密码，请提供：[修改密码](editpwd.html)。" +
		"不知道的问题请让用户联系物业前台。请自然地将链接嵌入到回复话语中，不要单独罗列。";

	@Autowired
	private UsersService usersService;

	@Autowired
	private AiConfigService aiConfigService;

	// 用户AI对话接口
	@PostMapping(value = "chat.action")
	@ResponseBody
	public Map<String, Object> chat(@RequestBody String jsonStr) {
		Map<String, Object> map = new HashMap<String, Object>();
		JSONObject obj = JSONObject.parseObject(jsonStr);
		String userid = obj.getString("userid");
		String question = obj.getString("question");

		if (userid == null || userid.isEmpty()) {
			map.put("success", false);
			map.put("message", "请先登录后再使用AI客服");
			return map;
		}
		if (question == null || question.trim().isEmpty()) {
			map.put("success", false);
			map.put("message", "请输入您的问题");
			return map;
		}

		// 1. 获取用户信息
		Users users = usersService.getUsersById(userid);
		if (users == null) {
			map.put("success", false);
			map.put("message", "用户不存在");
			return map;
		}

		// 2. 获取AI配置（每日限额）
		AiConfig config = aiConfigService.getConfig();
		int dailyLimit = (config != null && config.getDailylimit() > 0) ? config.getDailylimit() : 5;

		// 3. 时间窗重置：若最后调用日期不是今天，重置计数
		String today = VeDate.getStringDateShort();
		if (!today.equals(users.getLastAiDate())) {
			users.setAiCount(0);
			users.setLastAiDate(today);
		}

		// 4. 额度校验
		if (users.getAiCount() >= dailyLimit) {
			map.put("success", false);
			map.put("message", "抱歉，您今日的 " + dailyLimit + " 次免费 AI 咨询额度已用完，请明天再来哦~");
			map.put("remainCount", 0);
			return map;
		}

		// 5. 检查AI配置是否完整
		if (config == null || config.getApikey() == null || config.getApikey().trim().isEmpty()) {
			map.put("success", false);
			map.put("message", "AI客服暂未开通，请联系物业管理员配置");
			return map;
		}

		// 6. 调用大模型API
		String reply = callLlmApi(config, question);
		if (reply == null) {
			map.put("success", false);
			map.put("message", "AI服务暂时不可用，请稍后重试或联系物业前台");
			return map;
		}
		if (reply.startsWith("ERR:")) {
			String detail = reply.substring(4);
			String msg;
			if (detail.startsWith("401")) {
				msg = "AI服务认证失败（401），请管理员检查API Key是否正确";
			} else if (detail.startsWith("400")) {
				msg = "AI请求参数错误（400），请管理员检查API地址和模型名称";
			} else if (detail.startsWith("404")) {
				msg = "AI接口地址不存在（404），请管理员将API地址补全为 .../chat/completions";
			} else if (detail.startsWith("429")) {
				msg = "AI调用频率超限（429），请稍后再试";
			} else if (detail.startsWith("exception")) {
				msg = "AI服务连接异常，请检查网络或API地址配置：" + detail.substring(10);
			} else {
				msg = "AI服务返回错误：" + detail;
			}
			map.put("success", false);
			map.put("message", msg);
			return map;
		}

		// 7. 扣除额度，更新入库
		users.setAiCount(users.getAiCount() + 1);
		users.setLastAiDate(today);
		usersService.updateAiCount(users);

		map.put("success", true);
		map.put("reply", reply);
		map.put("remainCount", dailyLimit - users.getAiCount());
		return map;
	}

	// 调用LLM API（兼容OpenAI格式，支持DeepSeek/通义千问等），失败返回 "ERR:状态码:错误体"
	private String callLlmApi(AiConfig config, String question) {
		try {
			URL url = new URL(config.getApiurl());
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
			conn.setRequestProperty("Authorization", "Bearer " + config.getApikey());
			conn.setDoOutput(true);
			conn.setConnectTimeout(15000);
			conn.setReadTimeout(60000);

			// 构建请求体
			JSONObject body = new JSONObject();
			body.put("model", config.getModelname() != null ? config.getModelname() : "deepseek-chat");

			JSONArray messages = new JSONArray();
			JSONObject sysMsg = new JSONObject();
			sysMsg.put("role", "system");
			sysMsg.put("content", SYSTEM_PROMPT);
			messages.add(sysMsg);

			JSONObject userMsg = new JSONObject();
			userMsg.put("role", "user");
			userMsg.put("content", question);
			messages.add(userMsg);

			body.put("messages", messages);
			body.put("stream", false);

			OutputStream os = conn.getOutputStream();
			os.write(body.toString().getBytes("UTF-8"));
			os.flush();
			os.close();

			int responseCode;
			try {
				responseCode = conn.getResponseCode();
			} catch (java.io.FileNotFoundException e) {
				// 404 无响应体时 getResponseCode() 内部会抛 FileNotFoundException
				return "ERR:404:API地址不存在，请检查API URL是否完整（如需加 /chat/completions）";
			}

			if (responseCode == 200) {
				BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
				StringBuilder response = new StringBuilder();
				String line;
				while ((line = reader.readLine()) != null) {
					response.append(line);
				}
				reader.close();

				JSONObject result = JSONObject.parseObject(response.toString());
				JSONArray choices = result.getJSONArray("choices");
				if (choices != null && choices.size() > 0) {
					return choices.getJSONObject(0).getJSONObject("message").getString("content");
				}
			} else {
				// 读取错误信息（getErrorStream() 在无响应体时可能为 null，需判空）
				StringBuilder errResponse = new StringBuilder();
				java.io.InputStream errStream = conn.getErrorStream();
				if (errStream != null) {
					BufferedReader errReader = new BufferedReader(new InputStreamReader(errStream, "UTF-8"));
					String line;
					while ((line = errReader.readLine()) != null) {
						errResponse.append(line);
					}
					errReader.close();
				}
				String errBody = errResponse.toString();
				System.err.println("AI API Error " + responseCode + ": " + errBody);
				return "ERR:" + responseCode + ":" + errBody;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "ERR:exception:" + e.getMessage();
		}
		return null;
	}

	// 查询token余额（DeepSeek余额API）
	@GetMapping(value = "getBalance.action")
	@ResponseBody
	public Map<String, Object> getBalance() {
		Map<String, Object> map = new HashMap<String, Object>();
		AiConfig config = aiConfigService.getConfig();
		if (config == null || config.getApikey() == null || config.getApikey().trim().isEmpty()) {
			map.put("success", false);
			map.put("message", "未配置API Key");
			return map;
		}
		try {
			// 根据apiurl推断余额查询地址（兼容DeepSeek格式）
			String apiUrl = config.getApiurl();
			String balanceUrl;
			if (apiUrl.contains("deepseek.com")) {
				balanceUrl = "https://api.deepseek.com/user/balance";
			} else {
				// 其他服务商：取base url + /user/balance
				int idx = apiUrl.indexOf("/chat/");
				balanceUrl = (idx > 0 ? apiUrl.substring(0, idx) : apiUrl) + "/user/balance";
			}

			URL url = new URL(balanceUrl);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Authorization", "Bearer " + config.getApikey());
			conn.setConnectTimeout(10000);
			conn.setReadTimeout(10000);

			int responseCode = conn.getResponseCode();
			if (responseCode == 200) {
				BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
				StringBuilder response = new StringBuilder();
				String line;
				while ((line = reader.readLine()) != null) {
					response.append(line);
				}
				reader.close();

				JSONObject result = JSONObject.parseObject(response.toString());
				map.put("success", true);
				map.put("balanceInfo", result);
				// 尝试提取余额数值（DeepSeek格式）
				if (result.containsKey("balance_infos")) {
					JSONArray infos = result.getJSONArray("balance_infos");
					if (infos != null && infos.size() > 0) {
						map.put("totalBalance", infos.getJSONObject(0).getString("total_balance"));
						map.put("grantedBalance", infos.getJSONObject(0).getString("granted_balance"));
						map.put("toppedUpBalance", infos.getJSONObject(0).getString("topped_up_balance"));
					}
				}
			} else {
				map.put("success", false);
				map.put("message", "查询余额失败，请检查API Key是否正确");
			}
		} catch (Exception e) {
			e.printStackTrace();
			map.put("success", false);
			map.put("message", "查询余额异常：" + e.getMessage());
		}
		return map;
	}
}
