package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.service.csvhandler.FoCableClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.focable.FoCablePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FO_CABLE_IMPORT, layout = FoCablePage.class)
public class FOCableCsvImportContainer extends ImportCsvContainer<InvFOCable> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.FOCABLE, new FoCableClientCsvHandler()));

	}
}