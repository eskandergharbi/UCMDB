package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.service.view.InvZoneService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ZoneListCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.zone.InvZoneEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.zone.InvZoneViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class ZonePage extends UcmdbAbstractPage<InvZone, String> {

	private static final long serialVersionUID = -1670113605432470875L;

	private static final String ZONE = getTranslation("ucmdb.view.netwrok.zone.report");
	private static final String EDIT_ZONE = getTranslation("ucmdb.page.tab.edit.zone");
	private static final String NEW_ZONE = getTranslation("ucmdb.page.tab.new.zone");

	public ZonePage(InvZoneService invZoneService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invZoneService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvZoneViewContainer.class, false, null,
				UcmdbActionConst.ZONE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvZone selectedElement) {
		return selectedElement.getName();
	}

	@Override
	protected InvZone loadSelectedElement(String name) {
		return UcmdbServices.getInstance().getInvZoneService().findByName(name);
	}

	@Override
	protected String getReportTabTitle() {
		return ZONE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_ZONE, EDIT_ZONE, InvZoneEditContainer.class, InvZoneEditContainer.class, ZoneListCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ZONE_SHOW_REPORT);
	}
}
