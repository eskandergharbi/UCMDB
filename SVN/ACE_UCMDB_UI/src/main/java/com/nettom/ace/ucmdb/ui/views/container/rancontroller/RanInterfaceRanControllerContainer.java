package com.nettom.ace.ucmdb.ui.views.container.rancontroller;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.RanLogicalInterfaceView;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANCONTROLLER_RAN_INTERFACE, layout = RanInterfaceRanControllerPage.class)
public class RanInterfaceRanControllerContainer extends ContentContainer<InvSRanController> {

	private static final long serialVersionUID = 8827178855406358667L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new RanLogicalInterfaceView(elementObjectId, PossibleNodeType.SRanController,
				UcmdbServices.getInstance().getInvRanInterfaceService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SRAN_CONTROLLER_INTERFACES);
	}
}
