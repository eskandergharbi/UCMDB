package com.nettom.ace.ucmdb.ui.views.container.adm;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.RanLogicalInterfaceView;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ADM_RAN_INTERFACES, layout = RanInterfaceAdmPage.class)
public class RanInterfaceAdmContainer extends ContentContainer<InvAdm>{
	
	private static final long serialVersionUID = 1L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new RanLogicalInterfaceView(elementObjectId,PossibleNodeType.ADM,UcmdbServices.getInstance().getInvRanInterfaceService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ADM_INTERFACES);
	}
}
