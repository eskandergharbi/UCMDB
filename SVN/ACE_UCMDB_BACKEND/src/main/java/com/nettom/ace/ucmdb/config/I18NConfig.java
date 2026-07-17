package com.nettom.ace.ucmdb.config;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;

 
@Configuration
public class I18NConfig {

	@Value("${ace.ucmdb.i18n.language}")
	String language;
	@Value("${ace.ucmdb.i18n.resource.path:classpath:/resources/i18n}")
	private String i18nResourcePath;

	@Bean
	public ResourceBundleMessageSource messageSource() {
		ResourceBundleMessageSource resourceBundleMessageSource = new ResourceBundleMessageSource();
		resourceBundleMessageSource.setBasenames("i18n/translation");
		return resourceBundleMessageSource;
	}

	@Bean("UcmdbI18nManager")
	public UcmdbI18nManager i18nManager(@Qualifier("messageSource") ResourceBundleMessageSource messageSource) {
		return new UcmdbI18nManager(new Locale(language), messageSource);
	}

}
