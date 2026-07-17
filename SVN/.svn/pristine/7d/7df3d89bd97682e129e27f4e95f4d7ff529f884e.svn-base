package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.service.view.InvTrackingAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.tac.InvTacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.tac.InvTrackingAreaEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvTrackingAreaPage extends UcmdbAbstractPage<InvTrackingArea, String> {

	private static final long serialVersionUID = -8025031360865521198L;

	private static final String TRACKING_AREA = getTranslation("ucmdb.view.tracking.area.report");
	private static final String EDIT_TRACKING_AREA = getTranslation("ucmdb.page.tab.edit.tracking.area");

	public InvTrackingAreaPage(InvTrackingAreaService invTrackingAreaService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invTrackingAreaService, googleMapOverlay);
		reportTab = openTab(TRACKING_AREA, InvTacViewContainer.class, false, null,
				UcmdbActionConst.TRACKING_AREA_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvTrackingArea selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvTrackingArea loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvTrackingAreaService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return TRACKING_AREA;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Trau", EDIT_TRACKING_AREA, InvTrackingAreaEditContainer.class,
				InvTrackingAreaEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRACKING_AREA_SHOW_REPORT);
	}
}