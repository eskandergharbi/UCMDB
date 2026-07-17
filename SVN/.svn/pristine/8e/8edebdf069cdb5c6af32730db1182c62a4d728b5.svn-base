package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeShelf;
import com.nettom.ace.ucmdb.domain.service.csvhandler.ShelfClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SHELF_IMPORT/*, layout = InvNodeShelfPage.class*/)
public class ShelfCsvImportContainer extends ImportCsvContainer<InvNodeShelf>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4902162333087774287L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.SHELF ,new ShelfClientCsvHandler()));
	}

}
