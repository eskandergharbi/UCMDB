package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.service.view.InvMiscTrafficService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MiscTrafficCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.MiscTrafficView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.misctraffic.InvMiscTrafficEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.misctraffic.InvMiscTrafficViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMiscTrafficPage extends UcmdbAbstractPage<InvMiscTraffic, String> {

	private static final long serialVersionUID = 3484938044780514621L;

	private static final String MISC_TRAFFICS = getTranslation("ucmdb.page.tab.misc-traffics");
	private static final String EDIT_MISC_TRAFFIC = getTranslation("ucmdb.page.tab.edit.misc-traffic");

	public InvMiscTrafficPage(InvMiscTrafficService invMiscTrafficService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMiscTrafficService, googleMapOverlay);
		reportTab = openTab(MISC_TRAFFICS, InvMiscTrafficViewContainer.class, false, null,
				UcmdbActionConst.IT_MISC_TRAFFIC_SHOW_REPORT);
	}

	@Override
	protected InvMiscTraffic loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMiscTrafficService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MISC_TRAFFICS;
	}

	@Override
	protected String getObjectId(InvMiscTraffic selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(MiscTrafficView.NEW_MISC_TRAFFIC, EDIT_MISC_TRAFFIC, InvMiscTrafficEditContainer.class,
				InvMiscTrafficEditContainer.class, MiscTrafficCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IT_MISC_TRAFFIC_SHOW_REPORT);
	}
}
