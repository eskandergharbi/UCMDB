package com.nettom.ace.ucmdb.ui.page.staticelement;

import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbTabbedPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.views.CrLogsTicketsHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.views.NeTicketHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.views.CrLogView;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class CrLogsAndTicketManagementPage extends UcmdbTabbedPage {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public CrLogsAndTicketManagementPage() {
		openTab("Cr Logs Report", CrLogView.class, false, null, UcmdbActionConst.CR_LOG_SHOW_REPORT);
		openTab("Cr Logs History Report", CrLogsTicketsHistoryView.class, false, null, UcmdbActionConst.CR_LOG_HISTORY_SHOW_REPORT);
		openTab("Tickets Report", NeTicketHistoryView.class, false, null, UcmdbActionConst.TICKET_REPORT);
	}

}
