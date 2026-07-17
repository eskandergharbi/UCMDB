package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSiteComponent;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteComponentService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SiteComponentCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.sitecomponent.InvSiteComponentViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSiteComponentPage extends NetworkElementPage<InvSiteComponent, String>{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5248128131633069253L;
	
	private static final String SITECOMPONENTS = getTranslation("ucmdb.page.tab.sitecomponents");
	private static final String EDIT_SITECOMPONENT = getTranslation("ucmdb.page.tab.edit.sitecomponent");

	public InvSiteComponentPage(InvSiteComponentService invSiteComponentService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSiteComponentService, googleMapOverlay);
		reportTab = openTab(SITECOMPONENTS, InvSiteComponentViewContainer.class, false,canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return SITECOMPONENTS;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("", EDIT_SITECOMPONENT, null, null, SiteComponentCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_COMPONENT_SHOW_REPORT);
	}

}
