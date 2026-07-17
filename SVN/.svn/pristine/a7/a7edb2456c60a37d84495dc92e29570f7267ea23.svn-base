package com.nettom.ace.ucmdb.ui.views.container.ranbs;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.ShowAssignedCircuitView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANBS_ASSIGNED_CIRCUITS, layout = RanBsNodeDetailsView.class)
public class ShowAssignedCircuitRanBsContainer extends ContentContainer<InvRanBsNode>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7023493886090643477L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ShowAssignedCircuitView(elementObjectId, PossibleNodeType.RanBs));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_RAN_BS_REPORT);
	}

}
