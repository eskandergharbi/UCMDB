package com.nettom.ace.ucmdb.ui.views.container.twograc;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvElementAdditionalInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TWOGRAC_ADD_INFO, layout = TwoGRacDetailsView.class)
public class InvAdditionalInformationTwoGRacContainer extends ContentContainer<InvRoutingArea> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new InvElementAdditionalInfoPage(UcmdbServices.getInstance().getInvAdditionalInformationService(),
				PossibleNodeType.GSM_RAC, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_RAC_CUSTOMIZABLE_CONFIGURATION);
	}
}
