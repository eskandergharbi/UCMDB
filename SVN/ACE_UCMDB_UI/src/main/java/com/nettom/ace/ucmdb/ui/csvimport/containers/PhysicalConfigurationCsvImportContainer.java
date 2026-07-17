package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvPhysicalConfiguration;
import com.nettom.ace.ucmdb.domain.service.csvhandler.PhysicalConfigurationClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PHYSICAL_CONFIGURATION_IMPORT)
public class PhysicalConfigurationCsvImportContainer extends ImportCsvContainer<InvPhysicalConfiguration>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5231800092236381219L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.PHYSICAL_CONFIGURATION ,new PhysicalConfigurationClientCsvHandler()));
	}

}
