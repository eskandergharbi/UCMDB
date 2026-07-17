package com.nettom.ace.ucmdb.ui.views.container.ont;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.ui.common.CommandInstancePage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.CommandContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ONT_PAGE_LOGICAL_CONFIGURATION_COMMAND, layout = OntOpenNEConfigurationPage.class)
public class CommandInstanceOntEditContainer extends CommandContentContainer<InvOnt>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7879781898937090693L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	    setContent(new CommandInstancePage(elementObjectId, commandName, PossibleNodeType.ONT));
	}

}
