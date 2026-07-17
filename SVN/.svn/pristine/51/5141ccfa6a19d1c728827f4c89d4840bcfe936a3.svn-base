package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.service.view.InvConfiguredRingService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ConfiguredRingCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.configuredring.InvConfiguredRingViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvConfiguredRingPage extends UcmdbAbstractPage<InvConfiguredRing, String> {

	private static final long serialVersionUID = -1670113605432470875L;

	private static final String CONFIGURED_RING = getTranslation("ucmdb.view.configured-ring.report");

	public InvConfiguredRingPage(InvConfiguredRingService invConfiguredRingService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invConfiguredRingService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvConfiguredRingViewContainer.class, false, null,
				UcmdbActionConst.CONFIGURED_RING_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvConfiguredRing selectedElement) {
		return selectedElement.getRingId();
	}

	@Override
	protected InvConfiguredRing loadSelectedElement(String ringId) {
		return UcmdbServices.getInstance().getInvConfiguredRingService().findByRingIdAndVersionId(ringId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return CONFIGURED_RING;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + CONFIGURED_RING, "EDIT " + CONFIGURED_RING, null, null,
				ConfiguredRingCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CONFIGURED_RING_SHOW_REPORT);
	}
}