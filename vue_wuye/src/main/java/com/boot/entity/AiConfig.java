package com.boot.entity;

import com.alibaba.fastjson.JSONObject;
import com.boot.util.VeDate;

// AI配置表实体类
public class AiConfig {
	private String configid = "AI" + VeDate.getStringId();
	private String apikey;     // API密钥
	private String apiurl;     // API请求地址
	private String modelname;  // 模型名称
	private int dailylimit;    // 每日限额
	private String addtime;    // 更新时间

	public String getConfigid() { return configid; }
	public void setConfigid(String configid) { this.configid = configid; }

	public String getApikey() { return apikey; }
	public void setApikey(String apikey) { this.apikey = apikey; }

	public String getApiurl() { return apiurl; }
	public void setApiurl(String apiurl) { this.apiurl = apiurl; }

	public String getModelname() { return modelname; }
	public void setModelname(String modelname) { this.modelname = modelname; }

	public int getDailylimit() { return dailylimit; }
	public void setDailylimit(int dailylimit) { this.dailylimit = dailylimit; }

	public String getAddtime() { return addtime; }
	public void setAddtime(String addtime) { this.addtime = addtime; }

	@Override
	public String toString() {
		JSONObject json = new JSONObject();
		json.put("configid", configid);
		json.put("apikey", apikey);
		json.put("apiurl", apiurl);
		json.put("modelname", modelname);
		json.put("dailylimit", dailylimit);
		json.put("addtime", addtime);
		return json.toString();
	}
}
