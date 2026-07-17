package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceInstanceInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ServiceInstanceInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_INSTANCE_INTERFACE, layout = InventoryLayout.class)
public class ServiceInstanceInterfaceView extends GenericEntityCrudView<InvServiceInstanceInterface, String> {

	private static final long serialVersionUID = -377141012431782228L;

	public ServiceInstanceInterfaceView(InvServiceInstanceInterfaceService invServiceInstanceInterfaceService) {
		super(QInvServiceInstanceInterface.invServiceInstanceInterface, invServiceInstanceInterfaceService);
		exportItem(UcmdbActionConst.EXPORT_SERVICE_INSTANCE_INTERFACE);
		addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(ServiceInstanceInterfaceCsvImportContainer.class);
		super.addButtons();
	}
}
