package com.nettom.ace.ucmdb.ui.views.container.mdu;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.ui.common.CommandInstancePage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.CommandContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MDU_PAGE_LOGICAL_CONFIGURATION_COMMAND, layout = MduOpenNEConfigurationPage.class)
public class CommandInstanceMduEditContainer extends CommandContentContainer<InvMdu>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4782862480213288818L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CommandInstancePage(elementObjectId,commandName,PossibleNodeType.MDU));	
	}

}
