package com.nettom.ace.ucmdb.ui.views.container.mta;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.routing.MtaRoutingForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MTA_ROUTING, layout = MtaDetailsView.class)
public class MtaRoutingContainer extends ContentContainer<InvMultiTechnologyAccess>{

	private static final long serialVersionUID = 8744048163522059961L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
        setContent(new MtaRoutingForm(elementObjectId,PossibleNodeType.MultiTechnologyAccess));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MTA_ROUTING);
	}
}
