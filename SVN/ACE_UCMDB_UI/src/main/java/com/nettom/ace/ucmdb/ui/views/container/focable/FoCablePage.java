package com.nettom.ace.ucmdb.ui.views.container.focable;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.service.view.InvFOCableService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.FOCableCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class FoCablePage extends UcmdbAbstractPage<InvFOCable, String> {

	private static final long serialVersionUID = 1479548779521116421L;

	private static final String NEW_FO_CABLE = getTranslation("ucmdb.view.fo-cable.new");
	private static final String EDIT = getTranslation("ucmdb.view.fo-cable.edit");

	public FoCablePage(InvFOCableService entityService, GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), FoCableViewContainer.class, false, null);
		importCsvTab = createTab("Import Csv", FOCableCsvImportContainer.class, false);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.FO_CABLE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_FO_CABLE, EDIT, FoCableEditContainer.class, FoCableEditContainer.class,
				FOCableCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FO_CABLE_SHOW_REPORT);
	}
}
