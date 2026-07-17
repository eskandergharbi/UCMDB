package com.nettom.ace.ucmdb.ui.views.container.pgw;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.dimensioning.PgwDimensioningForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PGW_DIMENSIONING, layout = PgwDetailsView.class)
public class DimensioningPgwContainer extends  ContentContainer<InvPgw>{

	private static final long serialVersionUID = 1L;

	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new PgwDimensioningForm(elementObjectId,PossibleNodeType.PGW));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PGW_DIMENSIONING);
	}
}
