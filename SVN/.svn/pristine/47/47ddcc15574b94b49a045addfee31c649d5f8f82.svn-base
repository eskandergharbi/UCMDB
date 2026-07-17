package com.nettom.ace.ucmdb.ui.views.container.ggsn;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.DeviceManagementView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = "ggsn/device-management", layout = InvGgsnDetailsView.class)
public class DeviceManagementGgsnContainer extends ContentContainer<InvGgsn> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new DeviceManagementView(
				UcmdbServices.getInstance().getInvLogicalInterfaceService(),
				PossibleNodeType.GGSN,
				elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CONNECTION_ON_GGSN);
	}
}
