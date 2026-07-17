package com.nettom.ace.ucmdb.ui.views.container.mta;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.ui.common.CommandInstancePage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.CommandContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MTA_PAGE_LOGICAL_CONFIGURATION_COMMAND, layout = MtaOpenNEConfigurationPage.class)
public class CommandInstanceMtaEditContainer extends CommandContentContainer<InvMultiTechnologyAccess>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3966866719112513821L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CommandInstancePage(elementObjectId,commandName,PossibleNodeType.MultiTechnologyAccess));
	}

}
