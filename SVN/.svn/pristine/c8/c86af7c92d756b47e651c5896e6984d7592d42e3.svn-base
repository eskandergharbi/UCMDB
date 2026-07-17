package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.csvhandler.VlanInterfaceClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.VlanInterfacePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;



@Route(value = AppRouteConstant.L2_VLAN_INTERFACE_IMPORT, layout = VlanInterfacePage.class)
public class L2VlanInterfaceCsvImportContainer extends ImportCsvContainer<InvLogicalInterface> {
private static final long serialVersionUID = 6900284135775692393L;
@Override
public void beforeEnter(BeforeEnterEvent event) {
	super.beforeEnter(event);
	setContent(new CsvImportComponent(NptConstants.VLANInterface, new VlanInterfaceClientCsvHandler(NptConstants.VLANInterface,LogicalInterfaceType.L2_VLAN)));
	
}
}
