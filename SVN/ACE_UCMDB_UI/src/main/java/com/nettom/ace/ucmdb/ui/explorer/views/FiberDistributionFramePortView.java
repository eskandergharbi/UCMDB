package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.ui.csvimport.containers.FiberDistributionFramePortCsvContainer;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_PORT, layout = InventoryLayout.class)
public class FiberDistributionFramePortView extends OdfPortView {
	private static final long serialVersionUID = 1558421626503315727L;

	public FiberDistributionFramePortView() {
		super(null);
		
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(FiberDistributionFramePortCsvContainer.class));
		addToolbarButton(importCsv);
	}
}
