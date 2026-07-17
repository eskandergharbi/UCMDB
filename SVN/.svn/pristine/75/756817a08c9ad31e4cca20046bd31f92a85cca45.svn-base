package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.network.MultiplexingRatioVw;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.service.csvhandler.MultiplexingRatioClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.MultiplexingRatioPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MULTI_PLEXING_RADIO_IMPORT, layout = MultiplexingRatioPage.class)
public class MultiplexingRatioCsvImportContainer extends ImportCsvContainer<MultiplexingRatioVw>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6633577570299014568L;
	
	 @Override
	    public void beforeEnter(BeforeEnterEvent event) {
	        super.beforeEnter(event);

	        setContent(new CsvImportComponent(
	                NptConstants.MUXRATIO,
	                new MultiplexingRatioClientCsvHandler()
	        ));
	    }

}
