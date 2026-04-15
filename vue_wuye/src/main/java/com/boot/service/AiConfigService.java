package com.boot.service;

import org.springframework.stereotype.Service;
import com.boot.entity.AiConfig;

@Service("aiConfigService")
public interface AiConfigService {
	public AiConfig getConfig();
	public int saveConfig(AiConfig config);
}
