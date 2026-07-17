package com.nettom.ace.ucmdb.ui.views.container.sgsn;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.networking.SgsnNetworkingForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SGSN_NETWORKING, layout = InvSgsnDetailsView.class)
public class NetworkingSgsnContainer extends ContentContainer<InvSgsn> {

	private static final long serialVersionUID = 1L;

	private SgsnNetworkingForm sgsnNetworkingForm;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (elementObjectId != null) {
			if (sgsnNetworkingForm == null)
				sgsnNetworkingForm = new SgsnNetworkingForm(elementObjectId, PossibleNodeType.SGSN);
		}
		setContent(sgsnNetworkingForm);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SGSN_NETWORKING);
	}
}