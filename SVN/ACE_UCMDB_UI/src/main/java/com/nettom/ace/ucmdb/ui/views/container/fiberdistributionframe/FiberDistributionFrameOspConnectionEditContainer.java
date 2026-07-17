package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.osp.OspConnectionEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.OspConnectionContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_PAGE_OSP_CONNECTION_GENERAL, layout = FiberDistributionFrameOspConnectionPage.class)
public class FiberDistributionFrameOspConnectionEditContainer extends OspConnectionContentContainer<InvOspConnection> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new OspConnectionEditComponent(ospConnectionId, PossibleNodeType.ODF,
				elementObjectId,queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION);
	}
}
