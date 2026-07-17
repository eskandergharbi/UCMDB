package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.service.vlan.ReservedVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.vlan.VlanInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvReservedVlanPage extends NetworkElementPage<ReservedVlan, String> {

	private static final long serialVersionUID = 1L;

	private static final String RESERVED_VLAN = getTranslation("ucmdb.page.tab.reserved.vlan");

	public InvReservedVlanPage(ReservedVlanService invReservedVlanService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invReservedVlanService, googleMapOverlay);
		reportTab = openTab(RESERVED_VLAN, VlanInterfaceViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return RESERVED_VLAN;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RESERVED_VALN_REPORT);
	}
}