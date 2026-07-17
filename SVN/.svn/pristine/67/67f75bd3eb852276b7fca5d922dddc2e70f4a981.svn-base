package com.nettom.ace.ucmdb.ui.views.container.rancontroller;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANCONTROLLER_DIMENSIONING, layout = RanControllerDetailsView.class)
public class DimensioningSRanContainer extends ContentContainer<InvSRanController>{

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
        setContent(new SRanDimensioningForm(elementObjectId,PossibleNodeType.SRanController).getLayout());
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SRAN_CONTROLLER_DIMENSIONING);
	}
}
