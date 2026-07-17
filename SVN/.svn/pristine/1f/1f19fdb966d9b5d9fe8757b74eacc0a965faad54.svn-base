package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;
import com.nettom.ace.ucmdb.domain.model.view.network.InvServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.service.csvhandler.ServiceInstanceInterfaceClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvServiceInstanceInterfacePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SERVICE_INSTANCE_INTERFACE_PAGE_IMPORT, layout = InvServiceInstanceInterfacePage.class)
public class ServiceInstanceInterfaceCsvImportContainer extends ImportCsvContainer<InvServiceInstanceInterface> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NODES.SERVICE_INSTANCE_INTERFACE.toString(),
				new ServiceInstanceInterfaceClientCsvHandler()));
	}

}