package com.nettom.ace.ucmdb.ui.page.staticelement;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.domain.service.networkservice.InvNetworkServiceProvisionningService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.InvNetworkServiceProvisioningEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.NetworkServiceProvisioningViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class NetworkServiceProvisioningPage extends UcmdbAbstractPage<InvNetworkServiceProvisionning, String> {

	private static final long serialVersionUID = -8025031360865521198L;

	private static final String NETWORK_SERVICE_PROVISIONING = getTranslation(
			"ucmdb.view.network.service.provisioning");
	private static final String EDIT_NETWORK_SERVICE_PROVISIONING = getTranslation(
			"ucmdb.view.edit.network.service.provisioning");

	public NetworkServiceProvisioningPage(InvNetworkServiceProvisionningService invNetworkServiceProvisionningService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invNetworkServiceProvisionningService, googleMapOverlay);
		reportTab = openTab(NETWORK_SERVICE_PROVISIONING, NetworkServiceProvisioningViewContainer.class, false, null,
				UcmdbActionConst.NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return NETWORK_SERVICE_PROVISIONING;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Network Service", EDIT_NETWORK_SERVICE_PROVISIONING,
				InvNetworkServiceProvisioningEditContainer.class, InvNetworkServiceProvisioningEditContainer.class,
				event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT);
	}
}
