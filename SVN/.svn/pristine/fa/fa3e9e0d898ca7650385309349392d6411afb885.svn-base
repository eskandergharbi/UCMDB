package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvPassiveCategoryCatalogPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvPassiveCategoryCatalogPage.class)
public class PassiveCategoryCatalogDetailsView extends AbstractTabComponent<InvPassiveCategory>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5404683650030509311L;
	
	public PassiveCategoryCatalogDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvPassiveCategoryService());
	}
	
	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("", PassiveCategoryCatalogEditContainer.class, UcmdbActionConst.PASSIVE_CATEGORY_CATALOG_ELEMENT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}

}
