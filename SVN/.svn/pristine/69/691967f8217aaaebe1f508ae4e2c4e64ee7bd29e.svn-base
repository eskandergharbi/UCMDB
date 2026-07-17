package com.nettom.ace.ucmdb.ui.views.container.staticelement;

import com.nettom.ace.ucmdb.domain.model.view.network.InvIll;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticIllView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvIPDataPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value= AppRouteConstant.ILL,layout=InvIPDataPage.class)
public class IllViewContainer extends ContentContainer<InvIll> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new StaticIllView(UcmdbServices.getInstance().getInvIllService()));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ILL_ON_IP_ADDRESS_MANAGEMENT);
	}
}
