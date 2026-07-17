package com.nettom.ace.ucmdb.ui.csvimport.containers;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.service.csvhandler.LogicalConfigurationClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvMtaLogicalConfigurationPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MTA_IMPORT_LOGICAL_CONFIGURATION, layout = InvMtaLogicalConfigurationPage.class)
public class MtaLogicalConfigCsvImportContainer extends ImportCsvContainer<InvMultiTechnologyAccess>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6633577570299014568L;
	
	 @Override
	    public void beforeEnter(BeforeEnterEvent event) {
	        super.beforeEnter(event);

	        Map<String, List<String>> params = event.getLocation().getQueryParameters().getParameters();
	        String commandId = (params != null && params.containsKey("commandId") && !params.get("commandId").isEmpty())
	                ? params.get("commandId").get(0)
	                : null;

	        setContent(new CsvImportComponent(
	                NptConstants.LOGICAL_CONFIGUEARION,
	                new LogicalConfigurationClientCsvHandler(commandId),null,
	                commandId  
	        ));
	    }

}
