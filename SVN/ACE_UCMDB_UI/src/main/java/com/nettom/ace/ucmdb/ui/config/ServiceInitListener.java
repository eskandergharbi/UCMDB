package com.nettom.ace.ucmdb.ui.config;


import java.util.Locale;

import org.springframework.beans.factory.annotation.Value;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.BootstrapListener;
import com.vaadin.flow.server.BootstrapPageResponse;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinServiceInitListener;
import com.vaadin.flow.spring.annotation.SpringComponent;

@SpringComponent
public class ServiceInitListener implements VaadinServiceInitListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Value("${ace.ucmdb.i18n.language}")
	private String language;

	@Override
	public void serviceInit(ServiceInitEvent serviceInitEvent) {
		serviceInitEvent.getSource().addUIInitListener(uiInitEvent -> {
			initLanguage(uiInitEvent.getUI());
		});
		serviceInitEvent.addBootstrapListener((BootstrapListener) response -> {
	            if (response instanceof BootstrapPageResponse) {
	                // Set UTF-8 encoding
	                ((BootstrapPageResponse) response).getDocument().head()
	                        .appendElement("meta")
	                        .attr("charset", "UTF-8");
	            }
	        });
	}

	private void initLanguage(UI ui) {
		Locale locale = new Locale(language);
		ui.setLocale(locale);
	}
}
