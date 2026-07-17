package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.ui.explorer.views.PassiveCategoryStatusConfigurationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.PassiveCategoryStatusConfigurationPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.STATUS_CONFIGURATION, layout = PassiveCategoryStatusConfigurationPage.class)
public class PassiveCategoryStatusConfigurationViewContainer extends ContentContainer<PassiveElementStatus> {

	private static final long serialVersionUID = 2845916831598803187L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new PassiveCategoryStatusConfigurationView(
				UcmdbServices.getInstance().getPassiveElementStatusService(), PossibleNodeType.PassiveCategory));
	}
}