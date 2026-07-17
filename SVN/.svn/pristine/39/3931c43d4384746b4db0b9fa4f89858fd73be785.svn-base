package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.service.csvhandler.RanBsClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvRanBsNodePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROLE4G_IMPORT, layout = InvRanBsNodePage.class)
public class Role4GCsvImportContainer extends ImportCsvContainer<InvENodeB>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -712559879187753980L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ROLE4G ,new RanBsClientCsvHandler(NptConstants.ROLE4G)));
	}

}
