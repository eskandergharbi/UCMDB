package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.service.view.InvNeighbordRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.neigborrecord.NeighborRecordViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class NeighborRecordPage extends NetworkElementPage<InvNeighbordRecord, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEIGHBOR_RECORD = getTranslation("ucmdb.view.neigbor.record");

	public NeighborRecordPage(InvNeighbordRecordService invNeighbordRecordService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invNeighbordRecordService, googleMapOverlay);
		reportTab = openTab(NEIGHBOR_RECORD, NeighborRecordViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return NEIGHBOR_RECORD;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_NEIGHBORS_REPORT);
	}
}