package com.nettom.ace.ucmdb.ui.views.container.site;

import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.SiteComponentView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_SITE_COMPONENT, layout = SiteDetailsView.class)
public class SiteComponentViewContainer extends ContentContainer<InvSite> {

	private static final long serialVersionUID = 1L;

	private String siteComponentPermission;

	public SiteComponentViewContainer() {
		siteComponentPermission = UcmdbActionConst.getSiteComponentPermission().get("export");
//		exportItem(siteComponentPermission);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SiteComponentView(UcmdbServices.getInstance().getInvSiteComponentService(), false,
				elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_COMPONENT);
	}
}
