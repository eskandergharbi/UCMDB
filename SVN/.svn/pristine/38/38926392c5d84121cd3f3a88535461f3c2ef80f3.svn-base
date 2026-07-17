package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.service.csvhandler.BtsClientCsvHandler;
import com.nettom.ace.ucmdb.domain.service.csvhandler.RanBsClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvRanBsNodePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROLE2G_IMPORT, layout = InvRanBsNodePage.class)
public class Role2GCsvImportContainer extends ImportCsvContainer<InvBts>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3558626946591989303L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ROLE2G ,new RanBsClientCsvHandler(NptConstants.ROLE2G )));
	}

}
