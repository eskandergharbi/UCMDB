package com.nettom.ace.ucmdb.ui.views.container.rnc;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.ShowAssignedCircuitView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RNC_ASSIGNED_CIRCUITS, layout = RncDetailsView.class)
public class ShowAssignedCircuitRncContainer extends ContentContainer<InvRnc>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7502865341779082074L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ShowAssignedCircuitView(elementObjectId, PossibleNodeType.RNC));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_RNC_REPORT);
	}

}
