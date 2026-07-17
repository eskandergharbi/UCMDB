package com.nettom.ace.ucmdb.ui.views.container.mme;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.networking.MmeNetworkingForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MME_NETWORKING, layout = InvMmeDetailsView.class)
public class NetworkingMmeContainer extends ContentContainer<InvMme> {

	private static final long serialVersionUID = 1L;
	private MmeNetworkingForm mmeNetworkingForm;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (elementObjectId != null) {
			if (mmeNetworkingForm == null)
				mmeNetworkingForm = new MmeNetworkingForm(elementObjectId, PossibleNodeType.MME);
		}
		setContent(mmeNetworkingForm);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MME_NETWORKING);
	}
}
