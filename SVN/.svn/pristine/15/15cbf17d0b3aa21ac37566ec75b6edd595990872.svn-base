package com.nettom.ace.ucmdb.ui.views.container.adm;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvAdmPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvAdmPage.class)
public class InvAdmDetailsView extends AbstractTabComponent<InvAdm> {
	private static final long serialVersionUID = 1L;

	public InvAdmDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvAdmService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvAdmEditContainer.class, UcmdbActionConst.ADM_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationAdmContainer.class,
				UcmdbActionConst.ADM_CUSTOMIZABLE_CONFIGURATION);
		createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkAdmContainer.class,
				UcmdbActionConst.CONNECTION_ON_ADM);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewAdmContainer.class,
				UcmdbActionConst.INVENTORY_ON_ADM);
		createTab(IP_DATA, isEditElement, IpConfigurationAdmContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_ADM);
		createTab(VLAN, isEditElement, VlanAdmContainer.class, UcmdbActionConst.VLAN_ON_ADM);
		createTab(NE_ASSOCIATION, isEditElement, NeAssociationAdmContainer.class, UcmdbActionConst.ADM_NE_ASSOCIATION);
		createTab(RAN_INTERFACES, isEditElement, RanInterfaceAdmContainer.class, UcmdbActionConst.ADM_INTERFACES);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, AdmManageDocumentContainer.class,
				UcmdbActionConst.ADM_MANAGE_DOCUMENTS);
		createTab(ASSET_HISTORY, isEditElement, AssetTrackingAdmContainer.class,
				UcmdbActionConst.ASSET_TRACKING_AREA_ADM_REPORT);
		createTab(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, AdmFailureImpactAnalysisContainer.class,
				UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_ADM);
		createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementAdmContainer.class);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
