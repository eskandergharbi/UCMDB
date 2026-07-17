package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.service.csvhandler.AtmSwitchClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvAtmSwitchPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ATM_SWITCH_IMPORT, layout = InvAtmSwitchPage.class)
public class AtmSwitchCsvImportContainer extends ImportCsvContainer<InvAtmSwitch>{
	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ATM ,new AtmSwitchClientCsvHandler()));
	}
}
