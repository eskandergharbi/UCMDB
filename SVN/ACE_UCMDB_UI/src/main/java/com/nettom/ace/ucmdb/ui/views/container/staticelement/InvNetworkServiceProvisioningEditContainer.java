package com.nettom.ace.ucmdb.ui.views.container.staticelement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.networkserviceprovisioning.NetworkServiceProvisioningEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NETWORK_SERVICE_PROVISIONING_GENERAL, layout = NetworkServiceProvisioningDetailsView.class)
public class InvNetworkServiceProvisioningEditContainer extends ContentContainer<InvNetworkServiceProvisionning> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public InvNetworkServiceProvisioningEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		String numericPart = null;
		Long workOrderNumber = null;
		String technologyPart = null;
		NetworkServiceTechnology technology = null;
		if (elementObjectId != null) {
			numericPart = elementObjectId.replaceAll("[^0-9]", "");
		}
		if (numericPart != null && !numericPart.isEmpty()) {
			workOrderNumber = Long.parseLong(numericPart);
			technologyPart = elementObjectId.replaceAll("[0-9_]", "");
			technology = NetworkServiceTechnology.valueOfString(technologyPart);
			setContent(new NetworkServiceProvisioningEditComponent(workOrderNumber, technology));
		}

		setContent(new NetworkServiceProvisioningEditComponent(workOrderNumber, technology));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_NETWORK_SERIVCE_PROVISIONNING);
	}
}