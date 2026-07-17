package com.nettom.ace.ucmdb.ui.views.container.staticelement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.subscriber.InvSubscriber;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.staticelement.CustomerServicePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CustomerServicePage.class)
public class SubscriberDetailView extends AbstractTabComponent<InvSubscriber> {

	private static final long serialVersionUID = 1L;
	
	private static final String CUSTOMER_SERVICE = getTranslation("ucmdb.view.customer.service");

	public SubscriberDetailView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvSubscriberService());
	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(CUSTOMER_SERVICE, InvCustomerServiceEditContainer.class, UcmdbActionConst.CUSTOMER_SERVICE_SHOW_REPORT);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}