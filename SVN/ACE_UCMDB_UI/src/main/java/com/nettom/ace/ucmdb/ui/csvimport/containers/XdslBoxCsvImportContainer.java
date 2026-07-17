package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.service.csvhandler.XDSLBoxClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvXdslBoxPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_BOX_IMPORT, layout = InvXdslBoxPage.class)
public class XdslBoxCsvImportContainer extends ImportCsvContainer<InvXDSLBox> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.XDSL_BOX, new XDSLBoxClientCsvHandler()));
	}
}