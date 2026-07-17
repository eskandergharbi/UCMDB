package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.AssignedCircuitPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.ShowAssignedCircuitView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODEB_ASSIGNEE_CIRCUITS, layout = NodeBDetailsView.class)
public class ShowAssignedCircuitNodeBContainer extends ContentContainer<InvNodeB> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new AssignedCircuitPage(elementObjectId, PossibleNodeType.NodeB));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT);
	}
}