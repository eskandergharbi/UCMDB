package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.service.view.InvCustomerService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.CustomerView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.coreelement.CustomerEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.customer.CustomerViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class CustomerPage extends UcmdbAbstractPage<InvCustomer, String> {

	private static final long serialVersionUID = 6687977916425674133L;

	private static final String CUSTOMERS = getTranslation("ucmdb.page.tab.customers");
	private static final String EDIT_CUSTOMER = getTranslation("ucmdb.page.tab.edit.customer");

	public CustomerPage(InvCustomerService customerService) {
		super(customerService);
		reportTab = openTab(CUSTOMERS, CustomerViewContainer.class, false, null,
				UcmdbActionConst.CUSTOMER_SERVICE_SHOW_REPORT);
	}

	@Override
	protected InvCustomer loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvCustomerService().findByObjectId(editedelementId);
	}

	@Override
	protected String getReportTabTitle() {
		return CUSTOMERS;
	}

	@Override
	protected String getObjectId(InvCustomer selectedElement) {
		return selectedElement.getCustomerId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(CustomerView.NEW_CUSTOMER, EDIT_CUSTOMER, CustomerEditContainer.class,
				CustomerEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMER_MANAGEMENT_SHOW_REPORT);
	}
}
