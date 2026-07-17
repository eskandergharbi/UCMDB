package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.service.view.InvBtsService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.BtsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.bts.BtsEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.bts.InvBtsViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class BtsPage extends NetworkElementPage<InvBts, String> {

	private static final long serialVersionUID = 1L;

	private static final String BTSS = getTranslation("ucmdb.page.tab.btss");
	private static final String EDIT_BTS = getTranslation("ucmdb.page.tab.edit");

	public BtsPage(InvBtsService invBtsService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invBtsService, googleMapOverlay);
		reportTab = openTab(BTSS, InvBtsViewContainer.class, false,canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return BTSS;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Bts", EDIT_BTS, BtsEditContainer.class, BtsEditContainer.class, BtsCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BTS_SHOW_REPORT);
	}
}