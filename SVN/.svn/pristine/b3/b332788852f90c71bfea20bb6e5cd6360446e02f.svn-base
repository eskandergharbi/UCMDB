package com.nettom.ace.ucmdb.ui.views.container.site;

import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.history.SiteAssetHistoryContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = "site/history", layout = InventoryLayout.class)
public class SiteHistoryView extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2435213232125657621L;

	public SiteHistoryView() {
		SiteAssetHistoryContainer container = new SiteAssetHistoryContainer();
		add(container);
	}
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_ASSET_HISTORY);
	}
}
