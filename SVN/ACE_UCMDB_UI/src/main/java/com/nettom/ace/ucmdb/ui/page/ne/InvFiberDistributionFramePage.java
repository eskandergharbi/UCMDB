package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.view.InvOdfService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.FiberDistributionFrameCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe.InvFiberDistributionFrameEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe.InvFiberDistributionFrameViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvFiberDistributionFramePage extends UcmdbAbstractPage<InvFiberDistributionFrame, String> {

	private static final long serialVersionUID = -2826409396661953918L;

	private static final String ODF = getTranslation("ucmdb.view.odf.report");
	private static final String EDIT_ODF = getTranslation("ucmdb.page.tab.edit.odf");

	public InvFiberDistributionFramePage(InvOdfService invOdfService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invOdfService, googleMapOverlay);
		reportTab = openTab(ODF, InvFiberDistributionFrameViewContainer.class, false, null);
	}

	@Override
	protected String getObjectId(InvFiberDistributionFrame selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvFiberDistributionFrame loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvOdfService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ODF;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(FiberDistributionFrameView.NEW_ODF, EDIT_ODF, InvFiberDistributionFrameEditContainer.class,
				InvFiberDistributionFrameEditContainer.class, FiberDistributionFrameCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_SHOW_REPORT);
	}
}
