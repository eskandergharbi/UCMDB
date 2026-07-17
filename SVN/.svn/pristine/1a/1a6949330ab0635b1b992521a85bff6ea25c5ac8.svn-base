package com.nettom.ace.ucmdb.ui.security;

import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.login.LoginView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.server.ServiceInitEvent;
import com.vaadin.flow.server.VaadinRequest;
import com.vaadin.flow.server.VaadinServiceInitListener;
import com.vaadin.flow.server.VaadinServlet;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.spring.annotation.SpringComponent;

/**
 * Adds before enter listener to check access to views.
 * Adds the Offline banner.
 * 
 */
@SpringComponent
public class ConfigureUIServiceInitListener implements VaadinServiceInitListener {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;

	@Override
	public void serviceInit(ServiceInitEvent event) {
		event.getSource().addUIInitListener(uiEvent -> {
			final UI ui = uiEvent.getUI();
			//ui.add(new OfflineBanner());
			ui.addBeforeEnterListener(this::beforeEnter);
			 ui.addBeforeEnterListener(enterEvent->{
				ui.getChildren().forEach(component -> {
					if (component instanceof Button) {
						((Button) component).addClickListener(clickEvent -> {

							UcmdbServices.getInstance().getUserServiceDelegate().createUserEvent("Test event creation");
						});
					} else if (component instanceof GenericEntityCrudView) {

					}
				});
			 });

		});
	}
	
	/**
	 * Reroutes the user if she is not authorized to access the view. 
	 *
	 * @param event
	 *            before navigation event with event details
	 */
	private void beforeEnter(BeforeEnterEvent event) {
		if (!LoginView.class.equals(event.getNavigationTarget()) 
				&& !SecurityUtils.isUserLoggedIn()) {
			
           SecurityUtils.storeCurrentRoute();
			event.rerouteTo(LoginView.class);
		}
		
//		final boolean accessGranted = SecurityUtils.isAccessGranted(event.getNavigationTarget(), event.getLocation());
//		if (!accessGranted) {
//			if (SecurityUtils.isUserLoggedIn()) {
//				event.rerouteTo(getLogoutLink());
//			} else {
//				event.rerouteTo(LoginView.class);
//			}
//		}
	}
	
	private String getLogoutLink() {
		String contextPath = VaadinServlet.getCurrent().getServletContext().getContextPath();
		return contextPath + "/logout";
	}
}
