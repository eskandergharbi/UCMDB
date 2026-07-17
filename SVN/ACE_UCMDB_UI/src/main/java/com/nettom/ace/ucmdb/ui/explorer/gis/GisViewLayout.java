package com.nettom.ace.ucmdb.ui.explorer.gis;


import com.nettom.ace.ucmdb.ui.HasViewManager;
import com.nettom.ace.ucmdb.ui.MainLayout;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(MainLayout.class)
@RoutePrefix(value = HasViewManager.MAIN_NAVIGATION_GIS)
public class GisViewLayout extends UcmdbViewLayout{

	
	private static final long serialVersionUID = 3441066450593571046L;
	
	public GisViewLayout() {
		
 	}
	 
 
}
