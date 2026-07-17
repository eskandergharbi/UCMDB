package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.routingtablerecord.RoutingTableRecordViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class IpRoutingTablePage extends NetworkElementPage<RoutingTableRecord, String> {

	private static final long serialVersionUID = 1L;

	private static final String IP_ROUTING_TABLE_RECORD = getTranslation("ucmdb.view.ip.routing.protocol.record");

	public IpRoutingTablePage(RoutingTableRecordService ipRoutingTableRecordService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(ipRoutingTableRecordService, googleMapOverlay);
		reportTab = openTab(IP_ROUTING_TABLE_RECORD, RoutingTableRecordViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return IP_ROUTING_TABLE_RECORD;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_ROUTING_TABLE_RECORD_SHOW_REPORT);
	}
}