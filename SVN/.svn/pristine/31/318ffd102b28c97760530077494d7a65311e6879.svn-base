package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.service.csvhandler.DeviceManagementClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.DeviceIpManagementPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.DEVICE_MANAGEMENT_IMPORT, layout = DeviceIpManagementPage.class)
public class DeviceManagementCsvImportContainer extends ImportCsvContainer<LogicalInterface>{
	private static final long serialVersionUID = 1L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.DeviceManagement,new DeviceManagementClientCsvHandler()));
	}

}
