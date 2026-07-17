package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.ui.explorer.views.VlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_PAGE_VLAN, layout = CopperDistributionFrameDetailsView.class)
public class VlanCopperDistributionFrameContainer extends ContentContainer<InvCopperDistributionFrame> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VlanView(UcmdbServices.getInstance().getInvVlanService(),PossibleNodeType.COPPER_DISTRIBUTION_FRAME,elementObjectId));
	}
}
