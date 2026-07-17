package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.domain.service.csvhandler.IpclkClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvIpclkPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_CLOCK_IMPORT, layout = InvIpclkPage.class)
public class IpclkCsvImportContainer extends ImportCsvContainer<InvIpclk>{

	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.IPCLK,new IpclkClientCsvHandler()));
	}

}