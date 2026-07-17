package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.ui.explorer.views.VlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ODF_PAGE_VLAN, layout = FiberDistributionFrameDetailsView.class)
public class VlanFiberDistributionFrameContainer extends ContentContainer<InvFiberDistributionFrame> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VlanView(UcmdbServices.getInstance().getInvVlanService(),PossibleNodeType.ODF,elementObjectId));
	}
}
