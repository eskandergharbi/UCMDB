package com.nettom.ace.ucmdb.ui.views.container.crlog;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.cr.view.InvCrLog;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.CrLogPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CrLogPage.class)
public class CrLogDetailsView extends AbstractTabComponent<InvCrLog> {

	private static final long serialVersionUID = 1L;

	public CrLogDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvCrLogService());

	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvCrLogEditContainer.class, UcmdbActionConst.CR_LOG_SHOW_REPORT);
//		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTwoGLacContainer.class);
//		createTab(GSM_CELL, isEditElement, GsmCellTwoGLacContainer.class);
 
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}