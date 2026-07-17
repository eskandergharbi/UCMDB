package com.nettom.ace.ucmdb.ui.views.container.mss;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.networking.MssNetworkingForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MSS_NETWORKING, layout = InvMssDetailsView.class)
public class NetworkingMssContainer extends ContentContainer<InvMss> {

	private static final long serialVersionUID = 1L;
	private MssNetworkingForm mssNetworkingForm;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (elementObjectId != null) {
			if (mssNetworkingForm == null)
				mssNetworkingForm = new MssNetworkingForm(elementObjectId, PossibleNodeType.MSS);
		}
		setContent(mssNetworkingForm);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MSS_NETWORKING);
	}
}