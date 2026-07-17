package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.domain.service.view.InvCircuitTrafficService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.circuittraffic.CircuitTrafficEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.circuittraffic.CircuitTrafficViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class CircuitTrafficPage extends UcmdbAbstractPage<InvCircuitTraffic, String> {

	private static final long serialVersionUID = -4890745009071449254L;

	private static final String EDIT_CIRCUIT_TRAFFIC = getTranslation("ucmdb.page.tab.edit.circuit-traffic");
	private static final String CIRCUIT_TRAFFIC = getTranslation("ucmdb.page.tab.circuit-traffics");

	public CircuitTrafficPage(InvCircuitTrafficService invAdmService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invAdmService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), CircuitTrafficViewContainer.class, false, null,
				UcmdbActionConst.CIRCUIT_TRAFFIC_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvCircuitTraffic selectedElement) {
		return selectedElement.getId();
	}

	@Override
	protected String getReportTabTitle() {
		return CIRCUIT_TRAFFIC;
	}

	@Override
	protected InvCircuitTraffic loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvCircuitTrafficService().findById(editedelementId);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Circuit Traffic", "Edit Circuit Traffic :  ", CircuitTrafficEditContainer.class,
				CircuitTrafficEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CIRCUIT_TRAFFIC_SHOW_REPORT);
	}
}
