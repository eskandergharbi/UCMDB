package com.nettom.ace.ucmdb.ui.views.container.gnodeb;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvElementAdditionalInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.GNODEB_ADD_INFO, layout = GNodeBDetailsView.class)
public class InvAdditionalInformationGNodeBContainer extends ContentContainer<InvGNodeB>{

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new InvElementAdditionalInfoPage(
				UcmdbServices.getInstance().getInvAdditionalInformationService(),PossibleNodeType.gNodeB,elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GNODE_B_CUSTOMIZABLE_CONFIGURATION);
	}
}
