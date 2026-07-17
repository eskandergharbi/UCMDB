package com.nettom.ace.ucmdb.ui.views.container.ggsn;

import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.dimensioning.GgsnDimensioningForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.GGSN_DIMENSIONING, layout = InvGgsnDetailsView.class)
public class DimensioningGgsnContainer extends ContentContainer<InvGgsn> {

	private static final long serialVersionUID = 1L;

	protected GgsnDimensioningForm ggsnDimensioningForm;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new GgsnDimensioningForm(elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GGSN_DIMENSIONING);
	}
}
