package com.boot.dao;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import com.boot.entity.AiConfig;

@Repository("aiConfigDAO")
@Mapper
public interface AiConfigDAO {
	public AiConfig getConfig();
	public int insertConfig(AiConfig config);
	public int updateConfig(AiConfig config);
}
