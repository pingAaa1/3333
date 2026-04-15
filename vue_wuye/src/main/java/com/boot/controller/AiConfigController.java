package com.boot.controller;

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

import com.alibaba.fastjson.JSONObject;
import com.boot.entity.AiConfig;
import com.boot.service.AiConfigService;

@RestController
@RequestMapping(value = "/aiconfig", produces = "application/json; charset=utf-8")
@CrossOrigin
public class AiConfigController extends BaseController {

	@Autowired
	private AiConfigService aiConfigService;

	// 获取当前配置
	@GetMapping(value = "getConfig.action")
	@ResponseBody
	public Map<String, Object> getConfig() {
		Map<String, Object> map = new HashMap<String, Object>();
		AiConfig config = aiConfigService.getConfig();
		if (config != null) {
			// 对apikey做脱敏处理，只显示前6位和后4位
			String apikey = config.getApikey();
			if (apikey != null && apikey.length() > 10) {
				config.setApikey(apikey.substring(0, 6) + "****" + apikey.substring(apikey.length() - 4));
			}
			map.put("config", config);
		} else {
			// 返回默认配置模板
			AiConfig def = new AiConfig();
			def.setConfigid("");
			def.setApiurl("https://api.deepseek.com/chat/completions");
			def.setModelname("deepseek-chat");
			def.setDailylimit(5);
			map.put("config", def);
		}
		map.put("success", true);
		return map;
	}

	// 保存配置（新增或更新）
	@PostMapping(value = "saveConfig.action")
	@ResponseBody
	public Map<String, Object> saveConfig(@RequestBody String jsonStr) {
		Map<String, Object> map = new HashMap<String, Object>();
		JSONObject obj = JSONObject.parseObject(jsonStr);

		AiConfig config = new AiConfig();
		String apikey = obj.getString("apikey");
		// 如果是脱敏过的key（含****），则保留原key
		if (apikey != null && apikey.contains("****")) {
			AiConfig existing = aiConfigService.getConfig();
			config.setApikey(existing != null ? existing.getApikey() : "");
		} else {
			config.setApikey(apikey);
		}
		config.setApiurl(obj.getString("apiurl"));
		config.setModelname(obj.getString("modelname"));
		config.setDailylimit(obj.getIntValue("dailylimit") > 0 ? obj.getIntValue("dailylimit") : 5);

		int num = aiConfigService.saveConfig(config);
		if (num > 0) {
			map.put("success", true);
			map.put("message", "配置保存成功");
		} else {
			map.put("success", false);
			map.put("message", "配置保存失败");
		}
		return map;
	}
}
