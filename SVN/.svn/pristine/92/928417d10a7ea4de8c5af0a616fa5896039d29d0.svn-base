package com.nettom.ace.ucmdb.ui.views.container.bsc;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.dimensioning.BscDimensioningForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BSC_PAGE_DIMENSIONING, layout = BscDetailsView.class)
public class DimensioningBscContainer extends  ContentContainer<InvBsc>{

	private static final long serialVersionUID = -5317643477950421807L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new BscDimensioningForm(elementObjectId,PossibleNodeType.BSC));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BSC_DIMENSIONING);
	}
}
