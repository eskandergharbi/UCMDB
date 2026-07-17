package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveCategoryService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryCatalogEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryCatalogViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.PASSIVECATEGORY)
public class InvPassiveCategoryCatalogPage extends UcmdbAbstractPage<InvPassiveCategory, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6670234979015333668L;
	
	private static final String CATALOGS = getTranslation("ucmdb.page.tab.passive-category.catalog.catalogs");
	private static final String EDIT_CATALOG = getTranslation("ucmdb.page.tab.passive-category.catalog.edit");
	private static final String NEW_CATALOG = getTranslation("ucmdb.page.tab.passive-category.catalog.new");
	
	public InvPassiveCategoryCatalogPage(InvPassiveCategoryService invPassiveCategoryService) {
		super(invPassiveCategoryService, null);
		
		reportTab = openTab(CATALOGS, PassiveCategoryCatalogViewContainer.class, false, null,
				UcmdbActionConst.PASSIVE_ELEMENTS_PREFERENCES_CATALOG);
		
	}
	
	@Override
	protected String getReportTabTitle() {
		return CATALOGS;
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_CATALOG, EDIT_CATALOG, PassiveCategoryCatalogEditContainer.class, PassiveCategoryCatalogEditContainer.class, event);
	}

}
