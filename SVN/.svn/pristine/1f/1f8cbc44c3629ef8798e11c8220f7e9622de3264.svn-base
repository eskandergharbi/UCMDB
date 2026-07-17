package com.nettom.ace.ucmdb.ui.views.container.staticelement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.staticelement.NetworkServiceProvisioningPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(NetworkServiceProvisioningPage.class)
public class NetworkServiceProvisioningDetailsView extends AbstractTabComponent<InvNetworkServiceProvisionning> {

	private static final long serialVersionUID = 1L;

	private static final String NETWORK_SERVICE_PROVISIONING = getTranslation("ucmdb.view.network.service.provisioning");

	public NetworkServiceProvisioningDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvNetworkServiceInfoService());
	}

	protected void createTabs() {
		super.createTabs();

		createTab(NETWORK_SERVICE_PROVISIONING, InvNetworkServiceProvisioningEditContainer.class, UcmdbActionConst.NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}