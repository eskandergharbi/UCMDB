package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RegionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.region.NpsAreaViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class NpsAreaPage extends NetworkElementPage<NpsArea, String> {

	private static final long serialVersionUID = 1L;

	private static final String NPS_AREA = getTranslation("ucmdb.page.tab.nps.area");

	public NpsAreaPage(NpsAreaService npsAreaPageService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(npsAreaPageService, googleMapOverlay);
		reportTab = openTab(NPS_AREA, NpsAreaViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return NPS_AREA;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + NPS_AREA, "EDIT " + NPS_AREA, null, null, RegionCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.REGION_SHOW_REPORT);
	}
}