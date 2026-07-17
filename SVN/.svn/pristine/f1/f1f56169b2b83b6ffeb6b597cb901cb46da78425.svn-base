package com.nettom.ace.ucmdb.config.history;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

//@Import(AceHistoryModuleConfig.class)
@Configuration
public class HistoryTrackingConfig {

	
	@Bean
	public ExpressionsEvaluatorImpl expressionsEvaluatorImpl() {
		return new ExpressionsEvaluatorImpl();
	}

	@Bean
	RestTemplate restTemplate() {
		return new RestTemplate();
	}
	
}
