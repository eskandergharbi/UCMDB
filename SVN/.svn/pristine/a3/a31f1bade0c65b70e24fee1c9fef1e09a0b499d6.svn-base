package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfNextHop;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol.DefaultRouteAdvLsa;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol.ImportRouteProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfNextHop;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.service.OspfRoutingProtocolService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.IpAddressField;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.OspfCommandGrid;
import com.nettom.ace.ucmdb.ui.utils.OspfEntriesGrid;
import com.nettom.ace.ucmdb.ui.utils.OspfNextHopeGrid;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.accordion.AccordionPanel;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.validator.IntegerRangeValidator;
import com.vaadin.flow.server.StreamResource;

public class OspfRoutingProtocolView extends GenericEntityCrudView<OspfRoutingProtocol, String> {

	private static final long serialVersionUID = 2346439778231849969L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.routing.protocol.static");
	private static final String NEW_ITEM = getTranslation("ucmdb.view.router.new.routing.protocol.static");

	private OspfRoutingProtocolService service;
	private String elementId;

	// ospf form
	private static final String PROCESS_ID = getTranslation("ucmdb.view.router.edit.routing-protocol.process-id");
	private static final String ASBR = getTranslation("ucmdb.view.router.edit.routing-protocol.asbr");
	private static final String VPN_VRF = getTranslation("ucmdb.view.router.edit.routing-protocol.vpn-vrf");
	private static final String ROUTER_ID = getTranslation("ucmdb.view.router.edit.routing-protocol.router-id");
	private static final String SILENT_INTERFACE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.silent-interface");
	private static final String OPAQUE_CAPABILITY = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.opaque-capability");
	private static final String LSA_ARRIVAL_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.lsa-arrival-interval");
	private static final String INTERVAL = getTranslation("ucmdb.view.router.edit.routing-protocol.interval");
	private static final String INTERVAL1 = getTranslation("ucmdb.view.router.routing-protocol.ospf.interval1");
	private static final String INTELLIGENT_TIMER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.intelligent-timer");
	private static final String MAX = getTranslation("ucmdb.view.router.edit.routing-protocol.max");
	private static final String START = getTranslation("ucmdb.view.router.edit.routing-protocol.start");
	private static final String HOLD = getTranslation("ucmdb.view.router.edit.routing-protocol.hold");
	private static final String BFD_ALL_INTERFACES = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bfd-all-interfaces");
	private static final String MIN_RX = getTranslation("ucmdb.view.router.edit.routing-protocol.min-rx-interval");
	private static final String MIN_TX = getTranslation("ucmdb.view.router.edit.routing-protocol.min-tx-interval");
	private static final String DETECT_MULTIPLER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.detect-multipler");
	private static final String FRR_BINDING = getTranslation("ucmdb.view.router.edit.routing-protocol.frr-binding");
	private static final String DEFAULT_ROUTE_ADVERTISE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.default-route-advertise");
	private static final String LSA_ADVERTISEMENT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.lsa-advertisement");
	private static final String COST = getTranslation("ucmdb.view.router.edit.routing-protocol.cost");
	private static final String TYPE = getTranslation("ucmdb.form.bts.type");
	private static final String ROUTE_POLICY = getTranslation("ucmdb.view.router.edit.route-policy");
	private static final String MATCH_ANY = getTranslation("ucmdb.view.router.edit.match-any");
	private static final String SUMMARY = getTranslation("ucmdb.view.router.edit.routing-protocol.summary");
	private static final String IMPORT_ROUTE = getTranslation("ucmdb.view.router.edit.routing-protocol.import-route");
	private static final String TAG = getTranslation("ucmdb.view.router.edit.routing-protocol.tag");
	private static final String SPF_SCHEDULE_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.spf-schedule-interval");
	private static final String MILLISECOND = getTranslation("ucmdb.view.router.edit.routing-protocol.millisecond");
	private static final String LSA_ORIGINATE_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.lsa-originate-interval");
	private static final String OTHER_TYPE = getTranslation("ucmdb.view.router.edit.routing-protocol.other-type");
	private static final String GRACEFUL_RESTART = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.graceful-restart");
	private static final String PERIOD = getTranslation("ucmdb.view.router.edit.routing-protocol.period");
	private static final String PLANED_ONLY = getTranslation("ucmdb.view.router.edit.routing-protocol.planed-only");
	private static final String PARTIAL = getTranslation("ucmdb.view.router.edit.routing-protocol.partial");
	private static final String NEXT_HOP = getTranslation("ucmdb.view.router.edit.routing-protocol.next-hop");
	private static final String NETWORKS = getTranslation("ucmdb.view.router.edit.routing-protocol.networks");
	private static final String ATTRIBUTE = getTranslation("ucmdb.view.router.edit.routing-protocol.attribute");
	private static final String NEXT_HOPS = getTranslation("ucmdb.view.router.routing-protocol.next-hops");
	private static final String FREE_COMMANDS = getTranslation("ucmdb.view.router.edit.routing-protocol.free-commands");
	private static final String COMMANDS = getTranslation("ucmdb.page.tab.route.protocol.ospf.command");
	private final static String GREATER_OR_EQUALS_TO_ONE = getTranslation(
			"ucmdb.validate.integer.greaterOrEqualsToOne");
	private final static String GREATER_OR_EQUALS_TO_ZERO = getTranslation(
			"ucmdb.validate.integer.greaterOrEqualsToZero");
	private final static String BETWEEN = getTranslation("ucmdb.validate.integer.between");

	private IpAddressField routerIdField;

	private FormLayout formLayoutAttribute, bfdAllInterfaceFormLayout, importRouteFormLayout, gracefulRestartFormLayout,
			defaultRouteAdvertiseFormLayout, lsaArrivalIntervalsFormLayout, spfScheduleIntervalFormLayout,
			lsaOriginateIntervalFormLayout;

	private FormLayout formLayoutNextHop, formLayoutNetworks, formLayoutFreeCommands;

	private ComboBox<String> vpnVrfComboBox, defaultRouteAdvertisePolicyComboBox, importRoutePolicyComboBox;

	private ComboBox<String> silentInterfaceComboBox;

	private ComboBox<DefaultRouteAdvLsa> lsaAdvertisementComboBox;

	private ComboBox<ImportRouteProtocol> protocolComboBox;

	private IntegerField spfSceduleIntervalField, spfSceduleMaxIntervalField, spfSceduleStartField, spfSceduleHoldField,
			spfSceduleMillisecondField, originateMaxField, originateStartField, originateHoldField, minTxIntervalField,
			originateOtherTypeField, gracefulRestartPeriodField, importTypeField, costField, typeField, processIdField,
			intervalField, maxIntervalField, startIntervalField, holdIntervalField, minRxIntervalField,
			detectMultiplerField, importCostField, importProcessIdField, importTagField;

	private Checkbox gracefulRestartCheckbox, gracefulRestartPlannedOnlyCheckbox, gracefulRestartPartialCheckbox,
			lsaOriginateCheckbox, summaryCheckbox, asbrCheckbox, frrBindingCheckbox, matchAnyCheckbox,
			opaqueCapabilityCheckbox, bdfAllInterfacesChecBox, defaultRouteAdvertiseChecBox,
			lsaOriginateIntervalChecBox, gracefulRestartChecBox;

	private TextField idField;

	private Accordion attributeAccordion, freeCommandAccordion, ospfNextHopeAccordion, spfScheduleIntervalAccordion,
			lsArrivalIntervalAccordion, importRouteAccordion, bfdAllInterfaceAccordion, defaultRouteAdvertiseAccordion,
			ospfEntriesAccordion, lsaOriginateIntervalAccordion, gracefulRestartAccordion;

	private OspfCommandGrid ospfCommandGrid;
	private OspfNextHopeGrid ospfNextHopeGrid;
	private OspfEntriesGrid ospfEntriesGrid;

	private RadioButtonGroup<String> lasArrivalIntervalGroup, spfScheduleIntervalGroup;

	private List<String> silentInterfaces = new ArrayList<String>();
	private Binder<OspfRoutingProtocol> binder;

	private OspfRoutingProtocolService ospFservice;

	public OspfRoutingProtocolView(OspfRoutingProtocolService service) {
		super(QOspfRoutingProtocol.ospfRoutingProtocol, service);
		ospFservice = service;
	}

	public OspfRoutingProtocolView(OspfRoutingProtocolService service, String nodeId) {
		super(QOspfRoutingProtocol.ospfRoutingProtocol, service);
		ospFservice = service;
		this.elementId = nodeId;
		this.service = service;
		StringPath versionId = QOspfRoutingProtocol.ospfRoutingProtocol.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QOspfRoutingProtocol.ospfRoutingProtocol.nodeId.eq(nodeId).and(p);
		setFilter(filter);
		exportItem(UcmdbActionConst.EXPORT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE);
		addCrudEditColumn();
//		setEditor(createInvRoutePolicyEditor(service));
		initForm();
		configureBinder();
		addListeners();
		
		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
			
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		Button ospfSaveButton = new Button(floppyDiskIcon);
		
		ospfSaveButton.addClassName("border-resize");
		ospfSaveButton.addClickListener(event -> {
			saveOspfRoutingProtocol();
		});
		ospfSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(ospfSaveButton);

		add(actionsLayout, attributeAccordion, spfScheduleIntervalAccordion, lsArrivalIntervalAccordion,
				importRouteAccordion, bfdAllInterfaceAccordion, defaultRouteAdvertiseAccordion,
				lsaOriginateIntervalAccordion, gracefulRestartAccordion, ospfNextHopeAccordion, ospfEntriesAccordion,
				freeCommandAccordion);
		
		setItem(new OspfRoutingProtocol());
		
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

	private void initForm() {
		setSizeFull();
		this.formLayoutAttribute = new FormLayout();
		this.bfdAllInterfaceFormLayout = new FormLayout();
		this.defaultRouteAdvertiseFormLayout = new FormLayout();
		this.importRouteFormLayout = new FormLayout();
		this.spfScheduleIntervalFormLayout = new FormLayout();
		this.lsaOriginateIntervalFormLayout = new FormLayout();
		this.gracefulRestartFormLayout = new FormLayout();
		this.formLayoutNextHop = new FormLayout();
		this.formLayoutNetworks = new FormLayout();
		this.formLayoutFreeCommands = new FormLayout();
		this.lsaArrivalIntervalsFormLayout = new FormLayout();

		this.formLayoutAttribute
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.lsaArrivalIntervalsFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));
		this.bfdAllInterfaceFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.defaultRouteAdvertiseFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.importRouteFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.spfScheduleIntervalFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.lsaOriginateIntervalFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.gracefulRestartFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.formLayoutNextHop
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		this.formLayoutNetworks
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		this.formLayoutFreeCommands
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));

		idField = new TextField();
		idField.setVisible(false);

		TextField elementIdField = new TextField("Element Id");
		elementIdField.setVisible(false);

		processIdField = new IntegerField();
		processIdField.setLabel(PROCESS_ID);
		processIdField.setWidthFull();

		asbrCheckbox = new Checkbox();
		asbrCheckbox.setLabel(ASBR);
		asbrCheckbox.setWidthFull();

		vpnVrfComboBox = new ComboBox<String>();
		vpnVrfComboBox.setWidthFull();
		vpnVrfComboBox.setLabel(VPN_VRF);

		try {
			vpnVrfComboBox.setItems(
					UcmdbServiceProvider.getInstance().getVpnService().getVpnNames(getSelectedVersionId(), elementId));
		} catch (UcmdbException e) {
			e.printStackTrace();
		}

		routerIdField = new IpAddressField();
		routerIdField.setLabel(ROUTER_ID);
		routerIdField.setShowPrefix(false);
		routerIdField.setWidthFull();

		List<String> logicalInterfaces = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
				.findByNodeIdAndVersionId(elementId, getSelectedVersionId()).stream().map(o -> o.getInterfaceName())
				.collect(Collectors.toList());

		List<NodeInterface> nodeInterfaces = new ArrayList<NodeInterface>();

		List<NodeBoard> nodeBords = UcmdbServiceProvider.getInstance().getNodeBoardService()
				.findAnyMatching(QNodeBoard.nodeBoard.version.eq(getSelectedVersionId())
						.and(QNodeBoard.nodeBoard.boardTypeCode.isNotNull()));

		for (NodeBoard nodeBoard : nodeBords) {
			List<NodeInterface> interfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())
							.and(QNodeInterface.nodeInterface.versionId.eq(getSelectedVersionId())));

			nodeInterfaces.addAll(interfaces);
		}
//		List<NodeInterfaceBean> ipInterfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
//				.getAllInterfacesByAllBords(null);

		silentInterfaces.addAll(logicalInterfaces);
		silentInterfaces.addAll(nodeInterfaces.stream().map(o -> o.getInterfaceName()).collect(Collectors.toList()));

		silentInterfaceComboBox = new ComboBox<String>();
		silentInterfaceComboBox.setLabel(SILENT_INTERFACE);
		silentInterfaceComboBox.setItems(silentInterfaces);
		silentInterfaceComboBox.setWidthFull();

		opaqueCapabilityCheckbox = new Checkbox();
		opaqueCapabilityCheckbox.setLabel(OPAQUE_CAPABILITY);
		opaqueCapabilityCheckbox.setWidthFull();

		lasArrivalIntervalGroup = new RadioButtonGroup<String>();
		lasArrivalIntervalGroup.setItems(INTERVAL, INTELLIGENT_TIMER);
//		lasArrivalIntervalGroup.addThemeVariants(CheckboxGroupVariant.MATERIAL_VERTICAL);

		intervalField = new IntegerField();
		intervalField.setLabel(INTERVAL);
		intervalField.setWidthFull();
		intervalField.setEnabled(false);

		maxIntervalField = new IntegerField();
		maxIntervalField.setLabel(MAX);
		maxIntervalField.setWidthFull();
		maxIntervalField.setEnabled(false);

		startIntervalField = new IntegerField();
		startIntervalField.setLabel(START);
		startIntervalField.setWidthFull();
		startIntervalField.setEnabled(false);

		holdIntervalField = new IntegerField();
		holdIntervalField.setLabel(HOLD);
		holdIntervalField.setWidthFull();
		holdIntervalField.setEnabled(false);

		minRxIntervalField = new IntegerField();
		minRxIntervalField.setLabel(MIN_RX);
		minRxIntervalField.setWidthFull();

		minTxIntervalField = new IntegerField();
		minTxIntervalField.setLabel(MIN_TX);
		minTxIntervalField.setWidthFull();

		detectMultiplerField = new IntegerField();
		detectMultiplerField.setLabel(DETECT_MULTIPLER);
		detectMultiplerField.setWidthFull();

		frrBindingCheckbox = new Checkbox();
		frrBindingCheckbox.setLabel(FRR_BINDING);
		frrBindingCheckbox.setWidthFull();

		lsaAdvertisementComboBox = new ComboBox<>();
		lsaAdvertisementComboBox.setLabel(LSA_ADVERTISEMENT);
		lsaAdvertisementComboBox.setItems(DefaultRouteAdvLsa.values());
		lsaAdvertisementComboBox.setWidthFull();

		costField = new IntegerField();
		costField.setLabel(COST);
		costField.setWidthFull();

		typeField = new IntegerField();
		typeField.setLabel(TYPE);
		typeField.setWidthFull();

		defaultRouteAdvertisePolicyComboBox = new ComboBox<String>();
		defaultRouteAdvertisePolicyComboBox.setLabel(ROUTE_POLICY);
		defaultRouteAdvertisePolicyComboBox.setItems(UcmdbServiceProvider.getInstance().getRouteMapService()
				.findByVersionIdAndNodeId(getSelectedVersionId(), elementId).toString());
		defaultRouteAdvertisePolicyComboBox.setWidthFull();

		matchAnyCheckbox = new Checkbox();
		matchAnyCheckbox.setLabel(MATCH_ANY);
		matchAnyCheckbox.setWidthFull();

		summaryCheckbox = new Checkbox();
		summaryCheckbox.setLabel(SUMMARY);
		summaryCheckbox.setWidthFull();

		protocolComboBox = new ComboBox<>();
		protocolComboBox.setLabel(LSA_ADVERTISEMENT);
		protocolComboBox.setItems(ImportRouteProtocol.getImportRouteProtocols());
		protocolComboBox.setWidthFull();

		importProcessIdField = new IntegerField();
		importProcessIdField.setLabel(PROCESS_ID);
		importProcessIdField.setWidthFull();

		importCostField = new IntegerField();
		importCostField.setLabel(COST);
		importCostField.setWidthFull();

		importTypeField = new IntegerField();
		importTypeField.setLabel(TYPE);
		importTypeField.setWidthFull();

		importTagField = new IntegerField();
		importTagField.setLabel(TAG);
		importTagField.setWidthFull();

		importRoutePolicyComboBox = new ComboBox<String>();
		importRoutePolicyComboBox.setLabel(ROUTE_POLICY);
		importRoutePolicyComboBox.setItems(UcmdbServiceProvider.getInstance().getRouteMapService()
				.findByVersionIdAndNodeId(getSelectedVersionId(), elementId).toString());
		importRoutePolicyComboBox.setWidthFull();

		spfScheduleIntervalGroup = new RadioButtonGroup<String>();
		spfScheduleIntervalGroup.setItems(INTERVAL1, INTELLIGENT_TIMER, MILLISECOND);

		spfSceduleIntervalField = new IntegerField();
		spfSceduleIntervalField.setLabel(INTERVAL);
		spfSceduleIntervalField.setWidthFull();
		spfSceduleIntervalField.setEnabled(false);

		spfSceduleMaxIntervalField = new IntegerField();
		spfSceduleMaxIntervalField.setLabel(MAX);
		spfSceduleMaxIntervalField.setWidthFull();
		spfSceduleMaxIntervalField.setEnabled(false);

		spfSceduleStartField = new IntegerField();
		spfSceduleStartField.setLabel(START);
		spfSceduleStartField.setWidthFull();
		spfSceduleStartField.setEnabled(false);

		spfSceduleHoldField = new IntegerField();
		spfSceduleHoldField.setLabel(HOLD);
		spfSceduleHoldField.setWidthFull();
		spfSceduleHoldField.setEnabled(false);

		spfSceduleMillisecondField = new IntegerField();
		spfSceduleMillisecondField.setLabel(MILLISECOND);
		spfSceduleMillisecondField.setWidthFull();
		spfSceduleMillisecondField.setEnabled(false);

		lsaOriginateCheckbox = new Checkbox();
		lsaOriginateCheckbox.setLabel(LSA_ORIGINATE_INTERVAL);
		lsaOriginateCheckbox.setWidthFull();

		originateMaxField = new IntegerField();
		originateMaxField.setLabel(MAX);
		originateMaxField.setWidthFull();

		originateStartField = new IntegerField();
		originateStartField.setLabel(START);
		originateStartField.setWidthFull();

		originateHoldField = new IntegerField();
		originateHoldField.setLabel(HOLD);
		originateHoldField.setWidthFull();

		originateOtherTypeField = new IntegerField();
		originateOtherTypeField.setLabel(OTHER_TYPE);
		originateOtherTypeField.setWidthFull();

		gracefulRestartCheckbox = new Checkbox();
		gracefulRestartCheckbox.setLabel(GRACEFUL_RESTART);
		gracefulRestartCheckbox.setWidthFull();

		gracefulRestartPeriodField = new IntegerField();
		gracefulRestartPeriodField.setLabel(PERIOD);
		gracefulRestartPeriodField.setWidthFull();

		gracefulRestartPlannedOnlyCheckbox = new Checkbox();
		gracefulRestartPlannedOnlyCheckbox.setLabel(PLANED_ONLY);
		gracefulRestartPlannedOnlyCheckbox.setWidthFull();

		gracefulRestartPartialCheckbox = new Checkbox();
		gracefulRestartPartialCheckbox.setLabel(PARTIAL);
		gracefulRestartPartialCheckbox.setWidthFull();

		lsaArrivalIntervalsFormLayout.add(lasArrivalIntervalGroup, 4);
		lsaArrivalIntervalsFormLayout.add(intervalField, 4);
		lsaArrivalIntervalsFormLayout.add(maxIntervalField, 2);
		lsaArrivalIntervalsFormLayout.add(startIntervalField, holdIntervalField);

		lsArrivalIntervalAccordion = new Accordion();
		lsArrivalIntervalAccordion.add(LSA_ARRIVAL_INTERVAL, lsaArrivalIntervalsFormLayout);
		lsArrivalIntervalAccordion.close();

		bfdAllInterfaceFormLayout.add(minRxIntervalField, minTxIntervalField, detectMultiplerField, frrBindingCheckbox);

		bdfAllInterfacesChecBox = new Checkbox();
		Span bdfAllInterfacesSpan = new Span(BFD_ALL_INTERFACES);

		HorizontalLayout bdfAllInterfacesLayout = new HorizontalLayout(bdfAllInterfacesSpan, bdfAllInterfacesChecBox);
		bdfAllInterfacesLayout.setWidthFull();
		bdfAllInterfacesLayout.setDefaultVerticalComponentAlignment(Alignment.END);

		AccordionPanel bdfAllInterfacesPanel = new AccordionPanel(bdfAllInterfacesLayout, bfdAllInterfaceFormLayout);

		bfdAllInterfaceAccordion = new Accordion();
		bfdAllInterfaceAccordion.add(bdfAllInterfacesPanel);
		bfdAllInterfaceAccordion.close();

		defaultRouteAdvertiseFormLayout.add(lsaAdvertisementComboBox, costField, typeField,
				defaultRouteAdvertisePolicyComboBox, matchAnyCheckbox, summaryCheckbox);

		defaultRouteAdvertiseChecBox = new Checkbox();
		Span defaultRouteAdvertiseSpan = new Span(DEFAULT_ROUTE_ADVERTISE);

		HorizontalLayout defaultRouteAdvertiseLayout = new HorizontalLayout(defaultRouteAdvertiseSpan,
				defaultRouteAdvertiseChecBox);
		defaultRouteAdvertiseLayout.setWidthFull();
		defaultRouteAdvertiseLayout.setDefaultVerticalComponentAlignment(Alignment.END);

		AccordionPanel defaultRouteAdvertisePanel = new AccordionPanel(defaultRouteAdvertiseLayout,
				defaultRouteAdvertiseFormLayout);

		defaultRouteAdvertiseAccordion = new Accordion();
		defaultRouteAdvertiseAccordion.add(defaultRouteAdvertisePanel);
		defaultRouteAdvertiseAccordion.close();

		importRouteFormLayout.add(protocolComboBox, importProcessIdField, importCostField, importTypeField,
				importTagField, importRoutePolicyComboBox);

		importRouteAccordion = new Accordion();
		importRouteAccordion.add(IMPORT_ROUTE, importRouteFormLayout);
		importRouteAccordion.close();

		spfScheduleIntervalFormLayout.add(spfScheduleIntervalGroup, 3);
		spfScheduleIntervalFormLayout.add(spfSceduleIntervalField, 3);
		spfScheduleIntervalFormLayout.add(spfSceduleMaxIntervalField, spfSceduleStartField, spfSceduleHoldField);
		spfScheduleIntervalFormLayout.add(spfSceduleMillisecondField, 3);

		spfScheduleIntervalAccordion = new Accordion();
		spfScheduleIntervalAccordion.add(SPF_SCHEDULE_INTERVAL, spfScheduleIntervalFormLayout);
		spfScheduleIntervalAccordion.close();

		lsaOriginateIntervalFormLayout.add(originateMaxField, originateStartField, originateHoldField,
				originateOtherTypeField);

		lsaOriginateIntervalChecBox = new Checkbox();
		Span lsaOriginateIntervalSpan = new Span(LSA_ORIGINATE_INTERVAL);

		HorizontalLayout lsaOriginateIntervalLayout = new HorizontalLayout(lsaOriginateIntervalSpan,
				lsaOriginateIntervalChecBox, new Span("0"));
		lsaOriginateIntervalLayout.setWidthFull();
		lsaOriginateIntervalLayout.setDefaultVerticalComponentAlignment(Alignment.END);

		AccordionPanel lsaOriginateIntervalPanel = new AccordionPanel(lsaOriginateIntervalLayout,
				lsaOriginateIntervalFormLayout);

		lsaOriginateIntervalAccordion = new Accordion();
		lsaOriginateIntervalAccordion.add(lsaOriginateIntervalPanel);
		lsaOriginateIntervalAccordion.close();

		gracefulRestartFormLayout.add(gracefulRestartPeriodField, gracefulRestartPlannedOnlyCheckbox,
				gracefulRestartPartialCheckbox);

		gracefulRestartChecBox = new Checkbox();
		Span gracefulRestartSpan = new Span(GRACEFUL_RESTART);

		HorizontalLayout gracefulRestartLayout = new HorizontalLayout(gracefulRestartSpan, gracefulRestartChecBox);
		gracefulRestartLayout.setWidthFull();
		gracefulRestartLayout.setDefaultVerticalComponentAlignment(Alignment.END);

		AccordionPanel lsagracefulRestartPanel = new AccordionPanel(gracefulRestartLayout, gracefulRestartFormLayout);

		gracefulRestartAccordion = new Accordion();
		gracefulRestartAccordion.add(lsagracefulRestartPanel);
		gracefulRestartAccordion.close();

		attributeAccordion = new Accordion();
		attributeAccordion.add(ATTRIBUTE, formLayoutAttribute);
		attributeAccordion.close();

		HorizontalLayout attributeLayout = new HorizontalLayout(processIdField, asbrCheckbox, vpnVrfComboBox);
		attributeLayout.setDefaultVerticalComponentAlignment(Alignment.END);

		formLayoutAttribute.add(attributeLayout, 3);
		formLayoutAttribute.add(routerIdField, silentInterfaceComboBox, opaqueCapabilityCheckbox);

		ospfNextHopeGrid = new OspfNextHopeGrid(NEXT_HOPS, NEXT_HOPS);

		ospfNextHopeAccordion = new Accordion();
		ospfNextHopeAccordion.add(NEXT_HOP, ospfNextHopeGrid);
		ospfNextHopeAccordion.setWidthFull();
		ospfNextHopeAccordion.close();

		ospfEntriesGrid = new OspfEntriesGrid(NETWORKS, NETWORKS);

		ospfEntriesAccordion = new Accordion();
		ospfEntriesAccordion.add(NETWORKS, ospfEntriesGrid);
		ospfEntriesAccordion.setWidthFull();
		ospfEntriesAccordion.close();

		ospfCommandGrid = new OspfCommandGrid(COMMANDS, COMMANDS);

		freeCommandAccordion = new Accordion();
		freeCommandAccordion.add(FREE_COMMANDS, ospfCommandGrid);
		freeCommandAccordion.setWidthFull();
		freeCommandAccordion.close();

		formLayoutNetworks.add(ospfNextHopeAccordion, 2);
		formLayoutNextHop.add(ospfEntriesAccordion, 2);
		formLayoutFreeCommands.add(freeCommandAccordion, 2);

		if (bdfAllInterfacesChecBox.getValue() != null) {
			if (bdfAllInterfacesChecBox.getValue().equals(false)) {
				minRxIntervalField.setEnabled(false);
				minTxIntervalField.setEnabled(false);
				detectMultiplerField.setEnabled(false);
				frrBindingCheckbox.setEnabled(false);
			} else {
				minRxIntervalField.setEnabled(true);
				minTxIntervalField.setEnabled(true);
				detectMultiplerField.setEnabled(true);
				frrBindingCheckbox.setEnabled(true);
			}
		}

		if (defaultRouteAdvertiseChecBox.getValue() != null) {
			if (defaultRouteAdvertiseChecBox.getValue().equals(false)) {
				lsaAdvertisementComboBox.setEnabled(false);
				costField.setEnabled(false);
				typeField.setEnabled(false);
				routerIdField.setEnabled(false);
				matchAnyCheckbox.setEnabled(false);
				summaryCheckbox.setEnabled(false);
			} else {
				lsaAdvertisementComboBox.setEnabled(true);
				costField.setEnabled(true);
				typeField.setEnabled(true);
				routerIdField.setEnabled(true);
				matchAnyCheckbox.setEnabled(true);
				summaryCheckbox.setEnabled(true);
			}
		}

		if (lsaOriginateIntervalChecBox.getValue() != null) {
			if (lsaOriginateIntervalChecBox.getValue().equals(false)) {
				originateMaxField.setEnabled(false);
				originateStartField.setEnabled(false);
				originateHoldField.setEnabled(false);
				originateOtherTypeField.setEnabled(false);
			} else {
				originateMaxField.setEnabled(true);
				originateStartField.setEnabled(true);
				originateHoldField.setEnabled(true);
				originateOtherTypeField.setEnabled(true);
			}
		}

		if (gracefulRestartChecBox.getValue() != null) {
			if (gracefulRestartChecBox.getValue().equals(false)) {
				gracefulRestartPeriodField.setEnabled(false);
				gracefulRestartPlannedOnlyCheckbox.setEnabled(false);
				gracefulRestartPartialCheckbox.setEnabled(false);
			} else {
				gracefulRestartPeriodField.setEnabled(true);
				gracefulRestartPlannedOnlyCheckbox.setEnabled(true);
				gracefulRestartPartialCheckbox.setEnabled(true);

			}
		}
	}

	private void configureBinder() {
		binder = new Binder<OspfRoutingProtocol>();
		binder.forField(idField).bind(OspfRoutingProtocol::getId, OspfRoutingProtocol::setId);
		binder.forField(processIdField).asRequired()
				.withValidator(new IntegerRangeValidator(GREATER_OR_EQUALS_TO_ZERO, 0, Integer.MAX_VALUE))
				.withValidator((value, context) -> {
					if (value != null) {
						try {
							UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService()
									.validateProcessId(idField.getValue(), value);
							return ValidationResult.ok();
						} catch (Exception ex) {
							return ValidationResult.error(ex.getMessage());
						}
					} else
						return ValidationResult.ok();
				}).bind(OspfRoutingProtocol::getProcessId, OspfRoutingProtocol::setProcessId);

		binder.forField(asbrCheckbox).bind(OspfRoutingProtocol::getAsbr, OspfRoutingProtocol::setAsbr);
		binder.forField(vpnVrfComboBox).bind(OspfRoutingProtocol::getVpn, OspfRoutingProtocol::setVpn);

		binder.forField(routerIdField).bind(ospf -> {
			if (ospf.getRouterId() != null && !ospf.getRouterId().equals("0.0.0.0"))
				return ospf.getRouterId();
			return null;
		}, OspfRoutingProtocol::setRouterId);

		binder.forField(silentInterfaceComboBox).bind(OspfRoutingProtocol::getSilentInterface,
				OspfRoutingProtocol::setSilentInterface);
		binder.forField(opaqueCapabilityCheckbox).bind(OspfRoutingProtocol::getOpaqueCapability,
				OspfRoutingProtocol::setOpaqueCapability);
		binder.forField(intervalField).withValidator(new IntegerRangeValidator(BETWEEN + "0 and 10000", 0, 10000))
				.bind(OspfRoutingProtocol::getLsaArrivalInterval, OspfRoutingProtocol::setLsaArrivalInterval);
		binder.forField(maxIntervalField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 20000", 1, 20000))
				.bind(OspfRoutingProtocol::getLsaArrivalMaxInterval, OspfRoutingProtocol::setLsaArrivalMaxInterval);
		binder.forField(startIntervalField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 1000", 1, 1000))
				.bind(OspfRoutingProtocol::getLsaArrivalStartInterval, OspfRoutingProtocol::setLsaArrivalStartInterval);
		binder.forField(holdIntervalField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 5000", 1, 5000))
				.bind(OspfRoutingProtocol::getLsaArrivalHoldInterval, OspfRoutingProtocol::setLsaArrivalHoldInterval);
		binder.forField(minRxIntervalField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 1000", 1, 1000))
				.bind(OspfRoutingProtocol::getBfdMinRxInterval, OspfRoutingProtocol::setBfdMinRxInterval);
		binder.forField(minTxIntervalField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 1000", 1, 1000))
				.bind(OspfRoutingProtocol::getBfdMinTxInterval, OspfRoutingProtocol::setBfdMinTxInterval);
		binder.forField(detectMultiplerField).withValidator(new IntegerRangeValidator(BETWEEN + "3 and 50", 3, 50))
				.bind(OspfRoutingProtocol::getBfdDetectMultipler, OspfRoutingProtocol::setBfdDetectMultipler);
		binder.forField(frrBindingCheckbox).bind(OspfRoutingProtocol::getBfdFrrBinding,
				OspfRoutingProtocol::setBfdFrrBinding);
		binder.forField(lsaAdvertisementComboBox).bind(OspfRoutingProtocol::getDefaultRouteAdvLsa,
				OspfRoutingProtocol::setDefaultRouteAdvLsa);
		binder.forField(costField)
				.withValidator(new IntegerRangeValidator(GREATER_OR_EQUALS_TO_ZERO, 0, Integer.MAX_VALUE))
				.bind(OspfRoutingProtocol::getDefaultRouteAdvCost, OspfRoutingProtocol::setDefaultRouteAdvCost);
		binder.forField(typeField).withValidator(new IntegerRangeValidator(GREATER_OR_EQUALS_TO_ONE, 1, 2))
				.bind(OspfRoutingProtocol::getDefaultRouteAdvType, OspfRoutingProtocol::setDefaultRouteAdvType);
		binder.forField(defaultRouteAdvertisePolicyComboBox).bind(OspfRoutingProtocol::getDefaultRouteAdvPolicy,
				OspfRoutingProtocol::setDefaultRouteAdvPolicy);
		binder.forField(summaryCheckbox).bind(OspfRoutingProtocol::getDefaultRouteAdvSummary,
				OspfRoutingProtocol::setDefaultRouteAdvSummary);
		binder.forField(matchAnyCheckbox).bind(OspfRoutingProtocol::getDefaultRouteAdvMatchAny,
				OspfRoutingProtocol::setDefaultRouteAdvMatchAny);
		binder.forField(protocolComboBox).bind(OspfRoutingProtocol::getImportRouteProtocol,
				OspfRoutingProtocol::setImportRouteProtocol);

		binder.forField(importProcessIdField).withValidator((value, context) -> {
			if (value != null) {
				if (protocolComboBox.getValue() != null && (protocolComboBox.getValue().equals(ImportRouteProtocol.RIP)
						|| protocolComboBox.getValue().equals(ImportRouteProtocol.OSPF)
						|| protocolComboBox.getValue().equals(ImportRouteProtocol.ISIS))) {
					return (value >= 0 && value <= 65535) ? ValidationResult.ok()
							: ValidationResult.error(BETWEEN + "0 and 65535");
				} else
					return (value >= 0) ? ValidationResult.ok() : ValidationResult.error(GREATER_OR_EQUALS_TO_ZERO);
			} else
				return ValidationResult.ok();
		}).bind(ospf -> {
			if (ospf.getImportRouteProcessId() != null)
				return ospf.getImportRouteProcessId().intValue();
			return null;
		}, (ospf, value) -> {
			if (value != null)
				ospf.setImportRouteProcessId(value.longValue());
		});

		binder.forField(importCostField)
				.withValidator(new IntegerRangeValidator(BETWEEN + "0 and 16777214", 0, 16777214))
				.bind(OspfRoutingProtocol::getImportRouteCost, OspfRoutingProtocol::setImportRouteCost);
		binder.forField(importTypeField).withValidator(new IntegerRangeValidator(GREATER_OR_EQUALS_TO_ONE, 1, 2))
				.bind(OspfRoutingProtocol::getImportRouteType, OspfRoutingProtocol::setImportRouteType);

		binder.forField(importTagField)
				.withValidator(new IntegerRangeValidator(GREATER_OR_EQUALS_TO_ZERO, 0, Integer.MAX_VALUE))
				.bind(ospf -> {
					if (ospf.getImportRouteTag() != null)
						return ospf.getImportRouteTag().intValue();
					return null;
				}, (ospf, value) -> {
					if (value != null)
						ospf.setImportRouteTag(value.longValue());
				});

		binder.forField(importRoutePolicyComboBox).bind(OspfRoutingProtocol::getImportRoutePolicy,
				OspfRoutingProtocol::setImportRoutePolicy);
		binder.forField(spfSceduleIntervalField).withValidator(new IntegerRangeValidator(BETWEEN + "0 and 10", 0, 10))
				.bind(OspfRoutingProtocol::getSpfSceduleInterval, OspfRoutingProtocol::setSpfSceduleInterval);
		binder.forField(spfSceduleMaxIntervalField)
				.withValidator(new IntegerRangeValidator(BETWEEN + "1 and 20000", 1, 20000))
				.bind(OspfRoutingProtocol::getSpfSceduleMaxInterval, OspfRoutingProtocol::setSpfSceduleMaxInterval);
		binder.forField(spfSceduleStartField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 1000", 1, 1000))
				.bind(OspfRoutingProtocol::getSpfSceduleStartInterval, OspfRoutingProtocol::setSpfSceduleStartInterval);
		binder.forField(spfSceduleHoldField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 5000", 1, 5000))
				.bind(OspfRoutingProtocol::getSpfSceduleHoldInterval, OspfRoutingProtocol::setSpfSceduleHoldInterval);
		binder.forField(spfSceduleMillisecondField)
				.withValidator(new IntegerRangeValidator(BETWEEN + "1 and 10000", 1, 10000))
				.bind(OspfRoutingProtocol::getSpfSceduleMillisecond, OspfRoutingProtocol::setSpfSceduleMillisecond);
		binder.forField(originateMaxField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 20000", 1, 20000))
				.bind(OspfRoutingProtocol::getLsaOriginateMaxInterval, OspfRoutingProtocol::setLsaOriginateMaxInterval);
		binder.forField(originateStartField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 1000", 1, 1000))
				.bind(OspfRoutingProtocol::getLsaOriginateStartInterval,
						OspfRoutingProtocol::setLsaOriginateStartInterval);
		binder.forField(originateHoldField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 5000", 1, 5000))
				.bind(OspfRoutingProtocol::getLsaOriginateHoldInterval,
						OspfRoutingProtocol::setLsaOriginateHoldInterval);
		binder.forField(originateOtherTypeField).withValidator(new IntegerRangeValidator(BETWEEN + "1 and 10", 1, 10))
				.bind(OspfRoutingProtocol::getLsaOriginateOtherType, OspfRoutingProtocol::setLsaOriginateOtherType);
		binder.forField(gracefulRestartPeriodField)
				.withValidator(new IntegerRangeValidator(BETWEEN + "1 and 1000", 1, 1800))
				.bind(OspfRoutingProtocol::getGracefulRestartPeriod, OspfRoutingProtocol::setGracefulRestartPeriod);
		binder.forField(gracefulRestartPlannedOnlyCheckbox).bind(OspfRoutingProtocol::getGracefulRestartPlannedOnly,
				OspfRoutingProtocol::setGracefulRestartPlannedOnly);
		binder.forField(gracefulRestartPartialCheckbox).bind(OspfRoutingProtocol::getGracefulRestartPartial,
				OspfRoutingProtocol::setGracefulRestartPartial);
		binder.forField(bdfAllInterfacesChecBox).bind(OspfRoutingProtocol::getBfdEnable,
				OspfRoutingProtocol::setBfdEnable);
		binder.forField(defaultRouteAdvertiseChecBox).bind(OspfRoutingProtocol::getDefaultRouteAdvEnable,
				OspfRoutingProtocol::setDefaultRouteAdvEnable);
		binder.forField(lsaOriginateIntervalChecBox).bind(OspfRoutingProtocol::getLsaOriginateEnable,
				OspfRoutingProtocol::setLsaOriginateEnable);
		binder.forField(gracefulRestartChecBox).bind(OspfRoutingProtocol::getGracefulRestartEnabled,
				OspfRoutingProtocol::setGracefulRestartEnabled);
	}

	private void addListeners() {
		lasArrivalIntervalGroup.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(INTERVAL)) {
					intervalField.setEnabled(true);
					intervalField.setRequiredIndicatorVisible(true);
					maxIntervalField.setEnabled(false);
					startIntervalField.setEnabled(false);
					holdIntervalField.setEnabled(false);
					maxIntervalField.clear();
					startIntervalField.clear();
					holdIntervalField.clear();
				} else if (listener.getValue().equals(INTELLIGENT_TIMER)) {
					intervalField.setEnabled(false);
					intervalField.clear();
					maxIntervalField.setEnabled(true);
					startIntervalField.setEnabled(true);
					holdIntervalField.setEnabled(true);
					maxIntervalField.setRequiredIndicatorVisible(true);
					startIntervalField.setRequiredIndicatorVisible(true);
					holdIntervalField.setRequiredIndicatorVisible(true);
				}
			}
		});

		spfScheduleIntervalGroup.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(INTERVAL1)) {
					spfSceduleIntervalField.setEnabled(true);
					spfSceduleIntervalField.setRequiredIndicatorVisible(true);
					spfSceduleMaxIntervalField.setEnabled(false);
					spfSceduleStartField.setEnabled(false);
					spfSceduleHoldField.setEnabled(false);
					spfSceduleMillisecondField.setEnabled(false);
					spfSceduleMaxIntervalField.clear();
					spfSceduleStartField.clear();
					spfSceduleHoldField.clear();
					spfSceduleMillisecondField.clear();
				} else if (listener.getValue().equals(INTELLIGENT_TIMER)) {
					spfSceduleIntervalField.setEnabled(false);
					spfSceduleIntervalField.clear();
					spfSceduleMaxIntervalField.setEnabled(true);
					spfSceduleStartField.setEnabled(true);
					spfSceduleHoldField.setEnabled(true);
					spfSceduleMaxIntervalField.setRequiredIndicatorVisible(true);
					spfSceduleStartField.setRequiredIndicatorVisible(true);
					spfSceduleHoldField.setRequiredIndicatorVisible(true);
					spfSceduleMillisecondField.setEnabled(false);
					spfSceduleMillisecondField.clear();
				} else if (listener.getValue().equals(MILLISECOND)) {
					spfSceduleIntervalField.setEnabled(false);
					spfSceduleMaxIntervalField.setEnabled(false);
					spfSceduleStartField.setEnabled(false);
					spfSceduleHoldField.setEnabled(false);
					spfSceduleIntervalField.clear();
					spfSceduleMaxIntervalField.clear();
					spfSceduleStartField.clear();
					spfSceduleHoldField.clear();
					spfSceduleMillisecondField.setEnabled(true);
					spfSceduleMillisecondField.setRequiredIndicatorVisible(true);
				}
			}
		});

		bdfAllInterfacesChecBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(false)) {
					minRxIntervalField.setEnabled(false);
					minTxIntervalField.setEnabled(false);
					detectMultiplerField.setEnabled(false);
					frrBindingCheckbox.setEnabled(false);
				} else {
					minRxIntervalField.setEnabled(true);
					minTxIntervalField.setEnabled(true);
					detectMultiplerField.setEnabled(true);
					frrBindingCheckbox.setEnabled(true);
				}
			}
		});

		defaultRouteAdvertiseChecBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(false)) {
					lsaAdvertisementComboBox.setEnabled(false);
					costField.setEnabled(false);
					typeField.setEnabled(false);
					routerIdField.setEnabled(false);
					matchAnyCheckbox.setEnabled(false);
					summaryCheckbox.setEnabled(false);
				} else {
					lsaAdvertisementComboBox.setEnabled(true);
					costField.setEnabled(true);
					typeField.setEnabled(true);
					routerIdField.setEnabled(true);
					matchAnyCheckbox.setEnabled(true);
					summaryCheckbox.setEnabled(true);
				}
			}
		});

		lsaOriginateIntervalChecBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(false)) {
					originateMaxField.setEnabled(false);
					originateStartField.setEnabled(false);
					originateHoldField.setEnabled(false);
					originateOtherTypeField.setEnabled(false);
				} else {
					originateMaxField.setEnabled(true);
					originateStartField.setEnabled(true);
					originateHoldField.setEnabled(true);
					originateOtherTypeField.setEnabled(true);
				}
			}
		});

		gracefulRestartChecBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(false)) {
					gracefulRestartPeriodField.setEnabled(false);
					gracefulRestartPlannedOnlyCheckbox.setEnabled(false);
					gracefulRestartPartialCheckbox.setEnabled(false);
				} else {
					gracefulRestartPeriodField.setEnabled(true);
					gracefulRestartPlannedOnlyCheckbox.setEnabled(true);
					gracefulRestartPartialCheckbox.setEnabled(true);
				}
			}
		});
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button();
		newBtn.setText(NEW_ITEM);
		newBtn.setId("new-Route-map-configuration");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);
		newBtn.addClickListener(event -> {
			setItem(new OspfRoutingProtocol());
			attributeAccordion.open(0);
		});
		addToolbarButton(newBtn);
	}

//	public BinderCrudEditor<OspfRoutingProtocol> createInvRoutePolicyEditor(OspfRoutingProtocolService service) {
//		OspfForm ospfForm = new OspfForm(service, elementId);
//
//		BinderCrudEditor<OspfRoutingProtocol> bce = new BinderCrudEditor<OspfRoutingProtocol>(ospfForm.getBinder(),
//				ospfForm) {
//			private static final long serialVersionUID = 1L;
//
//			@Override
//			public boolean validate() {
//				return super.validate();
//			}
//
//			@Override
//			public void setItem(OspfRoutingProtocol item, boolean validate) {
//				CrudI18n i18n = CrudI18n.createDefault();
//
//				i18n.setEditItem("");
//				i18n.setNewItem("");
//				getCrud().setI18n(i18n);
//				item.setVersionId(getSelectedVersionId());
//				item.setNodeId(elementId);
//				ospfForm.setItem(item, elementId);
//				super.setItem(item, validate);
//			};
//
//			@Override
//			public OspfRoutingProtocol getItem() {
//				OspfRoutingProtocol ospfRoutingProtocol = super.getItem();
//				return ospfForm.getItem(ospfRoutingProtocol, elementId);
//			}
//		};
//		return bce;
//	}

	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(element -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			IronIcon trashIcon = new IronIcon("vaadin", "trash");
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", DELETE_ITEM);

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

//			editButton.addClickListener(listener -> {
//				try {
//					this.service.saveServiceArea(element, getSelectedVersionId());
//				} catch (UcmdbException e1) {
//					e1.printStackTrace();
//				}
//			});

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteOspfRoutingProtocol(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

//			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));
			editButton.addClickListener(event -> setItem(element));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}
	@Override
	protected void setupGrid() {
	    super.setupGrid();
	    getGrid().setHeight("200px");
	}

	private void setItem(OspfRoutingProtocol item) {
		binder.setBean(item);

		attributeAccordion.close();
		lsArrivalIntervalAccordion.close();
		bfdAllInterfaceAccordion.close();
		defaultRouteAdvertiseAccordion.close();
		importRouteAccordion.close();
		spfScheduleIntervalAccordion.close();
		lsaOriginateIntervalAccordion.close();
		gracefulRestartAccordion.close();
		ospfNextHopeAccordion.close();
		freeCommandAccordion.close();
		ospfEntriesAccordion.close();

		// fill special fields/Grids
		ospfCommandGrid.setItems(new ArrayList<OspfCommand>());
		ospfNextHopeGrid.setItems(new ArrayList<OspfNextHop>());
		ospfEntriesGrid.setItems(new ArrayList<OspfEntries>());

		if (item != null && item.getId() != null) {
			List<OspfCommand> lstcmd = UcmdbServiceProvider.getInstance().getOspfCommandService()
					.findAnyMatching(QOspfCommand.ospfCommand.ospfId.eq(item.getId()));

			ospfCommandGrid.setItems(lstcmd);

			List<OspfNextHop> lstnextHop = UcmdbServiceProvider.getInstance().getOspfNextHopService()
					.findAnyMatching(QOspfNextHop.ospfNextHop.ospfId.eq(item.getId()));

			ospfNextHopeGrid.setItems(lstnextHop);

			List<OspfEntries> lstentries = UcmdbServiceProvider.getInstance().getOspfEntriesService()
					.findAnyMatching(QOspfEntries.ospfEntries.ospfInterfaceId.isEmpty()
							.or(QOspfEntries.ospfEntries.ospfInterfaceId.isNull())
							.and(QOspfEntries.ospfEntries.ospfId.eq(item.getId())));

			ospfEntriesGrid.setItems(lstentries);

			if (item.getLsaArrivalInterval() != null && item.getLsaArrivalInterval() >= 0)
				lasArrivalIntervalGroup.setValue(INTERVAL);
			else if (item.getLsaArrivalMaxInterval() != null && item.getLsaArrivalMaxInterval() > 0
					&& item.getLsaArrivalStartInterval() != null && item.getLsaArrivalStartInterval() > 0
					&& item.getLsaArrivalHoldInterval() != null && item.getLsaArrivalHoldInterval() > 0)
				lasArrivalIntervalGroup.setValue(INTELLIGENT_TIMER);
			else
				lasArrivalIntervalGroup.setValue(INTERVAL);
			if (item.getSpfSceduleInterval() != null && item.getSpfSceduleInterval() >= 0)
				spfScheduleIntervalGroup.setValue(INTERVAL1);
			else if (item.getSpfSceduleMaxInterval() != null && item.getSpfSceduleMaxInterval() > 0
					&& item.getSpfSceduleStartInterval() != null && item.getSpfSceduleStartInterval() > 0
					&& item.getSpfSceduleHoldInterval() != null && item.getSpfSceduleHoldInterval() > 0)
				spfScheduleIntervalGroup.setValue(INTELLIGENT_TIMER);
			else if (item.getSpfSceduleMillisecond() != null && item.getSpfSceduleMillisecond() >= 0)
				spfScheduleIntervalGroup.setValue(MILLISECOND);
			else
				spfScheduleIntervalGroup.setValue(INTERVAL1);
		} else {
			lasArrivalIntervalGroup.setValue(INTERVAL);
			spfScheduleIntervalGroup.setValue(INTERVAL1);
		}
	}

	private void deleteOspfRoutingProtocol(OspfRoutingProtocol ospfRoutingProtocol) {
		try {

			this.service.deleteOspfRoutingProtocol(ospfRoutingProtocol.getId(), ospfRoutingProtocol.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	private void saveOspfRoutingProtocol() {
		try {
			if (binder.validate().isOk()) {
				OspfRoutingProtocol bean = binder.getBean();
				bean.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
				bean.setNodeId(elementId);
				bean.setOspfCommands(ospfCommandGrid.getItems().stream().collect(Collectors.toSet()));
				bean.setOspfEntries(ospfEntriesGrid.getItems().stream().collect(Collectors.toSet()));
				bean.setOspfNextHops(ospfNextHopeGrid.getItems().stream().collect(Collectors.toSet()));
				bean.setNodeType(PossibleNodeType.Router);
				ospFservice.save(bean);
				NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
				getDataProvider().refreshAll();
			}
		} catch (Exception e) {
			getLogger().warn("Error while saving OSP Routing Protocol: " + e.getMessage(), e);
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	public List<Object> setSilentValue() {
		OspfRoutingProtocol bean = binder.getBean();
		if (bean == null)
			return new ArrayList<Object>();
		List<String> sInterfaces = bean.getSilentInterfaces();
		List<Object> forSelection = new ArrayList<Object>();

		if (bean.getSilentInterface() != null) {
			for (Object oInterface : silentInterfaces)
				if (sInterfaces.contains(oInterface.toString()) || sInterfaces.contains("All")
						|| sInterfaces.contains("all"))
					forSelection.add(oInterface);
		}
		return forSelection;
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_REPORT);
	}
}