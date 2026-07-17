package com.nettom.ace.ucmdb.ui.views.container.mdu;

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

@ParentLayout(MduDetailsView.class)
@Route(value = AppRouteConstant.MDU_PAGE_LOGICAL_CONFIGURATION, layout = MduDetailsView.class)
public class MduOpenNEConfigurationPage extends OpenNEConfigurationPage{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9175414330195522695L;

	public MduOpenNEConfigurationPage() {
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
	        buildUI(objectId, PossibleNodeType.MDU);
	    } else {
	        
	        removeAll();
	        add(commandTreeGrid);
	    }

	    Map<String, List<String>> queryParams = event.getLocation().getQueryParameters().getParameters();
	    String tabToSelect = queryParams.getOrDefault("tab", Arrays.asList("LOGICAL_CONFIGURATION")).get(0);
	    getParent().ifPresent(parent -> {
	        if (parent instanceof MduDetailsView) {
	            ((MduDetailsView) parent).selectTabByName(tabToSelect);
	        }
	    });
	}
}
