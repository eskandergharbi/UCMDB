package com.nettom.ace.ucmdb.ui.page.staticelement;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.service.common.FixedLineDataServiceProfileService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.ServiceBandwidthView;
import com.nettom.ace.ucmdb.ui.explorer.views.ServiceTypeConfigurationView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.serviceprofile.ServiceProfileViewContainer;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class ServiceCatalogPage extends UcmdbAbstractPage<FixedLineDataServiceProfile, String> {

	private static final long serialVersionUID = 1L;

	public ServiceCatalogPage(FixedLineDataServiceProfileService serviceProfileService) {
		super(serviceProfileService, null);
		openTab("Service Type", ServiceTypeConfigurationView.class, false, null,
				UcmdbActionConst.SERVICE_TYPE_SHOW_REPORT);
		openTab("Service Bandwidth", ServiceBandwidthView.class, false, null,
				UcmdbActionConst.SERVICE_BANDWIDTH_SHOW_REPORT);
		openTab("Service Profile", ServiceProfileViewContainer.class, false, null,
				UcmdbActionConst.SERVICE_PROFILE_SHOW_REPORT);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_PROFILE_SHOW_REPORT);
	}
}
