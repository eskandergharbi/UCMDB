package com.nettom.ace.ucmdb.ui.views.container.enodeb;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.ShowAssignedCircuitView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ENODEB_ASSIGNED_CIRCUITS, layout = ENodeBDetailsView.class)
public class ShowAssignedCircuitENodeBContainer extends ContentContainer<InvENodeB>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5758711037779132673L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ShowAssignedCircuitView(elementObjectId, PossibleNodeType.eNodeB));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_ENODEB_REPORT);
	}


}
