package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.osp.OspConnectionEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.OspConnectionContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;
@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL, layout = CopperDistributionFrameOspConnectionPage.class)
public class CopperDistributionFrameOspConnectionEditContainer extends OspConnectionContentContainer<InvOspConnection>{

	private static final long serialVersionUID = 1L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		List<String> outSideParam = event.getLocation().getQueryParameters().getParameters().get(AppConst.IS_OUT_SIDE);
		Boolean isOutside = outSideParam != null && !outSideParam.isEmpty() && Boolean.parseBoolean(outSideParam.get(0));
		setContent(new OspConnectionEditComponent(ospConnectionId,PossibleNodeType.MDF,elementObjectId,queryParameters));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION);
	}
}
