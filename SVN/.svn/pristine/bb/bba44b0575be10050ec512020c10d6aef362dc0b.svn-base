package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSiteComponent;
import com.nettom.ace.ucmdb.domain.service.csvhandler.SiteComponentClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvSiteComponentPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_COMPONENT_PAGE_IMPORT, layout = InvSiteComponentPage.class)
public class SiteComponentCsvImportContainer extends ImportCsvContainer<InvSiteComponent>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9145920027076085479L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.SITE_COMPONENT ,new SiteComponentClientCsvHandler()));
	}

}
