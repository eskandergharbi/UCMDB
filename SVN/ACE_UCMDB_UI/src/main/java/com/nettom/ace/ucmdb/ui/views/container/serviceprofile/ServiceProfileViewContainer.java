package com.nettom.ace.ucmdb.ui.views.container.serviceprofile;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FixedLineDataServiceProfileView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.ServiceCatalogPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_PROFILE, layout = ServiceCatalogPage.class)
public class ServiceProfileViewContainer extends ContentContainer<FixedLineDataServiceProfile> {

	private static final long serialVersionUID = -5748433534726106469L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FixedLineDataServiceProfileView(
				UcmdbServices.getInstance().getFixedLineDataServiceProfileService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_PROFILE_SHOW_REPORT);
	}
}
