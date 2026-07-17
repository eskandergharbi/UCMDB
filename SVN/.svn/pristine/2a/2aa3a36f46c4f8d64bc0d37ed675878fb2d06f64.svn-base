package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.service.csvhandler.MmeClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvMmePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MME_IMPORT, layout = InvMmePage.class)
public class MmeCsvImportContainer extends ImportCsvContainer<InvMme>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4633495674836720315L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.MME ,new MmeClientCsvHandler()));
	}

}
