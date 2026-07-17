package com.nettom.ace.ucmdb.ui.views.container.bsc;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.ShowAssignedCircuitView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BSC_ASSIGNED_CIRCUITS, layout = BscDetailsView.class)
public class ShowAssignedCircuitBscContainer extends ContentContainer<InvBsc>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5625777142055615355L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ShowAssignedCircuitView(elementObjectId, PossibleNodeType.BSC));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHOW_ASSIGNED_CIRCUITS_BSC_REPORT);
	}

}
