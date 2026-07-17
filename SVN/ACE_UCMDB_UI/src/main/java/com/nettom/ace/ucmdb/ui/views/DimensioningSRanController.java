package com.nettom.ace.ucmdb.ui.views;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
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

public class DimensioningSRanController extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	private static final String CAPABILITIES_2G = getTranslation("ucmdb.view.tab.capability.2g");
	private static final String CAPABILITIES_3G = getTranslation("ucmdb.view.tab.capability.3g");
	private static final String CAPABILITIES_4G = getTranslation("ucmdb.view.tab.capability.4g");
	
	private static final String MAX_NB_TRX = getTranslation("ucmdb.form.ranbs.maxNbTrxs4eachCell");
	private static final String MAX_NB_NODEBS = getTranslation("ucmdb.form.srancontroller.maxNbNodebs");
	private static final String MAX_NB_SIMULTANEOUS_USERS = getTranslation("ucmdb.form.srancontroller.maxNbSimultaneousUsers");
	private static final String MAX_CS_DL = getTranslation("ucmdb.form.srancontroller.maxCsDlThroughputKbps");
	private static final String MAX_PS_DL = getTranslation("ucmdb.form.srancontroller.maxPsDlThroughputKbps");
	private static final String MAX_DL = getTranslation("ucmdb.form.srancontroller.maxDlThroughputKbps");
	private static final String MAX_CS_UL = getTranslation("ucmdb.form.srancontroller.maxCsUlThroughputKbps");
	private static final String MAX_PS_UL = getTranslation("ucmdb.form.srancontroller.maxPsUlThroughputKbps");
	private static final String MAX_UL = getTranslation("ucmdb.form.srancontroller.maxUlThroughputKbps");
	private static final String AVAILABLE_DOWNLINK = getTranslation("ucmdb.form.srancontroller.availableDownlinkElements");
	private static final String AVAILABLE_UPLINK = getTranslation("ucmdb.form.srancontroller.availableUplinkElements");
	private static final String MAX_IUB_THROUGHPUT_PER_LICENSE = getTranslation("ucmdb.form.srancontroller.maxIubThroughputPerLicenseMbps");
	private static final String MAX_IUB_THROUGHPUT_PER_EXTENSION_SUBTRACK = getTranslation("ucmdb.form.srancontroller.maxIubThroughputPerExtensionSubtrack");
	private static final String MAX_IUB_THROUGHPUT_PER_MAIN_SUBTRACK = getTranslation("ucmdb.form.srancontroller.maxIubThroughputPerMainSubtrack");
	private static final String SPUS = getTranslation("ucmdb.form.srancontroller.spus");
	private static final String MAX_NB_PCU = getTranslation("ucmdb.form.srancontroller.maxNbPCU");
	private static final String MAX_NB_BTS = getTranslation("ucmdb.form.srancontroller.maxNbBTS");
	private static final String MAX_NB_CELLS = getTranslation("ucmdb.form.srancontroller.maxNbCells");
	private static final String MAX_NB_ERLANGS = getTranslation("ucmdb.form.srancontroller.maxNbErlangs");
	private static final String MAX_NB_LAPD_16KBPS_CHANNEL = getTranslation("ucmdb.form.srancontroller.maxNbLDAP16kbpsChannel");
	private static final String MAX_NB_E1_INTERFACES = getTranslation("ucmdb.form.srancontroller.maxNbE1Interfaces");
	private static final String MAX_NB_STM_INTERFACES = getTranslation("ucmdb.form.srancontroller.maxNbSTMInterfaces");
	private static final String MAX_NB_ETHERNET_INTERFACES = getTranslation("ucmdb.form.srancontroller.maxNbEthernetInterfaces");
	private static final String MAX_NB_OF_PS_USERS_SUPPORTED = getTranslation("ucmdb.form.srancontroller.maxNbofPSuserssupported");
	private static final String MAX_NB_OF_CS_USERS_SUPPORTED = getTranslation("ucmdb.form.srancontroller.maxNbCSUsersSupported");
	private static final String MAX_DOWNLINK_THROUGHPUT = getTranslation("ucmdb.form.srancontroller.maxDownlinkthroughput");
	private static final String MAX_UPLINK_THROUGHPUT = getTranslation("ucmdb.form.srancontroller.maxUplinkThroughput");
	private static final String MAX_NB_ABIS_PORTS = getTranslation("ucmdb.form.srancontroller.maxNbAbisPorts");
	private static final String MAX_NB_ALTER_CS_PORTS = getTranslation("ucmdb.form.srancontroller.maxNbAlterCSports");
	private static final String MAX_NB_GB_PORTS = getTranslation("ucmdb.form.srancontroller.maxNbGbPorts");
	private static final String GPRS_TRAFFIC_AGGREGATION_SUPPORTED = getTranslation("ucmdb.form.srancontroller.gprsTrafficAggregationSupported");
	private static final String MGW_BHCA = getTranslation("ucmdb.form.srancontroller.mgwbhca");
	private static final String SIMULTANEUS_CALLS_PER_MGW = getTranslation("ucmdb.form.srancontroller.simultaneouscallspermgw");


	private Tabs tabs;
	private InvRnc rncBean = new InvRnc();
	private VerticalLayout contentLayout;

	// 3G
	private TextField maxnbofNodebs;
	private TextField maxnbofcells;
	private TextField maxnbearlangs;
	private TextField maxnbofsimultaneoususers;
	private TextField maxcsdl;
	private TextField maxpsdl;
	private TextField maxdl;
	private TextField maxcsul;
	private TextField maxpsul;
	private TextField maxul;
	private TextField availbledownlink;
	private TextField availbleuplink;
	private TextField maxiubthroughputperlicense;
	private TextField maxiubthroughputperextensionsubtrack;
	private TextField maxiubthroughputpermainsubtrack;
	private TextField spus;

	// 4G
	private TextField maxnboferlang;
	private TextField mgwbhca;
	private TextField simultaneouscallspermgw;

	public DimensioningSRanController(String telecomNodeId) {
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
		TextField maxNbBTS = new TextField();
		TextField maxNbCells = new TextField();
		TextField maxNbTRX = new TextField();
		TextField maxNbErlangs = new TextField();
		TextField maxNbLDAP16kbpsChannel = new TextField();
		TextField maxNbE1Interfaces = new TextField();
		TextField maxNbSTMInterfaces = new TextField();
		TextField maxNbEthernetInterfaces = new TextField();
		TextField maxNbofPSuserssupported = new TextField();
		TextField maxNbofCSuserssupported = new TextField();
		TextField maxDownlinkthroughput = new TextField();
		TextField maxUplinkthroughput = new TextField();
		TextField maxNbAbisports = new TextField();
		TextField maxNbAlterCSports = new TextField();
		TextField maxNbGbports = new TextField();
		Checkbox gprsTrafficAggregationSupported = new Checkbox();

		networkingFormLayout.addFormItem(maxNbPCU, MAX_NB_PCU);
		networkingFormLayout.addFormItem(maxNbBTS, MAX_NB_BTS);
		networkingFormLayout.addFormItem(maxNbCells, MAX_NB_CELLS);
		networkingFormLayout.addFormItem(maxNbTRX, MAX_NB_TRX);
		networkingFormLayout.addFormItem(maxNbErlangs, MAX_NB_ERLANGS);
		networkingFormLayout.addFormItem(maxNbLDAP16kbpsChannel, MAX_NB_LAPD_16KBPS_CHANNEL);
		networkingFormLayout.addFormItem(maxNbE1Interfaces, MAX_NB_E1_INTERFACES);
		networkingFormLayout.addFormItem(maxNbSTMInterfaces, MAX_NB_STM_INTERFACES);
		networkingFormLayout.addFormItem(maxNbEthernetInterfaces, MAX_NB_ETHERNET_INTERFACES);
		networkingFormLayout.addFormItem(maxNbofPSuserssupported, MAX_NB_OF_PS_USERS_SUPPORTED);
		networkingFormLayout.addFormItem(maxNbofCSuserssupported, MAX_NB_OF_CS_USERS_SUPPORTED);
		networkingFormLayout.addFormItem(maxDownlinkthroughput, MAX_DOWNLINK_THROUGHPUT);
		networkingFormLayout.addFormItem(maxUplinkthroughput, MAX_UPLINK_THROUGHPUT);
		networkingFormLayout.addFormItem(maxNbAbisports, MAX_NB_ABIS_PORTS);
		networkingFormLayout.addFormItem(maxNbAlterCSports, MAX_NB_ALTER_CS_PORTS);
		networkingFormLayout.addFormItem(maxNbGbports, MAX_NB_GB_PORTS);
		networkingFormLayout.addFormItem(gprsTrafficAggregationSupported, GPRS_TRAFFIC_AGGREGATION_SUPPORTED);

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

		});
		netwokingSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(netwokingSaveButton);
		FormLayout networkingFormLayout = new FormLayout();
		networkingFormLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));

		maxnbofNodebs = new TextField();
		maxnbofNodebs.setValue(rncBean.getMaxNbCells() == null ? "" : rncBean.getMaxNbCells() + "");
		maxnbofcells = new TextField();
		maxnbearlangs = new TextField();
		maxnbofsimultaneoususers = new TextField();
		maxcsdl = new TextField();
		maxpsdl = new TextField();
		maxdl = new TextField();
		maxcsul = new TextField();
		maxpsul = new TextField();
		maxul = new TextField();
		availbledownlink = new TextField();
		availbleuplink = new TextField();
		maxiubthroughputperlicense = new TextField();
		maxiubthroughputperextensionsubtrack = new TextField();
		maxiubthroughputperextensionsubtrack
				.setValue(rncBean.getMaxIubTrputPerES() == null ? "" : rncBean.getMaxIubTrputPerES() + "");
		maxiubthroughputpermainsubtrack = new TextField();
		maxiubthroughputpermainsubtrack
				.setValue(rncBean.getMaxIubTrputPerMS() == null ? "" : rncBean.getMaxIubTrputPerMS() + "");
		spus = new TextField();

		networkingFormLayout.addFormItem(maxnbofNodebs, MAX_NB_NODEBS);
		networkingFormLayout.addFormItem(maxnbofcells, MAX_NB_CELLS);
		networkingFormLayout.addFormItem(maxnbearlangs, MAX_NB_ERLANGS);
		networkingFormLayout.addFormItem(maxnbofsimultaneoususers, MAX_NB_SIMULTANEOUS_USERS);
		networkingFormLayout.addFormItem(maxcsdl, MAX_CS_DL);
		networkingFormLayout.addFormItem(maxpsdl, MAX_PS_DL);
		networkingFormLayout.addFormItem(maxdl, MAX_DL);
		networkingFormLayout.addFormItem(maxcsul, MAX_CS_UL);
		networkingFormLayout.addFormItem(maxpsul, MAX_PS_UL);
		networkingFormLayout.addFormItem(maxul, MAX_UL);
		networkingFormLayout.addFormItem(availbledownlink, AVAILABLE_DOWNLINK);
		networkingFormLayout.addFormItem(availbleuplink, AVAILABLE_UPLINK);
		networkingFormLayout.addFormItem(maxiubthroughputperlicense, MAX_IUB_THROUGHPUT_PER_LICENSE);
		networkingFormLayout.addFormItem(maxiubthroughputperextensionsubtrack,
				MAX_IUB_THROUGHPUT_PER_EXTENSION_SUBTRACK);
		networkingFormLayout.addFormItem(maxiubthroughputpermainsubtrack, MAX_IUB_THROUGHPUT_PER_MAIN_SUBTRACK);
		networkingFormLayout.addFormItem(spus, SPUS);

		networkingLayout.add(actionsLayout, networkingFormLayout);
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
			// Add functionality here
		});
		netwokingSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(netwokingSaveButton);
		FormLayout networkingFormLayout = new FormLayout();

		networkingFormLayout.setResponsiveSteps(new ResponsiveStep("0", 1), new ResponsiveStep("600px", 2),
				new ResponsiveStep("900px", 3), new ResponsiveStep("1200px", 4));

		maxnboferlang = new TextField();
		mgwbhca = new TextField();
		simultaneouscallspermgw = new TextField();

		networkingFormLayout.addFormItem(maxnboferlang, MAX_NB_ERLANGS);
		networkingFormLayout.addFormItem(mgwbhca, MGW_BHCA);
		networkingFormLayout.addFormItem(simultaneouscallspermgw, SIMULTANEUS_CALLS_PER_MGW);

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
