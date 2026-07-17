package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvCopperDistributionFramePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe.InvFiberDistributionFrameMatrixConnectionContainer;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvCopperDistributionFramePage.class)
public class CopperDistributionFrameDetailsView extends AbstractTabComponent<InvCopperDistributionFrame> {
	private static final String MATRIX_CONNECTION = getTranslation("ucmdb.view.fdf.matrix.connection");
	private static final long serialVersionUID = 1L;
	private static final String CDF_ASSET_HISTORY = getTranslation("ucmdb.view.cdf.asset.history");

	public CopperDistributionFrameDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvCopperDistributionFrameService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvCopperDistributionFrameEditContainer.class,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement,
				InvAdditionalInformationCopperDistributionFrameContainer.class,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONFIGURE_MDFCABINET, isEditElement, InvCopperDistributionFrameConfigureMdfCabinetContainer.class,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_CABINET);
		createTab(CONFIGURE_MDFMAGAZINE, isEditElement, InvCopperDistributionFrameConfigureMdfMagazineContainer.class,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_MAGAZINE_REPORT);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, CopperDistributionFrameManageDocumentContainer.class,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS);
		createTab(OSP_CONNECTION, isEditElement, CopperDistributionFrameOspConnectionViewContainer.class);

		createTab(CONFIGURE_MDFPORT, isEditElement, InvCopperDistributionFrameConfigureMdfPortContainer.class);
		createTab(CDF_ASSET_HISTORY, isEditElement, CopperDistributionFrameAssetHistoryContainer.class);
        createTab(MATRIX_CONNECTION, isEditElement, InvCopperDistributionFrameMatrixConnectionContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
