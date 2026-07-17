package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.RoutingProtocolEnum;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.UnicastAttributesFamily;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family.BestRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.AccessListService;
import com.nettom.ace.ucmdb.domain.service.BGPRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.IpPrefixListService;
import com.nettom.ace.ucmdb.domain.service.IsisRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.OspfRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.UnicastAttributesFamilyService;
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
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.Binder.Binding;
import com.vaadin.flow.data.renderer.TextRenderer;
import com.vaadin.flow.server.StreamResource;

public class BGPFamilyUnicastForm implements HasLogger {

	private Pattern singleNumberPattern = Pattern.compile("^([0-9]+)?$");
	private String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");
	private Pattern Pattern_1_255 = Pattern.compile(
			"^([1-9][0-9]?|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\s+([1-9][0-9]?|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\s+([1-9][0-9]?|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");
	private static final String GENERAL_ATTRIBUTES = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.general-attributes");
	private static final String REFLECTOR_CLUSTER_ID = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.reflector.cluster-id");
	private static final String ACTIVE_ROUTE_ADVERTISE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.active-route-advertise");
	private static final String DEFAULT_ROUTE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn.default-route");
	private static final String AUTO_FRR = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.auto-frr");
	private static final String BEST_ROUTE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.best-route");
	private static final String NEXT_HOP_RECURSIVE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.nexthop-recursive-lookup");
	private static final String PREFERENCE = getTranslation("ucmdb.view.router.edit.routing-protocol.preference");
	private static final String NONE_PREFERENCE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.none");
	private static final String ROUTE_POLICY = getTranslation("ucmdb.view.router.edit.route-policy");
	private static final String EXTERNAL_INTERNAL_LOCAL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.external-internal-local");
	private static final String PREFERENCE_VALUE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.preference-value");
	private static final String DEFAULT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.default");
	private static final String LOCAL_PREFERENCE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.local-preference");
	private static final String DEFAULT_MED = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.default-med");
	private static final String FILTER_POLICY = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast.filter-policy");
	private static final String FILTER_POLICY_EXPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.filter-policy-export");
	private static final String FILTER_POLICY_EXPORT_PROTOCOL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.protocol");
	private static final String PROCESS = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.process");
	private static final String FILTER_POLICY_IMPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.filter-policy-import");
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
	private static final String EXTERNAL_PREF_VALUE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.external.preference.value.validation");
	private static final String ROUTE_PREF_VALUE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.policy.preference.value.validation");
	private static final String FILTER_POLICY_IMPORT_ACL_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.import.acl.not.found");
	private static final String FILTER_POLICY_IMPORT_IP_PREFIX_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.import.ip.prefix.not.found");
	private static final String FILTER_POLICY_EXPORT_ACL_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.export.acl.not.found");
	private static final String FILTER_POLICY_EXPORT_IP_PREFIX_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.filter.policy.export.ip.prefix.not.found");
	private static final String PROCESS_ID_RANGE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.process.id.range.validation");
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

	public static final String NONE_PREFERENCE_VALUE = "";
	public static final String ROUTE_POLICY_VALUE = getTranslation("ucmdb.view.router.edit.bgp.route.policy.value");
	public static final String EXTERNAL_INTERNAL_LOCAL_VALUE = getTranslation(
			"ucmdb.view.router.edit.bgp.external.internal.local.value");

	private static final long maxDefaultMedAndPreference = 4294967295l;
	private InvRouter invRouter;

	private FormLayout generalAttributesFormLayout;
	private FormLayout preferencesFormLayout;
	private FormLayout defaultsFormLayout;
	private FormLayout filtersPolicyFormLayout;
	private FormLayout generalAttributeAccordionFormLayout;
	private FormLayout preferenceAccordionFormLayout;
	private FormLayout defaultAccordionFormLayout;
	private FormLayout filterPolicyAccordionFormLayout;
	private VerticalLayout unicastLayout;
	private TextField reflectorClusterIdField, nxtHopRecursiveField, preferenceValueField, filterPolicyExportField,
			filterPolicyImportField;
	private NumberField defaultLocalPrefField, defaultMedField;
	private Checkbox activeRouteAdvertiseCheckBox, defaultRouteCheckBox, autoFrrCheckBox;
	private ComboBox<BestRoute> bestRouteComboBox;
	private ComboBox<RoutingProtocolEnum> filterPolicyExpProtocolComboBox;
	private IntegerField filterPolicyExpProcessField;
	private BgpUnicastPeerView bgpUnicastPeerView;
	private UnicastAttributesFamily unicastAttributesFamily;
	private Binder<UnicastAttributesFamily> unicastBinder;
	private RadioButtonGroup<String> preferenceRadioGroup;
	private String bgpId;
	private String versionId;
	private IpPrefixListService ipPrefixListService;
	private AccessListService accessListService;
	private BGPRoutingProtocolService bgpRoutingProtocolService;
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	private IsisRoutingProtocolService isisRoutingProtocolService;
	private UnicastAttributesFamilyService unicastAttributesFamilyService;
	private Binding<UnicastAttributesFamily, String> prefValueBinding;

	public BGPFamilyUnicastForm(InvRouter invRouter) {
		this.invRouter = invRouter;
		this.versionId = UcmdbConstantUtils.getSelectedVersionId();
		this.ipPrefixListService = UcmdbServiceProvider.getInstance().getIpPrefixListService();
		this.accessListService = UcmdbServiceProvider.getInstance().getAccessListService();
		this.bgpRoutingProtocolService = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService();
		this.ospfRoutingProtocolService = UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService();
		this.isisRoutingProtocolService = UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService();
		this.unicastAttributesFamilyService = UcmdbServiceProvider.getInstance().getUnicastAttributesFamilyService();

		BGPRoutingProtocol bgpRoutingProtocol = bgpRoutingProtocolService
				.findByNodeIdAndVersionId(this.invRouter.getId(), versionId);
		this.bgpId = null;
		this.unicastAttributesFamily = null;
		if (bgpRoutingProtocol != null) {
			unicastAttributesFamily = UcmdbServiceProvider.getInstance().getUnicastAttributesFamilyService()
					.findByBgpIdAndVersionId(bgpRoutingProtocol.getId(), versionId);
			bgpId = bgpRoutingProtocol.getId();
		}

		if (unicastAttributesFamily == null)
			unicastAttributesFamily = new UnicastAttributesFamily();

		bgpUnicastPeerView = new BgpUnicastPeerView(unicastAttributesFamily.getId());
		// getting route maps
		this.bgpUnicastPeerView.getEditForm().fillRouteMapCBox(UcmdbServiceProvider.getInstance().getRouteMapService()
				.getIdentifiersByVersionIdAndNodeId(versionId, invRouter.getId()));

		// getting vpns
		this.bgpUnicastPeerView.getEditForm().fillVpnCBox(UcmdbServiceProvider.getInstance().getVpnService()
				.getVpnNamesByVersionIdAndRouterIdAndTechnology(versionId, invRouter.getId(), CloudTechnology.L3VPN));

		// filling commands
		this.bgpUnicastPeerView.getEditForm().fillCommandCBox(VPNV4Family.getAcceptablePeerCommand());

		this.generalAttributesFormLayout = new FormLayout();
		this.generalAttributeAccordionFormLayout = new FormLayout();
		this.unicastLayout = new VerticalLayout();
		this.preferenceAccordionFormLayout = new FormLayout();
		this.preferencesFormLayout = new FormLayout();
		this.defaultAccordionFormLayout = new FormLayout();
		this.defaultsFormLayout = new FormLayout();
		this.filterPolicyAccordionFormLayout = new FormLayout();
		this.filtersPolicyFormLayout = new FormLayout();
		this.generalAttributesFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.generalAttributeAccordionFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.preferenceAccordionFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.preferencesFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.defaultAccordionFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.defaultsFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.filterPolicyAccordionFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.filtersPolicyFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));

		reflectorClusterIdField = new TextField();
		activeRouteAdvertiseCheckBox = new Checkbox(ACTIVE_ROUTE_ADVERTISE);
		defaultRouteCheckBox = new Checkbox(DEFAULT_ROUTE);
		autoFrrCheckBox = new Checkbox(AUTO_FRR);
		bestRouteComboBox = new ComboBox<>();
		bestRouteComboBox.setItems(BestRoute.values());
		nxtHopRecursiveField = new TextField();
		preferenceRadioGroup = new RadioButtonGroup<String>();
		preferenceRadioGroup.setItems(NONE_PREFERENCE_VALUE, ROUTE_POLICY_VALUE, EXTERNAL_INTERNAL_LOCAL_VALUE);
		preferenceRadioGroup.setRenderer(new TextRenderer<>(item -> {
			if (NONE_PREFERENCE_VALUE.equals(item)) {
				return NONE_PREFERENCE;
			} else if (ROUTE_POLICY_VALUE.equals(item)) {
				return ROUTE_POLICY;
			} else if (EXTERNAL_INTERNAL_LOCAL_VALUE.equals(item)) {
				return EXTERNAL_INTERNAL_LOCAL;
			}
			return item;
		}));
		preferenceValueField = new TextField();
		// adding value change listener to handle the field
		preferenceRadioGroup.addValueChangeListener(event -> handlePreferenceRadioGrp());
		preferenceRadioGroup.setValue(NONE_PREFERENCE_VALUE);
		defaultLocalPrefField = new NumberField();
		defaultLocalPrefField.setMin(0l);
		defaultLocalPrefField.setMax(maxDefaultMedAndPreference);
		defaultMedField = new NumberField();
		defaultMedField.setMin(0l);
		defaultMedField.setMax(maxDefaultMedAndPreference);
		filterPolicyExportField = new TextField();
		addNoSpacesBahaviour(filterPolicyExportField);
		filterPolicyExpProtocolComboBox = new ComboBox<>();
		filterPolicyExpProtocolComboBox.setItems(RoutingProtocolEnum.values());
		filterPolicyExpProtocolComboBox.addValueChangeListener(evenet -> handleExpProtocolCBoxChange());
		filterPolicyExpProtocolComboBox.setValue(null);
		filterPolicyExpProcessField = new IntegerField();
		filterPolicyExpProcessField.setMin(1);
		filterPolicyExpProcessField.setMax(65535);
		filterPolicyImportField = new TextField();
		addNoSpacesBahaviour(filterPolicyImportField);
		reflectorClusterIdField.setWidthFull();
		bestRouteComboBox.setWidthFull();
		nxtHopRecursiveField.setWidthFull();
		preferenceValueField.setWidthFull();
		defaultLocalPrefField.setWidthFull();
		defaultMedField.setWidthFull();
		filterPolicyExportField.setWidthFull();
		filterPolicyExpProtocolComboBox.setWidthFull();
		filterPolicyExpProcessField.setWidthFull();
		filterPolicyImportField.setWidthFull();

		generalAttributesFormLayout.getStyle().set("padding", "0");
		generalAttributesFormLayout.getStyle().set("margin", "0");
		preferenceAccordionFormLayout.getStyle().set("padding", "0");
		preferenceAccordionFormLayout.getStyle().set("margin", "0");
		defaultAccordionFormLayout.getStyle().set("padding", "0");
		defaultAccordionFormLayout.getStyle().set("margin", "0");
		filterPolicyAccordionFormLayout.getStyle().set("padding", "0");
		filterPolicyAccordionFormLayout.getStyle().set("margin", "0");

		unicastLayout.setPadding(false);
		unicastLayout.setSpacing(false);

		generalAttributesFormLayout.addFormItem(reflectorClusterIdField, REFLECTOR_CLUSTER_ID);
		addSpacer(generalAttributesFormLayout, 2);
		HorizontalLayout generalAttributesCheckBoxesLayout = new HorizontalLayout(activeRouteAdvertiseCheckBox,
				defaultRouteCheckBox, autoFrrCheckBox);
		generalAttributesCheckBoxesLayout.setSpacing(true);
		generalAttributesCheckBoxesLayout.setPadding(true);
		generalAttributesCheckBoxesLayout.getStyle().set("padding-left", "0");
		generalAttributesFormLayout.add(generalAttributesCheckBoxesLayout);
		addSpacer(generalAttributesFormLayout, 2);
		generalAttributesFormLayout.addFormItem(bestRouteComboBox, BEST_ROUTE);
		generalAttributesFormLayout.addFormItem(nxtHopRecursiveField, NEXT_HOP_RECURSIVE);

		preferencesFormLayout.add(preferenceRadioGroup);
		addSpacer(preferencesFormLayout, 2);
		preferencesFormLayout.addFormItem(preferenceValueField, PREFERENCE_VALUE);

		defaultsFormLayout.addFormItem(defaultLocalPrefField, LOCAL_PREFERENCE);
		addSpacer(defaultsFormLayout, 2);
		defaultsFormLayout.addFormItem(defaultMedField, DEFAULT_MED);

		filtersPolicyFormLayout.addFormItem(filterPolicyExportField, FILTER_POLICY_EXPORT);
		filtersPolicyFormLayout.addFormItem(filterPolicyExpProtocolComboBox, FILTER_POLICY_EXPORT_PROTOCOL);
		filtersPolicyFormLayout.addFormItem(filterPolicyExpProcessField, PROCESS);
		addSpacer(filtersPolicyFormLayout, 1);
		filtersPolicyFormLayout.addFormItem(filterPolicyImportField, FILTER_POLICY_IMPORT);

		generalAttributeAccordionFormLayout.add(createAccordion(GENERAL_ATTRIBUTES, generalAttributesFormLayout));
		preferenceAccordionFormLayout.add(createAccordion(PREFERENCE, preferencesFormLayout));
		defaultAccordionFormLayout.add(createAccordion(DEFAULT, defaultsFormLayout));
		filterPolicyAccordionFormLayout.add(createAccordion(FILTER_POLICY, filtersPolicyFormLayout));

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
		
		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		bgpSaveButton.addClickListener(event -> {
			saveUnicastAttributesFamily();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		this.unicastLayout.add(actionsLayout, generalAttributeAccordionFormLayout, preferenceAccordionFormLayout,
				defaultAccordionFormLayout, filterPolicyAccordionFormLayout,
				createAccordion(PEERS, bgpUnicastPeerView));
		configureBinder();
		unicastBinder.setBean(unicastAttributesFamily);
	}

	private void configureBinder() {
		unicastBinder = new Binder<UnicastAttributesFamily>();
		// cluster id
		unicastBinder.forField(reflectorClusterIdField).withNullRepresentation("").withValidator(
				value -> validateReflectorClusterId(),
				REFLECTOR_CLUSTER_ID_VALIDATION)
				.bind(UnicastAttributesFamily::getClusterId, UnicastAttributesFamily::setClusterId);

		// active route advertise
		unicastBinder.forField(activeRouteAdvertiseCheckBox).bind(UnicastAttributesFamily::getActiveRouteAdvertise,
				UnicastAttributesFamily::setActiveRouteAdvertise);

		// default Route
		unicastBinder.forField(defaultRouteCheckBox).bind(UnicastAttributesFamily::getDefaultRoute,
				UnicastAttributesFamily::setDefaultRoute);

		// auto frr
		unicastBinder.forField(autoFrrCheckBox).bind(UnicastAttributesFamily::getAutoFrr,
				UnicastAttributesFamily::setAutoFrr);

		// best route
		unicastBinder.forField(bestRouteComboBox).bind(UnicastAttributesFamily::getBestRouteAlgorithm,
				UnicastAttributesFamily::setBestRouteAlgorithm);

		// nxt hop recursive
		unicastBinder.forField(nxtHopRecursiveField).withNullRepresentation("")
				.withValidator(val -> validateNxtHopRecursiveLookup(),
						NEXT_HOP_LOOKUP_VALIDATION)
				.bind(UnicastAttributesFamily::getNexthopRecursive, UnicastAttributesFamily::setNexthopRecursive);

		// preference
		unicastBinder.forField(preferenceRadioGroup).bind(UnicastAttributesFamily::getPreferenceType,
				UnicastAttributesFamily::setPreferenceType);

		// preference Value
		unicastBinder.forField(preferenceValueField).withNullRepresentation("")
				.bind(UnicastAttributesFamily::getPreference, UnicastAttributesFamily::setPreference);

		// default local Preference
		unicastBinder.forField(defaultLocalPrefField)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.doubleValue() : null)
				.withValidator(val -> val == null || (val >= 0 && val <= maxDefaultMedAndPreference),
						DEFAULT_LOCAL_PREFERENCE_VALIDATION + maxDefaultMedAndPreference)
				.bind(UnicastAttributesFamily::getDefaultLocalPreference,
						UnicastAttributesFamily::setDefaultLocalPreference);

		// default med
		unicastBinder.forField(defaultMedField)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.doubleValue() : null)
				.withValidator(val -> val == null || (val >= 0 && val <= maxDefaultMedAndPreference),
						DEFAULT_MED_VALIDATION + maxDefaultMedAndPreference)
				.bind(UnicastAttributesFamily::getDefaultMed, UnicastAttributesFamily::setDefaultMed);

		// the filterPolicyExport is split into 3 values with a separator between them
		unicastBinder.forField(filterPolicyExportField).withNullRepresentation("")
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

		unicastBinder.forField(filterPolicyExpProtocolComboBox).bind(vpnv4Family -> {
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

		unicastBinder.forField(filterPolicyExpProcessField)
				.withValidator(
						val -> (val == null && !filterPolicyExpProcessField.isEnabled()) || (val >= 1 && val <= 65535),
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

		// filter policy import
		unicastBinder.forField(filterPolicyImportField).withNullRepresentation("")
				.withValidator(value -> validateFilterPolicy(value), FILTER_POLICY_IMPORT_VALIDATION)
				.bind(UnicastAttributesFamily::getFilterPolicyImport, UnicastAttributesFamily::setFilterPolicyImport);
	}

	public VerticalLayout getUnicastLayout() {
		return unicastLayout;
	}

	private Accordion createAccordion(String title, Component... contents) {
		Accordion accordion = new Accordion();
		accordion.setWidthFull();
		for (Component content : contents) {
			((HasSize) content).setWidthFull();
		}
		VerticalLayout contentLayout = new VerticalLayout(contents);
		contentLayout.setPadding(false);
		contentLayout.setMargin(false);
		contentLayout.setSpacing(false);
		contentLayout.setWidthFull();

		accordion.add(title, contentLayout);
//		accordion.close();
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

	private boolean validateNxtHopRecursiveLookup() {
		if (nxtHopRecursiveField.getValue() != null && !nxtHopRecursiveField.getValue().isEmpty()) {
			if (nxtHopRecursiveField.getValue().contains(" "))
				return false;
			return true;
		} else
			return true;
	}

	private void addNoSpacesBahaviour(TextField textField) {
		if (textField == null)
			return;

		textField.addValueChangeListener(e -> {
			if (e.getValue() != null) {
				textField.setValue(e.getValue().replaceAll("\\s", ""));
			}
		});

	}

	private void addSpacer(FormLayout formLayout, int colspan) {
		Label spacer = new Label();
		spacer.setWidthFull();
		;
		spacer.getElement().setAttribute("aria-hidden", "true");

		formLayout.add(spacer);
		formLayout.setColspan(spacer, colspan);
	}

	private void handlePreferenceRadioGrp() {
		// Remove old binding
		if (prefValueBinding != null) {
			unicastBinder.removeBinding(prefValueBinding);
			prefValueBinding = null;
		}

		String value = preferenceRadioGroup.getValue();
		String fieldValue = preferenceValueField.getValue();
		preferenceValueField.setEnabled(true);
		// check the chosen pref to bind and apply validation
		// route policy validation
		if (value.equals(ROUTE_POLICY_VALUE)) {
			prefValueBinding = unicastBinder.forField(preferenceValueField).withNullRepresentation("").asRequired()
					.withValidator(val -> validateRoutePolicyValue(val), ROUTE_PREF_VALUE_VALIDATION)
					.bind(UnicastAttributesFamily::getPreference, UnicastAttributesFamily::setPreference);
		}
		// External Internal Local validation
		else if (value.equals(EXTERNAL_INTERNAL_LOCAL_VALUE)) {
			prefValueBinding = unicastBinder.forField(preferenceValueField).withNullRepresentation("").asRequired()
					.withValidator(val -> validateExternalInternalLocalValue(val), EXTERNAL_PREF_VALUE_VALIDATION)
					.bind(UnicastAttributesFamily::getPreference, UnicastAttributesFamily::setPreference);
		} else {
			preferenceValueField.setEnabled(false);
			preferenceValueField.setValue("");
		}

		if (fieldValue != null && preferenceValueField.isEnabled())
			preferenceValueField.setValue(fieldValue);

	}

	private boolean validateRoutePolicyValue(String value) {
		if (value == null || value.isEmpty())
			return false;

		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(value);
		if (matcher.find())
			return false;
		if (value.length() > 40)
			return false;
		return true;
	}

	private boolean validateExternalInternalLocalValue(String value) {
		return Pattern_1_255.matcher(value).matches();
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

	private boolean validateFilterPolicy(String value) {
		if (value == null || value.isEmpty()) {
			return true;
		}

		value = value.toLowerCase();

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
	private void saveUnicastAttributesFamily() {
		try {
			if (bgpId == null) {
				throw new UcmdbException(BGP_NEEDED);
			}
			if (unicastBinder.validate().isOk()) {
				UnicastAttributesFamily bean = unicastBinder.getBean();
				bean.setBgpId(bgpId);
				bean.setVersionId(versionId);
				// Import check
				boolean importAclExists = true, importIpPrefixExists = true;

				String importPolicy = bean.getFilterPolicyImport();
				if (importPolicy != null && !importPolicy.isEmpty()) {
					if (importPolicy.startsWith(IP_PREFIX)) {
						importIpPrefixExists = ipPrefixListService.checkIfNameExists(importPolicy, versionId);
					} else {
						importAclExists = accessListService.checkIfIdentifierExists(importPolicy, versionId);
					}
				}

				// export check
				boolean exportAclExists = true, exportIpPrefixExists = true;
				String exportPolicy = bean.getFilterPolicyExport();
				if (exportPolicy != null && !exportPolicy.isEmpty()) {
					if (exportPolicy.startsWith(IP_PREFIX)) {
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
					DialogUtils.createConfirmationDialog(CONFIRM_TITLE, missing.toString() + CONTINUE_SAVING, s -> {
						unicastAttributesFamilyService.saveUnicastAttributesFamily(bean);
						NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
								3000);
					});

				} else {
					unicastAttributesFamilyService.saveUnicastAttributesFamily(bean);
					NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
							3000);
				}
			}
		} catch (Exception ex) {
			getLogger().error("Error while Saving BGP unicast attributes family: ", ex);
			NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
		}
	}
}
