package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CopperDistributionFrameMagazineClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_FRAME_MAGAZINE_IMPORT, layout = InventoryLayout.class)
public class CopperDistributionFrameMagazineCsvImportContainer  extends ImportCsvContainer<InvCopperDistributionFrameMagazine>{
	
	private static final long serialVersionUID = 1L;
		
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.MDF_MAGAZINE,new CopperDistributionFrameMagazineClientCsvHandler()));
	}

	
}
