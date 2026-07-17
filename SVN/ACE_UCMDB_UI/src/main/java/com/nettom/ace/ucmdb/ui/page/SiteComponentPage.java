package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.service.view.InvSiteComponentService;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.SiteComponentView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
@Route(value = AppRouteConstant.SITE_COMPONENT, layout = InventoryLayout.class)
public class SiteComponentPage extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L; 
	public SiteComponentPage(InvSiteComponentService service) {
	SiteComponentView siteComponentView =  new SiteComponentView(service);
	  add(siteComponentView);
	}
}
