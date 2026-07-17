package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.service.csvhandler.EricssonIduTerminalAndFarEndIdClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvEricssonIduTerminalAndFarEndIdPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ERICCSON_TERMINAL_IMPORT, layout = InvEricssonIduTerminalAndFarEndIdPage.class)
public class EricssonIduTerminalAndFarEndIdCsvImportContainer extends ImportCsvContainer<NodeBoard> {

	private static final long serialVersionUID = -7768783635824960455L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.EricssonTeminalID, new EricssonIduTerminalAndFarEndIdClientCsvHandler()));
	}
}