package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.dwdm.OspConnectionView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_PAGE_OSPCONNECTION, layout = CopperDistributionFrameOspConnectionPage.class)
public class CopperDistributionFrameOspConnectionViewContainer extends ContentContainer<InvCopperDistributionFrame> {

	private static final long serialVersionUID = 4468155660566975754L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
 		super.beforeEnter(event);
 		setContent(new OspConnectionView(this.elementObjectId,PossibleNodeType.MDF));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION);
	}
}
