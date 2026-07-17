package com.nettom.ace.ucmdb.ui.page.staticelement;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.common.kpi.InvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.domain.service.common.kpi.InvNepKqiTroubleTicketService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.kqiticketmanagement.InvKQITicketManagementEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.kqiticketmanagement.KqiTicketManagementViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class KqiTicketManagementPage extends UcmdbAbstractPage<InvNepKqiTroubleTicket, String> {

	private static final long serialVersionUID = -8025031360865521198L;

	private static final String KQI_TICKET_MANAGEMENT = getTranslation("ucmdb.view.network.kqi.ticket.management");
	private static final String EDIT_KQI_TICKET_MANAGEMENT = getTranslation(
			"ucmdb.view.network.edit.kqi.ticket.management");

	public KqiTicketManagementPage(InvNepKqiTroubleTicketService invNepKqiTroubleTicketService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invNepKqiTroubleTicketService, googleMapOverlay);
		reportTab = openTab(KQI_TICKET_MANAGEMENT, KqiTicketManagementViewContainer.class, false, null,
				UcmdbActionConst.KQI_TICKET_MANAGEMENT_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvNepKqiTroubleTicket selectedElement) {
		return selectedElement.getId();
	}

	@Override
	protected InvNepKqiTroubleTicket loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvNepKqiTroubleTicketService().findById(editedelementId);
	}

	@Override
	protected String getReportTabTitle() {
		return KQI_TICKET_MANAGEMENT;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New KQI Ticket", EDIT_KQI_TICKET_MANAGEMENT, InvKQITicketManagementEditContainer.class,
				InvKQITicketManagementEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.KQI_TICKET_MANAGEMENT_SHOW_REPORT);
	}
}
