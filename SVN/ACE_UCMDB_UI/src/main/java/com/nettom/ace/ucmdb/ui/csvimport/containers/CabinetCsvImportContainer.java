package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CabinetClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CABINET_IMPORT/*, layout = InvNodeCabinetPage.class*/)
public class CabinetCsvImportContainer extends ImportCsvContainer<InvNodeCabinet>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7590566833273084353L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.CABINET ,new CabinetClientCsvHandler()));
	}

}
