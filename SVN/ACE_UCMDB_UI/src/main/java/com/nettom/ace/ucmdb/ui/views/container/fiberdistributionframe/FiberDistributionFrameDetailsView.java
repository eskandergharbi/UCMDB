package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvFiberDistributionFramePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvFiberDistributionFramePage.class)
public class FiberDistributionFrameDetailsView extends AbstractTabComponent<InvFiberDistributionFrame> {
	private static final String MATRIX_CONNECTION = getTranslation("ucmdb.view.fdf.matrix.connection");
	private static final String FDF_ASSET_HISTORY = getTranslation("ucmdb.view.fdf.asset.history");
	private static final long serialVersionUID = 1L;

	public FiberDistributionFrameDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvOdfService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvFiberDistributionFrameEditContainer.class,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement,
				InvAdditionalInformationFiberDistributionFrameContainer.class,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONFIGURE_MDFCABINET, isEditElement, InvFiberDistributionFrameConfigureOdfCabinetContainer.class,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_CABINET);
		createTab(CONFIGURE_MDFMAGAZINE, isEditElement, InvFiberDistributionFrameConfigureOdfMagazineContainer.class,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_MAGAZINE_REPORT);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvFiberDistributionFrameManageDocumentContainer.class,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS);
		createTab(OSP_CONNECTION, isEditElement, FiberDistributionFrameOspConnectionContainer.class);

		createTab(CONFIGURE_MDFPORT, isEditElement, InvFiberDistributionFrameConfigureOdfPortContainer.class);
		createTab(FDF_ASSET_HISTORY, isEditElement, FiberDistributionFrameAssetHistoryContainer.class);
        createTab(MATRIX_CONNECTION, isEditElement, InvFiberDistributionFrameMatrixConnectionContainer.class);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
