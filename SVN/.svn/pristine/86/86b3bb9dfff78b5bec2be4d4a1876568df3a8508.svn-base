package com.nettom.ace.ucmdb.ui.views.container.misctraffic;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.MiscTrafficView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvMiscTrafficPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MISC_TRAFFIC, layout = InvMiscTrafficPage.class)
public class InvMiscTrafficViewContainer extends ContentContainer<InvMiscTraffic> {

	private static final long serialVersionUID = -5422956979949615036L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new MiscTrafficView(UcmdbServices.getInstance().getInvMiscTrafficService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IT_MISC_TRAFFIC_SHOW_REPORT);
	}
}
