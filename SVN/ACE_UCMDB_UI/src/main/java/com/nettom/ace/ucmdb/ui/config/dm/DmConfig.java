package com.nettom.ace.ucmdb.ui.config.dm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nettom.ace.ucmdb.ui.common.dm.service.DocumentManagementRestApi;

@Configuration
public class DmConfig {
	@Value("${dm.service.basicUrl}")
	private String basicUrl;
	@Bean
	public DocumentManagementRestApi documentManagementRestApi() {
		return new DocumentManagementRestApi(basicUrl);
	}
}
