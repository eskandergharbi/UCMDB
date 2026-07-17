package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.csvhandler.LogicalInterfaceClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.CposTrunkPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VI_CPOS_TRUNK_IMPORT, layout = CposTrunkPage.class)
public class CPOSTrunkCsvImportContainer extends ImportCsvContainer<InvLogicalInterface> {

	private static final long serialVersionUID = 6900284135775692393L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.CPOSTRUNK_INTERFACE, new LogicalInterfaceClientCsvHandler(NptConstants.CPOSTRUNK_INTERFACE,LogicalInterfaceType.CPOS_Trunk)));
	}
}