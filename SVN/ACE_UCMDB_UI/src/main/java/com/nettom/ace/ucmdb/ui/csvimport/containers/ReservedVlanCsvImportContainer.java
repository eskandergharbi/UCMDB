package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.service.csvhandler.ReservedVlanClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvReservedVlanPage;
import com.nettom.ace.ucmdb.ui.page.ne.InvRouterPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RESERVED_VLAN_PAGE_IMPORT, layout = InvReservedVlanPage.class)
public class ReservedVlanCsvImportContainer extends ImportCsvContainer<ReservedVlan>{
	
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ReservedVlan ,new ReservedVlanClientCsvHandler()));
	}
}