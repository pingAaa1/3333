package com.boot.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.boot.dao.AiConfigDAO;
import com.boot.entity.AiConfig;
import com.boot.service.AiConfigService;
import com.boot.util.VeDate;

@Service("aiConfigService")
public class AiConfigServiceImpl implements AiConfigService {

	@Autowired
	private AiConfigDAO aiConfigDAO;

	@Override
	public AiConfig getConfig() {
		return this.aiConfigDAO.getConfig();
	}

	@Override
	public int saveConfig(AiConfig config) {
		AiConfig existing = this.aiConfigDAO.getConfig();
		config.setAddtime(VeDate.getStringDateShort());
		if (existing == null) {
			return this.aiConfigDAO.insertConfig(config);
		} else {
			config.setConfigid(existing.getConfigid());
			return this.aiConfigDAO.updateConfig(config);
		}
	}
}
