package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.DeviceManagementView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = "bts/device-management", layout = BtsDetailsView.class)
public class DeviceManagementBtsContainer extends ContentContainer<InvBts> {

	private static final long serialVersionUID = -5028748291697214137L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new DeviceManagementView(UcmdbServices.getInstance().getInvLogicalInterfaceService(),
				PossibleNodeType.BTS, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CONNECTION_ON_BTS);
	}
}