package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CustomNEAssociationClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.CustomerPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CUSTOM_NE_ASSOCIATION_IMPORT, layout = CustomerPage.class)
public class CustomNEAssociationCsvImportContainer extends ImportCsvContainer<InvCustomer> {

	private static final long serialVersionUID = -7768783635824960455L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.CUSTOM_NE_ASSOCIATION, new CustomNEAssociationClientCsvHandler()));
	}
}