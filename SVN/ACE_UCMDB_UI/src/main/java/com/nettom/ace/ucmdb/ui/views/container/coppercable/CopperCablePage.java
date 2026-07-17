package com.nettom.ace.ucmdb.ui.views.container.coppercable;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperCableService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CopperCableCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class CopperCablePage extends UcmdbAbstractPage<InvCopperCable, String> {

	private static final long serialVersionUID = 8139909867245847633L;

	private static final String NEW_COPPER_CABLE = getTranslation("ucmdb.view.copper-cable.new");
	private static final String EDIT = getTranslation("ucmdb.view.copper-cable.edit");

	public CopperCablePage(InvCopperCableService entityService, GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), CopperCableViewContainer.class, false, null);
		importCsvTab = createTab("Import Csv", CopperCableEditContainer.class, false);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.COPPER_CABLE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_COPPER_CABLE, EDIT, CopperCableEditContainer.class, CopperCableEditContainer.class,
				CopperCableCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_CABLE_SHOW_REPORT);
	}
}
