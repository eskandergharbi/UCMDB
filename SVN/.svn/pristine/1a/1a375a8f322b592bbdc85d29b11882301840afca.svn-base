package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.service.csvhandler.CategoryClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvPassiveCategoryNodePage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CATEGORY_PAGE_IMPORT, layout = InvPassiveCategoryNodePage.class)
public class CategoryCsvImportContainer extends ImportCsvContainer<InvPassiveCategory>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7135957913719208997L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.CATEGORY ,new CategoryClientCsvHandler()));
	}


}
