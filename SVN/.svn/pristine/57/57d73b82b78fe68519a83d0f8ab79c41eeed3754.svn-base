package com.nettom.ace.ucmdb.ui.views.container.sitecomponent;

import com.nettom.ace.ucmdb.domain.model.view.network.InvSiteComponent;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.SiteComponentView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvSiteComponentPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_COMPONENT_PAGE, layout = InvSiteComponentPage.class)
public class InvSiteComponentViewContainer extends ContentContainer<InvSiteComponent>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -309833570575371566L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new SiteComponentView(UcmdbServices.getInstance().getInvSiteComponentService()));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_COMPONENT_SHOW_REPORT);
	}

}
