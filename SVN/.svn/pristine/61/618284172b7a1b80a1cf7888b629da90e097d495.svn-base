package com.nettom.ace.ucmdb.ui.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Properties;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.Set;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import com.mobinets.nep.client.app.HasLogger;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.i18n.I18NProvider;
@Configuration
public class UcmdbI18NProvider implements I18NProvider,HasLogger {

	private static final long serialVersionUID = -6506405026207034711L;

	private static UcmdbI18NProvider instance;
	public static final java.util.Locale ENGLISH = new Locale("en");
	public static final java.util.Locale FRENCH = new Locale("fr");
	private Map<String, Set<ResourceBundle>> localeMap;
	@Value("${ace.ucmdb.i18n.resource.path:classpath:/resources/i18n}")
	private String i18nResourcePath ;
	@Autowired
	private ResourceLoader resourceLoader;

    
    
 	@PostConstruct
	private void initMap() {
		instance = this;
		localeMap = new HashMap<>();
        getLogger().info("I18N init : loading resource from path : " + i18nResourcePath);
		for (final Locale locale : getProvidedLocales()) {
            if(!localeMap.containsKey(locale.getLanguage()))
            {
            	localeMap.put(locale.getLanguage(), new HashSet<ResourceBundle>());
            }
            
 			localeMap.get(locale.getLanguage()).addAll(loadResourceBundles(i18nResourcePath, locale));

			

		}
		getLogger().info(" end loading resource from path : " + i18nResourcePath);
	}

	public static UcmdbI18NProvider getInstance() {
		return instance;
	}

	@Override
	public List<Locale> getProvidedLocales() {
		return Collections.unmodifiableList(Arrays.asList(ENGLISH, FRENCH));
	}

	@Override
	public String getTranslation(String key, Locale locale, Object... params) {

		String rawstring = null;
		try {
			for (ResourceBundle bundle : 	localeMap.get(locale.getLanguage())) {
				if (bundle.containsKey(key)) {
					{
						rawstring= bundle.getString(key);
						break ;
					}
	            }
 			}

			return MessageFormat.format(rawstring, params);

		} catch (final MissingResourceException e) {
			
			getLogger().error(String.format("No translation found for key {%s}", key));
 			return key;
		}catch (final NullPointerException e) {
			getLogger().error(String.format("No translation found for key {%s}", key));
 			return key;
		}
		catch (final IllegalArgumentException e) {
			getLogger().error(String.format("No translation found for key {%s}", key));
 			return key;
		}

	}
	
	private List<ResourceBundle> loadResourceBundles(String folderPath, Locale locale) {
	    List<ResourceBundle> bundles = new ArrayList<>();
	    try {
	        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver(resourceLoader);
	        String pattern = folderPath + "/**/*"+locale.getLanguage()+".properties";
	        System.out.println(pattern);
	        Resource[] resources = resolver.getResources(pattern);

	        for (Resource resource : resources) {
	            Properties properties = new Properties();
	            properties.load(resource.getInputStream());
	            ResourceBundle bundle = ResourceBundle.getBundle( "i18n." + resource.getFilename().replace(".properties", ""),
	                    locale,
	            	    new ResourceBundle.Control() {
	            	        @Override
	            	        public ResourceBundle newBundle(String baseName, Locale locale, String format, ClassLoader loader, boolean reload) throws IllegalAccessException, InstantiationException, IOException {
	            	            String bundleName = toBundleName(baseName, locale);
	            	            String resourceName = toResourceName(bundleName, "properties");
	            	            try (InputStream stream = loader.getResourceAsStream(resourceName)) {
	            	                return new PropertyResourceBundle(new InputStreamReader(stream, StandardCharsets.UTF_8));
	            	            }
	            	        }
	            	    });
	            bundles.add(bundle);
	        }
	    } catch (IOException e) {
	        getLogger().error("Error while loading i18n resources", e);
	    }

	    return bundles;
	}
	public static String getTranslation(String key,Object ... params) {
		try {
			return getInstance().getTranslation(key, UI.getCurrent().getLocale(),params);
		} catch (Exception e) {
			return key ;
		}
	}
	
	 }
