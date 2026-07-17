package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.csvhandler.BDInterfaceClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.BDInterfacePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BRIDGE_DOMAIN_INTERFACE_CSV_IMPORT, layout = BDInterfacePage.class)
public class BDInterfaceCsvImportContainer  extends ImportCsvContainer<InvLogicalInterface>{
	private static final long serialVersionUID = 1L;

	 
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.BDI_INTERFACE, new BDInterfaceClientCsvHandler()));
	}
}
