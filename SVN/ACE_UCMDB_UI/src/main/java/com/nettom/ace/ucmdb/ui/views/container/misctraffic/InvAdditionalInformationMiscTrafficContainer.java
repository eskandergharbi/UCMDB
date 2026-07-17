package com.nettom.ace.ucmdb.ui.views.container.misctraffic;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvElementAdditionalInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MISC_TRAFFIC_ADD_INFO, layout = InvMiscTrafficDetailsView.class)
public class InvAdditionalInformationMiscTrafficContainer extends ContentContainer<InvMiscTraffic> {

	private static final long serialVersionUID = -4035347850162905719L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new InvElementAdditionalInfoPage(UcmdbServices.getInstance().getInvAdditionalInformationService(),
				PossibleNodeType.MiscTraffic, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
	}
}
