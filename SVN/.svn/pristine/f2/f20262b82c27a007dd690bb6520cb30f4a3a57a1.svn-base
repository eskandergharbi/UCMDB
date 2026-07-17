package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.vlan.VlanInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvVlanPage extends NetworkElementPage<InvVlan, String> {

	private static final long serialVersionUID = 1L;

	private static final String VLAN = getTranslation("ucmdb.view.menu.vlan.report");

	public InvVlanPage(InvVlanService invVlanService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invVlanService, googleMapOverlay);
		reportTab = openTab(VLAN, VlanInterfaceViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return VLAN;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHOW_VLAN_REPORT);
	}
}