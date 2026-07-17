package com.nettom.ace.ucmdb.ui.views.container.ont;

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

@ParentLayout(OntDetailsView.class)
@Route(value = AppRouteConstant.ONT_PAGE_LOGICAL_CONFIGURATION, layout = OntDetailsView.class)
public class OntOpenNEConfigurationPage extends OpenNEConfigurationPage {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2008615128968282697L;

	public OntOpenNEConfigurationPage() {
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
	        buildUI(objectId, PossibleNodeType.ONT);
	    } else {
	        
	        removeAll();
	        add(commandTreeGrid);
	    }

	    Map<String, List<String>> queryParams = event.getLocation().getQueryParameters().getParameters();
	    String tabToSelect = queryParams.getOrDefault("tab", Arrays.asList("LOGICAL_CONFIGURATION")).get(0);
	    getParent().ifPresent(parent -> {
	        if (parent instanceof OntDetailsView) {
	            ((OntDetailsView) parent).selectTabByName(tabToSelect);
	        }
	    });
	}

}
