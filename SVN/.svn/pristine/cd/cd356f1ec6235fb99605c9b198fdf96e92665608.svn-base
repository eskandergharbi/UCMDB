package com.nettom.ace.ucmdb.ui.views.container.xdslbox;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvXdslBoxPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvXdslBoxPage.class)
public class XDSLBoxDetailsView extends AbstractTabComponent<InvXDSLBox> {

	private static final long serialVersionUID = 1L;
	private static final String XDSL_BOX_ASSET_HISTORY = getTranslation("ucmdb.view.xdsl.box.asset.history");

	public XDSLBoxDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvXDSLBoxService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvXDSLBoxEditContainer.class, UcmdbActionConst.XDSL_BOX_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationXDSLBoxContainer.class,
				UcmdbActionConst.XDSL_BOX_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkXDSLBoxContainer.class,
				UcmdbActionConst.CONNECTION_ON_XDSL_BOX);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewXDSLBoxContainer.class,
				UcmdbActionConst.INVENTORY_ON_XDSL_BOX);
		createTab(IP_DATA, isEditElement, IpConfigurationXDSLBoxContainer.class,
				UcmdbActionConst.IP_CONFIGURATION_ON_XDSL_BOX);
		createTab(VLAN, isEditElement, VlanXDSLBoxContainer.class, UcmdbActionConst.VLAN_ON_XDSL_BOX);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvXDSLBoxManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_XDSL_BOX);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAreaXdslBoxContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_XDSL_BOX_REPORT);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, XdslBoxFailureImpactAnalysisContainer.class,
				UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_BOX);
		createTab(XDSL_BOX_ASSET_HISTORY, isEditElement, XDSLBoxAssetHistoryContainer.class,
				UcmdbActionConst.XDSL_BOX_ASSET_HISTORY);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
