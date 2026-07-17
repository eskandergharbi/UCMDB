package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.RoutingProtocolEnum;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family.BestRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.AccessListService;
import com.nettom.ace.ucmdb.domain.service.BGPRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.IpPrefixListService;
import com.nettom.ace.ucmdb.domain.service.IsisRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.OspfRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.VpnV4FamilyService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.server.StreamResource;

public class BGPFamilyVPNv4Form implements HasLogger {

	private static final Long maxDefaultMedAndPreference = 4294967295l;
	private Pattern nxtHopRecursivePattern = Pattern.compile("^([a-zA-Z0-9]{1,40}) (0?[0-9]{1,2}|100)$");
	private Pattern singleNumberPattern = Pattern.compile("^([0-9]+)?$");
	private String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");
	private static final String REFLECTOR_CLUSTER_ID = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.reflector.cluster-id");
	private static final String POLICY_VPN_TARGET = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.policy-vpn-target");
	private static final String RR_FILTER_NUMBER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.rr-filter");
	private static final String EXTCOMM_FILTER_NUMBER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.extcomm-filter-number");
	private static final String EXTCOMM_FILTER_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.extcomm-filter-name");
	private static final String AUTO_FRR = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.auto-frr");
	private static final String BEST_ROUTE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.best-route");
	private static final String DEFAULT_LOCAL_PREF = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.default-local-pref");
	private static final String DEFAULT_MED = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.default-med");
	private static final String FILTER_POLICY_IMPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.filter-policy-import");
	private static final String FILTER_POLICY_EXPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.filter-policy-export");
	private static final String PROTOCOL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.protocol");
	private static final String PROCESS = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.process");
	private static final String NEXTHOP = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.nexthop-recursive-lookup");
	private static final String PEERS = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.peers");

	// validation
	private static final String BGP_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.needed");
	private static final String CONFIRM_TITLE = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.confirm.title");
	private static final String CONTINUE_SAVING = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.confirm.continue.saving");
	private static final String ISIS_PORCESS_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.process.isis.not.found");
	private static final String OSPF_PORCESS_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.process.ospf.not.found");
	private static final String IP_PREFIX = getTranslation("ucmdb.view.router.edit.ip.prefix");
	private static final String FILTER_POLICY_IMPORT_ACL_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.import.acl.not.found");
	private static final String FILTER_POLICY_IMPORT_IP_PREFIX_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.import.ip.prefix.not.found");
	private static final String FILTER_POLICY_EXPORT_ACL_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.export.acl.not.found");
	private static final String FILTER_POLICY_EXPORT_IP_PREFIX_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.export.ip.prefix.not.found");
	private static final String PROCESS_ID_RANGE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.process.needed");
	private static final String FILTER_POLICY_IMPORT_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.import.validation");
	private static final String FILTER_POLICY_EXPORT_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.export.validation");
	private static final String DEFAULT_MED_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.default.med.range.validation");
	private static final String DEFAULT_LOCAL_PREFERENCE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.default.local.preference.range.validation");
	private static final String NEXT_HOP_LOOKUP_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.next.hop.lookup.validation");
	private static final String REFLECTOR_CLUSTER_ID_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.reflector.cluster.id.range.validation");
	private static final String EXTCOMM_FILTER_NAME_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.extcomm.filter.name.format.validation");
	

	private InvRouter invRouter;
	private TextField reflectorClusterIdField, nextHopRecursiveField;
	private FormLayout globalAttributeFormLayout;
	private VerticalLayout bgpFamilyVpnV4Layout;
	private H2 titleGlobalAttribute;
	private Checkbox policyVpnTargetCheckBox, autoFrrCheckBox;
	private RadioButtonGroup<String> rrFilterRadioGroup;
	private IntegerField extcommFilterNumberField, filterPolicyExpProcessField;
	private TextField extcommFilterNameField;
	private ComboBox<BestRoute> bestRouteComboBox;
	private ComboBox<RoutingProtocolEnum> filterPolicyExpProtocolComboBox;
	private NumberField defaultLocalPrefField;
	private NumberField defaultMedField;
	private TextField filterPolicyImportField, filterPolicyExportField;

	private BGPRoutingProtocolService bgpRoutingProtocolService;
	private String versionId;
	private BGPPeerView bgpPeerView;
	private VPNV4Family vpnV4Family;
	private Binder<VPNV4Family> binder;
	private VpnV4FamilyService vpnV4FamilyService;
	private IpPrefixListService ipPrefixListService;
	private AccessListService accessListService;
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	private IsisRoutingProtocolService isisRoutingProtocolService;
	private String bgpId;

	public BGPFamilyVPNv4Form(InvRouter invRouter) {
		this.invRouter = invRouter;
		this.versionId = UcmdbConstantUtils.getSelectedVersionId();
		this.ipPrefixListService = UcmdbServiceProvider.getInstance().getIpPrefixListService();
		this.accessListService = UcmdbServiceProvider.getInstance().getAccessListService();
		this.bgpRoutingProtocolService = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService();
		ospfRoutingProtocolService = UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService();
		isisRoutingProtocolService = UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService();

		BGPRoutingProtocol bgpRoutingProtocol = bgpRoutingProtocolService
				.findByNodeIdAndVersionId(this.invRouter.getId(), versionId);
		if (bgpRoutingProtocol == null)
			bgpRoutingProtocol = new BGPRoutingProtocol();

		bgpId = bgpRoutingProtocol.getId();
		vpnV4FamilyService = UcmdbServiceProvider.getInstance().getVpnV4FamilyService();
		vpnV4Family = vpnV4FamilyService.findByBgpIdAndVersionId(bgpId, versionId);

		if (vpnV4Family == null) {
			vpnV4Family = new VPNV4Family();
		}

		this.bgpPeerView = new BGPPeerView(bgpId, vpnV4Family.getId());

		// getting route maps
		this.bgpPeerView.getEditForm().fillRouteMapCBox(UcmdbServiceProvider.getInstance().getRouteMapService()
				.getIdentifiersByVersionIdAndNodeId(versionId, invRouter.getId()));

		// getting vpns
		this.bgpPeerView.getEditForm().fillVpnCBox(UcmdbServiceProvider.getInstance().getVpnService()
				.getVpnNamesByVersionIdAndRouterIdAndTechnology(versionId, invRouter.getId(), CloudTechnology.L3VPN));

		// filling commands
		this.bgpPeerView.getEditForm().fillCommandCBox(VPNV4Family.getAcceptablePeerCommand());

		this.globalAttributeFormLayout = new FormLayout();
		this.bgpFamilyVpnV4Layout = new VerticalLayout();

		bgpFamilyVpnV4Layout.setPadding(false);
		bgpFamilyVpnV4Layout.setSpacing(false);

		titleGlobalAttribute = new H2();
		reflectorClusterIdField = new TextField();
		policyVpnTargetCheckBox = new Checkbox();
		rrFilterRadioGroup = new RadioButtonGroup<String>();
		rrFilterRadioGroup.setItems(EXTCOMM_FILTER_NUMBER, EXTCOMM_FILTER_NAME);
		extcommFilterNumberField = new IntegerField(EXTCOMM_FILTER_NUMBER);
		extcommFilterNumberField.setMax(maxDefaultMedAndPreference.intValue());
		extcommFilterNameField = new TextField(EXTCOMM_FILTER_NAME);
		rrFilterRadioGroup.addValueChangeListener(event -> handleRRFilterRadioGroupChange());
		rrFilterRadioGroup.setValue(EXTCOMM_FILTER_NAME);
		autoFrrCheckBox = new Checkbox();
		bestRouteComboBox = new ComboBox<>();
		bestRouteComboBox.setItems(BestRoute.values());
		defaultLocalPrefField = new NumberField();
		defaultMedField = new NumberField();
		filterPolicyImportField = new TextField();
		filterPolicyExportField = new TextField();
		filterPolicyExpProtocolComboBox = new ComboBox<>();
		filterPolicyExpProtocolComboBox.setItems(RoutingProtocolEnum.values());
		filterPolicyExpProcessField = new IntegerField();
		filterPolicyExpProtocolComboBox.addValueChangeListener(event -> handleExpProtocolCBoxChange());
		nextHopRecursiveField = new TextField();

		titleGlobalAttribute.setWidthFull();
		reflectorClusterIdField.setWidthFull();
		extcommFilterNumberField.setWidthFull();
		extcommFilterNameField.setWidthFull();
		bestRouteComboBox.setWidthFull();
		bestRouteComboBox.setItems(BestRoute.values());
		defaultMedField.setWidthFull();
		filterPolicyImportField.setWidthFull();
		filterPolicyExpProtocolComboBox.setWidthFull();
		filterPolicyExpProcessField.setWidthFull();
		nextHopRecursiveField.setWidthFull();
		defaultLocalPrefField.setWidthFull();
		filterPolicyExportField.setWidthFull();

		VerticalLayout rrFilterLayout = new VerticalLayout();
		rrFilterLayout.setSpacing(false);
		rrFilterLayout.setMargin(false);
		rrFilterLayout.setPadding(false);
		rrFilterLayout.add(extcommFilterNumberField, extcommFilterNameField);

		this.globalAttributeFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));

		globalAttributeFormLayout.addFormItem(reflectorClusterIdField, REFLECTOR_CLUSTER_ID);
		globalAttributeFormLayout.addFormItem(policyVpnTargetCheckBox, POLICY_VPN_TARGET);
		globalAttributeFormLayout.setColspan(policyVpnTargetCheckBox, 2);

		globalAttributeFormLayout.addFormItem(rrFilterRadioGroup, RR_FILTER_NUMBER);
		globalAttributeFormLayout.setColspan(rrFilterRadioGroup, 2);
		globalAttributeFormLayout.add(rrFilterLayout);

		globalAttributeFormLayout.addFormItem(autoFrrCheckBox, AUTO_FRR);
		globalAttributeFormLayout.addFormItem(bestRouteComboBox, BEST_ROUTE);
		globalAttributeFormLayout.addFormItem(defaultLocalPrefField, DEFAULT_LOCAL_PREF);
		globalAttributeFormLayout.addFormItem(defaultMedField, DEFAULT_MED);
		globalAttributeFormLayout.addFormItem(filterPolicyImportField, FILTER_POLICY_IMPORT);
		globalAttributeFormLayout.addFormItem(filterPolicyExportField, FILTER_POLICY_EXPORT);
		globalAttributeFormLayout.addFormItem(filterPolicyExpProtocolComboBox, PROTOCOL);
		globalAttributeFormLayout.addFormItem(filterPolicyExpProcessField, PROCESS);
		globalAttributeFormLayout.addFormItem(nextHopRecursiveField, NEXTHOP);

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
		
		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		bgpSaveButton.addClickListener(event -> {
			saveVPNV4Family();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		bgpFamilyVpnV4Layout.setPadding(false);
		bgpFamilyVpnV4Layout.setSpacing(false);
		bgpFamilyVpnV4Layout.setMargin(false);

		this.bgpFamilyVpnV4Layout.add(actionsLayout, globalAttributeFormLayout, createAccordion(PEERS, bgpPeerView));

		configureBinder();
		binder.setBean(vpnV4Family);

		// Determine which RR filter is currently set in the bean
		if (vpnV4Family.getRrFilter() != null) {
			try {
				Integer.parseInt(vpnV4Family.getRrFilter());
				rrFilterRadioGroup.setValue(EXTCOMM_FILTER_NUMBER);
			} catch (NumberFormatException e) {
				rrFilterRadioGroup.setValue(EXTCOMM_FILTER_NAME);
			}
		} else {
			rrFilterRadioGroup.setValue(EXTCOMM_FILTER_NAME); // default fallback
		}
	}

	private void configureBinder() {
		binder = new Binder<VPNV4Family>();

		binder.forField(reflectorClusterIdField).withNullRepresentation("")
				.withValidator(value -> validateReflectorClusterId(), REFLECTOR_CLUSTER_ID_VALIDATION)
				.bind(VPNV4Family::getClusterId, VPNV4Family::setClusterId);
		binder.forField(policyVpnTargetCheckBox).bind(VPNV4Family::getVpnTarget, VPNV4Family::setVpnTarget);

		binder.forField(extcommFilterNameField).withNullRepresentation("")
				.withValidator(value -> validateStringWithoutSpaces(value, 51),
						EXTCOMM_FILTER_NAME_VALIDATION)
				.bind(VPNV4Family::getRrFilter, (bean, value) -> {
					if (EXTCOMM_FILTER_NAME.equals(rrFilterRadioGroup.getValue())) {
						bean.setRrFilter(value.trim());
					}
				});

		binder.forField(extcommFilterNumberField)
				.withConverter(value -> value != null ? String.valueOf(value) : null, value -> {
					try {
						return value != null ? Integer.parseInt(value) : null;
					} catch (NumberFormatException e) {
						return null;
					}
				}).bind(VPNV4Family::getRrFilter, (bean, value) -> {
					if (EXTCOMM_FILTER_NUMBER.equals(rrFilterRadioGroup.getValue())) {
						bean.setRrFilter(value);
					}
				});

		binder.forField(autoFrrCheckBox).bind(VPNV4Family::getAutFrr, VPNV4Family::setAutFrr);
		binder.forField(bestRouteComboBox).bind(VPNV4Family::getBestRoute, VPNV4Family::setBestRoute);
		binder.forField(defaultLocalPrefField)
				.withValidator(value -> value == null || (value >= 0 && value <= maxDefaultMedAndPreference),
						DEFAULT_LOCAL_PREFERENCE_VALIDATION)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.doubleValue() : null)
				.bind(VPNV4Family::getDefaultLocalPreference, VPNV4Family::setDefaultLocalPreference);
		binder.forField(defaultMedField)
				.withValidator(value -> value == null || (value >= 1 && value <= 4294967295l),
						DEFAULT_MED_VALIDATION)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.doubleValue() : null)
				.bind(VPNV4Family::getDefaultMed, VPNV4Family::setDefaultMed);
		binder.forField(filterPolicyImportField)
				.withValidator(value -> validateFilterPolicy(value), FILTER_POLICY_IMPORT_VALIDATION)
				.withNullRepresentation("")
				.bind(VPNV4Family::getFilterPolicyImport, VPNV4Family::setFilterPolicyImport);

		// the filterPolicyExport is split into 3 values with a separator between them
		binder.forField(filterPolicyExportField).withNullRepresentation("")
				.withValidator(value -> validateFilterPolicy(value), FILTER_POLICY_EXPORT_VALIDATION)
				.bind(vpnv4Family -> {
					String filterPolicy = vpnv4Family.getFilterPolicyExport();
					if (filterPolicy == null)
						return "";
					String[] parts = filterPolicy.split("\\" + BGPRoutingProtocol.FIELDSEPARATOR);
					return parts.length > 0 ? parts[0] : "";
				}, (vpnv4Family, value) -> {
					String newValue = concatenateFilterPolicyExport(value, filterPolicyExpProtocolComboBox.getValue(),
							filterPolicyExpProcessField.getValue());
					vpnv4Family.setFilterPolicyExport(newValue);
				});

		binder.forField(filterPolicyExpProtocolComboBox).bind(vpnv4Family -> {
			String filterPolicy = vpnv4Family.getFilterPolicyExport();
			if (filterPolicy == null)
				return null;
			String[] parts = filterPolicy.split("\\" + BGPRoutingProtocol.FIELDSEPARATOR);
			if (parts.length > 1) {
				try {
					return RoutingProtocolEnum.valueOf(parts[1]);
				} catch (IllegalArgumentException e) {
					return null;
				}
			}
			return null;
		}, (vpnv4Family, value) -> {
			String newValue = concatenateFilterPolicyExport(filterPolicyExportField.getValue(), value,
					filterPolicyExpProcessField.getValue());
			vpnv4Family.setFilterPolicyExport(newValue);
		});

		binder.forField(filterPolicyExpProcessField)
				.withValidator(value -> !filterPolicyExpProcessField.isEnabled() || value != null,
						PROCESS_ID_RANGE_VALIDATION)
				.bind(vpnv4Family -> {
					String filterPolicy = vpnv4Family.getFilterPolicyExport();
					if (filterPolicy == null)
						return null;
					String[] parts = filterPolicy.split("\\" + BGPRoutingProtocol.FIELDSEPARATOR);
					return parts.length > 2 ? Integer.parseInt(parts[2]) : null;
				}, (vpnv4Family, value) -> {
					String newValue = concatenateFilterPolicyExport(filterPolicyExportField.getValue(),
							filterPolicyExpProtocolComboBox.getValue(), value);
					vpnv4Family.setFilterPolicyExport(newValue);
				});

		binder.forField(nextHopRecursiveField).withNullRepresentation("")
				.withValidator(value -> validateNxtHopRecursiveLookup(),
						NEXT_HOP_LOOKUP_VALIDATION)
				.bind(VPNV4Family::getNextHopRecursiveLookup, VPNV4Family::setNextHopRecursiveLookup);
	}

	private Accordion createAccordion(String title, Component... contents) {
		Accordion accordion = new Accordion();
		accordion.setWidthFull();
		for (Component content : contents) {
			((HasSize) content).setWidthFull();
		}
		VerticalLayout contentLayout = new VerticalLayout(contents);
		contentLayout.setWidthFull();

		accordion.add(title, contentLayout);
		return accordion;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private HorizontalLayout buildToolbarLayout() {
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

	public VerticalLayout getBgpFamilyVpnV4Layout() {
		return bgpFamilyVpnV4Layout;
	}

	private String concatenateFilterPolicyExport(String field, RoutingProtocolEnum protocol, Integer processId) {
		String result = "";

		if (field != null && !field.isEmpty())
			result = field;

		if (protocol != null) {
			if (!result.isEmpty())
				result += BGPRoutingProtocol.FIELDSEPARATOR;
			result += protocol.name();
		}

		if (processId != null) {
			if (!result.isEmpty())
				result += BGPRoutingProtocol.FIELDSEPARATOR;
			result += processId;
		}

		return result;
	}

	private void handleRRFilterRadioGroupChange() {
		String value = rrFilterRadioGroup.getValue();
		if (value.equals(EXTCOMM_FILTER_NUMBER)) {
			extcommFilterNumberField.setEnabled(true);
			extcommFilterNameField.setEnabled(false);
			extcommFilterNameField.setValue("");
		} else if (value.equals(EXTCOMM_FILTER_NAME)) {
			extcommFilterNumberField.setEnabled(false);
			extcommFilterNumberField.setEnabled(false);
			extcommFilterNameField.setEnabled(true);
		}
	}

	private boolean validateNxtHopRecursiveLookup() {
		if (nextHopRecursiveField.getValue() == null || !nextHopRecursiveField.getValue().isEmpty())
			return true;

		Matcher matcher = nxtHopRecursivePattern.matcher(nextHopRecursiveField.getValue().trim());
		if (matcher.matches())
			return true;
		return true;
	}

	private boolean validateReflectorClusterId() {
		if (reflectorClusterIdField.getValue() == null || reflectorClusterIdField.getValue().isEmpty())
			return true;

		Matcher matcher = singleNumberPattern.matcher(reflectorClusterIdField.getValue());
		if (matcher.matches()) {
			try {
				Long id = Long.parseLong(reflectorClusterIdField.getValue());
				if (id >= 1 && id <= 4294967295l)
					return true;
			} catch (NumberFormatException e) {
			}

			matcher = ipPattern.matcher(reflectorClusterIdField.getValue());
			if (matcher.matches())
				return true;
		}
		return false;
	}

	private boolean validateStringWithoutSpaces(String value, int length) {
		if (value == null || value.trim().isEmpty())
			return true;
		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(value);
		if (matcher.find())
			return false;
		if (value.length() > length)
			return false;
		return true;
	}

	private void handleExpProtocolCBoxChange() {
		RoutingProtocolEnum protocol = filterPolicyExpProtocolComboBox.getValue();
		Integer prevValue = filterPolicyExpProcessField.getValue();

		if (protocol == RoutingProtocolEnum.OSPF) {
			filterPolicyExpProcessField.setEnabled(true);
			filterPolicyExpProcessField.setValue(prevValue);
		} else if (protocol == RoutingProtocolEnum.ISIS) {
			filterPolicyExpProcessField.setEnabled(true);
			filterPolicyExpProcessField.setValue(prevValue);
		} else if (protocol == RoutingProtocolEnum.RIP) {
			filterPolicyExpProcessField.setEnabled(true);
			filterPolicyExpProcessField.setValue(prevValue);
		} else {
			filterPolicyExpProcessField.setEnabled(false);
			filterPolicyExpProcessField.setValue(null);
		}
	}

	private boolean validateFilterPolicy(String value) {
		if (value == null || value.isEmpty()) {
			return true;
		}

		value = value.trim().toLowerCase();

		if (value.startsWith(IP_PREFIX)) {
			String prefix = value.substring(IP_PREFIX.length());

			// Validate length and spaces
			return validateStringWithoutSpaces(prefix, 169);

		} else {
			String acl = value;

			// Check if numeric
			if (!singleNumberPattern.matcher(acl).matches()) {
				// Validate length and spaces
				return validateStringWithoutSpaces(acl, 32);
			}
		}

		return true;
	}

	// function to handle saving of the vpnv4 family
	// if it doesn't have a BGP routing protocol related to it
	// a one should be created first in config
	private void saveVPNV4Family() {
		try {
			if (bgpId == null) {
				throw new UcmdbException(BGP_NEEDED);
			}
			if (binder.validate().isOk()) {
				VPNV4Family bean = binder.getBean();
				bean.setBgpId(bgpId);
				bean.setVersionId(versionId);
				// Import check
				boolean importAclExists = true, importIpPrefixExists = true;

				String importPolicy = bean.getFilterPolicyImport();
				if (importPolicy != null && !importPolicy.isEmpty()) {
					if (importPolicy.contains(IP_PREFIX)) {
						importIpPrefixExists = ipPrefixListService.checkIfNameExists(importPolicy, versionId);
					} else {
						importAclExists = accessListService.checkIfIdentifierExists(importPolicy, versionId);
					}
				}

				// export check
				boolean exportAclExists = true, exportIpPrefixExists = true;
				String exportPolicy = bean.getFilterPolicyExport();
				if (exportPolicy != null && !exportPolicy.isEmpty()) {
					if (exportPolicy.contains(IP_PREFIX)) {
						exportIpPrefixExists = ipPrefixListService.checkIfNameExists(exportPolicy, versionId);
					} else {
						exportAclExists = accessListService.checkIfIdentifierExists(exportPolicy, versionId);
					}
				}

				// processId Check
				RoutingProtocolEnum protocol = filterPolicyExpProtocolComboBox.getValue();
				Integer processId = filterPolicyExpProcessField.getValue();
				Boolean isisProcessExists = true, ospfProcessExists = true;
				// checking if the process id exists in OSPF or ISIS
				if (processId != null) {
					if (protocol == RoutingProtocolEnum.OSPF) {
						ospfProcessExists = ospfRoutingProtocolService.checkIfProcessIdExists(invRouter.getId(),
								versionId, processId);
					} else if (protocol == RoutingProtocolEnum.ISIS) {
						isisProcessExists = isisRoutingProtocolService.checkIfProcessIdExists(invRouter.getId(),
								versionId, processId);
					}
				}

				// collect missing items to display for the user
				StringBuilder missing = new StringBuilder();
				// import
				if (!importAclExists)
					missing.append(FILTER_POLICY_IMPORT_ACL_NOT_FOUND + "\n");
				else if (!importIpPrefixExists)
				missing.append(FILTER_POLICY_IMPORT_IP_PREFIX_NOT_FOUND + "\n");
				// export
				if (!exportAclExists)
					missing.append(FILTER_POLICY_EXPORT_ACL_NOT_FOUND + "\n");
				else if (!exportIpPrefixExists)
					missing.append(FILTER_POLICY_EXPORT_IP_PREFIX_NOT_FOUND + "\n");

				// process
				if (!ospfProcessExists)
					missing.append(OSPF_PORCESS_NOT_FOUND + "\n");
				else if (!isisProcessExists)
					missing.append(ISIS_PORCESS_NOT_FOUND + "\n");

				if (missing.length() > 0) {
					DialogUtils.createConfirmationDialog(CONFIRM_TITLE,
							missing.toString() + CONTINUE_SAVING, s -> {
								vpnV4FamilyService.saveVPNV4Family(bean);
								NotificationManager.autoCloseableSuccessNotification(
										"ace.ucmdb.saving.compeleted.successfully", 3000);
							});

				} else {
					vpnV4FamilyService.saveVPNV4Family(bean);
					NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
							3000);
				}
			}
		} catch (Exception ex) {
			getLogger().error("Error while Saving BGP VPN V4 Family: ", ex);
			NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
		}
	}
}
