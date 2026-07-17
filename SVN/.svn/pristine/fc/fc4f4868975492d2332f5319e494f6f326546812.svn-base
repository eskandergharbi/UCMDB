package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvElementAdditionalInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COAX_CABLE_ADD_INFO, layout = CoaxCableDetailsView.class)
public class InvAdditionalInformationCoaxCableContainer extends ContentContainer<InvCoaxCable>{

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new InvElementAdditionalInfoPage(
				UcmdbServices.getInstance().getInvAdditionalInformationService(),PossibleNodeType.COAX_CABLE,elementObjectId));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COAX_CABLE_CUSTOMIZABLE_CONFIGURATION);
	}
}