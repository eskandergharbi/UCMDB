package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.ui.page.ne.CellAbstractPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(RouterDetailView.class)
public class RouterVpnPage extends CellAbstractPage<Vpn, String> {

	private static final long serialVersionUID = 1L;

	public RouterVpnPage() {
		super(UcmdbServiceProvider.getInstance().getVpnService());
	}

	@Override
	protected String getReportTabTitle() {
 		return "L2VPN";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if(reportTab==null)
			reportTab=openTab(getReportTabTitle(), VpnRoutingRouterContainer.class,false,elementObjectId);
		buidTabBeforeEnter("New Vpn", "Edit Vpn", RouterVpnEditContainer.class, RouterVpnEditContainer.class, event);

	}
}