package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.PortConnection;
import com.nettom.ace.ucmdb.domain.service.csvhandler.PortConnectionClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.PortConnectionPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PORT_CONNECTIONS_IMPORT, layout = PortConnectionPage.class)
public class PortConnectionCsvImportContainer extends ImportCsvContainer<PortConnection> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.PORT_CONNECTION, new PortConnectionClientCsvHandler()));
	}
}