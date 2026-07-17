package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvPassiveCategoryNodePage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvPassiveCategoryNodePage.class)
public class PassiveCategoryNodeDetailsView extends AbstractTabComponent<InvPassiveCategory>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8679392124490374433L;

	public PassiveCategoryNodeDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvPassiveCategoryService());
	}
	
	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("", PassiveCategoryNodeEditContainer.class, UcmdbActionConst.PASSIVE_CATEGORY_NODE_ELEMENT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}

}
