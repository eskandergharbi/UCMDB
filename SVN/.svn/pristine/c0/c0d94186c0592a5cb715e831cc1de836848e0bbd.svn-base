package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.csvhandler.RingInterfaceClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.RingInterfacePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;
@Route(value = AppRouteConstant.RING_INTERFACE_IMPORT, layout = RingInterfacePage.class)
public class RingInterfaceCsvImportContainer extends ImportCsvContainer<InvLogicalInterface>{
	
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.RING_INTERFACE ,new RingInterfaceClientCsvHandler()));
	}
}