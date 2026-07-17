package com.nettom.ace.ucmdb.ui.login;




import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.page.MainMenuCon;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.component.page.Viewport;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route
@PageTitle("UCMDB Explorer")
@JsModule("./styles/shared-styles.js")
@Viewport(AppConst.VIEWPORT)
public class LoginView extends LoginOverlay implements BeforeEnterObserver,AfterNavigationObserver,HasLogger {
	
	private static final long serialVersionUID = 5853034700254012935L;    
	private MainMenuCon mainMenuCon;
	
	public LoginView() {
		 mainMenuCon= new MainMenuCon();
		LoginI18n i18n = LoginI18n.createDefault();
		i18n.setHeader(new LoginI18n.Header());
		i18n.getHeader().setDescription(AppConst.APP_TITLE);
		//		i18n.setAdditionalInformation("Fixed Network Inventory");
		i18n.setForm(new LoginI18n.Form());
		i18n.getForm().setSubmit("Sign in");
		//		i18n.getForm().setTitle("NEP Fixed Network Inventory");
		i18n.getForm().setUsername("Username");
		i18n.getForm().setPassword("Password");
		setI18n(i18n);
		//addLoginListener(this::loginListener);
		setForgotPasswordButtonVisible(false);
		setAction("login");
		mainMenuCon.applyTheme();
		
		//comment out below 3 lines to display login view
		
		//		UI.getCurrent().getPage().executeJs("document.getElementById('vaadinLoginUsername').value = 'global-admin'");
		//		UI.getCurrent().getPage().executeJs("document.getElementById('vaadinLoginPassword').value = 'manager'");
		//		UI.getCurrent().getPage().executeJs("document.getElementById('vaadinLoginForm').submit()");
		
	}
	
	
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
  		if(SecurityUtils.isUserLoggedIn())
		{
			
	        String previousRoute = (String) VaadinSession.getCurrent().getAttribute("previousRoute");

             if (previousRoute != null && !previousRoute.isEmpty()) {
            	 VaadinSession.getCurrent().setAttribute("previousRoute", null);
            	 UcmdbUIUtils.navigate(previousRoute);
             } else {
                 // Default route if no previous route is stored
            	 event.forwardTo("/inv/inventory");
             }
			
		}
		else
		{
			setOpened(true);
			if(event.getLocation()  
			        .getQueryParameters()
			        .getParameters()
			        .containsKey("error")) {
			            setError(true);
			        }
				
		}
		
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
		//setError(event.getLocation().getQueryParameters().getParameters().containsKey("error"));
	}
	
}
