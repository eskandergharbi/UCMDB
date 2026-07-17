package com.nettom.ace.ucmdb.ui.csvimport.containers;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.service.csvhandler.PassiveNodeClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.PassiveNodePage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PASSIVE_NODE_IMPORT, layout = PassiveNodePage.class)
public class PassiveNodeCsvImportContainer extends ImportCsvContainer<InvPassiveElement>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3190204275841678183L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		Map<String, List<String>> parameters = event.getLocation().getQueryParameters().getParameters();
		String categoryName = parameters.getOrDefault("categoryName", Arrays.asList("")).get(0);
		Category category = UcmdbServiceProvider.getInstance().getCategoryService().findCategoryByNameAndType(categoryName,CategoryType.NODE);
		
		setContent(new CsvImportComponent(NptConstants.PASSIVE_ELEMENT,new PassiveNodeClientCsvHandler(category),category));
	}


}
