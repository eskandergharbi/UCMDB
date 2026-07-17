package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.service.csvhandler.OSPPathwayClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ospathways.OspPathwaysPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OSP_PATHWAY_IMPORT, layout = OspPathwaysPage.class)
public class OspPathwayCsvImportContainer extends ImportCsvContainer<InvOspPathway>{

	private static final long serialVersionUID = 1L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.OSP_PATHWAY,new OSPPathwayClientCsvHandler()));
	}

}