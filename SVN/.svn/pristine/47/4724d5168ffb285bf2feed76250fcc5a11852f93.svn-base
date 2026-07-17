package com.nettom.ace.ucmdb.ui.views.container.vpn;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.VpnPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VpnPage.class)
public class VpnDetailsView extends AbstractTabComponent<InvVpn> {

	private static final long serialVersionUID = 1L;

	public VpnDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvVpnService());

	}

	protected void createTabs() {
		super.createTabs();
		createTab(ELEMENT, InvVpnEditContainer.class, UcmdbActionConst.VPN_ELEMENT);
		createTab(SITE_CONFIGURATION, isEditElement, InvVpnEditSiteContainer.class,
				UcmdbActionConst.VPN_SITE_CONFIGURATION);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationVpnContainer.class,
				UcmdbActionConst.VPN_CUSTOMIZABLE_CONFIGURATION);
//		createTab(GSM_CELL, isEditElement, GsmCellTwoGLacContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}