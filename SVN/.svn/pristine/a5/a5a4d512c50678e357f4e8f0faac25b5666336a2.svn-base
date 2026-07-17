package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.service.csvhandler.IPDataClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvIPDataPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_DATA_IMPORT, layout = InvIPDataPage.class)
public class IPDataCsvImportContainer extends ImportCsvContainer<InvIPData>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7993348266439443400L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.IPDATA ,new IPDataClientCsvHandler()));
	}

}
