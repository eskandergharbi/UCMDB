package com.nettom.ace.ucmdb.ui.views.container.coreelement;

import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.CustomerPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CustomerPage.class)
public class CustomerDetailsView extends AbstractTabComponent<InvCustomer> {

	private static final long serialVersionUID = 1L;

	public CustomerDetailsView() {
		super(UcmdbServices.getInstance().getInvCustomerService());
	}

	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, CustomerEditContainer.class, UcmdbActionConst.CUSTOMERS_MANAGEMENT_ELEMENT);

		tabs.setWidthFull();
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}
