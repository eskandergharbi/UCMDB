package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.PassiveCategoryStatusConfigurationEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.STATUS_CONFIGURATION_GENERAL, layout = PassiveCategoryStatusConfigurationDetailsView.class)
public class PassiveCategoryStatusConfigurationEditContainer extends ContentContainer<PassiveElementStatus> {

	private static final long serialVersionUID = 2424593504259501946L;

	public PassiveCategoryStatusConfigurationEditContainer() {

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new PassiveCategoryStatusConfigurationEditForm(elementObjectId));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.getPreferencesPermission(PossibleNodeType.PassiveCategory).get("update"));
	}
}