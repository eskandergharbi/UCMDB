package com.nettom.ace.ucmdb.ui.explorer.preferences;

import com.nettom.ace.ucmdb.ui.HasViewManager;
import com.nettom.ace.ucmdb.ui.MainLayout;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(MainLayout.class)
@RoutePrefix(value = HasViewManager.SETTINGS_ROUTE)
public class SettingsLayout extends UcmdbViewLayout{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5751604394650048260L;
	
	public SettingsLayout() {
	}

}
