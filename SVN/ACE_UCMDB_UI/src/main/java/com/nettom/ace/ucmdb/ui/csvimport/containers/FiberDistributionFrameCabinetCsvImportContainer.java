package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.service.csvhandler.FiberDistributionFrameCabinetClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_FRAME_CABINET_IMPORT, layout = InventoryLayout.class)
public class FiberDistributionFrameCabinetCsvImportContainer extends ImportCsvContainer<InvFiberDistributionFrameCabinet>{
	private static final long serialVersionUID = 1L;
		
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ODF_CABINET,new FiberDistributionFrameCabinetClientCsvHandler()));
	}
}
