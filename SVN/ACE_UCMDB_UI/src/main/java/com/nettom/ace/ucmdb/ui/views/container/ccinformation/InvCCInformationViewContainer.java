package com.nettom.ace.ucmdb.ui.views.container.ccinformation;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCCInformation;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.CCInformationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvCCInformationPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CC_INFORMATION, layout = InvCCInformationPage.class)
public class InvCCInformationViewContainer extends ContentContainer<InvCCInformation> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CCInformationView(UcmdbServices.getInstance().getInvCCInformationService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ZONE_SHOW_REPORT);
	}
}