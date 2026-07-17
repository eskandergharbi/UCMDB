package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvL2VpnPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvL2VpnPage.class)
public class RouterVpnDetailsView extends AbstractTabComponent<Vpn>{

	private static final long serialVersionUID = -3396319208400394140L;

	public RouterVpnDetailsView() {
		super(UcmdbServices.getInstance().getVpnService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("General", RouterVpnEditContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
