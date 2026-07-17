package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.service.csvhandler.RncClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvRncPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RNC_IMPORT, layout = InvRncPage.class)
public class RncCsvImportContainer extends ImportCsvContainer<InvRnc>{
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.RNC, new RncClientCsvHandler()));
	}
}
