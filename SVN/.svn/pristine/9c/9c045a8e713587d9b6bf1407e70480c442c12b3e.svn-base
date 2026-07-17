package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.csvhandler.FiberDistributionFrameClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvFiberDistributionFramePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_FRAME_IMPORT, layout = InvFiberDistributionFramePage.class)
public class FiberDistributionFrameCsvImportContainer extends ImportCsvContainer<InvFiberDistributionFrame> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.FIBER_DISTRIBUTION_FRAME,new FiberDistributionFrameClientCsvHandler()));
	}
}