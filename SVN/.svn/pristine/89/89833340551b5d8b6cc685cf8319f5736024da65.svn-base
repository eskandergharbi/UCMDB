package com.nettom.ace.ucmdb.ui.views.container.circuittraffic;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.CircuitTrafficPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CircuitTrafficPage.class)
public class CircuitTrafficDetailsView extends AbstractTabComponent<InvCircuitTraffic> {

	private static final long serialVersionUID = 1L;

	public CircuitTrafficDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvCircuitTrafficService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, CircuitTrafficEditContainer.class, UcmdbActionConst.CIRCUIT_TRAFFIC_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInfoCircuitTrafficContainer.class,
				UcmdbActionConst.CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, CircuitTrafficManageDocumentContainer.class,
				UcmdbActionConst.CIRCUIT_TRAFFIC_MANAGE_DOCUMENTS);
		createTab(CIRCUIT_DETAILS, isEditElement, CircuitTrafficShowCircuitDetailsContainer.class,
				UcmdbActionConst.SHOW_CIRCUIT_DETAILS);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
