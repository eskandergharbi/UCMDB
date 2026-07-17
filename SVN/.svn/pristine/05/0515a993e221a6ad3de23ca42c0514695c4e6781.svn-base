package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CopperDistributionFrameCabinetClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_FRAME_CABINET_IMPORT, layout = InventoryLayout.class)
public class CopperDistributionFrameCabinetCsvImportContainer extends ImportCsvContainer<InvCopperDistributionFrameCabinet>{
	
	private static final long serialVersionUID = 1L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.MDF_CABINET,new CopperDistributionFrameCabinetClientCsvHandler()));
	}
}
