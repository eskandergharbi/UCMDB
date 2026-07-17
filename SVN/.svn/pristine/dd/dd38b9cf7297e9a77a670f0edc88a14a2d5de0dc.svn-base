package com.nettom.ace.ucmdb.ui.views.container.coreelement;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvElementAdditionalInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CORE_ELEMENT_ADD_INFO, layout = InvCoreElementDetailsView.class)
public class InvAdditionalInformationCoreElementContainer extends ContentContainer<InvCoreElement> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new InvElementAdditionalInfoPage(
				UcmdbServices.getInstance().getInvAdditionalInformationService(),PossibleNodeType.COREELEMENT,elementObjectId));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION);
	}
}