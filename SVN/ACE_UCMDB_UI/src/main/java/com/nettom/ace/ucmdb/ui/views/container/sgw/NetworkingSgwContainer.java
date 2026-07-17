package com.nettom.ace.ucmdb.ui.views.container.sgw;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.networking.SgwNetworkingForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SGW_NETWORKING, layout = SgwDetailsView.class)
public class NetworkingSgwContainer extends ContentContainer<InvSgw> {

	private static final long serialVersionUID = -8692031521114000684L;

	private SgwNetworkingForm sgwNetworkingForm;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (elementObjectId != null) {
			if (sgwNetworkingForm == null)
				sgwNetworkingForm = new SgwNetworkingForm(elementObjectId, PossibleNodeType.SGW);
		}
		setContent(sgwNetworkingForm);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SGW_NETWORKING);
	}
}
