package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCapacityPlanningInfo;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CapacityPlanningInfoClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.CapacityPlanningInfoPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CAPACITY_PLANNING_INFO_IMPORT, layout = CapacityPlanningInfoPage.class)
public class CapacityPlanningInfoCsvImportContainer extends ImportCsvContainer<InvCapacityPlanningInfo> {

	private static final long serialVersionUID = -7768783635824960455L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.CAPACITY_PLANNING_INFO, new CapacityPlanningInfoClientCsvHandler()));
	}
}