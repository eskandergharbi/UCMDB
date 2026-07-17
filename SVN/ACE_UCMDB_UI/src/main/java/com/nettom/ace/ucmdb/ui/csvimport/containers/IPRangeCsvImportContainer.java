package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.service.csvhandler.IPRangeClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvIPDataPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_RANGE_IMPORT, layout = InvIPDataPage.class)
public class IPRangeCsvImportContainer extends ImportCsvContainer<InvIPRange>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3579916579443616981L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.IPRANGE ,new IPRangeClientCsvHandler()));
	}

}
