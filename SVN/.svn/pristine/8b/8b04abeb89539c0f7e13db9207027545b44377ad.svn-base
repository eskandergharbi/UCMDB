package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveCategoryService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CategoryCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryNodeEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryNodeViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.PASSIVECATEGORY)
public class InvPassiveCategoryNodePage extends UcmdbAbstractPage<InvPassiveCategory, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1654061218821300582L;
	
	private static final String NODES = getTranslation("ucmdb.page.tab.passive-category.node.nodes");
	private static final String EDIT_NODE = getTranslation("ucmdb.page.tab.passive-category.node.edit");
	private static final String NEW_NODE = getTranslation("ucmdb.page.tab.passive-category.node.new");
	
	public InvPassiveCategoryNodePage(InvPassiveCategoryService invPassiveCategoryService) {
		super(invPassiveCategoryService, null);
		
		reportTab = openTab(NODES, PassiveCategoryNodeViewContainer.class, false, null,
				UcmdbActionConst.PASSIVE_ELEMENTS_PREFERENCES_NODE);
		
	}
	
	@Override
	protected String getReportTabTitle() {
		return NODES;
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_NODE, EDIT_NODE, PassiveCategoryNodeEditContainer.class, PassiveCategoryNodeEditContainer.class,CategoryCsvImportContainer.class,event);
	}


}
