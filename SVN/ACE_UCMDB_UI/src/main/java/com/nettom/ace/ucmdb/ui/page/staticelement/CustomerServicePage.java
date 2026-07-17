package com.nettom.ace.ucmdb.ui.page.staticelement;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.subscriber.InvSubscriber;
import com.nettom.ace.ucmdb.domain.service.view.InvSubscriberService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.CustomerServiceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.InvCustomerServiceEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class CustomerServicePage extends UcmdbAbstractPage<InvSubscriber, String> {
	
	private static final long serialVersionUID = -8025031360865521198L;
	
	private static final String CUSTOMER_SERVICE = getTranslation("ucmdb.view.customer.service");
	private static final String EDIT_CUSTOMER_SERVICE = getTranslation("ucmdb.view.edit.customer.service");

	public CustomerServicePage(InvSubscriberService invSubscriberService, @Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSubscriberService, googleMapOverlay);
		reportTab=openTab(CUSTOMER_SERVICE, CustomerServiceViewContainer.class,false,null, UcmdbActionConst.CUSTOMER_SERVICE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvSubscriber selectedElement) {
		return selectedElement.getSubscribreNumber();
	}

	@Override
	protected InvSubscriber loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSubscriberService().findBySubscribreNumber(editedelementId);
	}


	@Override
	protected String getReportTabTitle() {
		return CUSTOMER_SERVICE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Customer", EDIT_CUSTOMER_SERVICE, InvCustomerServiceEditContainer.class, InvCustomerServiceEditContainer.class, event);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMER_SERVICE_SHOW_REPORT);
	}
}
