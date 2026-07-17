package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.service.csvhandler.RanBsClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvRanBsNodePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROLE3G_IMPORT, layout = InvRanBsNodePage.class)
public class Role3GCsvImportContainer extends ImportCsvContainer<InvNodeB>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3175767159972395217L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ROLE3G ,new RanBsClientCsvHandler(NptConstants.ROLE3G)));
	}

}
