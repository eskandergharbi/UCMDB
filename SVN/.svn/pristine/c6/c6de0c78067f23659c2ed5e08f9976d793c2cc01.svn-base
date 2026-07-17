package com.nettom.ace.ucmdb.ui.views.container.dot1q;

import com.nettom.ace.ucmdb.domain.model.view.network.InvDot1QVlan;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.InvDot1QVlanView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvCustomVlanManagementPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.DOT1Q_VLAN, layout = InvCustomVlanManagementPage.class)
public class Dot1QVlanViewContainer extends ContentContainer<InvDot1QVlan>{

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new InvDot1QVlanView(UcmdbServices.getInstance().getInvDot1QVlanService()));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DOT1Q_VLAN_SHOW_REPORT);
	}
}
