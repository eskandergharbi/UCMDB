package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SystemTimeoutUnit;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.service.NepGeneralPreferencesService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;

public class SystemPreferencesEditComponent extends UcmdbAbstractSettingLayout {

	private static final long serialVersionUID = 1L;

	private final String ACTUAL_DEMAND_PREFERENCES = getTranslation("ucmdb.page.system.actual.demand.preferences");
	private final String CREATE_DDF_AUTOMATICALLY_PREFERENCES = getTranslation(
			"ucmdb.page.system.create.ddf.automatically.preferences");
	private final String ROUTING_PREFERENCES = getTranslation("ucmdb.page.system.routing.preferences");
	private final String TIMEOUT_PREFERENCES = getTranslation("ucmdb.page.system.time.out.preferences");
	private final String TIMEOUT_DURATION = getTranslation("ucmdb.page.system.time.out.duration");
	private final String IP_BASED_LINKS_CREATION_PREFERENCES = getTranslation(
			"ucmdb.page.system.ip.based.links.creation.preference");
	private final String IP_RANGE_EXCLUSION = getTranslation("ucmdb.page.system.ip.range.exclusion");
	private final String CREATE_LINK_FOR_SUB_INTERFACE = getTranslation(
			"ucmdb.page.system.create.link.for.sub.interface");
	private final String CREATE_LINK_FOR_LOGICAL_INTERFACE = getTranslation(
			"ucmdb.page.system.create.link.for.logical.interface");
	private final String VLAN_IMPORT_RULES = getTranslation("ucmdb.page.system.vlan.import.rules");

	private final String MW_TO_TRANSPORT_BACKUP = getTranslation("ucmdb.page.system.mw.to.transport.backup");
	private final String AUTO_CONFIGURE_LINKS = getTranslation("ucmdb.page.system.auto.configure.links");
	private final String REFERENCE_VERSION_NAME = getTranslation("ucmdb.page.system.reference.version.name");
	private final String ZONE_MANAGEMENT = getTranslation("ucmdb.page.system.zone.management");
	private final String ZONE_MANDATORY_TOOLTIP = getTranslation("ucmdb.SystemPreferences.zoneMandatory.tooltip");
	private final String DEFAULT_ZONE_NAME = getTranslation("ucmdb.page.system.default.zone.name");
	private final String ZONE_NAME_TOOLTIP = getTranslation("ucmdb.SystemPreferences.default.zoneName.tooltip");
	private final String ZONE_ENTITY_TOOLTIP = getTranslation("ucmdb.SystemPreferences.default.zoneName.caption");
	private final String SHAPE_LAYER = getTranslation("ucmdb.page.system.shape.layer");
	private final String CITY = getTranslation("ucmdb.page.system.city");
	private final String WILAYAH = getTranslation("ucmdb.page.system.wilayah");
	private final String WAN_IP_PREFERENCES = getTranslation("ucmdb.page.system.wan.ip.preferences");
	private final String PRIVATE_IP_RANGE = getTranslation("ucmdb.page.system.private.ip.range");
	private final String PUBLIC_IP_MASKS = getTranslation("ucmdb.page.system.public.ip.masks");
	private final String PUBLIC_INCLUDED_RANGE = getTranslation("ucmdb.page.system.public.included.range");
	private final String MCC = getTranslation("ucmdb.page.system.mcc");
	private final String MNC = getTranslation("ucmdb.page.system.mnc");
	private final String SUBSCRIBER = getTranslation("ucmdb.page.system.subscriber");
	private final String SAVE_BONIT = getTranslation("ucmdb.page.system.save.bonit");
	private final String AUTO_CREATE_LOGICAL_CABINET = getTranslation("ucmdb.page.system.auto.create.logical.cabinet");
	private final String FINS = getTranslation("ucmdb.page.system.fins");
	private final String SYNC = getTranslation("ucmdb.page.system.sync");
	private final String SUBSCRIBERS_CUSTOMER_ID_VALIDATION_MESSAGE = getTranslation(
			"ucmdb.page.system.subscribers.customer.id.validation.message");
	private final String SUBSCRIBERS_CUSTOMER_ID_FORMAT = getTranslation(
			"ucmdb.page.system.subscribers.customer.id.format");
	private final String CONTACT_NUMBER_VALIDATION_MESSAGE = getTranslation(
			"ucmdb.page.system.contact.number.validation.message");
	private final String CONTACT_NUMBER_FORMAT = getTranslation("ucmdb.page.system.contact.number.format");
	private final String SUBSCRIBER_NUMBER_VALIDATION_MESSAGE = getTranslation(
			"ucmdb.page.system.subscriber.number.validation.message");
	private final String SUBSCRIBER_NUMBER_FORMAT = getTranslation("ucmdb.page.system.subscriber.number.format");
	private static String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private static Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");
	private String choosenRadio = "";

	private HorizontalLayout horizontalActualDemandPreferences, horizontalCreateDDFAutoPreferences, horizontalFins,
			horizontalTimeOutPreferences, horizontalRoutingPreferences, horizontalIpBasedLinkCreationPreferences,
			horizontalVlanImportRules, horizontalMwToTransportBackup, horizontalZoneManagement, horizontalSaveBonit,
			horizontalWanIpPreferences, horizontalSubscriber;
	private Checkbox displayActualDemandCheckbox, createDDFAutoPreferencesCheckbox, createLinkForSubInterfaceCheckbox,
			createLinkForLogicalInterfaceCheckbox, applyVlanRulesCheckbox, mwToTransportBackupCheckbox, syncCheckbox,
			autoConfigureLinkCheckbox, setZoneMandatoryToSiteCheckbox, autoCreateLogicalCabinetCheckbox;
	private RadioButtonGroup<String> radioButton;
	private IntegerField pathSiteHopeLimitField, nodeHopeLimitField, timeoutDurationField, mccField, mncField;
	private ComboBox<SystemTimeoutUnit> unitCombo;
	private TextField ipRangeExclusionField, referenceVersionNameField, defaultZoneNameField, zoneEntityLabelField,
			shapeLayerField, cityField, wilayahField, privateIpRangeField, publicIpMasksField, publicIncludedRangeField,
			subscriberNumberFormatField, subscriberNumberValidationMessageField, contactNumberValidationMessageField,
			contactNumberFormatField, subscribersCustomerIdFormatField, subscribersCustomerIdValidationMessageField;

	Map<String, NepGeneralPreferences> pref;
	List<NepGeneralPreferences> nepGeneralPreferences;

	private FormLayout elementPropertiesformLayout;
	private VerticalLayout elementDetailsLayout;
	private Button save;

	NepGeneralPreferencesService nepGeneralPreferencesService;

	public SystemPreferencesEditComponent(NepGeneralPreferencesService nepGeneralPreferencesService) {
		super();
		this.nepGeneralPreferencesService = nepGeneralPreferencesService;

		pref = new HashMap<String, NepGeneralPreferences>();
		nepGeneralPreferences = nepGeneralPreferencesService.findAnyMatching();

		for (NepGeneralPreferences preferences : nepGeneralPreferences)
			if (preferences.getPreferencesType().isSystemPreferences())
				pref.put(preferences.getPreferencesType().toString(), preferences);

		save = new Button("Save", e -> {
			try {
				saveAction();
			} catch (UcmdbException e1) {
				e1.printStackTrace();
			} catch (UcmdbWarning e1) {
				e1.printStackTrace();
			}
		});

		HorizontalLayout saveLayout = new HorizontalLayout(save);
		saveLayout.getStyle().set("margin-inline-start", "auto");
		saveLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

		save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		save.getStyle().set("margin-inline-end", "auto");

		this.add(saveLayout);
		this.add(getElementPropertiesLayout());
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		validateData();
		validateField();

		List<NepGeneralPreferences> data = new ArrayList<NepGeneralPreferences>();
		pref.get(PreferencesType.setZoneMandatoryToSite.toString())
				.setPreferencesValue(String.valueOf(setZoneMandatoryToSiteCheckbox.getValue()));

		for (NepGeneralPreferences o : pref.values())
			data.add(o);

		UcmdbServices.getInstance().getNepGeneralPreferencesService().saveNepGeneralPreferences(data);
		UcmdbServices.getInstance().getNepGeneralPreferencesService().prepareTimeout();
		UcmdbServices.getInstance().getNepGeneralPreferencesService().autoAssignDefaultZoneToSites();
		UcmdbServices.getInstance().getNepGeneralPreferencesService()
				.updateAreaLevels(UcmdbServiceProvider.getInstance().getAreaLevelService().findAnyMatching());

//		if (!isEditView) {
//			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate(
//					"system-preferences/system-preferences/" + this.editedElement.getAttribute() + "/general");
//		}
	}

	protected Component getElementPropertiesLayout() {
		elementPropertiesformLayout = new FormLayout();
		elementPropertiesformLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));

		elementDetailsLayout = new VerticalLayout();
		elementDetailsLayout.addClassName("element-properties");

		nepGeneralPreferences = UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService().findAnyMatching();
		pref = new HashMap<String, NepGeneralPreferences>();

		for (NepGeneralPreferences preferences : nepGeneralPreferences)
			if (preferences.getPreferencesType().isSystemPreferences())
				pref.put(preferences.getPreferencesType().toString(), preferences);

		horizontalActualDemandPreferences = new HorizontalLayout();
		H4 textActualDemandPreferences = new H4(ACTUAL_DEMAND_PREFERENCES);
		Hr hrActualDemandPreferences = new Hr();
		horizontalActualDemandPreferences.add(textActualDemandPreferences, hrActualDemandPreferences);
		horizontalActualDemandPreferences.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalActualDemandPreferences.setWidthFull();

		displayActualDemandCheckbox = new Checkbox(PreferencesType.ActualDemandDisplay.toString());
		displayActualDemandCheckbox.setValue(
				"true".equalsIgnoreCase(pref.get(displayActualDemandCheckbox.getLabel()).getPreferencesValue()) ? true
						: false);
		displayActualDemandCheckbox.setWidthFull();

		radioButton = new RadioButtonGroup<>();
		radioButton.setItems(PreferencesType.ActualDemandMax.toString(), PreferencesType.ActualDemandMin.toString(),
				PreferencesType.ActualDemandAVG.toString());

		if (pref.get(PreferencesType.ActualDemandMax.toString()).getPreferencesValue().equals("true"))
			choosenRadio = PreferencesType.ActualDemandMax.toString();
		else if (pref.get(PreferencesType.ActualDemandMin.toString()).getPreferencesValue().equals("true"))
			choosenRadio = PreferencesType.ActualDemandMin.toString();
		else if (pref.get(PreferencesType.ActualDemandAVG.toString()).getPreferencesValue().equals("true"))
			choosenRadio = PreferencesType.ActualDemandAVG.toString();

		if (choosenRadio != null && choosenRadio.contentEquals(PreferencesType.ActualDemandMax.toString()))
			radioButton.setValue(choosenRadio);
		else if (choosenRadio != null && choosenRadio.contentEquals(PreferencesType.ActualDemandMin.toString()))
			radioButton.setValue(choosenRadio);
		else if (choosenRadio != null && choosenRadio.contentEquals(PreferencesType.ActualDemandAVG.toString()))
			radioButton.setValue(choosenRadio);

		choosenRadio = "";

		horizontalCreateDDFAutoPreferences = new HorizontalLayout();
		H4 textCreateDDFAutoPreferences = new H4(CREATE_DDF_AUTOMATICALLY_PREFERENCES);
		Hr hrCreateDDFAutoPreferences = new Hr();
		horizontalCreateDDFAutoPreferences.add(textCreateDDFAutoPreferences, hrCreateDDFAutoPreferences);
		horizontalCreateDDFAutoPreferences.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalCreateDDFAutoPreferences.setWidthFull();

		createDDFAutoPreferencesCheckbox = new Checkbox(PreferencesType.CreateDfdOnSiteCreate.toString());
		createDDFAutoPreferencesCheckbox.setWidthFull();

		createDDFAutoPreferencesCheckbox.setValue(true);
		try {
			boolean bool = Boolean
					.parseBoolean(pref.get(PreferencesType.CreateDfdOnSiteCreate.toString()).getPreferencesValue());
			createDDFAutoPreferencesCheckbox.setValue(bool);
		} catch (Exception e) {
//			log.error(e);
		}

		horizontalRoutingPreferences = new HorizontalLayout();
		H4 textRoutingPreferences = new H4(ROUTING_PREFERENCES);
		Hr hrRoutingPreferences = new Hr();
		horizontalRoutingPreferences.add(textRoutingPreferences, hrRoutingPreferences);
		horizontalRoutingPreferences.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalRoutingPreferences.setWidthFull();

		pathSiteHopeLimitField = new IntegerField(PreferencesType.MaxNbHopsForPath.toString());
		pathSiteHopeLimitField
				.setValue(Integer.valueOf(pref.get(PreferencesType.MaxNbHopsForPath.toString()).getPreferencesValue()));
		pathSiteHopeLimitField.setWidthFull();

		nodeHopeLimitField = new IntegerField(PreferencesType.MaxNbHopsForRoute.toString());
		nodeHopeLimitField.setValue(
				Integer.valueOf(pref.get(PreferencesType.MaxNbHopsForRoute.toString()).getPreferencesValue()));
		nodeHopeLimitField.setWidthFull();

		horizontalTimeOutPreferences = new HorizontalLayout();
		H4 textTimeOutPreferences = new H4(TIMEOUT_PREFERENCES);
		Hr hrTimeOutPreferences = new Hr();
		horizontalTimeOutPreferences.add(textTimeOutPreferences, hrTimeOutPreferences);
		horizontalTimeOutPreferences.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalTimeOutPreferences.setWidthFull();

		timeoutDurationField = new IntegerField(TIMEOUT_DURATION);
		timeoutDurationField.setValue(Integer.valueOf(getPreVal(PreferencesType.SystemTimeout)));
		timeoutDurationField.setWidthFull();

		unitCombo = new ComboBox<SystemTimeoutUnit>(PreferencesType.SystemTimeoutUnit.toString());
		unitCombo.setItems(SystemTimeoutUnit.values());
		unitCombo.setWidthFull();

		String prefSysUnit = getPreVal(PreferencesType.SystemTimeoutUnit);

		if (prefSysUnit != null && !prefSysUnit.isEmpty())
			unitCombo.setValue(SystemTimeoutUnit.valueOf(prefSysUnit));

		horizontalIpBasedLinkCreationPreferences = new HorizontalLayout();
		H4 textIpBasedLinkCreationPreferences = new H4(IP_BASED_LINKS_CREATION_PREFERENCES);
		Hr hrIpBasedLinkCreationPreferences = new Hr();
		horizontalIpBasedLinkCreationPreferences.add(textIpBasedLinkCreationPreferences,
				hrIpBasedLinkCreationPreferences);
		horizontalIpBasedLinkCreationPreferences.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalIpBasedLinkCreationPreferences.setWidthFull();

		ipRangeExclusionField = new TextField(IP_RANGE_EXCLUSION);
		ipRangeExclusionField.setValue(pref.get(PreferencesType.IpRangeExclusion.toString()).getPreferencesValue());
		ipRangeExclusionField.setWidthFull();

		createLinkForSubInterfaceCheckbox = new Checkbox(CREATE_LINK_FOR_SUB_INTERFACE);
		createLinkForSubInterfaceCheckbox.setValue(Boolean.parseBoolean(
				pref.get(PreferencesType.IPEnableLinkCreationOnSubinterface.toString()).getPreferencesValue()));
		createLinkForSubInterfaceCheckbox.setWidthFull();

		createLinkForLogicalInterfaceCheckbox = new Checkbox(CREATE_LINK_FOR_LOGICAL_INTERFACE);
		createLinkForLogicalInterfaceCheckbox.setValue(Boolean.parseBoolean(
				pref.get(PreferencesType.IPEnableLinkCreationOnLogicalinterface.toString()).getPreferencesValue()));
		createLinkForLogicalInterfaceCheckbox.setWidthFull();

		horizontalVlanImportRules = new HorizontalLayout();
		H4 textVlanImportRules = new H4(VLAN_IMPORT_RULES);
		Hr hrVlanImportRules = new Hr();
		horizontalVlanImportRules.add(textVlanImportRules, hrVlanImportRules);
		horizontalVlanImportRules.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalVlanImportRules.setWidthFull();

		applyVlanRulesCheckbox = new Checkbox(PreferencesType.ApplyVlanRule.toString());
		applyVlanRulesCheckbox.setValue(Boolean.parseBoolean(
				pref.get(PreferencesType.IPEnableLinkCreationOnLogicalinterface.toString()).getPreferencesValue()));
		applyVlanRulesCheckbox.setWidthFull();

		horizontalMwToTransportBackup = new HorizontalLayout();
		H4 textMwToTransportBackup = new H4(MW_TO_TRANSPORT_BACKUP);
		Hr hrMwToTransportBackup = new Hr();
		horizontalMwToTransportBackup.add(textMwToTransportBackup, hrMwToTransportBackup);
		horizontalMwToTransportBackup.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalMwToTransportBackup.setWidthFull();

		mwToTransportBackupCheckbox = new Checkbox(MW_TO_TRANSPORT_BACKUP);
		mwToTransportBackupCheckbox.setValue(
				Boolean.parseBoolean(pref.get(PreferencesType.MwToTransportBackup.toString()).getPreferencesValue()));
		mwToTransportBackupCheckbox.setWidthFull();

		autoConfigureLinkCheckbox = new Checkbox(AUTO_CONFIGURE_LINKS);
		autoConfigureLinkCheckbox.setValue(
				Boolean.parseBoolean(pref.get(PreferencesType.AutoConfigureLinks.toString()).getPreferencesValue()));
		autoConfigureLinkCheckbox.setWidthFull();

		referenceVersionNameField = new TextField(REFERENCE_VERSION_NAME);
		referenceVersionNameField
				.setValue(pref.get(PreferencesType.ReferenceVersionName.toString()).getPreferencesValue());
		referenceVersionNameField.setWidthFull();

		horizontalZoneManagement = new HorizontalLayout();
		H4 textZoneManagement = new H4(ZONE_MANAGEMENT);
		Hr hrZoneManagement = new Hr();
		horizontalZoneManagement.add(textZoneManagement, hrZoneManagement);
		horizontalZoneManagement.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalZoneManagement.setWidthFull();

		setZoneMandatoryToSiteCheckbox = new Checkbox(PreferencesType.setZoneMandatoryToSite.toString());
		setZoneMandatoryToSiteCheckbox.getElement().setProperty("title", ZONE_MANDATORY_TOOLTIP);
		setZoneMandatoryToSiteCheckbox.setWidthFull();

		defaultZoneNameField = new TextField(DEFAULT_ZONE_NAME);
		defaultZoneNameField.setEnabled(false);
		defaultZoneNameField.getElement().setProperty("title", ZONE_NAME_TOOLTIP);
		defaultZoneNameField.setWidthFull();

		zoneEntityLabelField = new TextField(PreferencesType.zoneEntityLabel.toString());
		zoneEntityLabelField.setValue(pref.get(PreferencesType.zoneEntityLabel.toString()).getPreferencesValue());
		zoneEntityLabelField.getElement().setProperty("title", ZONE_ENTITY_TOOLTIP);
		zoneEntityLabelField.setWidthFull();

		AreaLevelComponent areaLevelComponent = new AreaLevelComponent(
				UcmdbServiceProvider.getInstance().getAreaLevelService());

		shapeLayerField = new TextField(SHAPE_LAYER);
		shapeLayerField.setValue(pref.get(PreferencesType.ShapeLayer.toString()).getPreferencesValue());
		shapeLayerField.setWidthFull();

		cityField = new TextField(CITY);
		cityField.setValue(pref.get(PreferencesType.ZoneAttribute.toString()).getPreferencesValue());
		cityField.setWidthFull();

		HorizontalLayout areaShapeCityLayout = new HorizontalLayout(areaLevelComponent, shapeLayerField, cityField);
		areaShapeCityLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		areaShapeCityLayout.setWidthFull();

		wilayahField = new TextField(WILAYAH);
		wilayahField.setValue(pref.get(PreferencesType.AreaAttribute.toString()).getPreferencesValue());
		wilayahField.setWidthFull();

		horizontalWanIpPreferences = new HorizontalLayout();
		H4 textWanIpPreferences = new H4(WAN_IP_PREFERENCES);
		Hr hrWanIpPreferences = new Hr();
		horizontalWanIpPreferences.add(textWanIpPreferences, hrWanIpPreferences);
		horizontalWanIpPreferences.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalWanIpPreferences.setWidthFull();

		privateIpRangeField = new TextField(PRIVATE_IP_RANGE);
		privateIpRangeField.setValue(pref.get(PreferencesType.PrivateIpRange.toString()).getPreferencesValue());
		privateIpRangeField.setWidthFull();

		publicIpMasksField = new TextField(PUBLIC_IP_MASKS);
		publicIpMasksField.setValue(pref.get(PreferencesType.PublicIpMasks.toString()).getPreferencesValue());
		publicIpMasksField.setWidthFull();

		publicIncludedRangeField = new TextField(PUBLIC_INCLUDED_RANGE);
		publicIncludedRangeField
				.setValue(pref.get(PreferencesType.PublicIncludedRange.toString()).getPreferencesValue());
		publicIncludedRangeField.setWidthFull();

		mccField = new IntegerField(MCC);
		mccField.setValue(Integer.valueOf(pref.get(PreferencesType.MCC.toString()).getPreferencesValue()));
		mccField.setWidthFull();

		mncField = new IntegerField(MNC);
		mncField.setValue(Integer.valueOf(pref.get(PreferencesType.MNC.toString()).getPreferencesValue()));
		mncField.setWidthFull();

		horizontalSubscriber = new HorizontalLayout();
		H4 textSubscriber = new H4(SUBSCRIBER);
		Hr hrSubscriber = new Hr();
		horizontalSubscriber.add(textSubscriber, hrSubscriber);
		horizontalSubscriber.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalSubscriber.setWidthFull();

		subscriberNumberFormatField = new TextField(SUBSCRIBER_NUMBER_FORMAT);
		subscriberNumberFormatField
				.setValue(pref.get(PreferencesType.SubscriberNumberFormat.toString()).getPreferencesValue());
		subscriberNumberFormatField.setWidthFull();

		subscriberNumberValidationMessageField = new TextField(SUBSCRIBER_NUMBER_VALIDATION_MESSAGE);
		subscriberNumberValidationMessageField
				.setValue(pref.get(PreferencesType.SubscriberNumberValidationMessage.toString()).getPreferencesValue());
		subscriberNumberValidationMessageField.setWidthFull();

		contactNumberFormatField = new TextField(CONTACT_NUMBER_FORMAT);
		contactNumberFormatField
				.setValue(pref.get(PreferencesType.ContactNumberFormat.toString()).getPreferencesValue());
		contactNumberFormatField.setWidthFull();

		contactNumberValidationMessageField = new TextField(CONTACT_NUMBER_VALIDATION_MESSAGE);
		contactNumberValidationMessageField
				.setValue(pref.get(PreferencesType.ContactNumberValidationMessage.toString()).getPreferencesValue());
		contactNumberValidationMessageField.setWidthFull();

		subscribersCustomerIdFormatField = new TextField(SUBSCRIBERS_CUSTOMER_ID_FORMAT);
		subscribersCustomerIdFormatField
				.setValue(pref.get(PreferencesType.SubscriberCustomerIdFormat.toString()).getPreferencesValue());
		subscribersCustomerIdFormatField.setWidthFull();

		subscribersCustomerIdValidationMessageField = new TextField(SUBSCRIBERS_CUSTOMER_ID_VALIDATION_MESSAGE);
		subscribersCustomerIdValidationMessageField.setValue(
				pref.get(PreferencesType.SubscriberCustomerIdValidationMessage.toString()).getPreferencesValue());
		subscribersCustomerIdValidationMessageField.setWidthFull();

		horizontalSaveBonit = new HorizontalLayout();
		H4 textSaveBonit = new H4(SAVE_BONIT);
		Hr hrSaveBonit = new Hr();
		horizontalSaveBonit.add(textSaveBonit, hrSaveBonit);
		horizontalSaveBonit.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalSaveBonit.setWidthFull();

		autoCreateLogicalCabinetCheckbox = new Checkbox(AUTO_CREATE_LOGICAL_CABINET);
		autoCreateLogicalCabinetCheckbox.setWidthFull();
		autoCreateLogicalCabinetCheckbox.setValue(Boolean
				.parseBoolean(pref.get(PreferencesType.AutoCreateLogicalCabinet.toString()).getPreferencesValue()));

		horizontalFins = new HorizontalLayout();
		H4 textFins = new H4(FINS);
		Hr hrFins = new Hr();
		horizontalFins.add(textFins, hrFins);
		horizontalFins.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalFins.setWidthFull();

		syncCheckbox = new Checkbox(SYNC);
		syncCheckbox.setWidthFull();
		syncCheckbox.setValue(Boolean.parseBoolean(pref.get(PreferencesType.FnSync.toString()).getPreferencesValue()));

		elementPropertiesformLayout.add(horizontalActualDemandPreferences, 3);
		elementPropertiesformLayout.add(displayActualDemandCheckbox);
		elementPropertiesformLayout.add(radioButton, 2);

		elementPropertiesformLayout.add(horizontalCreateDDFAutoPreferences, 3);
		elementPropertiesformLayout.add(createDDFAutoPreferencesCheckbox, 3);

		elementPropertiesformLayout.add(horizontalRoutingPreferences, 3);
		elementPropertiesformLayout.add(pathSiteHopeLimitField, nodeHopeLimitField);

		elementPropertiesformLayout.add(horizontalTimeOutPreferences, 3);
		elementPropertiesformLayout.add(timeoutDurationField, unitCombo);

		elementPropertiesformLayout.add(horizontalIpBasedLinkCreationPreferences, 3);
		elementPropertiesformLayout.add(ipRangeExclusionField, createLinkForSubInterfaceCheckbox,
				createLinkForLogicalInterfaceCheckbox);

		elementPropertiesformLayout.add(horizontalVlanImportRules, 3);
		elementPropertiesformLayout.add(applyVlanRulesCheckbox, 3);

		elementPropertiesformLayout.add(horizontalMwToTransportBackup, 3);
		elementPropertiesformLayout.add(mwToTransportBackupCheckbox, autoConfigureLinkCheckbox,
				referenceVersionNameField);

		elementPropertiesformLayout.add(horizontalZoneManagement, 3);
		elementPropertiesformLayout.add(setZoneMandatoryToSiteCheckbox, defaultZoneNameField, zoneEntityLabelField);
		elementPropertiesformLayout.add(areaShapeCityLayout, 3);
		elementPropertiesformLayout.add(wilayahField);

		elementPropertiesformLayout.add(horizontalWanIpPreferences, 3);
		elementPropertiesformLayout.add(privateIpRangeField, publicIpMasksField, publicIncludedRangeField, mccField,
				mncField);

		elementPropertiesformLayout.add(horizontalSubscriber, 3);
		elementPropertiesformLayout.add(subscriberNumberFormatField, subscriberNumberValidationMessageField,
				contactNumberFormatField, contactNumberValidationMessageField, subscribersCustomerIdFormatField,
				subscribersCustomerIdValidationMessageField);

		elementPropertiesformLayout.add(horizontalSaveBonit, 3);
		elementPropertiesformLayout.add(autoCreateLogicalCabinetCheckbox, 3);

		elementPropertiesformLayout.add(horizontalFins, 3);
		elementPropertiesformLayout.add(syncCheckbox, 3);

		elementDetailsLayout.add(elementPropertiesformLayout);

		return elementDetailsLayout;
	}

	private String getPreVal(PreferencesType pre) {
		NepGeneralPreferences temp = pref.get(pre.toString());
		if (temp == null) {
			temp = new NepGeneralPreferences();
			temp.setPreferencesType(pre);
			pref.put(pre.toString(), temp);
		}
		return temp != null ? temp.getPreferencesValue() : null;
	}

	public static boolean validateAddressFormat(String strAddress) {
		return ipPattern.matcher(strAddress).matches();
	}

	private void validateData() throws UcmdbException {
		String privateIpText = privateIpRangeField.getValue().trim();

		if (!privateIpText.isEmpty()) {
			String[] commaV = privateIpText.split("\\,");
			if (commaV.length > 0) {
				for (String v : commaV) {
					String[] dachV = v.split("\\-");
					if (dachV.length != 2)
						throw new UcmdbException("Private IP range is not well formated.");
					for (String ip : dachV)
						if (!validateAddressFormat(ip))
							throw new UcmdbException(ip + " is not an IP.");
				}
			} else {
				String[] dachV = privateIpText.split("\\-");
				if (dachV.length != 2)
					throw new UcmdbException("Private IP range is not well formated.");
				for (String ip : dachV)
					if (!validateAddressFormat(ip))
						throw new UcmdbException(ip + " is not an IP.");
			}
		}
	}

	private void validateField() {
		if (pref.get(displayActualDemandCheckbox.getLabel()) != null)
			pref.get(displayActualDemandCheckbox.getLabel())
					.setPreferencesValue(displayActualDemandCheckbox.getValue() ? "true" : "false");

		if (radioButton.getValue().equals(PreferencesType.ActualDemandMax.toString())) {
			pref.get(PreferencesType.ActualDemandMax.toString())
					.setPreferencesValue(radioButton.getValue() != null ? "true" : "false");
			pref.get(PreferencesType.ActualDemandMin.toString()).setPreferencesValue("false");
			pref.get(PreferencesType.ActualDemandAVG.toString()).setPreferencesValue("false");
		} else if (radioButton.getValue().equals(PreferencesType.ActualDemandMin.toString())) {
			pref.get(PreferencesType.ActualDemandMax.toString()).setPreferencesValue("false");
			pref.get(PreferencesType.ActualDemandMin.toString())
					.setPreferencesValue(radioButton.getValue() != null ? "true" : "false");
			pref.get(PreferencesType.ActualDemandAVG.toString()).setPreferencesValue("false");
		} else if (radioButton.getValue().equals(PreferencesType.ActualDemandAVG.toString())) {
			pref.get(PreferencesType.ActualDemandMax.toString()).setPreferencesValue("false");
			pref.get(PreferencesType.ActualDemandMin.toString()).setPreferencesValue("false");
			pref.get(PreferencesType.ActualDemandAVG.toString())
					.setPreferencesValue(radioButton.getValue() != null ? "true" : "false");
		}
		choosenRadio = radioButton.getValue();

		if (pref.get(pathSiteHopeLimitField.getLabel()) != null)
			pref.get(pathSiteHopeLimitField.getLabel().toString())
					.setPreferencesValue(pathSiteHopeLimitField.getValue().toString());

		if (pref.get(nodeHopeLimitField.getLabel()) != null)
			pref.get(nodeHopeLimitField.getLabel()).setPreferencesValue(nodeHopeLimitField.getValue().toString());

		if (pref.get(PreferencesType.CreateDfdOnSiteCreate.toString()) != null)
			pref.get(PreferencesType.CreateDfdOnSiteCreate.toString())
					.setPreferencesValue(createDDFAutoPreferencesCheckbox.getValue() + "");

		if (pref.get(PreferencesType.SystemTimeout.toString()) != null)
			pref.get(PreferencesType.SystemTimeout.toString())
					.setPreferencesValue(timeoutDurationField.getValue() + "");

		if (pref.get(PreferencesType.SystemTimeoutUnit.toString()) != null)
			pref.get(PreferencesType.SystemTimeoutUnit.toString()).setPreferencesValue(unitCombo.getValue() + "");

		if (pref.get(PreferencesType.IpRangeExclusion.toString()) != null)
			pref.get(PreferencesType.IpRangeExclusion.toString()).setPreferencesValue(ipRangeExclusionField.getValue());

		if (pref.get(PreferencesType.PrivateIpRange.toString()) != null)
			pref.get(PreferencesType.PrivateIpRange.toString()).setPreferencesValue(privateIpRangeField.getValue());

		if (pref.get(PreferencesType.PublicIpMasks.toString()) != null)
			pref.get(PreferencesType.PublicIpMasks.toString()).setPreferencesValue(publicIpMasksField.getValue());

		if (pref.get(PreferencesType.PublicIncludedRange.toString()) != null)
			pref.get(PreferencesType.PublicIncludedRange.toString())
					.setPreferencesValue(publicIncludedRangeField.getValue());

		if (pref.get(applyVlanRulesCheckbox.getLabel()) != null)
			pref.get(applyVlanRulesCheckbox.getLabel())
					.setPreferencesValue(applyVlanRulesCheckbox.getValue() ? "true" : "false");

		if (pref.get(PreferencesType.IPEnableLinkCreationOnSubinterface.toString()) != null)
			pref.get(PreferencesType.IPEnableLinkCreationOnSubinterface.toString())
					.setPreferencesValue(createLinkForSubInterfaceCheckbox.getValue() ? "true" : "false");

		if (pref.get(PreferencesType.IPEnableLinkCreationOnLogicalinterface.toString()) != null)
			pref.get(PreferencesType.IPEnableLinkCreationOnLogicalinterface.toString())
					.setPreferencesValue(createLinkForLogicalInterfaceCheckbox.getValue() ? "true" : "false");

		if (pref.get(PreferencesType.MwToTransportBackup.toString()) != null)
			pref.get(PreferencesType.MwToTransportBackup.toString())
					.setPreferencesValue(mwToTransportBackupCheckbox.getValue() ? "true" : "false");

		if (pref.get(PreferencesType.AutoConfigureLinks.toString()) != null)
			pref.get(PreferencesType.AutoConfigureLinks.toString())
					.setPreferencesValue(autoConfigureLinkCheckbox.getValue() ? "true" : "false");

		if (pref.get(PreferencesType.ReferenceVersionName.toString()) != null)
			pref.get(PreferencesType.ReferenceVersionName.toString())
					.setPreferencesValue(referenceVersionNameField.getValue());

		if (pref.get(PreferencesType.MNC.toString()) != null)
			pref.get(PreferencesType.MNC.toString()).setPreferencesValue(mncField.getValue().toString());

		if (pref.get(PreferencesType.MCC.toString()) != null)
			pref.get(PreferencesType.MCC.toString()).setPreferencesValue(mccField.getValue().toString());

		if (pref.get(PreferencesType.ShapeLayer.toString()) != null)
			pref.get(PreferencesType.ShapeLayer.toString()).setPreferencesValue(shapeLayerField.getValue());

		if (pref.get(PreferencesType.ZoneAttribute.toString()) != null)
			pref.get(PreferencesType.ZoneAttribute.toString()).setPreferencesValue(cityField.getValue());

		if (pref.get(PreferencesType.AreaAttribute.toString()) != null)
			pref.get(PreferencesType.AreaAttribute.toString()).setPreferencesValue(wilayahField.getValue());

		if (pref.get(PreferencesType.SubscriberNumberFormat.toString()) != null)
			pref.get(PreferencesType.SubscriberNumberFormat.toString())
					.setPreferencesValue(subscriberNumberFormatField.getValue());

		if (pref.get(PreferencesType.SubscriberNumberValidationMessage.toString()) != null)
			pref.get(PreferencesType.SubscriberNumberValidationMessage.toString())
					.setPreferencesValue(subscriberNumberValidationMessageField.getValue());

		if (pref.get(PreferencesType.ContactNumberFormat.toString()) != null)
			pref.get(PreferencesType.ContactNumberFormat.toString())
					.setPreferencesValue(contactNumberFormatField.getValue());

		if (pref.get(PreferencesType.ContactNumberValidationMessage.toString()) != null)
			pref.get(PreferencesType.ContactNumberValidationMessage.toString())
					.setPreferencesValue(contactNumberValidationMessageField.getValue());

		if (pref.get(PreferencesType.SubscriberCustomerIdFormat.toString()) != null)
			pref.get(PreferencesType.SubscriberCustomerIdFormat.toString())
					.setPreferencesValue(subscribersCustomerIdFormatField.getValue());

		if (pref.get(PreferencesType.SubscriberCustomerIdValidationMessage.toString()) != null)
			pref.get(PreferencesType.SubscriberCustomerIdValidationMessage.toString())
					.setPreferencesValue(subscribersCustomerIdValidationMessageField.getValue());

		if (pref.get(PreferencesType.AutoCreateLogicalCabinet.toString()) != null)
			pref.get(PreferencesType.AutoCreateLogicalCabinet.toString())
					.setPreferencesValue(autoCreateLogicalCabinetCheckbox.getValue() ? "true" : "false");

		if (pref.get(PreferencesType.FnSync.toString()) != null)
			pref.get(PreferencesType.FnSync.toString()).setPreferencesValue(syncCheckbox.getValue() ? "true" : "false");

		if (zoneEntityLabelField.getValue() != null && !zoneEntityLabelField.getValue().isEmpty())
			pref.get(PreferencesType.zoneEntityLabel.toString()).setPreferencesValue(zoneEntityLabelField.getValue());
		else
			zoneEntityLabelField.setValue(pref.get(PreferencesType.zoneEntityLabel.toString()).getPreferencesValue());
	}
}
