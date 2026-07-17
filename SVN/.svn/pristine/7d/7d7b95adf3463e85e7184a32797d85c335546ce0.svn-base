package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvTributariesConfiguration;
import com.nettom.ace.ucmdb.domain.service.csvhandler.TributariesConfigurationClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TRIBUTARIES_CONFIGURATION_IMPORT, layout = InventoryLayout.class)
public class TributariesConfigurationCsvImportContainer extends ImportCsvContainer<InvTributariesConfiguration>{
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.TRIBUTARY ,new TributariesConfigurationClientCsvHandler()));
	}
}
