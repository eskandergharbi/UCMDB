package com.nettom.ace.ucmdb.ui;

import com.vaadin.flow.server.VaadinSession;

/**
 * @author majouz
 *
 */
public interface HasViewManager {

	static final String MAIN_NAVIGATION_UCMDBEXPLORER = "ucmdbexplorer";
	static final String MAIN_NAVIGATION_STATIC_ELEMENT="static_element";
	static final String MAIN_NAVIGATION_INVENTORY="inv";
	static final String MAIN_NAVIGATION_GIS="gis";
	static final String EXPLORER_VIEW = "Home";
	static final String SETTINGS_ROUTE = "settings";

	static DefaultViewManager get() {
		return VaadinSession.getCurrent().getService().getInstantiator().getOrCreate(DefaultViewManager.class);
	}
	
	default void showHomePage() {
		get().showHomePage();
	}
		
	default void showLogoutPage() {
		get().showLogoutPage();
	}
	
	
}
