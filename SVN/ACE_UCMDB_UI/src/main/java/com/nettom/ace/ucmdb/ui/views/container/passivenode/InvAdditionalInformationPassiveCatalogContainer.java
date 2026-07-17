package com.nettom.ace.ucmdb.ui.views.container.passivenode;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvElementAdditionalInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PASSIVE_CATALOG_ADD_INFO, layout = PassiveCatalogDetailsView.class)
public class InvAdditionalInformationPassiveCatalogContainer extends ContentContainer<InvPassiveElement>{

	private static final long serialVersionUID = 1L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		
		setContent(new InvElementAdditionalInfoPage(
				UcmdbServices.getInstance().getInvAdditionalInformationService(),PossibleNodeType.PassiveCatalog,elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION);
	}
}
