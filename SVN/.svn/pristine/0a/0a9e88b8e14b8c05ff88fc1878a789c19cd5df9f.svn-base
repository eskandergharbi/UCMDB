package com.nettom.ace.ucmdb.ui.views.container.ospathways;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.service.view.InvOspPathwayService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OspPathwayCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class OspPathwaysPage extends UcmdbAbstractPage<InvOspPathway, String> {

	private static final long serialVersionUID = 4341265506122051184L;

	private static final String NEW_OSP_PATHWAY = getTranslation("ucmdb.view.osp-pathway.new");
	private static final String EDIT = getTranslation("ucmdb.view.osp-pathway.edit");

	public OspPathwaysPage(InvOspPathwayService entityService, GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), OspPathwaysViewContainer.class, false, null);
//		importCsvTab = createTab("Import Csv", OspPathwayCsvImportContainer.class, false);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.OSP_PATHWAYS;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_OSP_PATHWAY, EDIT, OspPathwaysEditContainer.class, OspPathwaysEditContainer.class,
				OspPathwayCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OSP_PATHWAY_SHOW_REPORT);
	}
}
