package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.domain.service.view.InvCoaxCableService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CoaxCableCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class CoaxCablePage extends UcmdbAbstractPage<InvCoaxCable, String> {

	private static final long serialVersionUID = -1887975897916155926L;

	private static final String NEW_COAX_CABLE = getTranslation("ucmdb.view.coax-cable.new");
	private static final String EDIT = getTranslation("ucmdb.view.coax-cable.edit");

	public CoaxCablePage(InvCoaxCableService entityService, GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);

		reportTab = openTab(getReportTabTitle(), CoaxCableViewContainer.class, false, null);
		importCsvTab = createTab("Import Csv", CoaxCableCsvImportContainer.class, false);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.COAX_CABLE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_COAX_CABLE, EDIT, CoaxCableEditContainer.class, CoaxCableEditContainer.class,
				CoaxCableCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COAX_CABLE_SHOW_REPORT);
	}
}
