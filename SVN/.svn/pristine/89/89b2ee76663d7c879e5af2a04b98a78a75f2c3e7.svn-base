package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.service.csvhandler.SgwClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvSgwPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SGW_IMPORT, layout = InvSgwPage.class)
public class SgwCsvImportContainer extends ImportCsvContainer<InvSgw>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4618971139956169726L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.SGW,new SgwClientCsvHandler()));
	}

}
