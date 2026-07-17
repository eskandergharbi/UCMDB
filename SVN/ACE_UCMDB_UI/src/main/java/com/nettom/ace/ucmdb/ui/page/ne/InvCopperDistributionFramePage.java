package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CopperDistributionFrameCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFrameView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe.InvCopperDistributionFrameEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe.InvCopperDistributionFrameViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvCopperDistributionFramePage extends UcmdbAbstractPage<InvCopperDistributionFrame, String> {

	private static final long serialVersionUID = -2919926114263375710L;

	private static final String COPPER_DISTRIBUTION_FRAME = getTranslation(
			"ucmdb.view.copper-distribution-frame.report");;
	private static final String EDIT_COPPER_DISTRIBUTION_FRAME = getTranslation(
			"ucmdb.page.tab.edit.copper-distribution-frame");

	public InvCopperDistributionFramePage(InvCopperDistributionFrameService invCopperDistributionFrameService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invCopperDistributionFrameService, googleMapOverlay);
		reportTab = openTab(COPPER_DISTRIBUTION_FRAME, InvCopperDistributionFrameViewContainer.class, false, null,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvCopperDistributionFrame selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvCopperDistributionFrame loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvCopperDistributionFrameService()
				.findByObjectIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return COPPER_DISTRIBUTION_FRAME;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(CopperDistributionFrameView.NEW_COPPER_DISTRIBUTION, EDIT_COPPER_DISTRIBUTION_FRAME,
				InvCopperDistributionFrameEditContainer.class, InvCopperDistributionFrameEditContainer.class,
				CopperDistributionFrameCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_SHOW_REPORT);
	}
}
