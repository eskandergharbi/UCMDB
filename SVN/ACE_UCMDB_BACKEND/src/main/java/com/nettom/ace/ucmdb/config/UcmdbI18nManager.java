package com.nettom.ace.ucmdb.config;

import java.io.Serializable;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;

import javax.annotation.PostConstruct;

import org.springframework.context.MessageSource;

 
public class UcmdbI18nManager implements Serializable {

	private static final long serialVersionUID = 1L;
	protected MessageSource messageSource;
	private Locale locale;

	private static UcmdbI18nManager INSTANCE = null;
	@PostConstruct
	private void init() {
		INSTANCE=this ;
	}
	public static String getText(String _key) {
		if (INSTANCE != null)
			return INSTANCE.getMessage(_key);
		return null;
	}

	public static String getTextParam(String _key, Object... params) {
		try {
			return INSTANCE.getMessage(_key, params);
		} catch (MissingResourceException e) {
			return '!' + _key + '!';
		}
	}

	public UcmdbI18nManager(Locale locale, MessageSource messageSource) {
		this.messageSource = messageSource;
		this.locale = locale;
	}

	 

	public String getMessage(String key) {
		checkLocale();
		return messageSource.getMessage(key, null, key, locale);
	}

	public String getMessage(String key, Object... arguments) {
		checkLocale();
		return MessageFormat.format(getText(key), arguments);
		//return messageSource.getMessage(key, arguments, locale);
	}

	public void setLocale(Locale locale) {
		this.locale = locale;
	}

	protected void checkLocale() {
		if (locale == null) {
			locale = Locale.getDefault();
		}
	}

	public void setMessageSource(MessageSource messageSource) {
		this.messageSource = messageSource;
	}

}
