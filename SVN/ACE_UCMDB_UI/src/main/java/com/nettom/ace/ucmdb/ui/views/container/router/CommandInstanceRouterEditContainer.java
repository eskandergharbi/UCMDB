package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.common.CommandInstancePage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.CommandContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTER_PAGE_LOGICAL_CONFIGURATION_COMMAND, layout = RouterOpenNEConfigurationPage.class)
public class CommandInstanceRouterEditContainer extends CommandContentContainer<InvRouter>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6953340474293097166L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CommandInstancePage(elementObjectId,commandName,PossibleNodeType.Router));
	}

}
