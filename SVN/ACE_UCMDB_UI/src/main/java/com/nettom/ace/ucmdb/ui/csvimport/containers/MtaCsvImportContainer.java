package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.service.csvhandler.MtaClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvMultiTechnologyAccessPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MTA_IMPORT, layout = InvMultiTechnologyAccessPage.class)
public class MtaCsvImportContainer extends ImportCsvContainer<InvMultiTechnologyAccess> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.MULTI_TECHNOLOGY_ACCESS, new MtaClientCsvHandler()));

	}
}