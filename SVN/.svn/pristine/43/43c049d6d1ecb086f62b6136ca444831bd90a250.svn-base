package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvVlan;
import com.nettom.ace.ucmdb.domain.service.csvhandler.VlanClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvVlanPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VLAN_PAGE_IMPORT, layout = InvVlanPage.class)
public class VlanCsvImportContainer extends ImportCsvContainer<InvVlan>{
	
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.VLAN ,new VlanClientCsvHandler()));
	}

}