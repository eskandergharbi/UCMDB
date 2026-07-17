package com.nettom.ace.ucmdb.ui.views.container.staticelement;

import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.IPv6SearchPanel;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvIPDataPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_DATA_V6_SEARCH, layout = InvIPDataPage.class)
public class IPDataV6SearchViewContainer extends ContentContainer<InvIPDataV6> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new IPv6SearchPanel(UcmdbServices.getInstance().getInvIPDataV6Service()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_SEARCH_V6_ON_IP_ADDRESS_MANAGEMENT);
	}
}