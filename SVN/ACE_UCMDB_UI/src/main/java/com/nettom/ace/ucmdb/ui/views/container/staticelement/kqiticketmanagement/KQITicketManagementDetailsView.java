package com.nettom.ace.ucmdb.ui.views.container.staticelement.kqiticketmanagement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.common.kpi.InvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.staticelement.KqiTicketManagementPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(KqiTicketManagementPage.class)
public class KQITicketManagementDetailsView extends AbstractTabComponent<InvNepKqiTroubleTicket> {

	private static final long serialVersionUID = 1L;

	private static final String KQI_TICKET_MANAGEMENT = getTranslation("ucmdb.view.network.kqi.ticket.management");

	public KQITicketManagementDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvNepKqiTroubleTicketService());
	}

	protected void createTabs() {
		super.createTabs();

		createTab(KQI_TICKET_MANAGEMENT, InvKQITicketManagementEditContainer.class, UcmdbActionConst.KQI_TICKET_MANAGEMENT_SHOW_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}