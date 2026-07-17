package com.nettom.ace.ucmdb.ui.views.container.muxRatio;

import com.nettom.ace.ucmdb.domain.model.network.MultiplexingRatioVw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.MultiplexingRatioPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.demands.MultiplexingRatioView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MULTI_PLEXING_RADIO_REPORT, layout = MultiplexingRatioPage.class)
public class MultiplexingRatioViewContainer extends ContentContainer<MultiplexingRatioVw> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new MultiplexingRatioView());
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EXPORT_MUX_RATIO);
	}
}