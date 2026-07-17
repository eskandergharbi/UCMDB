package com.nettom.ace.ucmdb.ui.page;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.page.Page;
import com.vaadin.flow.component.page.PendingJavaScriptResult;
import com.vaadin.flow.theme.lumo.Lumo;

public class MainMenuCon {

	private Page page;

	public MainMenuCon() {
		page = UI.getCurrent().getPage();
	}

	public PendingJavaScriptResult saveLocal() {
		return page.executeJs("return localStorage.getItem('darkMode') === 'true'");
	}

	public void setDarkMode(boolean darkMode) {
		page.executeJs("localStorage.setItem('darkMode', arguments[0]);", darkMode);
	}

	public void getImage(String imageSrc) {
		page.executeJs("document.getElementById('app_logo_image').src = '" + imageSrc + "'");
	}
	
	public void applyTheme() {
	    saveLocal().then(Boolean.class, isDarkMode -> {
	        if (isDarkMode) {
	            UI.getCurrent().getElement().setAttribute("theme", Lumo.DARK);
	        } else {
	            UI.getCurrent().getElement().setAttribute("theme", Lumo.LIGHT);
	        }
	    });
	}
}
