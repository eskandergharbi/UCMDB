package com.nettom.ace.ucmdb.ui.views.container.coreelement;

import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.customer.CustomerEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CUSTOMER_GENERALL, layout = CustomerDetailsView.class)
public class CustomerEditContainer extends ContentContainer<InvCustomer>{

	private static final long serialVersionUID = 1L;
	
	public CustomerEditContainer() {
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CustomerEditComponent(elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_CUSTOMER_MANAGEMENT);
	}
}
