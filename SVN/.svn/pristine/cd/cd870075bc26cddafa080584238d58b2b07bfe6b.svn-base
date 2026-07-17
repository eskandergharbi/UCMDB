package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.service.view.InvVpnService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.vpn.InvVpnEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.vpn.InvVpnViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class VpnPage extends UcmdbAbstractPage<InvVpn, String> {

	private static final long serialVersionUID = -8025031360865521198L;

	private static final String VPN = getTranslation("ucmdb.view.vpn.report");
	private static final String EDIT_VPN = getTranslation("ucmdb.page.tab.edit.vpn");

	public VpnPage(InvVpnService invVpnService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invVpnService, googleMapOverlay);
		reportTab = openTab(VPN, InvVpnViewContainer.class, false, null, UcmdbActionConst.VPN_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvVpn selectedElement) {
		return null;
	}

	@Override
	protected InvVpn loadSelectedElement(String editedelementId) {
//		return UcmdbServices.getInstance().getInvVpnService().findByObjectIdAndVersionId(editedelementId,getSelectedVersionId());
		return null;
	}

	@Override
	protected String getReportTabTitle() {
		return VPN;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Vpn", EDIT_VPN, InvVpnEditContainer.class, InvVpnEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VPN_SHOW_REPORT);
	}
}