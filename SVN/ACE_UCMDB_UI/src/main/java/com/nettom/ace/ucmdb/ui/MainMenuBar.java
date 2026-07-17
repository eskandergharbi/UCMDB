/**
 * 
 */
package com.nettom.ace.ucmdb.ui;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.mobinets.nep.vaadin.custom.ui.explorer.HasMainNavigation;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.darkMode.DarkModeSwitcher;
import com.nettom.ace.ucmdb.ui.errors.PermissionDeniedView;
import com.nettom.ace.ucmdb.ui.explorer.gis.GisViewHomeView;
import com.nettom.ace.ucmdb.ui.explorer.gis.GisViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.HomeExplorerView;
import com.nettom.ace.ucmdb.ui.page.MainMenuCon;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.InventoryHomeView;
import com.nettom.ace.ucmdb.ui.views.StaticElementHomeView;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasElement;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.page.Page;
import com.vaadin.flow.component.page.PendingJavaScriptResult;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;
import com.vaadin.flow.router.RoutePrefix;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.theme.lumo.Lumo;

@JsModule("./styles/shared-styles.js")
public class MainMenuBar extends HorizontalLayout implements HasViewManager, HasMainNavigation, AfterNavigationObserver {

	private static final long serialVersionUID = 1L;
	private static final String MENU_HEIGHT = "43px";
	private static final String INVENTORY = getTranslation("ucmdb.main.menu-bar.inventory");
	private static final String STATIC_ELEMENT = getTranslation("ucmdb.main.menu-bar.static-element");
	private static final String GIS_VIEW= getTranslation("ucmdb.main.menu-bar.gisview");
	
	
	private Button darkModeToggle;

	private H3 viewTitle;

	private MenuBar menu = new MenuBar();
	private SideBarComponent sideBarComponent;
	private List<Version> versions;
	DarkModeSwitcher darkModeSwitcher;
	Page page;
	PendingJavaScriptResult j;

	VerticalLayout mainLayout;

	FlexLayout logolayout;

	String prodTitle;

	Paragraph par;
	private String imageSrc;

	public Button getDarkModeToggleButton() {
		return darkModeToggle;
	}

	public MainMenuBar() {
		MainMenuCon mainMenuCon = new MainMenuCon();
		page = UI.getCurrent().getPage();
		j = mainMenuCon.saveLocal();
		j.then(result -> {
			boolean isDarkMode = result.asBoolean();
			applyTheme(isDarkMode);
			if (isDarkMode) {
				getStyle().set("background-color", "#2C405C");
			} else {
				getStyle().set("background-color", "var(--lumo-primary-color)");
			}
		}, error -> {
		});
		darkModeSwitcher = new DarkModeSwitcher();
		versions = UcmdbServices.getInstance().getVersionService().findAll();
		this.viewTitle = new H3();
		Component appLogo = buildLogoAndViewTitleComponent();
		DrawerToggle drawerToggle = new DrawerToggle();
		drawerToggle.setClassName("drawer-toggle-ucmdb-main-menu-bar");
		
		add( buildGridMenu(),drawerToggle, appLogo);

		Button logout = new Button(new Icon(VaadinIcon.SIGN_OUT), e -> {
			showLogoutPage();
		});
		logout.getElement().setAttribute("title", "Logout");
		logout.setIconAfterText(true);
		logout.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		logout.setHeight(MENU_HEIGHT);
		logout.setClassName("logout-ucmdb-main-menu-bar");
		darkModeToggle = darkModeSwitcher.getDarkModeToggle();

		addAttachListener(e -> {
			darkModeToggle.addClickListener(event -> {
//				GetGoogleMapDiv getGoogleMapDiv = new GetGoogleMapDiv();
//				GMapOverlay googleMapOverlay = getGoogleMapDiv.getGoogleMapOverlay();
				PendingJavaScriptResult j = mainMenuCon.saveLocal();
				j.then(result -> {
					boolean isDarkMode = result.asBoolean();
					isDarkMode = !isDarkMode;
					mainMenuCon.setDarkMode(isDarkMode);
					applyTheme(isDarkMode);
					if (isDarkMode) {
						getStyle().set("background-color", "#2C405C");
						imageSrc = "images/nuiva-logo-white.png";
						mainMenuCon.getImage(imageSrc);
						//googleMapOverlay.setDarkMode(isDarkMode);
					} else {
						getStyle().set("background-color", "var(--lumo-primary-color)");
						imageSrc = "images/nuiva.png";
						mainMenuCon.getImage(imageSrc);
						//googleMapOverlay.setDarkMode(isDarkMode);
					}
				}, error -> {
				});
			});
		});
		darkModeToggle.setClassName("dark-mode-toggle-ucmdb-main-menu-bar");
		darkModeToggle.setHeight(MENU_HEIGHT);
		darkModeToggle.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		Button home = new Button(new Icon(VaadinIcon.HOME), e -> UcmdbUIUtils.navigate(InventoryHomeView.class));
		home.getElement().setAttribute("title", "Home");
		home.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		home.setClassName("home-ucmdb-main-menu-bar");
		home.setHeight(MENU_HEIGHT);

		if (!SecurityUtils.isAccessGranted("HOME_ICON")) {
			home.setEnabled(false);
			UcmdbUIUtils.navigate(PermissionDeniedView.class);
		} else
			home.setEnabled(true);

		Span userLabel = new Span(SecurityUtils.getUserDispayName() + " | ");
		userLabel.setHeightFull();
		userLabel.setClassName("srd-logged-user");

		getStyle().set("padding-left", "1em");

		HorizontalLayout buttons = new HorizontalLayout(buildVersionSelector(), userLabel, home, darkModeToggle, logout,
				buildParameterMenu());
		buttons.setJustifyContentMode(JustifyContentMode.END);
		buttons.setHeightFull();
		setSpacing(false);
//		buildNavMenu();
//		add(menu);
		addAndExpand(buttons);
		buttons.setClassName("buttons-ucmdb-main-menu-bar");
		buttons.setSpacing(false);
		setWidthFull();
		setHeight("50px");
		getStyle().set("padding-left", "0.2em");

		menu.setHeight(MENU_HEIGHT);
		menu.setClassName("menu-ucmdb-main-menu-bar");
		sideBarComponent = new SideBarComponent(null);

	}

	public void applyTheme(boolean isDarkMode) {

		if (isDarkMode) {
			UI.getCurrent().getElement().setAttribute("theme", Lumo.DARK);
		} else {
			UI.getCurrent().getElement().setAttribute("theme", Lumo.LIGHT);
		}
	}

	private Component buildParameterMenu() {
		MenuBar menuBar = new MenuBar();

		Icon cogIcon = new Icon(VaadinIcon.COG);
		cogIcon.getStyle().set("color", "#FFF");
		//cogIcon.setClassName("cog-icon-ucmdb-main-menu-bar");
		menuBar.setClassName("menuBar-ucmdb-main-menu-bar");

		menuBar.setHeight(MENU_HEIGHT);

		MenuItem parameter = menuBar.addItem(cogIcon);

		SubMenu parameterSubMenu = parameter.getSubMenu();

		parameterSubMenu.addItem("Preferences", e -> HomeExplorerView.showPassiveElementsPreferences());
		
		return menuBar;
	}
	



//	private void buildNavMenu() {
//		Span inv = new Span(INVENTORY);
//		inv.setHeightFull();
//		inv.getStyle().set("color", "#FFFFFF");
//		//inv.setClassName("inv-ucmdb-main-menu-bar");
//		MenuItem inventory = menu.addItem(inv);
//
//		Span statEl = new Span(STATIC_ELEMENT);
//		statEl.getStyle().set("color", "#FFFFFF");
//		//statEl.setClassName("statEl-ucmdb-main-menu-bar");
//		statEl.setHeightFull();
//		MenuItem staticElement = menu.addItem(statEl);
//		
//		Span gisViewSpan = new Span(GIS_VIEW);
//		gisViewSpan.getStyle().set("color", "#FFFFFF");
//		//statEl.setClassName("statEl-ucmdb-main-menu-bar");
//		gisViewSpan.setHeightFull();
//		MenuItem gisView = menu.addItem(gisViewSpan);
//
//		String activeTab = (String) VaadinSession.getCurrent().getAttribute("activeTab");
//		if ("inventory".equals(activeTab)) {
//			setActiveStyle(inventory, staticElement, gisView);
//		
//		} else if ("staticElement".equals(activeTab)) {
//			setActiveStyle(staticElement, inventory, gisView);
//		
//		} else if("gisView".equals(activeTab)) {
//			setActiveStyle(gisView, inventory, staticElement);
//		}
//		else {
//			setActiveStyle(inventory, staticElement, gisView);
//		}
//
//		inventory.addClickListener(event -> {
//			setActiveStyle(inventory, staticElement);
//			VaadinSession.getCurrent().setAttribute("activeTab", "inventory");
//
//			sideBarComponent.setClassLayout(InventoryLayout.class);
//			UcmdbUIUtils.navigate(InventoryHomeView.class);
//		});
//
//		staticElement.addClickListener(event -> {
//			setActiveStyle(staticElement, inventory);
//			VaadinSession.getCurrent().setAttribute("activeTab", "staticElement");
//
//			sideBarComponent.setClassLayout(StaticElementLayout.class);
//			UcmdbUIUtils.navigate(StaticElementHomeView.class);
//		});
//	}
//
//	private void setActiveStyle(MenuItem active, MenuItem...inactives) {
//		active.getElement().getStyle().set("border-bottom", "2px solid white").set("font-size", "18px");
//		
//		for(MenuItem inactive: inactives){
//			inactive.getElement().getStyle().set("border-bottom", "none").set("font-size", "");
//		}
//		
//	}

	@Override
	public void setMainNavigation(Component component) {
		if (component instanceof HasDynamicTitle) {
			viewTitle.setText(((HasDynamicTitle) component).getPageTitle());
		} else if (component.getClass().getAnnotation(PageTitle.class) != null) {
			viewTitle.setText(component.getClass().getAnnotation(PageTitle.class).value());
		} else {
			viewTitle.setText("UNDEFINED_TITLE");
		}

	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public SideBarComponent getDrawerContent() {
		return sideBarComponent;
	}

	private Component buildVersionSelector() {
		Select<Version> selectVersion = new Select<Version>();
		selectVersion.setItems(versions);
		selectVersion.setClassName("selectVersion-ucmdb-main-menu-bar");
		selectVersion.setHeight(MENU_HEIGHT);
		selectVersion.setEmptySelectionAllowed(false);
		Version selectedVersion = MainApplication.getSelectedVersion();
		selectVersion.setValue(selectedVersion);
		UI.getCurrent().getSession().setAttribute(UcmdbConstant.NETWORK_VERSION, selectedVersion);
		selectVersion.addValueChangeListener(event -> {
			UI.getCurrent().getSession().setAttribute(UcmdbConstant.NETWORK_VERSION, event.getValue());
			UI.getCurrent().getPage().reload();
		});

		selectVersion.getElement()
				.executeJs("this.shadowRoot.querySelector('vaadin-select-text-field').style.color = 'white';");

		return selectVersion;
	}	
	
	public Component buildLogoAndViewTitleComponent() {
	    viewTitle.setClassName("viewTitle-ucmdb-main-menu-bar");

	    FlexLayout wrapper = new FlexLayout();
	    wrapper.setAlignItems(FlexLayout.Alignment.CENTER);

	    Page page = UI.getCurrent().getPage();
	    PendingJavaScriptResult j = page.executeJs("return localStorage.getItem('darkMode') === 'true'");
	    j.then(result -> {
	        boolean isDarkMode = result.asBoolean();
	        String imageSrc = isDarkMode ? "images/nuiva-logo-white.png" : "images/nuiva.png";

	        Component nuivaBrand = buildMobinetsMenuLogo(imageSrc, "");
	        nuivaBrand.getElement().getStyle().set("margin-top", "auto");
	        nuivaBrand.getElement().getStyle().set("margin-bottom", "auto");

	        String activeTab = Optional.ofNullable(
	                (String) VaadinSession.getCurrent().getAttribute("activeTab")
	        ).orElse("Inventory");
	        setViewTitle(activeTab);

	        wrapper.removeAll();
	        wrapper.add(nuivaBrand, viewTitle);
	    }, error -> {
	        Component nuivaBrand = buildMobinetsMenuLogo("images/nuiva.png", "");
	        wrapper.add(nuivaBrand, viewTitle);
	        setViewTitle("Inventory");
	    });

	    return wrapper;
	}

	/**
	 * Updates the UCMDB title based on current page.
	 */
	public void setViewTitle(String pageName) {
	    if (pageName == null || pageName.isEmpty()) {
	        viewTitle.setText("UCMDB");
	    } else {
	        // Capitalize first letter
	        String formatted = pageName.substring(0, 1).toUpperCase() + pageName.substring(1);
	        viewTitle.setText("UCMDB - " + formatted);
	    }
	}

	public Component buildMobinetsMenuLogo(String imageSrc, String initialTitle) {
	    viewTitle.getElement().setProperty("innerHTML", initialTitle);
	    viewTitle.setClassName("viewTitle-ucmdb-main-menu-bar");

	    FlexLayout wrapper = new FlexLayout();

	    Image image = new Image();
	    image.setId("app_logo_image");
	    image.setSrc(imageSrc);
	    image.setClassName("image-ucmdb-main-menu-bar");
	    
	    wrapper.add(image, viewTitle);
	    wrapper.setHeight("45px");

	    return wrapper;
	}
	
	
	private Component buildGridMenu() {
		Button gridMenuButton = new Button(new Icon(VaadinIcon.GRID_SMALL));
		gridMenuButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
	    gridMenuButton.addClassName("grid-menu-button");
	    gridMenuButton.setHeight(MENU_HEIGHT);

	    ContextMenu contextMenu = new ContextMenu(gridMenuButton);
	    contextMenu.setOpenOnClick(true);
	    contextMenu.setClassName("grid-menu-overlay-below");

	    VerticalLayout menuContent = new VerticalLayout();
	    menuContent.addClassName("grid-menu-content");
	    menuContent.setPadding(false);
	    menuContent.setSpacing(false);

	    menuContent.add(createGridMenuItem(AppConst.TITLE_INVENTORY, "fa-boxes", 
	        InventoryLayout.class, InventoryHomeView.class));
	    menuContent.add(createGridMenuItem(AppConst.TITLE_STATIC_ELEMENT, "fa-cubes", 
	        StaticElementLayout.class, StaticElementHomeView.class));
	    menuContent.add(createGridMenuItem(AppConst.TITLE_GIS_VIEW, "fa-map", 
	        GisViewLayout.class, GisViewHomeView.class));

	    contextMenu.add(menuContent);

	    add(gridMenuButton);
	    return gridMenuButton;
	}

	private Component createGridMenuItem(String title, String iconClass, 
	        Class<? extends Component> sidebarLayout, Class<? extends Component> navigationTarget) {

	    Span icon = new Span();
	    icon.addClassNames("fa-solid", iconClass, "fa-2x");
	    icon.getStyle().set("color", "var(--lumo-primary-color)");

	    Span label = new Span(title);
	    label.getStyle().set("font-size", "14px").set("text-align", "center");

	    VerticalLayout itemLayout = new VerticalLayout(icon, label);
	    itemLayout.setAlignItems(FlexComponent.Alignment.CENTER);
	    itemLayout.addClassName("grid-menu-item");

	    itemLayout.addClickListener(e -> {
	        setViewTitle(title);
	        VaadinSession.getCurrent().setAttribute("activeTab", title.toLowerCase());
	        sideBarComponent.setClassLayout(sidebarLayout);
	        UcmdbUIUtils.navigate(navigationTarget);
	    });

	    return itemLayout;
	}

	@Override
	public void afterNavigation(AfterNavigationEvent event) {
		 Map<String, String> routeToTitle = new HashMap<>();
		    routeToTitle.put(MAIN_NAVIGATION_INVENTORY, AppConst.TITLE_INVENTORY);
		    routeToTitle.put(MAIN_NAVIGATION_STATIC_ELEMENT, AppConst.TITLE_STATIC_ELEMENT);
		    routeToTitle.put(MAIN_NAVIGATION_GIS, AppConst.TITLE_GIS_VIEW);
		    routeToTitle.put(EXPLORER_VIEW, EXPLORER_VIEW); 
		    routeToTitle.put(SETTINGS_ROUTE, SETTINGS_ROUTE);
		    String matchedTitle = null;

	    // Iterate over the chain, stop at the first known route
	    for (HasElement element : event.getActiveChain()) {
	        Class<?> clazz = element.getClass();
	        String routeValue = null;

	        Route route = clazz.getAnnotation(Route.class);
	        if (route != null && !route.value().isEmpty()) {
	            routeValue = route.value();
	        } else {
	            RouteAlias alias = clazz.getAnnotation(RouteAlias.class);
	            if (alias != null && !alias.value().isEmpty()) {
	                routeValue = alias.value();
	            } else {
	                RoutePrefix prefix = clazz.getAnnotation(RoutePrefix.class);
	                if (prefix != null && !prefix.value().isEmpty()) {
	                    routeValue = prefix.value();
	                }
	            }
	        }

	        // Check if this route is one of the known ones
	        if (routeValue != null && routeToTitle.containsKey(routeValue)) {
	            matchedTitle = routeToTitle.get(routeValue);
	            break;
	        }
	    }
		    
		// Fallback to inventory if no known route found
	    if (matchedTitle == null && !event.getActiveChain().isEmpty()) {
	        matchedTitle = AppConst.TITLE_INVENTORY;
	    }

	    // Update session attribute
	    VaadinSession.getCurrent().setAttribute("activeTab", matchedTitle);

	    // Update the displayed title
	    setViewTitle(matchedTitle);
	}
}
