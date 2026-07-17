package com.nettom.ace.ucmdb.ui.views.container.sitehistory;

import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.SiteHistoryPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.SiteHistoryView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_HISTORY, layout = SiteHistoryPage.class)
public class SiteHistoryViewContainer extends ContentContainer<Site> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4291445133982663125L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SiteHistoryView());
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_HISTORY_SHOW_REPORT);
	}
}
