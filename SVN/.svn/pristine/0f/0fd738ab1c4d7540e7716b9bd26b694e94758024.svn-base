package com.nettom.ace.ucmdb.ui.views.container.coreelement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvCoreelementPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvCoreelementPage.class)
public class InvCoreElementDetailsView extends AbstractTabComponent<InvCoreElement> {

	private static final String COREELEMENT_ASSET_HISTORY = getTranslation("ucmdb.view.coreelement.asset.history");
	private static final long serialVersionUID = 1L;

	public InvCoreElementDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvCoreElementService());

	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvCoreElementEditContainer.class, UcmdbActionConst.CORE_ELEMENT_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationCoreElementContainer.class,
				UcmdbActionConst.CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkCoreElementContainer.class, UcmdbActionConst.CONNECTION_ON_CORE_ELEMENT);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewCoreElementContainer.class, UcmdbActionConst.INVENTORY_ON_CORE_ELEMENT);
		createTab(IP_DATA, isEditElement, IpConfigurationCoreElementContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_CORE_ELEMENT);
		createTab(VLAN, isEditElement, VlanCoreElementContainer.class, UcmdbActionConst.VLAN_ON_CORE_ELEMENT);
		createTab(RAN_INTERFACES, isEditElement, RanInterfacesCoreElementContainer.class, UcmdbActionConst.CORE_ELEMENT_INTERFACES);
		createTab(DOCUMENT_MANAGEMENT, CoreElementManageDocumentContainer.class,UcmdbActionConst.CORE_ELEMENT_MANAGE_DOCUMENTS);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, CoreElementFailureImpactAnalysisContainer.class, UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_CORE_ELEMENT);
		createTab(COREELEMENT_ASSET_HISTORY, isEditElement, CoreElementAssetHistoryContainer.class, UcmdbActionConst.COREELEMENT_ASSET_HISTORY);
		createTab(DEVICE_IP_MANAGEMENT, isEditElement, DeviceManagementCoreElementContainer.class);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}
