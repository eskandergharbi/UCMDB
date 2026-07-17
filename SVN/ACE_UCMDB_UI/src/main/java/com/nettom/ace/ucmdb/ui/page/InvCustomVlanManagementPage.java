package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.view.network.InvDot1QVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvDot1QVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.dot1q.Dot1QVlanViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.dot1q.QinQVlanP2PILLViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.dot1q.QinqVlanMPLSViewContainer;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class InvCustomVlanManagementPage extends UcmdbAbstractPage<InvDot1QVlan, String> {

	private static final long serialVersionUID = 1L;

	public InvCustomVlanManagementPage(InvDot1QVlanService invDot1QVlanService) {
		super(invDot1QVlanService, null);
		openTab("Dot1Q VLAN Management", Dot1QVlanViewContainer.class, false, null,
				UcmdbActionConst.DOT1Q_VLAN_SHOW_REPORT);
		openTab("QinQ VLAN-P2P/ILL Service", QinQVlanP2PILLViewContainer.class, false, null,
				UcmdbActionConst.QINQ_P2P_OUTER_VLAN_SHOW_REPORT);
		openTab("QinQ VLAN MPLS Service", QinqVlanMPLSViewContainer.class, false, null,
				UcmdbActionConst.QINQ_MPLS_VLAN_SHOW_REPORT);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DOT1Q_VLAN_SHOW_REPORT);
	}
}
