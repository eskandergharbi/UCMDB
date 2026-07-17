package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CopperDistributionFrameClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvCopperDistributionFramePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_FRAME_IMPORT, layout = InvCopperDistributionFramePage.class)
public class CopperDistributionFrameCsvImportContainer extends ImportCsvContainer<InvCopperDistributionFrame> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.COPPER_DISTRIBUTION_FRAME, new CopperDistributionFrameClientCsvHandler()));
	}
}