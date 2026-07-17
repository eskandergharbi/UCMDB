package com.nettom.ace.ucmdb.ui.views;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.component.textfield.TextField;

public class NetworkingSRanController extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	private static final String CAPABILITIES_2G = getTranslation("ucmdb.view.tab.capability.2g");
	private static final String CAPABILITIES_3G = getTranslation("ucmdb.view.tab.capability.3g");
	private static final String CAPABILITIES_4G = getTranslation("ucmdb.view.tab.capability.4g");
	
	
	protected static final String CONNECTED_RNC = getTranslation("Connected RNCs");
	protected static final String SERVING_MSC_MSS = getTranslation("Serving MSC/MSSs");
	protected static final String SERVING_MGW = getTranslation("Serving MGWs");
	protected static final String SERVING_SGSN = getTranslation("Serving SGSNs");
	protected static final String OPERATOR = getTranslation("ucmdb.form.bts.operator");

	private Tabs tabs;
	private VerticalLayout contentLayout;
	 private Operator editedElement;
	 
	public NetworkingSRanController(String telecomNodeId) {
		this.tabs = new Tabs();
		this.tabs.setOrientation(Orientation.VERTICAL);
		this.tabs.setMaxWidth("100px");
		this.tabs.setWidthFull();
		Tab C2G = new Tab(CAPABILITIES_2G);
		Tab C3G = new Tab(CAPABILITIES_3G);
		Tab C4G = new Tab(CAPABILITIES_4G);
		tabs.add(C2G, C3G, C4G);
		contentLayout = new VerticalLayout();
		add(tabs);
		add(contentLayout);

		tabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(C2G)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(build2gTabContent());
			} else if (event.getSelectedTab().equals(C3G)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(build3gTabContent());
			} else if (event.getSelectedTab().equals(C4G)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(build4gTabContent());
			}
		});

		tabs.setSelectedTab(C2G);
		this.contentLayout.add(build2gTabContent());
	
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	protected Component build2gTabContent() {
		VerticalLayout networkingLayout = new VerticalLayout();

		networkingLayout.setWidthFull();
		Button netwokingSaveButton = new Button();
		Image floppyDiskIcon = new Image("/images/save-16x16.png", "Floppy Disk Icon");
	    
		netwokingSaveButton = new Button(floppyDiskIcon);
		netwokingSaveButton.addClassName("border-resize");
		netwokingSaveButton.addClickListener(event -> {

		});
		netwokingSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(netwokingSaveButton);
		FormLayout networkingFormLayout = new FormLayout();
		networkingFormLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));
		
		TextField maxNbPCU = new TextField();
		networkingFormLayout.addFormItem(maxNbPCU, SERVING_MSC_MSS);
		
		networkingLayout.add(actionsLayout, networkingFormLayout);
		return networkingLayout;
	}

	protected Component build3gTabContent() {
        VerticalLayout networkingLayout = new VerticalLayout();
        networkingLayout.setWidthFull();

        Button netwokingSaveButton = new Button();
        Image floppyDiskIcon = new Image("/images/save-16x16.png", "Floppy Disk Icon");
	    
        netwokingSaveButton = new Button(floppyDiskIcon);
        netwokingSaveButton.addClassName("border-resize");
        netwokingSaveButton.addClickListener(event -> {
            // Add functionality here
        });
        netwokingSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
                ButtonVariant.LUMO_LARGE);

        HorizontalLayout actionsLayout = buildToolbarLayout();
        actionsLayout.add(netwokingSaveButton);

        FormLayout networkingFormLayout = new FormLayout();
        networkingFormLayout.setResponsiveSteps(
                new ResponsiveStep("0", 1), 
                new ResponsiveStep("600px", 2),
                new ResponsiveStep("900px", 3), 
                new ResponsiveStep("1200px", 4)
        );

        List<Operator> operators = UcmdbServices.getInstance().getOperatorService().findAnyMatching();
        ComboBox<Operator> operatorField = new ComboBox<>();
        operatorField.setItemLabelGenerator(new ItemLabelGenerator<Operator>() {

            private static final long serialVersionUID = 1L;

            @Override
            public String apply(Operator item) {
                if (item != null && item.getName() != null) {
                    return item.getName();
                }
                return "";
            }
        });
        operatorField.setItems(operators);
		
        ComboBox<Operator> connectedRncField = new ComboBox<>();
        connectedRncField.setWidthFull();

        ComboBox<Operator> servingMscMssField = new ComboBox<>();
        servingMscMssField.setWidthFull();

        ComboBox<Operator> servingMgwField = new ComboBox<>();
        servingMgwField.setWidthFull();

        ComboBox<Operator> servingSgsnField = new ComboBox<>();
        servingSgsnField.setWidthFull();

        networkingFormLayout.addFormItem(operatorField, OPERATOR);
        networkingFormLayout.addFormItem(connectedRncField, CONNECTED_RNC);
        networkingFormLayout.addFormItem(servingMscMssField, SERVING_MSC_MSS);
        networkingFormLayout.addFormItem(servingMgwField, SERVING_MGW);
        networkingFormLayout.addFormItem(servingSgsnField, SERVING_SGSN);
        
        operatorField.setValue(editedElement);
        operatorField.setWidthFull();

        networkingLayout.add(actionsLayout,networkingFormLayout);
        return networkingLayout;
    }

	protected Component build4gTabContent() {
		VerticalLayout networkingLayout = new VerticalLayout();

		networkingLayout.setWidthFull();
		Button netwokingSaveButton = new Button();
		Image floppyDiskIcon = new Image("/images/save-16x16.png", "Floppy Disk Icon");
	    
		netwokingSaveButton = new Button(floppyDiskIcon);
		netwokingSaveButton.addClassName("border-resize");
		netwokingSaveButton.addClickListener(event -> {

		});
		netwokingSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(netwokingSaveButton);
		FormLayout networkingFormLayout = new FormLayout();
		networkingFormLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));
		
		TextField maxNbPCU = new TextField();
		networkingFormLayout.addFormItem(maxNbPCU, SERVING_MGW);
		
		networkingLayout.add(actionsLayout, networkingFormLayout);
		return networkingLayout;
	}
	

	protected HorizontalLayout buildToolbarLayout() {
		HorizontalLayout actionsLayout = new HorizontalLayout();
		actionsLayout.setId("edit_toolbar_actions");
		actionsLayout.setHeight("20px");
		actionsLayout.setMargin(false);
		actionsLayout.setPadding(false);
		actionsLayout.setAlignItems(Alignment.START);
		actionsLayout.setJustifyContentMode(JustifyContentMode.START);
		actionsLayout.addClassName("actions-layout");
		actionsLayout.setHeight("33px");
		return actionsLayout;
	}
}
