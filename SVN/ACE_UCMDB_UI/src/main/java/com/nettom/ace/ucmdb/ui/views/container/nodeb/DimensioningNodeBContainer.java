package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.dimensioning.ThreeGDimensioningForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODEB_DIMENSIONING, layout = NodeBDetailsView.class)
public class DimensioningNodeBContainer extends ContentContainer<InvNodeB> {

	private static final long serialVersionUID = -7098464155964404539L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ThreeGDimensioningForm(elementObjectId, PossibleNodeType.NodeB));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NODE_B_DIMENSIONING);
	}
}
