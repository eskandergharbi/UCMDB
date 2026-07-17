package com.nettom.ace.ucmdb.ui.physicalConfiguration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentEventListener;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.contextmenu.HasMenuItems;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.menubar.MenuBarVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

public class PhysicalConfigurationLayout extends VerticalLayout {

    private static final long serialVersionUID = 1L;
    private Dialog physicalConfigurationDialog;
    private Tab frontCabinet;
    private Tab backCabinet;
    private Tab cabinetInfo;
    private Tab checkboxTab;
    private PhysicalConfigurationData physicalConfigurationData;
	private Div gojsContent;

    public PhysicalConfigurationLayout(InvNode invNode) {
        super();
        physicalConfigurationData = new PhysicalConfigurationData(invNode);
        physicalConfigurationData.toPercentage();
        initComponent();
    }

    private void initComponent() {
        physicalConfigurationDialog = new Dialog();
        physicalConfigurationDialog.setWidthFull();
        physicalConfigurationDialog.setHeight("90%");
        physicalConfigurationDialog.setCloseOnEsc(false);
        physicalConfigurationDialog.setCloseOnOutsideClick(false);

        Div container = new Div();
       
       
        if(physicalConfigurationData.getHasEquipmentModel()) {
        	 container.getStyle()
             .set("display", "grid")
             .set("grid-template-columns", "40px 1fr 40px")
             .set("grid-template-rows", "30px 1fr 30px")
             .set("height", "100%")
             .set("width", "100%")
             .set("border", "3px solid gray")
             .set("box-sizing", "border-box");
         checkboxTab = createCheckboxTab("Show port caption", false, isChecked -> {
            if (isChecked) {
             	
            } else {
                	
            }
        });

        frontCabinet = createStaticLabelTab("Front Cabinet");
        backCabinet = createStaticLabelTab("Back Cabinet");
        cabinetInfo=createStaticLabelTab("Cabinet Title");
       	frontCabinet.setVisible(true);
        	backCabinet.setVisible(false);
        // TOP BAR
        Div topBar = createHorizontalTabBar(Arrays.asList(new Tab(),
            createTab("images/zoom-in-24x24.png", "Zoom In", this::onZoomInButtonClick,false), 
            createTab("images/zoom-out-24x24.png", "Zoom Out", this::onZoomOutButtonClick,false),
            createTab( "images/warn.png","Auto Adjust Zoom", this::onAutoAdjustZooButtonClick,false),frontCabinet,backCabinet,checkboxTab,createWideSpacerTab(),
            createTab(VaadinIcon.ANGLE_LEFT, "Previous Cabinet", this::onPreviousCabinetButtonClick,false),cabinetInfo,
            createTab(VaadinIcon.ANGLE_RIGHT, "Next Cabinet", this::onNextCabinetButtonClick,false)
        		),Arrays.asList(
        				createTab("images/remove_.png", "close Dialog", this::onCloseClick,false)
        ));
        topBar.getStyle().set("grid-column", "1 / span 3").set("grid-row", "1");

        // LEFT BAR
        Div leftBar = createVerticalTabBar(Arrays.asList(
        		createTab("images/cabinetA_.png","Add New Cabinet", this::onAddNewCabinetClick, false),
        		createTab("images/cabinetR_.png","Remove Cabinet", this::onRemoveCabinetClick, false),
        		createTab("images/rm.png","Clear Cabinet Boards", this::onClearCabinetBoardsClick, false),
        		createTab("images/switch.png","Switch Front Rear Cabinet", this::onSwitchCabinetClick, false),
        		createTab("images/warning.png","Show Errors", this::onShowErrorsClick, false),
        		createTab("images/info_image.png","Customizable Configuration", this::onCustomizableConfigurationClick, false),
            createTab("images/asset-track.png", "Show Asset Tracking", this::onShowAssetTrackingClick,false)
        ),new ArrayList<>());
        leftBar.getStyle().set("grid-row", "2").set("grid-column", "1");

        // RIGHT BAR
        Div rightBar = createVerticalTabBar(new ArrayList<>(),new ArrayList<>());
        rightBar.getStyle().set("grid-row", "2").set("grid-column", "3");

        // BOTTOM BAR
        Div bottomBar = createHorizontalTabBar(
        		Arrays.asList(
        		        createMenuTab("images/green-led-on-th.png", "More", false)  // image
        		    ),Arrays.asList(
            		createTab(VaadinIcon.UPLOAD, "Export", this::onExportButtonClick,true)
        ));
        bottomBar.getStyle().set("grid-column", "1 / span 3").set("grid-row", "3");

        // CENTER ZONE
         gojsContent = new Div();
         gojsContent.getStyle()
            .set("background-color", "#004080")
            .set("grid-column", "2")
            .set("grid-row", "2")
            .set("width", "100%")
            .set("height", "100%")
            .set("overflow", "hidden");
         gojsContent.add(physicalConfigurationData.physicalConfigurationGojs);
        container.add(topBar, leftBar, rightBar, bottomBar, gojsContent);
        }else {
        	 container.getStyle()
             .set("display", "grid")
             .set("background-color", "#004080")
             .set("height", "100%")
             .set("width", "100%")
             .set("border", "3px solid gray")
             .set("box-sizing", "border-box");
        	HorizontalLayout hr = new HorizontalLayout();
        	hr.setWidthFull();
        	hr.setHeightFull(); 
        	hr.setJustifyContentMode(JustifyContentMode.CENTER);  
        	hr.setAlignItems(Alignment.CENTER); 
        	Div messageDiv = new Div();
        	messageDiv.setText("Current node has no physical configuration :Undefined model or default board type for this equipment.");
        Tab tab=	createTab("images/remove_.png", "close Dialog", this::onCloseClick,false);
        	messageDiv.getStyle()
        	    .set("display", "flex")
        	    .set("justify-content", "center")
        	    .set("align-items", "center")
        	    .set("height", "100%")
        	    .set("text-align", "center")
        	    .set("padding", "20px")
        	    .set("font-weight", "500")
        	    .set("color", "red");
        	hr.add(messageDiv,tab);
        	container.add(hr);
        }
        physicalConfigurationDialog.add(container);
        physicalConfigurationDialog.open();
    }
    private Tab createTab(VaadinIcon icon, String text, Runnable onClick, boolean isTitle) {
        Icon vaadinIcon = icon.create();
        vaadinIcon.getStyle().set("cursor", "pointer");

        vaadinIcon.getElement().setAttribute("title", text);

        if (icon == VaadinIcon.CLOSE) {
            vaadinIcon.getStyle().set("color", "red");
        }

        Component content;

        if (isTitle) {
            Span label = new Span(text);
            label.getStyle()
                 .set("margin-left", "5px")
                 .set("font-size", "14px");

            HorizontalLayout layout = new HorizontalLayout(vaadinIcon, label);
            layout.setSpacing(true);
            layout.setAlignItems(FlexComponent.Alignment.CENTER);
            layout.getStyle().set("cursor", "pointer");

            layout.addClickListener((ComponentEventListener<ClickEvent<HorizontalLayout>>) event -> onClick.run());
            content = layout;
        } else {
            vaadinIcon.addClickListener((ComponentEventListener<ClickEvent<Icon>>) event -> onClick.run());
            content = vaadinIcon;
        }

        Tab tab = new Tab(content);
        tab.getElement().getThemeList().add("no-select");
        return tab;
    }

    private Tab createTab(String imagePath, String text, Runnable onClick, boolean isTitle) {
        Image image = new Image(imagePath, text); // alt text for accessibility
        image.getStyle()
            .set("width", "20px")
            .set("height", "20px")
            .set("cursor", "pointer");

        image.getElement().setAttribute("title", text);

        Component content;

        if (isTitle) {
            Span label = new Span(text);
            label.getStyle()
                 .set("margin-left", "5px")
                 .set("font-size", "14px");

            HorizontalLayout layout = new HorizontalLayout(image, label);
            layout.setSpacing(true);
            layout.setAlignItems(FlexComponent.Alignment.CENTER);
            layout.getStyle().set("cursor", "pointer");

            layout.addClickListener((ComponentEventListener<ClickEvent<HorizontalLayout>>) event -> onClick.run());
            content = layout;
        } else {
            image.addClickListener((ComponentEventListener<ClickEvent<Image>>) event -> onClick.run());
            content = image;
        }

        Tab tab = new Tab(content);
        tab.getElement().getThemeList().add("no-select");
        return tab;
    }

    private Div createHorizontalTabBar(List<Tab> tabsLeftList, List<Tab> tabsRightList) {
        // Left side tabs
        Tabs leftTabs = new Tabs();
        leftTabs.add(tabsLeftList.toArray(new Tab[0]));
        leftTabs.setOrientation(Tabs.Orientation.HORIZONTAL);

        // Right side tabs
        Tabs rightTabs = new Tabs();
        rightTabs.add(tabsRightList.toArray(new Tab[0]));
        rightTabs.setOrientation(Tabs.Orientation.HORIZONTAL);
        leftTabs.setThemeName("minimal");
        rightTabs.setThemeName("minimal");
        // Wrapper container with flexbox layout
        Div wrapper = new Div();
        wrapper.add(leftTabs, rightTabs);
        wrapper.getStyle()
            .set("display", "flex")
            .set("justify-content", "space-between")
            .set("align-items", "center")
            .set("background-color", "#f0f0f0")
            .set("height", "100%")
            .set("width", "100%");

        return wrapper;
    }


    // 🔹 Vertical tab bar
    private Div createVerticalTabBar(List<Tab> tabsLeftList, List<Tab> tabsRightList) {
        Tabs leftTabs = new Tabs();
        leftTabs.add(tabsLeftList.toArray(new Tab[0]));
        leftTabs.setOrientation(Tabs.Orientation.VERTICAL);
        leftTabs.setHeightFull();
        leftTabs.getStyle().set("width", "100%");
        // Right side tabs
        Tabs rightTabs = new Tabs();
        rightTabs.add(tabsRightList.toArray(new Tab[0]));
        rightTabs.setOrientation(Tabs.Orientation.VERTICAL);
        rightTabs.setHeightFull();
        rightTabs.getStyle().set("width", "100%");
        leftTabs.setThemeName("minimal");
        rightTabs.setThemeName("minimal");
        Div wrapper = new Div(leftTabs,rightTabs);
        wrapper.setWidth("100%");
        wrapper.setHeight("100%");
        wrapper.getStyle().set("background-color", "#f0f0f0");
        return wrapper;
    }

    private void onZoomInButtonClick() {
     	
    }

    private void onZoomOutButtonClick() {
       	
    }

    private void onAutoAdjustZooButtonClick() {
       	
    }

  
    private void onCloseClick() {
    	physicalConfigurationDialog.close();
    }

  
  
    private void onExportButtonClick() {
      	
    }
    private void onPreviousCabinetButtonClick() {
        	
    }
    private void onNextCabinetButtonClick() {
       	
    }
   
    private Tab createStaticLabelTab(String text) {
        Span label = new Span(text);
        label.getStyle()
             .set("font-size", "14px")
             .set("margin-left", "10px")
             .set("color", "#333");

        HorizontalLayout layout = new HorizontalLayout(label);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);
        layout.getStyle()
              .set("padding", "5px 10px")
              .set("cursor", "default");

        Tab tab = new Tab(layout);
        tab.getElement().getThemeList().add("no-select");
        tab.setEnabled(false);	
        return tab;
    }
    private Tab createWideSpacerTab() {
        Tab spacer = new Tab();
        spacer.setEnabled(false); 	
        spacer.getStyle()
            .set("flex-grow", "200")  	
            .set("min-width", "130px") 	
            .set("background", "transparent")
            .set("border", "none")
            .set("pointer-events", "none");
        return spacer;
    }
    private Tab createCheckboxTab(String text, boolean initialValue, Consumer<Boolean> onChange) {
        Checkbox checkbox = new Checkbox(text, initialValue);
        checkbox.getStyle().set("cursor", "pointer");
        checkbox.getElement().getStyle().set("margin", "0");

        checkbox.addValueChangeListener(event -> onChange.accept(event.getValue()));

        HorizontalLayout layout = new HorizontalLayout(checkbox);
        layout.setSpacing(true);
        layout.setAlignItems(FlexComponent.Alignment.CENTER);

        Tab tab = new Tab(layout);
        tab.getElement().getThemeList().add("no-select");
        return tab;
    }

	private void onAddNewCabinetClick(){
		
	}
	private void onRemoveCabinetClick() {
		
	}
	private void onClearCabinetBoardsClick() {
		
	}
	private void onSwitchCabinetClick () {
		
	}
	private void onShowErrorsClick () {
		
	}
	private void onCustomizableConfigurationClick() {
		
	}
private void onShowAssetTrackingClick() {
	
}
private Tab createMenuTab(String iconPathOrVaadinIcon, String labelText, boolean useVaadinIcon) {
  	
    Component iconComponent;
    if (useVaadinIcon) {
        iconComponent = new Icon(VaadinIcon.valueOf(iconPathOrVaadinIcon));
        iconComponent.getElement().getStyle()
            .set("width", "20px")
            .set("height", "20px");
    } else {
        Image image = new Image(iconPathOrVaadinIcon, labelText);
        image.getStyle()
            .set("width", "20px")
            .set("height", "20px");
        iconComponent = image;
    }

    Span label = new Span(labelText);
    label.getStyle().set("margin-left", "5px");

    HorizontalLayout headerLayout = new HorizontalLayout(iconComponent, label);
    headerLayout.setAlignItems(FlexComponent.Alignment.CENTER);

     
    MenuBar menuBar = new MenuBar();
    menuBar.getElement().getStyle()
    .set("background", "transparent")
    .set("box-shadow", "none")
    .set("border", "none");


    menuBar.addThemeVariants(MenuBarVariant.LUMO_ICON);
    MenuItem root = menuBar.addItem(headerLayout);  

    SubMenu subMenu = root.getSubMenu();

     
    createIconItem(subMenu, "images/clear.png", "Clear", null, true,e -> {
        // Action for "Clear"
     onClearButtonClick();
    });
    createIconItem(subMenu, "images/create_template.png", "Save as template", null, true,e -> {
        // Action for "Clear"
     onCreateTemplateButtonClick();
    });
    createIconItem(subMenu, "images/setAsDefaultTemplate.png", "Use template", null, true,e -> {
        // Action for "Clear"
     onUseTemplateButtonClick();
    });
    createIconItem(subMenu, "images/pencil.png", "Update interface protection", null, true,e -> {
        // Action for "Clear"
     onUpdateInterfaceProtectionButtonClick();
    });
    createIconItem(subMenu, "", "interconnections", null, true,e -> {
        // Action for "Clear"
     onInterconnectionsButtonClick();
    });
    createIconItem(subMenu, "", "Virtual interface", null, true,e -> {
        // Action for "Clear"
     onVirtualInterfaceButtonClick();
    });
    createIconItem(subMenu, "", "Hide Daughter Boards", null, true,e -> {
        // Action for "Clear"
     onHideDaughterBoardsButtonClick();
    });

    Tab tab = new Tab(menuBar);
    tab.getElement().getThemeList().add("no-select");
    return tab;
}

private void onHideDaughterBoardsButtonClick() {
	// TODO Auto-generated method stub
	
}

private void onVirtualInterfaceButtonClick() {
	// TODO Auto-generated method stub
	
}

private void onInterconnectionsButtonClick() {
	// TODO Auto-generated method stub
	
}

private void onUpdateInterfaceProtectionButtonClick() {
	// TODO Auto-generated method stub
	
}

private void onUseTemplateButtonClick() {
	// TODO Auto-generated method stub
	
}

private void onCreateTemplateButtonClick() {
	// TODO Auto-generated method stub
	
}

private void onClearButtonClick() {
	// TODO Auto-generated method stub
	
}

private MenuItem createIconItem(HasMenuItems menu, String iconName, String label, String ariaLabel, boolean isChild,ComponentEventListener<ClickEvent<MenuItem>> clickListener) {
	   MenuItem item ;	
	if(iconName.isEmpty()) {
			Icon icon = new Icon(iconName);
			 if (isChild) {
			        icon.getStyle().set("width", "var(--lumo-icon-size-s)");
			        icon.getStyle().set("height", "var(--lumo-icon-size-s)");
			        icon.getStyle().set("marginRight", "var(--lumo-space-s)");
			    }

			     item = menu.addItem(icon,clickListener);

		}else {
	Image icon = new Image(iconName, label); // label = alt text
	 if (isChild) {
	        icon.getStyle().set("width", "var(--lumo-icon-size-s)");
	        icon.getStyle().set("height", "var(--lumo-icon-size-s)");
	        icon.getStyle().set("marginRight", "var(--lumo-space-s)");
	    }

	     item = menu.addItem(icon,clickListener);
		}
   
    if (ariaLabel != null) {
        item.getElement().setAttribute("aria-label", ariaLabel);
    }

    if (label != null) {
        item.add(new Text(label));
    }

    return item;
}
}
