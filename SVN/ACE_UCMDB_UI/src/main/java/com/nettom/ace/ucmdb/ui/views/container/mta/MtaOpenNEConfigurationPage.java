package com.nettom.ace.ucmdb.ui.views.container.mta;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.OpenNEConfigurationPage;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.Route;

@ParentLayout(MtaDetailsView.class)
@Route(value = AppRouteConstant.MTA_LOGICAL_CONFIGURATION, layout = MtaDetailsView.class)
public class MtaOpenNEConfigurationPage extends OpenNEConfigurationPage{

	/**
	 * 
	 */
	private static final long serialVersionUID = -535005901161740635L;

	public MtaOpenNEConfigurationPage() {
		super();
		
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
	    super.beforeEnter(event);

	    getElementIDFromParams(event);

	    if (objectId == null || objectId.isEmpty()) {
	        Notification.show("Element ID is missing", 3000, Notification.Position.BOTTOM_CENTER);
	        return;
	    }
	    if (commandTreeGrid == null) {
	        buildUI(objectId, PossibleNodeType.MultiTechnologyAccess);
	    } else {
	        
	        removeAll();
	        add(commandTreeGrid);
	    }

	    Map<String, List<String>> queryParams = event.getLocation().getQueryParameters().getParameters();
	    String tabToSelect = queryParams.getOrDefault("tab", Arrays.asList("LOGICAL_CONFIGURATION")).get(0);
	    getParent().ifPresent(parent -> {
	        if (parent instanceof MtaDetailsView) {
	            ((MtaDetailsView) parent).selectTabByName(tabToSelect);
	        }
	    });
	}
}
