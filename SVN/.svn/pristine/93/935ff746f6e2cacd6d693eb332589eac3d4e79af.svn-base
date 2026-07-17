package com.nettom.ace.ucmdb.ui.views.container.staticelement.kqiticketmanagement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.common.kpi.InvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.KQI_TICKET_MANAGEMENT_GENERAL, layout = KQITicketManagementDetailsView.class)
public class InvKQITicketManagementEditContainer extends ContentContainer<InvNepKqiTroubleTicket> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public InvKQITicketManagementEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new KQITicketEditComponent(elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.KQI_TICKET_MANAGEMENT_SHOW_REPORT);
	}
}