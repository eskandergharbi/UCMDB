package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.PassiveCategoryStatusConfigurationPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(PassiveCategoryStatusConfigurationPage.class)
public class PassiveCategoryStatusConfigurationDetailsView extends AbstractTabComponent<PassiveElementStatus> {

	private static final long serialVersionUID = -8679392124490374433L;

	public PassiveCategoryStatusConfigurationDetailsView() {
		super(UcmdbServiceProvider.getInstance().getPassiveElementStatusService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("Element", PassiveCategoryStatusConfigurationEditContainer.class,
				UcmdbActionConst.PASSIVE_CATEGORY_STATUS_CONFIGURATION_ELEMENT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}