package com.nettom.ace.ucmdb.ui.views.container.elementadditionalinformation;

import com.nettom.ace.ucmdb.domain.model.view.network.InvElementAdditionalInformation;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ElementAdditionalInformationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvElementAdditionalInforamtionPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ELEMENT_ADDITIONAL_INFORMATION_PAGE, layout = InvElementAdditionalInforamtionPage.class)
public class InvElementAdditionalInformationViewContainer extends ContentContainer<InvElementAdditionalInformation> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ElementAdditionalInformationView(UcmdbServices.getInstance().getInvAdditionalInformationService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
	}
}