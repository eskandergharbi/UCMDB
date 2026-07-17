package com.nettom.ace.ucmdb.ui.views.container.router;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.OpenNEConfigurationPage;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.Route;

@ParentLayout(RouterDetailView.class)
@Route(value = AppRouteConstant.ROUTER_PAGE_LOGICAL_CONFIGURATION, layout = RouterDetailView.class)
  public class RouterOpenNEConfigurationPage extends OpenNEConfigurationPage{

		/**
		* 
		*/
		private static final long serialVersionUID = 8186807428529159478L;
		private static final Logger log = LoggerFactory.getLogger(RouterOpenNEConfigurationPage.class);

		public RouterOpenNEConfigurationPage() {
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
		        buildUI(objectId, PossibleNodeType.Router);
		    } else {
		        
		        removeAll();
		        add(commandTreeGrid);
		    }

		    Map<String, List<String>> queryParams = event.getLocation().getQueryParameters().getParameters();
		    String tabToSelect = queryParams.getOrDefault("tab", Arrays.asList("LOGICAL_CONFIGURATION")).get(0);
		    getParent().ifPresent(parent -> {
		        if (parent instanceof RouterDetailView) {
		            ((RouterDetailView) parent).selectTabByName(tabToSelect);
		        }
		    });
		}
	}
		  