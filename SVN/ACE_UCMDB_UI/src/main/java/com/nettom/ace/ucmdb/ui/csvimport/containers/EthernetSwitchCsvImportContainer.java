package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.service.csvhandler.AdmClientCsvHandler;
import com.nettom.ace.ucmdb.domain.service.csvhandler.EthernetSwitchClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvEthernetSwitchPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ETHERNET_SWITCH_IMPORT, layout =  InvEthernetSwitchPage.class)
public class EthernetSwitchCsvImportContainer extends ImportCsvContainer<InvEthernetSwitch> {
	
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ETHERNETSWITCH, new EthernetSwitchClientCsvHandler()));
	}
}
