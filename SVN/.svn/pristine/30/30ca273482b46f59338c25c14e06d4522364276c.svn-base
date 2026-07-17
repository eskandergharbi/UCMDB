package com.nettom.ace.ucmdb.ui;

import javax.annotation.PostConstruct;

import com.mobinets.nep.vaadin.custom.ui.explorer.HasMainNavigation;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.LoadingIndicatorConfiguration;
import com.vaadin.flow.component.page.Viewport;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.server.InitialPageSettings;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.server.PageConfigurator;


@Viewport(AppConst.VIEWPORT)
@PWA(name = AppConst.APP_TITLE, shortName = AppConst.APP_SHORT_TITLE, iconPath = "icons/nuiva-32x32px favicon.png", startPath = "login", backgroundColor = "#227aef", themeColor = "#227aef", offlinePath = "offline-page.html", offlineResources = {
		"images/offline-login-banner.jpg" }, enableInstallPrompt = false)
@JsModule("./styles/shared-styles.js")
@StyleSheet("https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css")
public class MainLayout extends AppLayout implements PageConfigurator, HasMainNavigation, AfterNavigationObserver {

	/** generated serialVersionUID */
	private static final long serialVersionUID = 3941374185809704206L;

	private MainMenuBar mainMenuBar;
	private SideBarComponent sideBarComponent;

	public MainLayout() {
	}
	
	@PostConstruct
	public void init() {
 		this.mainMenuBar = new MainMenuBar();
		this.setDrawerOpened(true);
		sideBarComponent = mainMenuBar.getDrawerContent();
		addToNavbar(true,mainMenuBar);
		addToDrawer(sideBarComponent);
 
	}

	@Override
	public void setMainNavigation(Component component) {
		mainMenuBar.setMainNavigation(component);
	}

	@Override
	public void configurePage(InitialPageSettings settings) {

		LoadingIndicatorConfiguration conf = settings.getLoadingIndicatorConfiguration();
		conf.setApplyDefaultTheme(isVisible());
		conf.setFirstDelay(300); // 300ms is the default

		/* Delay for setting the 'second' class name */
		conf.setSecondDelay(1500); // 1500ms is the default

		/* Delay for setting the 'third' class name */
		conf.setThirdDelay(5000);
	}

	@Override
	public void afterNavigation(AfterNavigationEvent event) {
		if (event.getLocation().getPath().contains(HasViewManager.MAIN_NAVIGATION_INVENTORY + "/"))
			this.sideBarComponent.setClassLayout(InventoryLayout.class);
		else if (event.getLocation().getPath().contains(HasViewManager.MAIN_NAVIGATION_STATIC_ELEMENT + "/"))
			this.sideBarComponent.setClassLayout(StaticElementLayout.class);
		
		else if (event.getLocation().getPath().contains(HasViewManager.SETTINGS_ROUTE + "/"))
			this.sideBarComponent.setClassLayout(SettingsLayout.class);
		else 
			this.sideBarComponent.setClassLayout(InventoryLayout.class);
	}

	public  MainMenuBar getMainMenuBar() {
		return mainMenuBar;
	}

	public void setMainMenuBar(MainMenuBar mainMenuBar) {
		this.mainMenuBar = mainMenuBar;
	}
}