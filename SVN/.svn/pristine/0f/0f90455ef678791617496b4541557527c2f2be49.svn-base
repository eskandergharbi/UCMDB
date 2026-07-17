package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceInstanceInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ServiceInstanceInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.serviceinstanceinterface.InvServiceInstanceInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvServiceInstanceInterfacePage extends NetworkElementPage<InvServiceInstanceInterface, String> {

	private static final long serialVersionUID = 1L;

	private static final String SERVICE_INSTANCE_INTERFACE = getTranslation(
			"ucmdb.page.tab.service.instance.interface");

	public InvServiceInstanceInterfacePage(InvServiceInstanceInterfaceService invServiceInstanceInterfaceService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invServiceInstanceInterfaceService, googleMapOverlay);
		reportTab = openTab(SERVICE_INSTANCE_INTERFACE, InvServiceInstanceInterfaceViewContainer.class, false,
				canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return SERVICE_INSTANCE_INTERFACE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New " + SERVICE_INSTANCE_INTERFACE, "EDIT" + SERVICE_INSTANCE_INTERFACE, null, null,
				ServiceInstanceInterfaceCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
	}
}
