package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IsisLevelIntoLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.network.IsisAreaPreferences;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisCommand;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisNextHop;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisPreference;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.AuthenticationPacket;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.AuthenticationPasswordType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.CostStyle;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.CostType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.DefaultRouteAdvMethod;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.FilterPolicyProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.LspFragmentExtendMode;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.LspLenghtType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.OverLoadAllow;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.PasswordType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol.PrefixPriority;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.IsisRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.RouteMapService;
import com.nettom.ace.ucmdb.domain.service.VpnService;
import com.nettom.ace.ucmdb.domain.service.network.IsisAreaPreferencesService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.accordion.AccordionPanel;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudEditor;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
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
import com.vaadin.flow.shared.Registration;

public class ISISForm extends CommonEditForm<IsisRoutingProtocol> implements HasLogger{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String PROCESS_ID = getTranslation("ucmdb.view.router.edit.routing-protocol.process-id");
	private static final String VPN_VRF = getTranslation("ucmdb.view.router.edit.routing-protocol.vpn-vrf");
	private static final String ROUTER_ID = getTranslation("ucmdb.view.router.edit.routing-protocol.router-id");
	private static final String SUB_DOMAIN = getTranslation("ucmdb.view.router.edit.routing-protocol.sub-domain");
	private static final String NSAP = getTranslation("ucmdb.view.router.edit.routing-protocol.nsap");
	private static final String LEVEL = getTranslation("ucmdb.view.router.edit.routing-protocol.level");
	private static final String NET_USED = getTranslation("ucmdb.view.router.edit.routing-protocol.net-used");
	private static final String ANY_IS = getTranslation("ucmdb.view.router.edit.routing-protocol.any-is");
	private static final String GRACEFUL_RESTART = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.graceful-restart");
	private static final String GRACEFUL_RESTART_INTERNAL_VALUE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.graceful-restart-internal-value");
	private static final String GRACEFUL_RESTART_SUPPRESS_SA = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.graceful-restart-suppress-sa");
	private static final String ACCORDION_GRACEFUL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.accordion-graceful");
	private static final String ACCORDION_COST_STYLE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.cost-style");
	private static final String STYLE = getTranslation("ucmdb.view.router.edit.routing-protocol.style");
	private static final String RELAX_SPF_LIMIT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.relax-spf-limit");
	private static final String TRAFFIC_ENG = getTranslation("ucmdb.view.router.edit.routing-protocol.traffic-eng");
	private static final String LOCAL_MT_ENABLE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.local-mt-enable");
	private static final String TIMER_LSP_GENERATION = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.timer-lsp-generation");
	private static final String FLASH_FLOOD = getTranslation("ucmdb.view.router.edit.routing-protocol.flash-flood");
	private static final String BFD_ALL_INTERFACES = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bfd-all-interfaces");
	private static final String IS_NAME = getTranslation("ucmdb.view.router.edit.routing-protocol.is-name");
	private static final String TIMER_SPF = getTranslation("ucmdb.view.router.edit.routing-protocol.timer-spf");
	private static final String AREA_AUTHENTICATION_MODE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.area-authentication-mode");
	private static final String AUTO_COST = getTranslation("ucmdb.view.router.edit.routing-protocol.auto-cost");

	private static final String BANDWITH_REFERENCE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bandwith-reference");
	private static final String CIRCUIT_COST = getTranslation("ucmdb.view.router.edit.routing-protocol.circuit-cost");
	private static final String CIRCUIT_DEFAULT_TAG = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.circuit-default-tag");
	private static final String DEFAULT_ROUTE_ADVERTISE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.default-route-advertise");
	private static final String DESCRIPTION = getTranslation("ucmdb.form.circuit-traffic.description");
	private static final String DOMAIN_AUTHENTICATION_MODE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.domain-authentication-mode");
	private static final String FILTER_POLICY_EXPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.filter-policy-export");
	private static final String FILTER_POLICY_IMPORT = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.filter-policy-import");
	private static final String FRR = getTranslation("ucmdb.view.router.edit.routing-protocol.frr");
	private static final String IMPORT_ROUTE = getTranslation("ucmdb.view.router.edit.routing-protocol.import-route");
	private static final String IMPORT_ROUTE_ISIS = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.import-route-isis");
	private static final String LOCALT_MT_FILTER_POLICY = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.local-mt-filter-policy");

	private static final String LOOP_FREE_ALTERNATE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.loop-free-alternate");
	private static final String LSP_FRAGMENTS_EXTEND = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.lsp-fragments-extend");
	private static final String LSP_LENGTH = getTranslation("ucmdb.view.router.edit.routing-protocol.lsp-length");
	private static final String MAXIMUM_LOAD_BALANCING = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.maximum-load-balancing");
	private static final String PREFIX_PRIORITY = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.prefix-priority");
	private static final String SET_OVERLOAD = getTranslation("ucmdb.view.router.edit.routing-protocol.set-overload");
	private static final String SNMP_AGENT_TRAP = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.snmp-agent-trap-enable-feature-name");
	private static final String SPF_PRIORITY = getTranslation("ucmdb.view.router.edit.routing-protocol.spf-priority");
	private static final String SPF_SLICE_SIZE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.spf-slice-size");
	private static final String SUMMARY = getTranslation("ucmdb.view.router.edit.routing-protocol.summary");
	private static final String TIMER_LSP_MAX_AGE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.timer-lsp-max-age");
	private static final String TIMER_LSP_REFRESH = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.timer-lsp-refresh");

	private static final String VIRTUAL_SYSTEM = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.virtual-system");
	private static final String NEXT_HOP = getTranslation("ucmdb.view.router.edit.routing-protocol.next-hop");
	private static final String FREE_COMMANDS = getTranslation("ucmdb.view.router.edit.routing-protocol.free-commands");
	private static final String PREFERENCE = getTranslation("ucmdb.view.router.edit.routing-protocol.preference");
	private static final String LOG_PEER_CHANGE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.log-peer-change");
	private static final String MAX_INTERVAL = getTranslation("ucmdb.view.router.edit.routing-protocol.max-interval");
	private static final String INIT_INTERVAL = getTranslation("ucmdb.view.router.edit.routing-protocol.init-interval");
	private static final String INCR_INTERVAL = getTranslation("ucmdb.view.router.edit.routing-protocol.incr-interval");
	private static final String LSP_COUNT = getTranslation("ucmdb.view.router.edit.routing-protocol.lsp-count");
	private static final String INTERVAL = getTranslation("ucmdb.view.router.edit.routing-protocol.interval");
	private static final String MIN_TRANSMIT = getTranslation("ucmdb.view.router.edit.routing-protocol.min-transmit");
	private static final String MIN_RX = getTranslation("ucmdb.view.router.edit.routing-protocol.min-rx");
	private static final String MIN_TX = getTranslation("ucmdb.view.router.edit.routing-protocol.min-tx");
	private static final String DETECT = getTranslation("ucmdb.view.router.edit.routing-protocol.detect");
	private static final String FRR_BINDING = getTranslation("ucmdb.view.router.edit.routing-protocol.frr-binding");

	private static final String PASSWORD_TYPE = getTranslation("ucmdb.view.router.edit.routing-protocol.password-type");
	private static final String PASSWORD = getTranslation("ucmdb.view.router.edit.routing-protocol.password");
	private static final String AUTHENTICATION_PASSWORD_TYPE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.auth-password");
	private static final String AUTHENTICATED_PACKET = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.auth-packet");
	private static final String COST = getTranslation("ucmdb.view.router.edit.routing-protocol.cost");
	private static final String TAG = getTranslation("ucmdb.view.router.edit.routing-protocol.tag");
	private static final String METHOD = getTranslation("ucmdb.view.router.edit.routing-protocol.method");
	private static final String ROUTE_POLICY_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.route-policy-name");
	private static final String AVOID_LEARNING = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.avoid-learning");
	private static final String ACL_NUMBER = getTranslation("ucmdb.view.router.edit.routing-protocol.acl-number");
	private static final String ACL_NAME = getTranslation("ucmdb.view.router.edit.routing-protocol.acl-name");
	private static final String IP_PREFIX_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.ip-prefix-name");
	private static final String PROTOCOL = getTranslation("ucmdb.view.router.edit.routing-protocol.protocol");
	private static final String INHERIT_COST = getTranslation("ucmdb.view.router.edit.routing-protocol.inherit-cost");
	private static final String COSt_TYPE = getTranslation("ucmdb.view.router.edit.routing-protocol.cost-type");
	private static final String MODE = getTranslation("ucmdb.view.router.edit.routing-protocol.mode");
	private static final String LSP_TYPE = getTranslation("ucmdb.view.router.edit.routing-protocol.lsp-type");
	private static final String MAX_SIZE = getTranslation("ucmdb.view.router.edit.routing-protocol.max-size");
	private static final String PRIORITY = getTranslation("ucmdb.view.router.edit.routing-protocol.priority");
	private static final String PREFIX_NAME = getTranslation("ucmdb.view.router.edit.routing-protocol.prefix-name");
	private static final String TAG_VALUE = getTranslation("ucmdb.view.router.edit.routing-protocol.tag-value");

	private static final String ON_STARTUP = getTranslation("ucmdb.view.router.edit.routing-protocol.on-startup");
	private static final String TIMEOUT_1 = getTranslation("ucmdb.view.router.edit.routing-protocol.timeout-1");
	private static final String NBR_SYSTEM = getTranslation("ucmdb.view.router.edit.routing-protocol.nbr-system");
	private static final String TIMEOUT_2 = getTranslation("ucmdb.view.router.edit.routing-protocol.timeout-2");
	private static final String WAIT_FOR = getTranslation("ucmdb.view.router.edit.routing-protocol.wait-for");
	private static final String ALLOW = getTranslation("ucmdb.view.router.edit.routing-protocol.allow");

	private static final String TRAP_NAME = getTranslation("ucmdb.view.router.edit.routing-protocol.trap-name");
	private static final String ADJACENCY = getTranslation("ucmdb.view.router.edit.routing-protocol.adjacency");
	private static final String MISMATCH = getTranslation("ucmdb.view.router.edit.routing-protocol.mismatch");
	private static final String ATTEMP = getTranslation("ucmdb.view.router.edit.routing-protocol.attemp");
	private static final String AUTHENTICATION = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.authentication");
	private static final String AUTHENTICATION_TYPE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.authentication-type");
	private static final String CORRUPTED = getTranslation("ucmdb.view.router.edit.routing-protocol.corrupted");
	private static final String DATABASE_OVER = getTranslation("ucmdb.view.router.edit.routing-protocol.database-over");
	private static final String IDLEN_MISMATCH = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.idlen-mismatch");
	private static final String TOOL = getTranslation("ucmdb.view.router.edit.routing-protocol.tool");
	private static final String MANUAL_ADDRESS = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.manual-address");
	private static final String AREA_ADDRESS = getTranslation("ucmdb.view.router.edit.routing-protocol.area-address");
	private static final String BUFFSIZE = getTranslation("ucmdb.view.router.edit.routing-protocol.buffsize");
	private static final String LSP_PURGE = getTranslation("ucmdb.view.router.edit.routing-protocol.lsp-purge");
	private static final String PROTOCOL_SUPPORTED = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.protocol-supported");
	private static final String REJECT_ADJACENCY = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.reject-adjacency");
	private static final String SEQUENCE_NUMBER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.sequence-number");
	private static final String VERSION_SKEW = getTranslation("ucmdb.view.router.edit.routing-protocol.version-skew");
	private static final String PRIORITY_VALUE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.priority-value");
	private static final String DURATION_TIME = getTranslation("ucmdb.view.router.edit.routing-protocol.duration-time");
	private static final String IP_ADDRESS = getTranslation("ucmdb.view.router.edit.routing-protocol.ip-address");
	private static final String MASK = getTranslation("ucmdb.view.router.edit.routing-protocol.mask");
	private static final String AVOID_FEEDBACK = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.avoid-feedback");
	private static final String GENERATE_NULL_ROUTE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.generate-null0-route");
	private static final String AGE_TIME = getTranslation("ucmdb.view.router.edit.routing-protocol.age-time");
	private static final String REFRESH_TIME = getTranslation("ucmdb.view.router.edit.routing-protocol.refresh-time");
	private static final String VIRTUAL_SYSTEM_ID = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.virtual-system-id");
	private static final String NETWORK_IP = getTranslation("ucmdb.view.router.edit.routing-protocol.network-ip");
	private static final String WEIGHT = getTranslation("ucmdb.view.router.edit.routing-protocol.weight");
	private static final String COMMAND = getTranslation("ucmdb.view.router.edit.routing-protocol.command");
	private static final String ATTRIBUTE = getTranslation("ucmdb.view.router.edit.routing-protocol.attribute");
	private static final String POLICY_NAME = getTranslation("ucmdb.view.router.edit.routing-protocol.policy-name");
	private static final String TOPOLOGY = getTranslation("ucmdb.view.router.edit.routing-protocol.topology");
	private static final String ADD_NEW_ITEM = getTranslation("ucmdb.view.router.edit.routing-protocol.add");

	// validation
	private static final String VALID_GRACEFUL_RESTART_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.gracefulRestartInterval");
	private static final String VALID_MAX_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.MaxInterval");
	private static final String VALID_INIT_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.InitInterval");
	private static final String VALID_INCR_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.IncrInterval");
	private static final String VALID_LSP_COUNT = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.lspCount");
	private static final String VALID_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.interval");
	private static final String VALID_MIN_RX_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.minRxInterval");
	private static final String VALID_MIN_TX_INTERVAL = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.minTxInterval");
	private static final String VALID_DETECT_MULTIPLIER = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.detectMultiplier");
	private static final String VALID_CIRCUIT_COST = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.circuitCost");
	private static final String VALID_CIRCUIT_DEFAULT_TAG = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.circuitDefaultTag");
	private static final String VALID_DEFAULT_ROUTE_ADV_COST = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.defaultRouteAdvCost");
	private static final String VALID_DEFAULT_ROUTE_ADV_TAG = getTranslation(
			"ucmdb.view.router.edit.routing.isis.validation.defaultRouteAdvTag");
	
	public static final String DELETE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.delete.confirm.message");
	public static final String DELETE_ITEM = getTranslation("ucmdb.view.delete.item");
	private static final String ADD_ISIS = "Add ISIS";
	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");

	private VerticalLayout isisLayout;
	private FormLayout formLayout;
	private FormLayout graceFulRestartAccordionFormLayout;
	private FormLayout timerLspGenerationAccordionFormLayout;
	private FormLayout flashFloodAccordionFormLayout;
	private FormLayout bfdAllInterfacesAccordionFormLayout;
	private FormLayout timerSpfAccordionFormLayout;
	private FormLayout areaAuthentificationAccordionFormLayout;
	private FormLayout circuitCostAccordionFormLayout, circuitDefaultTagAccordionFormLayout,
			importRouteAccordionFormLayout, defaultRouteAdvertiseAccordionFormLayout,
			domainAuthentificationModeAccordionFormLayout, filterPolicyExportAccordionFormLayout,
			filterPolicyImportAccordionFormLayout, frrAccordionFormLayout, importRouteIsisAccordionFormLayout,
			localMtFilterPolicyAccordionFormLayout, lspFragmentsExtendAccordionFormLayout,
			prefixPriorityAccordionFormLayout, lspLengthAccordionFormLayout, setOverLoadAccordionFormLayout,
			snmpAgentTrapAccordionFormLayout, summaryAccordionFormLayout, logPeerChangeAccordionFormLayout,
			trafficEngAccordionFormLayout, localMtAccordionFormLayout, isNameAccordionFormLayout,
			autoCostAccordionFormLayout, bandwithReferenceAccordionFormLayout, descriptionAccordionFormLayout,
			loopFreeAlternateAccordionFormLayout, maximumLoadBalancingAccordionFormLayout,
			spfPriorityAccordionFormLayout, spfDurationAccordionFormLayout, timerLspMaxAgeAccordionFormLayout,
			timerLspRefreshAccordionFormLayout, virtualSystemAccordionFormLayout, nextHopAccordionFormLayout,
			freeCommandsAccordionFormLayout;
	private FormLayout costStyleAccordionFormLayout;
	private FormLayout formLayoutAttribute;
	private FormLayout nextHopFormLayout;
	private FormLayout formLayoutFreeCommands;
	private FormLayout formLayoutPreference;
//	private FormLayout formSnmpLayout;
	private IntegerField processIdField;
	private ComboBox<String> vpnVrfCombobox;
	private TextField routerIdField;
	private TextField subDomainField;
	private TextField nsapField;
	private ComboBox<PossibleIsisLevel> levelComboBox;
	private Checkbox netUsedCheckbox;
	private Checkbox anyIsCheckbox;
	private Checkbox gracefulRestartCheckbox;
	private IntegerField gracefulRestartInternalValueField;
	private Checkbox gracefulRestartSuppressSaCheckbox;
	private ComboBox<CostStyle> costStyleComboBox;
	private Checkbox relaxSpfLimitCheckbox;
	private Checkbox localMtEnableCheckbox;
	private ComboBox<PossibleIsisLevel> cmbTimerLspGenerationLevelComboBox;
	private NumberField timerLspGenerationMaxIntervalField;
	private ComboBox<PossibleIsisLevel> cmbFlashFloodLevelComboBox;
	private NumberField lspCountField;
	private IntegerField intervalField;
	private IntegerField minTransmitField;
	private Checkbox bfdAllInterfaceEnabledCheckbox;
	private ComboBox<PossibleIsisLevel> trafficEngLevelComboBox;
	private IntegerField minRxIntervalField;
	private IntegerField minTxIntervalField;
	private IntegerField detectField;
	private Checkbox frrBindingCheckbox;
	private TextField txtIsNameField;
	private IntegerField timerSpfIncrIntervalField;
//	private ComboBox<String> areaAuthenticationModeComboBox;// IsisCommandName
	private Checkbox autoCostCheckbox;
	private NumberField bandwidthReferenceField;
	private IntegerField circuitCostField;
	private ComboBox<PossibleIsisLevel> circuitLevelComboBox;
	private ComboBox<PossibleIsisLevel> circuitDefaultLevelComboBox;
	private ComboBox<DefaultRouteAdvMethod> defaultRouteAdvComboBox;
	private NumberField circuitDefaultTagField;
	private TextField descriptionField;
	private NumberField initIntervalField;
	private NumberField incrIntervalField;
	private IntegerField timerSpfMaxIntervalField;
	private IntegerField timerSpfInitIntervalField;
	private ComboBox<PasswordType> passwordTypeComboBox;
	private TextField passwordField;
	private Registration passwordFieldRegistration;
	private ComboBox<AuthenticationPasswordType> authenticationPasswordTypeComboBox;
	private ComboBox<AuthenticationPacket> authenticatedPacketsComboBox;
	private ComboBox<String> defaultRouteAdvPolicyComboBox;
	private NumberField defaultRouteAdvCostField;
	private NumberField defaultRouteAdvTagField;
	private ComboBox<PossibleIsisLevel> defaultRouteAdvLevelComboBox;
	private Checkbox defaultRouteAdvLearningCheckbox;
	private ComboBox<PasswordType> domainAthModePasswordTypeComboBox;
	private TextField domainAthModePasswordField;
	private Registration domainAthModePasswordFieldRegistration;
	private ComboBox<AuthenticationPasswordType> domainAthModeAthPasswordTypeComboBox;
	private ComboBox<AuthenticationPacket> domainAthModeAthPacketsComboBox;
//	private Checkbox aclNumberExpCheckbox, aclNameExpCheckbox, ipPrefixNameExpCheckbox, routePolicyExpCheckbox;
//	private Checkbox aclNumberImpCheckbox, aclNameImpCheckbox, ipPrefixNameImpCheckbox, routePolicyImpCheckbox;
	private RadioButtonGroup<String> expRadioGroup, impRadioGroup, impRouteIsisRadioGroup,
			localMtFilterPolicyRadioGroup;
	private IntegerField aclNumberExpField;
	private TextField aclNameExpField;
	private TextField ipPrefixNameExpField;
	private ComboBox<String> policyRoutePolicyExpComboBox;
	private ComboBox<FilterPolicyProtocol> protocolExpComboBox;

	private IntegerField aclNumberImpField;
	private TextField aclNameImpField;
	private TextField ipPrefixNameImpField;
	private ComboBox<String> policyRoutePolicyImpComboBox;
	private IntegerField filterPolicyEXProcessIdField;
	private Checkbox frrCheckbox;
	private ComboBox<String> policyRoutePolicyFrrComboBox;

	private ComboBox<FilterPolicyProtocol> importRouteProtocolComboBox;
	private IntegerField importRouteProcessIdField;
	private Checkbox importRouteInheritCostCheckbox;
	private NumberField importRouteCostField;
	private ComboBox<CostType> importRouteCostTypeComboBox;
	private NumberField importRouteTagField;
	private ComboBox<String> importRoutePolicyComboBox;
	private ComboBox<PossibleIsisLevel> importRouteLevelComboBox;
	private ComboBox<IsisLevelIntoLevel> importRouteIsisLevelComboBox;
//	private Checkbox aclNumberImpIsisCheckbox, aclNameImpIsisCheckbox, ipPrefixNameImpIsisCheckbox,
//			routePolicyImpIsisCheckbox;
	private IntegerField aclNumberImpIsisField;
	private TextField aclNameImpIsisField;
	private TextField ipPrefixNameImpIsisField;
	private ComboBox<String> policyRoutePolicyImpIsisComboBox;
	private NumberField importRouteTagIsisField;
	private IntegerField aclNumberLocalMtField;
	private TextField aclNameLocalMtField;
	private TextField ipPrefixNameLocalMtField;
//	private Checkbox aclNumberLocalMtCheckbox, aclNameLocalMtCheckbox, ipPrefixNameLocalMtCheckbox;
	private ComboBox<PossibleIsisLevel> routeIsisLevelLoopFreeComboBox;
	private ComboBox<LspFragmentExtendMode> lspFragmentExtendModeComboBox;
	private ComboBox<PossibleIsisLevel> lspRouteLevelComboBox;
	private ComboBox<LspLenghtType> lspLenghtType;
	private IntegerField lspLenghtMaxSize;
	private IntegerField maximumLoadBalancingNumber;
	private ComboBox<PossibleIsisLevel> prefixPriorityLevelComboBox;
	private ComboBox<PrefixPriority> prefixPriorityComboBox;
//	private Checkbox prefixPriorityNameCheckbox, prefixPriorityTagCheckbox;
	private RadioButtonGroup<String> prefixPriorityRadioGroup;
	private TextField prefixPriorityNameField;
	private NumberField prefixPriorityTagField;
	private Checkbox setOverLoadStartUpCheckbox;
	private IntegerField setOverLoadTimeOut1Field;
	private IntegerField setOverLoadNbrSysIdField;
	private IntegerField setOverLoadTimeOut2Field;
	private Checkbox setOverLoadWaitForBgpCheckbox;
	private ComboBox<OverLoadAllow> setOverLoadAllowComboBox;

	private Checkbox snpAgentEnabledCheckbox;
	private TextField snpAgentTrapNameField;
	private Checkbox snpAgentIsisChangCheckbox;
	private Checkbox snpAgentIsisMisMatchCheckbox;
	private Checkbox snpAgentIsisAttemptCheckbox;
	private Checkbox snpAgentIsisAthFailureCheckbox;
	private Checkbox snpAgentIsisAthTypeFailureCheckbox;
	private Checkbox snpAgentIsisCorruptedCheckbox;
	private Checkbox snpAgentIsisDBOverLoadCheckbox;
	private Checkbox snpAgentIsisDlenMismatchCheckbox;
	private Checkbox snpAgentIsisLspToolCheckbox;
	private Checkbox snpAgentIsisManualAddressCheckbox;
	private Checkbox snpAgentIsisMaxAddressCheckbox;
	private Checkbox snpAgentIsisOrigLspCheckbox;
	private Checkbox snpAgentIsisOwnLspCheckbox;
	private Checkbox snpAgentIsisProtocolSupportCheckbox;
	private Checkbox snpAgentIsisRegectedCheckbox;
	private Checkbox snpAgentIsisSequenceNumberCheckbox;
	private Checkbox snpAgentIsisVersionSkewCheckbox;
	private IntegerField spfPriorityField;
	private IntegerField spfDurationTimeField;
	private TextField summaryIpAddressField;
	private TextField summaryMaskField;
	private Checkbox summaryAvoidFeedBackCheckbox;
	private Checkbox summaryGenerateNullRouteCheckbox;
	private NumberField summaryTagField;
	private ComboBox<PossibleIsisLevel> summaryLevelComboBox;
	private IntegerField timerLspMaxAgeField;
	private IntegerField timerLspRefreshField;
	private TextField virtualSystemField;
	private TextField networkIpField;
	private TextField weightField;
	private TextField commandField;
	private TextField attributeField;
	private TextField preferenceField;
	private TextField policyNameField;
	private Checkbox logPeerChangeEnabledCheckbox;
	private TextField logPeerChangeField;
	private Checkbox logPeerChangeTopologyCheckbox;
	private FormLayout graceFulRestartsFormLayout;
	private FormLayout costStylesFormLayout;
	private FormLayout timerLspGenerationsFormLayout;
	private FormLayout flashFloodsFormLayout;
	private FormLayout bfdAllInterfacesFormLayout;
	private FormLayout timerSpfFormLayout;
	private FormLayout areaAuthentificationFormLayout, circuitCostFormLayout, circuitDefaultTagFormLayout,
			importRouteFormLayout, defaultRouteAdvertiseFormLayout, domainAuthentificationModeFormLayout,
			filterPolicyExportFormLayout, filterPolicyImportFormLayout, frrFormLayout, importRouteIsisFormLayout,
			localMtFilterPolicyFormLayout, lspFragmentsExtendFormLayout, prefixPriorityFormLayout, lspLengthFormLayout,
			setOverLoadFormLayout, snmpAgentTrapFormLayout, summaryFormLayout, logPeerChangeFormLayout,
			trafficEngFormLayout, localMtFormLayout, isNameFormLayout, autoCostFormLayout, bandwithReferenceFormLayout,
			descriptionFormLayout, loopFreeAlternateFormLayout, maximumLoadBalancingFormLayout, spfPriorityFormLayout,
			spfDurationFormLayout, timerLspMaxAgeFormLayout, timerLspRefreshFormLayout, virtualSystemFormLayout;
	private VerticalLayout nextHopLayout, freeCommandsLayout, preferenceLayout;
	private IsisAreaPreferencesService isisAreaPreferencesService;
	private RouteMapService routeMapService;
	private VpnService vpnService;
	private IsisAreaPreferences isisAreaPreferences;
	private List<String> routeMapNames;
	private String versionId;
	private List<IsisRoutingProtocol> isisList;
	private List<PossibleIsisLevel> levels;
	private List<PossibleIsisLevel> levels12;
	private Grid<IsisRoutingProtocol> isisGrid;
	private String elementId;
	private IsisRoutingProtocolService isisRoutingProtocolService;
	
	private Set<Integer> processToDelete = new HashSet<>();
	private InvNetworkElement invNetworkElement = null;
	private Binder<IsisRoutingProtocol> binder = new Binder<>(IsisRoutingProtocol.class);
	private FormLayout form = new FormLayout();
	public ISISForm(InvNetworkElement invNetworkElement) {
		super();
		this.levels = new ArrayList<>();
		// all levels
		this.levels.add(PossibleIsisLevel.NONE);
		this.levels.addAll(PossibleIsisLevel.getPossibleIsisLevels());
		// it does not include L1L2
		this.levels12 = new ArrayList<>(
				Arrays.asList(PossibleIsisLevel.NONE, PossibleIsisLevel.L1, PossibleIsisLevel.L2));
		routeMapNames = new ArrayList<String>();
		this.invNetworkElement = invNetworkElement;
		this.isisAreaPreferencesService = UcmdbServiceProvider.getInstance().getIsisAreaPreferencesService();
		this.routeMapService = UcmdbServiceProvider.getInstance().getRouteMapService();
		this.isisAreaPreferences = isisAreaPreferencesService.getTelecomNodeAreaPreference(invNetworkElement);
		this.versionId = UcmdbConstantUtils.getSelectedVersionId();
		this.isisRoutingProtocolService = UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService();
		this.vpnService = UcmdbServiceProvider.getInstance().getVpnService();
		this.isisList = isisRoutingProtocolService.findByNodeIdAndVersionId(this.invNetworkElement.getId(), versionId);
		// ========================================================
		// ui init
		// ========================================================
		// attributes
		formLayoutAttribute = buildAttributesLayout();

		// graceful restart
		graceFulRestartAccordionFormLayout = new FormLayout();
		graceFulRestartAccordionFormLayout.getStyle().set("margin-top", "0");
		graceFulRestartAccordionFormLayout
				.add(createAccordion(ACCORDION_GRACEFUL, buildGracefulRestartLayout(), gracefulRestartCheckbox));

		// cost-style
		this.costStyleAccordionFormLayout = new FormLayout();
		costStyleAccordionFormLayout.add(createAccordion(ACCORDION_COST_STYLE, buildCostSTyleLayout(), null));

		// traffic-eng
		this.trafficEngAccordionFormLayout = new FormLayout();
		trafficEngAccordionFormLayout.add(createAccordion(TRAFFIC_ENG, buildTrafficEngLayout(), null));

		// local-mt enable
		this.localMtAccordionFormLayout = new FormLayout();
		localMtAccordionFormLayout.add(createAccordion(LOCAL_MT_ENABLE, buildLocalMtEnableLayout(), null));

		// timer-lsp generation
		this.timerLspGenerationAccordionFormLayout = new FormLayout();
		timerLspGenerationAccordionFormLayout
				.add(createAccordion(TIMER_LSP_GENERATION, buildTimerLspGenerationLayout(), null));

		// flash-flood
		this.flashFloodAccordionFormLayout = new FormLayout();
		flashFloodAccordionFormLayout.add(createAccordion(FLASH_FLOOD, buildFlashFloodLayout(), null));

		// bfd all-interfaces
		this.bfdAllInterfacesAccordionFormLayout = new FormLayout();
		bfdAllInterfacesAccordionFormLayout
				.add(createAccordion(BFD_ALL_INTERFACES, buildBfdAllInterfacePanel(), bfdAllInterfaceEnabledCheckbox));

		// Is-name
		this.isNameAccordionFormLayout = new FormLayout();
		isNameAccordionFormLayout.add(createAccordion(IS_NAME, buildIsNameLayout(), null));

		// timer-spf
		this.timerSpfAccordionFormLayout = new FormLayout();
		timerSpfAccordionFormLayout.add(createAccordion(TIMER_SPF, buildTimerSpfLayout(), null));

		// area-authentication-mode
		this.areaAuthentificationAccordionFormLayout = new FormLayout();
		areaAuthentificationAccordionFormLayout
				.add(createAccordion(AREA_AUTHENTICATION_MODE, buildAreaAthenticationModeLayout(), null));

		// auto-cost
		this.autoCostAccordionFormLayout = new FormLayout();
		autoCostAccordionFormLayout.add(createAccordion(AUTO_COST, buildAutoCostLayout(), null));

		// bandwidth-reference
		this.bandwithReferenceAccordionFormLayout = new FormLayout();
		bandwithReferenceAccordionFormLayout
				.add(createAccordion(BANDWITH_REFERENCE, buildBandwidthReferenceLayout(), null));

		// circuit-cost
		this.circuitCostAccordionFormLayout = new FormLayout();
		circuitCostAccordionFormLayout.add(createAccordion(CIRCUIT_COST, buildCircuitCostLayout(), null));

		// circuit default-tag
		this.circuitDefaultTagAccordionFormLayout = new FormLayout();
		circuitDefaultTagAccordionFormLayout
				.add(createAccordion(CIRCUIT_DEFAULT_TAG, buildCircuitDefaultTagLayout(), null));

		// default-route-advertise
		this.defaultRouteAdvertiseAccordionFormLayout = new FormLayout();
		defaultRouteAdvertiseAccordionFormLayout
				.add(createAccordion(DEFAULT_ROUTE_ADVERTISE, buildDefaultRouteAdvLayout(), null));

		// description
		this.descriptionAccordionFormLayout = new FormLayout();
		descriptionAccordionFormLayout.add(createAccordion(DESCRIPTION, buildDescriptionLayout(), null));

		// domain-authentication-mode
		this.domainAuthentificationModeAccordionFormLayout = new FormLayout();
		domainAuthentificationModeAccordionFormLayout
				.add(createAccordion(DOMAIN_AUTHENTICATION_MODE, buildDomainAuthModeLayout(), null));

		// filter-policy-export
		this.filterPolicyExportAccordionFormLayout = new FormLayout();
		filterPolicyExportAccordionFormLayout
				.add(createAccordion(FILTER_POLICY_EXPORT, buildFilterPolicyExportLayout(), null));

		// filter-policy-import
		this.filterPolicyImportAccordionFormLayout = new FormLayout();
		filterPolicyImportAccordionFormLayout
				.add(createAccordion(FILTER_POLICY_IMPORT, buildFilterPolicyImportLayout(), null));

		// frr
		this.frrAccordionFormLayout = new FormLayout();
		frrAccordionFormLayout.add(createAccordion(FRR, buildFrrLayout(), frrCheckbox));

		// import-route
		this.importRouteAccordionFormLayout = new FormLayout();
		importRouteAccordionFormLayout.add(createAccordion(IMPORT_ROUTE, buildImportRouteLayout(), null));

		// import-route-isis
		this.importRouteIsisAccordionFormLayout = new FormLayout();
		importRouteIsisAccordionFormLayout.add(createAccordion(IMPORT_ROUTE_ISIS, buildImportRouteIsisLayout(), null));

		// local-mt-filter-policy
		this.localMtFilterPolicyAccordionFormLayout = new FormLayout();
		localMtFilterPolicyAccordionFormLayout
				.add(createAccordion(LOCALT_MT_FILTER_POLICY, buildLocalMtFilterPolicyLayout(), null));

		// loop-free-alternate
		this.loopFreeAlternateAccordionFormLayout = new FormLayout();
		loopFreeAlternateAccordionFormLayout
				.add(createAccordion(LOOP_FREE_ALTERNATE, buildLoopFreeAlternateLayout(), null));

		// lsp-fragments-extend
		this.lspFragmentsExtendAccordionFormLayout = new FormLayout();
		lspFragmentsExtendAccordionFormLayout
				.add(createAccordion(LSP_FRAGMENTS_EXTEND, buildLspFragmentsExtendLayout(), null));

		// lsp-length
		this.lspLengthAccordionFormLayout = new FormLayout();
		lspLengthAccordionFormLayout.add(createAccordion(LSP_LENGTH, buildLspLengthLayout(), null));

		// maximum load-balancing
		this.maximumLoadBalancingAccordionFormLayout = new FormLayout();
		maximumLoadBalancingAccordionFormLayout
				.add(createAccordion(MAXIMUM_LOAD_BALANCING, buildMaximumLoadBalancingLayout(), null));

		// prefix-priority
		this.prefixPriorityAccordionFormLayout = new FormLayout();
		prefixPriorityAccordionFormLayout.add(createAccordion(PREFIX_PRIORITY, buildPrefixPriorityLayout(), null));

		// set-overload
		this.setOverLoadAccordionFormLayout = new FormLayout();
		setOverLoadAccordionFormLayout.add(createAccordion(SET_OVERLOAD, buildSetOverloadLayout(), null));

		// snp-agent trap enable feature-name
		this.snmpAgentTrapAccordionFormLayout = new FormLayout();
		snmpAgentTrapAccordionFormLayout.add(
				createAccordion(SNMP_AGENT_TRAP, buildSnpAgentTrapEnableFeatureNameLayout(), snpAgentEnabledCheckbox));

		// spf-priority
		this.spfPriorityAccordionFormLayout = new FormLayout();
		spfPriorityAccordionFormLayout.add(createAccordion(SPF_PRIORITY, buildSpfPriorityLayout(), null));

		// spf-splice-size
		this.spfDurationAccordionFormLayout = new FormLayout();
		spfDurationAccordionFormLayout.add(createAccordion(SPF_SLICE_SIZE, buildSpfDurationLayout(), null));

		// summary
		this.summaryAccordionFormLayout = new FormLayout();
		summaryAccordionFormLayout.add(createAccordion(SUMMARY, buildSummaryLayout(), null));

		// timer lsp-max-age
		this.timerLspMaxAgeAccordionFormLayout = new FormLayout();
		timerLspMaxAgeAccordionFormLayout.add(createAccordion(TIMER_LSP_MAX_AGE, buildTimerLspMaxAgeLayout(), null));

		// timer lsp-refresh
		this.timerLspRefreshAccordionFormLayout = new FormLayout();
		timerLspRefreshAccordionFormLayout.add(createAccordion(TIMER_LSP_REFRESH, buildTimerLspRefreshLayout(), null));

		// virtual-system
		this.virtualSystemAccordionFormLayout = new FormLayout();
		virtualSystemAccordionFormLayout.add(createAccordion(VIRTUAL_SYSTEM, buildVirutalSystemLayout(), null));

		// next hop
		this.nextHopAccordionFormLayout = new FormLayout();
		nextHopAccordionFormLayout.add(createAccordion(NEXT_HOP, buildNextHopLayout(), null));

		// free commands
		this.freeCommandsAccordionFormLayout = new FormLayout();
		freeCommandsAccordionFormLayout.add(createAccordion(FREE_COMMANDS, buildFreeCommandslayout(), null));

		// Preference
		this.formLayout = new FormLayout();
		formLayout.add(createAccordion(PREFERENCE, buildPreferenceLayout(), null));

		// log-peer-change
		this.logPeerChangeAccordionFormLayout = new FormLayout();
		logPeerChangeAccordionFormLayout
				.add(createAccordion(LOG_PEER_CHANGE, buildLogPeerChangeLayout(), logPeerChangeEnabledCheckbox));

		// binder
		// ========================================================
		configureBinder();

		// ========================================================
		// set responsive steps for forms and layouts
		setResponsiveStepsForComponents();
		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
			
		this.isisLayout = new VerticalLayout();

		Button isisSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");


		isisSaveButton = new Button(floppyDiskIcon);
		isisSaveButton.addClassName("border-resize");
		isisSaveButton.addClickListener(event -> {
			saveISIS();
		});
		isisSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(isisSaveButton);

		isisLayout.setPadding(false);
		isisLayout.setSpacing(false);
		isisLayout.setMargin(false);
		this.isisLayout.add(actionsLayout, buildIsisRoutingProtocolGridLayout(), formLayoutAttribute,
				graceFulRestartAccordionFormLayout, costStyleAccordionFormLayout, trafficEngAccordionFormLayout,
				localMtAccordionFormLayout, timerLspGenerationAccordionFormLayout, flashFloodAccordionFormLayout,
				bfdAllInterfacesAccordionFormLayout, isNameAccordionFormLayout, timerSpfAccordionFormLayout,
				areaAuthentificationAccordionFormLayout, autoCostAccordionFormLayout,
				bandwithReferenceAccordionFormLayout, circuitCostAccordionFormLayout,
				circuitDefaultTagAccordionFormLayout, defaultRouteAdvertiseAccordionFormLayout,
				descriptionAccordionFormLayout, domainAuthentificationModeAccordionFormLayout,
				filterPolicyExportAccordionFormLayout, filterPolicyImportAccordionFormLayout, frrAccordionFormLayout,
				importRouteAccordionFormLayout, importRouteIsisAccordionFormLayout,
				localMtFilterPolicyAccordionFormLayout, loopFreeAlternateAccordionFormLayout,
				lspFragmentsExtendAccordionFormLayout, lspLengthAccordionFormLayout,
				maximumLoadBalancingAccordionFormLayout, prefixPriorityAccordionFormLayout,
				setOverLoadAccordionFormLayout, snmpAgentTrapAccordionFormLayout, summaryAccordionFormLayout,
				spfPriorityAccordionFormLayout, spfDurationAccordionFormLayout, timerLspMaxAgeAccordionFormLayout,
				timerLspRefreshAccordionFormLayout, virtualSystemAccordionFormLayout, nextHopAccordionFormLayout,
				freeCommandsAccordionFormLayout, formLayout, logPeerChangeAccordionFormLayout);
		initRouteMapNames();
		refillVpns();
//		fillData(new IsisRoutingProtocol());
		binder.setBean(new IsisRoutingProtocol());
	}

	private FormLayout createNewRow() {
		FormLayout addNewFormLayout = new FormLayout();
		TextField newFirstField = new TextField();
		TextField newSecondField = new TextField();

		addNewFormLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		addNewFormLayout.add(newFirstField, newSecondField);
		return addNewFormLayout;
	}

	private FormLayout createNewRow(String value1, String value2) {
		FormLayout addNewFormLayout = new FormLayout();
		TextField newFirstField = new TextField();
		newFirstField.setValue(value1);
		TextField newSecondField = new TextField();
		newSecondField.setValue(value2);

		addNewFormLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		addNewFormLayout.add(newFirstField, newSecondField);
		return addNewFormLayout;
	}

//	private AccordionPanel createAccordion(String title, VerticalLayout layout) {
//		Accordion accordion = new Accordion();
//		layout.setSpacing(false);
//		layout.setPadding(false);
//		AccordionPanel accordionPanel = accordion.add(title, layout);
//		accordionPanel.addThemeVariants(DetailsVariant.REVERSE);
//		return accordionPanel;
//	}

	private AccordionPanel createAccordion(String title, VerticalLayout layout, Checkbox checkBox) {
		Accordion accordion = new Accordion();
		layout.setSpacing(false);
		layout.setPadding(false);

		// header = title + checkBox
		HorizontalLayout header = new HorizontalLayout();
		header.setAlignItems(FlexComponent.Alignment.CENTER);
		header.setSpacing(true);
		header.setWidthFull();

		Span titleLabel = new Span(title);
		titleLabel.getStyle().set("flex-grow", "1");
		header.add(titleLabel);

		if (checkBox != null) {
			header.add(checkBox);
			header.setFlexGrow(0, checkBox);
		}

		// Accordion panel with custom header
		AccordionPanel accordionPanel = new AccordionPanel(header, layout);
//		accordionPanel.addThemeVariants(DetailsVariant.FILLED);

		accordion.add(accordionPanel);

		return accordionPanel;
	}

	public static String getProcessId() {
		return PROCESS_ID;
	}

	public FormLayout getFormLayout() {
		return formLayout;
	}


	public IsisRoutingProtocolService getInvNetworkElement() {
		return isisRoutingProtocolService;
	}

	public void setInvNetworkElement(IsisRoutingProtocolService invNetworkElement) {
		this.isisRoutingProtocolService = invNetworkElement;
	}

	public IntegerField getProcessIdField() {
		return processIdField;
	}

	public Binder<IsisRoutingProtocol> getBinder() {
		return binder;
	}

	private void setResponsiveSteps(FormLayout formLayout, int columns, ScreenSize screenSize) {
		formLayout.setResponsiveSteps(new ResponsiveStep(screenSize.size() + "px", columns, LabelsPosition.TOP));
	}

	private void setResponsiveStepsForComponents() {
		// Accordion form layouts with XS
		setResponsiveSteps(this.formLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.formLayoutAttribute, 3, ScreenSize.XS);
//		setResponsiveSteps(this.formSnmpLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.nextHopFormLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.formLayoutFreeCommands, 2, ScreenSize.XS);
		setResponsiveSteps(this.formLayoutPreference, 2, ScreenSize.XS);
		setResponsiveSteps(this.graceFulRestartAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.timerLspGenerationAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.flashFloodAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.bfdAllInterfacesAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.timerSpfAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.areaAuthentificationAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.circuitCostAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.circuitDefaultTagAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.importRouteAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.defaultRouteAdvertiseAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.domainAuthentificationModeAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.filterPolicyExportAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.filterPolicyImportAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.frrAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.importRouteIsisAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.localMtFilterPolicyAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.lspFragmentsExtendAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.prefixPriorityAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.lspLengthAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.setOverLoadAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.snmpAgentTrapAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.summaryAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.logPeerChangeAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.trafficEngAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.localMtAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.isNameAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.autoCostAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.bandwithReferenceAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.descriptionAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.loopFreeAlternateAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.maximumLoadBalancingAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.spfPriorityAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.spfDurationAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.timerLspMaxAgeAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.timerLspRefreshAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.virtualSystemAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.nextHopAccordionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.freeCommandsAccordionFormLayout, 1, ScreenSize.XS);

		// Form layouts with SM
		setResponsiveSteps(this.graceFulRestartsFormLayout, 3, ScreenSize.SM);
		setResponsiveSteps(this.costStyleAccordionFormLayout, 1, ScreenSize.SM);
		setResponsiveSteps(this.costStylesFormLayout, 3, ScreenSize.SM);
		setResponsiveSteps(this.timerLspGenerationsFormLayout, 3, ScreenSize.SM);

		// Accordion and form layouts with XS and custom columns
		setResponsiveSteps(this.flashFloodsFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.bfdAllInterfacesFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.timerSpfFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.areaAuthentificationFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.circuitCostFormLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.circuitDefaultTagFormLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.importRouteFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.defaultRouteAdvertiseFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.domainAuthentificationModeFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.filterPolicyExportFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.filterPolicyImportFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.frrFormLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.importRouteIsisFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.localMtFilterPolicyFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.lspFragmentsExtendFormLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.prefixPriorityFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.lspLengthFormLayout, 2, ScreenSize.XS);
		setResponsiveSteps(this.setOverLoadFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.snmpAgentTrapFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.summaryFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.logPeerChangeFormLayout, 3, ScreenSize.XS);
		setResponsiveSteps(this.trafficEngFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.localMtFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.isNameFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.autoCostFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.bandwithReferenceFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.descriptionFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.loopFreeAlternateFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.maximumLoadBalancingFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.spfPriorityFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.spfDurationFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.timerLspMaxAgeFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.timerLspRefreshFormLayout, 1, ScreenSize.XS);
		setResponsiveSteps(this.virtualSystemFormLayout, 1, ScreenSize.XS);
	}

	
	private VerticalLayout buildIsisRoutingProtocolGridLayout() {

	    isisGrid = new Grid<>(IsisRoutingProtocol.class, false);
	    isisGrid.setSelectionMode(Grid.SelectionMode.SINGLE);
	    isisGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES);
	    isisGrid.setHeight("250px");

	    isisGrid.addComponentColumn(element -> {
	        HorizontalLayout actions = new HorizontalLayout();
	        actions.setPadding(false);
	        actions.setMargin(false);
	        actions.getStyle().set("gap", "0px");

	        Button editButton = GridUtils.createEditButton(
	                element,
	                Crud.EditMode.EXISTING_ITEM,
	                item -> handleEditItem(item)
	        );
	        IronIcon trashIcon = new IronIcon("vaadin", "trash");
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", DELETE_ITEM);
	        deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> {
							try {
								deleteIsisRoutingProtocol(element);
							} catch (UcmdbException e1) {
								e1.printStackTrace();
							}
						});
				confirmDialog.open();
				System.out.println("Tbah: "+element.getProcessId());
			});
	        boolean canEdit = SecurityUtils.isAccessGranted(
	                UcmdbActionConst.EDIT_ROUTER_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE);
	        boolean canDelete = SecurityUtils.isAccessGranted(
	                UcmdbActionConst.DELETE_ROUTER_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE);

	        editButton.setEnabled(canEdit);
	        deleteButton.setEnabled(canDelete);

	        actions.add(editButton, deleteButton);
	        return actions;

	    }).setHeader("").setWidth("80px").setFlexGrow(0);


	    isisGrid.addColumn(IsisRoutingProtocol::getProcessId)
	            .setHeader(PROCESS_ID)
	            .setAutoWidth(true)
	            .setFlexGrow(1);

	    isisGrid.setItems(isisList);

	    isisGrid.asSingleSelect().addValueChangeListener(event -> {
	        IsisRoutingProtocol selected = event.getValue();
	        if (selected != null) {
	            binder.setBean(selected);
	            updateLayoutsFromProtocol(selected);

	            if (routerIdField != null) {
	                routerIdField.focus();
	            }
	        }
	    });

	    if (!isisList.isEmpty()) {
	        IsisRoutingProtocol first = isisList.get(0);
	        isisGrid.select(first);
	        binder.setBean(first);
	        updateLayoutsFromProtocol(first);
	    }


	    HorizontalLayout toolbar = new HorizontalLayout();
	    toolbar.setWidthFull();
	    toolbar.setPadding(false);
	    toolbar.setMargin(false);
	    toolbar.setSpacing(false);
	    toolbar.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

	    Button addButton = new Button(ADD_ISIS);
	    addButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
	    addButton.getElement().getStyle().set("margin-top", "0px");
	    addButton.getElement().getStyle().set("margin", "0px");
	    addButton.getElement().getStyle().set("padding", "0px");

	    addButton.addClickListener(event -> handleAddNewIsis());

	    boolean canAdd = SecurityUtils.isAccessGranted(
	            UcmdbActionConst.ADD_NEW_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE);
	    addButton.setEnabled(canAdd);

	    toolbar.add(addButton);

	    VerticalLayout layout = new VerticalLayout();
	    layout.setPadding(false);
	    layout.setMargin(false);
	    layout.setSpacing(true);

	    layout.add(toolbar);     
	    layout.add(isisGrid);

	    return layout;
	}
	private void handleAddNewIsis() {
	    if (processIdField != null) {
	        processIdField.clear();
	        processIdField.focus();
	    }
	}

	
	private void handleEditItem(IsisRoutingProtocol item) {
	    isisGrid.select(item);
	    binder.setBean(item);
	    updateLayoutsFromProtocol(item);
	}

	

	private void deleteIsisRoutingProtocol(IsisRoutingProtocol isisRoutingProtocol) throws UcmdbException {
			UcmdbServiceProvider.getInstance()
			.getIsisRoutingProtocolService().deleteIsIsRoutingProtocol(isisRoutingProtocol);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			refreshIsisListFromDatabase();
		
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
	
	private void configureBinder() {
		binder = new Binder<>(IsisRoutingProtocol.class);

		// attributes
		binder.forField(processIdField).asRequired().bind(IsisRoutingProtocol::getProcessId, IsisRoutingProtocol::setProcessId);

		binder.bind(vpnVrfCombobox, IsisRoutingProtocol::getVpn, IsisRoutingProtocol::setVpn);

		binder.forField(routerIdField).withNullRepresentation("").bind(routingProtocol -> {
			String routerId = routingProtocol.getRouterId();
			if (routerId == null) {
				String candidate = invNetworkElement.getObjectId();
				return IPAddressValidation.validateAddressFormat(candidate) ? candidate : "";
			}
			return routerId;
		}, IsisRoutingProtocol::setRouterId);

		binder.forField(subDomainField).withNullRepresentation("").bind(IsisRoutingProtocol::getSubDomain,
				IsisRoutingProtocol::setSubDomain);

		binder.forField(nsapField).withNullRepresentation("").bind(IsisRoutingProtocol::getNsap,
				IsisRoutingProtocol::setNsap);

		binder.bind(levelComboBox, IsisRoutingProtocol::getPossibleLevel, IsisRoutingProtocol::setPossibleLevel);

		binder.bind(netUsedCheckbox, IsisRoutingProtocol::getIsNetUsed, IsisRoutingProtocol::setIsNetUsed);

		binder.bind(anyIsCheckbox, IsisRoutingProtocol::getAnyIs, IsisRoutingProtocol::setAnyIs);

		// graceful-restart
		binder.bind(gracefulRestartCheckbox, IsisRoutingProtocol::getGracefulRestartEnable,
				IsisRoutingProtocol::setGracefulRestartEnable);

		binder.forField(gracefulRestartInternalValueField)
				.withValidator(val -> val == null || (val >= 1 && val <= 1800),
						VALID_GRACEFUL_RESTART_INTERVAL)
				.bind(IsisRoutingProtocol::getGracefulRestartInternalValue,
						IsisRoutingProtocol::setGracefulRestartInternalValue);

		binder.bind(gracefulRestartSuppressSaCheckbox, IsisRoutingProtocol::getGracefulRestartSuppressSa,
				IsisRoutingProtocol::setGracefulRestartSuppressSa);

		// cost-style
		binder.bind(costStyleComboBox, IsisRoutingProtocol::getCostStyle, IsisRoutingProtocol::setCostStyle);

		binder.bind(relaxSpfLimitCheckbox, IsisRoutingProtocol::getCodeStyleRelaxSpfLimit,
				IsisRoutingProtocol::setCodeStyleRelaxSpfLimit);

		// traffic-eng
		binder.bind(trafficEngLevelComboBox, IsisRoutingProtocol::getTrafficEngLevel,
				IsisRoutingProtocol::setTrafficEngLevel);

		// local-mt-enable
		binder.bind(localMtEnableCheckbox, IsisRoutingProtocol::getLocalMtEnabled,
				IsisRoutingProtocol::setLocalMtEnabled);

		// timer-lsp-generationl
		binder.forField(cmbTimerLspGenerationLevelComboBox).bind(IsisRoutingProtocol::getTimerLspGenerationLevel,
				IsisRoutingProtocol::setTimerLspGenerationLevel);

		binder.forField(timerLspGenerationMaxIntervalField)
				.withConverter(value -> value == null ? null : value.intValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 120), VALID_MAX_INTERVAL)
				.bind(IsisRoutingProtocol::getTimerLspGenerationMaxInterval,
						IsisRoutingProtocol::setTimerLspGenerationMaxInterval);

		binder.forField(initIntervalField).withConverter(val -> val == null ? null : val.longValue(), // Double -> Long
				val -> val == null ? null : val.doubleValue() // Long -> Double
		).withValidator(val -> val == null || (val >= 1 && val <= 60000), VALID_INIT_INTERVAL)
				.bind(IsisRoutingProtocol::getTimerLspGenerationInitInterval,
						IsisRoutingProtocol::setTimerLspGenerationInitInterval);

		binder.forField(incrIntervalField)
				.withConverter(val -> val == null ? null : val.longValue(),
						val -> val == null ? null : val.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 60000),
						VALID_INCR_INTERVAL)
				.bind(IsisRoutingProtocol::getTimerLspGenerationIncrInterval,
						IsisRoutingProtocol::setTimerLspGenerationIncrInterval);

		// flash-flood
		binder.forField(lspCountField)
				.withConverter(val -> val == null ? null : val.intValue(),
						val -> val == null ? null : val.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 15), VALID_LSP_COUNT)
				.bind(IsisRoutingProtocol::getFlashFloodLspCount, IsisRoutingProtocol::setFlashFloodLspCount);

		binder.forField(intervalField)
				.withValidator(val -> val == null || (val >= 1 && val <= 50000), VALID_INTERVAL)
				.bind(IsisRoutingProtocol::getFlashFloodInterval, IsisRoutingProtocol::setFlashFloodInterval);

		binder.forField(cmbFlashFloodLevelComboBox).bind(IsisRoutingProtocol::getFlashFloodLevel,
				IsisRoutingProtocol::setFlashFloodLevel);

		// bfd-all-interfaces
		binder.forField(bfdAllInterfaceEnabledCheckbox).bind(IsisRoutingProtocol::getBfdAllInterfaceEnabled,
				IsisRoutingProtocol::setBfdAllInterfaceEnabled);

		binder.forField(minRxIntervalField)
				.withValidator(val -> val == null || (val >= 1 && val <= 1000),
						VALID_MIN_RX_INTERVAL)
				.bind(IsisRoutingProtocol::getBfdAllInterfaceMinRxInterval,
						IsisRoutingProtocol::setBfdAllInterfaceMinRxInterval);

		binder.forField(minTxIntervalField)
				.withValidator(val -> val == null || (val >= 1 && val <= 1000),
						VALID_MIN_TX_INTERVAL)
				.bind(IsisRoutingProtocol::getBfdAllInterfaceMinTxInterval,
						IsisRoutingProtocol::setBfdAllInterfaceMinTxInterval);

		binder.forField(detectField)
				.withValidator(val -> val == null || (val >= 1 && val <= 50),
						VALID_DETECT_MULTIPLIER)
				.bind(IsisRoutingProtocol::getBfdAllInterfaceDetectMultip,
						IsisRoutingProtocol::setBfdAllInterfaceDetectMultip);

		binder.forField(frrBindingCheckbox).bind(IsisRoutingProtocol::getBfdAllInterfaceFrrBinding,
				IsisRoutingProtocol::setBfdAllInterfaceFrrBinding);

		// Is-name
		binder.forField(txtIsNameField).withNullRepresentation("").bind(IsisRoutingProtocol::getIsName,
				IsisRoutingProtocol::setIsName);

		// timer-spf
		binder.forField(timerSpfMaxIntervalField)
				.withValidator(val -> val == null || (val >= 1 && val <= 120), VALID_MAX_INTERVAL)
				.bind(IsisRoutingProtocol::getTimerSpfMaxInterval, IsisRoutingProtocol::setTimerSpfMaxInterval);

		binder.forField(timerSpfInitIntervalField)
				.withValidator(val -> val == null || (val >= 1 && val <= 60000),
						VALID_INIT_INTERVAL)
				.bind(IsisRoutingProtocol::getTimerSpfInitInterval, IsisRoutingProtocol::setTimerSpfInitInterval);

		binder.forField(timerSpfIncrIntervalField)
				.withValidator(val -> val == null || (val >= 1 && val <= 60000),
						VALID_INCR_INTERVAL)
				.bind(IsisRoutingProtocol::getTimerSpfIncrInterval, IsisRoutingProtocol::setTimerSpfIncrInterval);

		// area-authentication-mode
		binder.forField(passwordTypeComboBox).bind(IsisRoutingProtocol::getAreaAthModePWType,
				IsisRoutingProtocol::setAreaAthModePWType);

		binder.forField(passwordField).withNullRepresentation("").bind(IsisRoutingProtocol::getAreaAthModePassword,
				IsisRoutingProtocol::setAreaAthModePassword);

		binder.forField(authenticationPasswordTypeComboBox).bind(IsisRoutingProtocol::getAreaAthModeAthPWType,
				IsisRoutingProtocol::setAreaAthModeAthPWType);

		binder.forField(authenticatedPacketsComboBox).bind(IsisRoutingProtocol::getAreaAthModeAthPackets,
				IsisRoutingProtocol::setAreaAthModeAthPackets);

		// auto-cost
		binder.forField(autoCostCheckbox).bind(IsisRoutingProtocol::getAutoCostEnabled,
				IsisRoutingProtocol::setAutoCostEnabled);

		// bandwidth-reference
		binder.forField(bandwidthReferenceField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.bind(IsisRoutingProtocol::getBandwidthReference, IsisRoutingProtocol::setBandwidthReference);

		// circuit-cost
		binder.forField(circuitCostField)
				.withValidator(val -> val == null || (val >= 1 && val <= 16777215),
						VALID_CIRCUIT_COST)
				.bind(IsisRoutingProtocol::getCircuitCost, IsisRoutingProtocol::setCircuitCost);

		binder.forField(circuitLevelComboBox).bind(IsisRoutingProtocol::getCircuitLevel,
				IsisRoutingProtocol::setCircuitLevel);

		// circuit default-tag
		binder.forField(circuitDefaultTagField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 4294967295L),
						VALID_CIRCUIT_DEFAULT_TAG)
				.bind(IsisRoutingProtocol::getCircuitDefaultTag, IsisRoutingProtocol::setCircuitDefaultTag);

		binder.forField(circuitDefaultLevelComboBox).bind(IsisRoutingProtocol::getCircuitDefaultLevel,
				IsisRoutingProtocol::setCircuitDefaultLevel);

		// default-route-advertise
		binder.forField(defaultRouteAdvCostField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 0 && val <= 4261412864L),
						VALID_DEFAULT_ROUTE_ADV_COST)
				.bind(IsisRoutingProtocol::getDefaultRouteAdvCost, IsisRoutingProtocol::setDefaultRouteAdvCost);

		binder.forField(defaultRouteAdvTagField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 4294967295L),
						VALID_DEFAULT_ROUTE_ADV_TAG)
				.bind(IsisRoutingProtocol::getDefaultRouteAdvTag, IsisRoutingProtocol::setDefaultRouteAdvTag);

		binder.forField(defaultRouteAdvLevelComboBox).bind(IsisRoutingProtocol::getDefaultRouteAdvLevel,
				IsisRoutingProtocol::setDefaultRouteAdvLevel);

		binder.forField(defaultRouteAdvLearningCheckbox).bind(IsisRoutingProtocol::getDefaultRouteAdvLearning,
				IsisRoutingProtocol::setDefaultRouteAdvLearning);

		binder.forField(defaultRouteAdvComboBox).bind(IsisRoutingProtocol::getDefaultRouteAdvMethod,
				IsisRoutingProtocol::setDefaultRouteAdvMethod);

		binder.forField(defaultRouteAdvPolicyComboBox).bind(IsisRoutingProtocol::getDefaultRouteAdvPolicy,
				IsisRoutingProtocol::setDefaultRouteAdvPolicy);

		// Description
		binder.forField(descriptionField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 80, "Description must be at most 80 characters")
				.bind(IsisRoutingProtocol::getDescription, IsisRoutingProtocol::setDescription);

		// domain-authentication-mode
		binder.forField(domainAthModePasswordTypeComboBox).bind(IsisRoutingProtocol::getDomainAthModePasswordType,
				IsisRoutingProtocol::setDomainAthModePasswordType);

		binder.forField(domainAthModePasswordField).withNullRepresentation("")
				.withValidator(
						val -> val == null
								|| val.length() <= getMaxPasswordLength(domainAthModePasswordTypeComboBox.getValue()),
						"Password exceeds max length")
				.bind(IsisRoutingProtocol::getDomainAthModePassword, IsisRoutingProtocol::setDomainAthModePassword);

		binder.forField(domainAthModeAthPasswordTypeComboBox).bind(IsisRoutingProtocol::getDomainAthModeAthPasswordType,
				IsisRoutingProtocol::setDomainAthModeAthPasswordType);

		binder.forField(domainAthModeAthPacketsComboBox).bind(IsisRoutingProtocol::getDomainAthModeAthPackets,
				IsisRoutingProtocol::setDomainAthModeAthPackets);

		// filter-policy-export
		binder.forField(aclNumberExpField)
				.withValidator(val -> val == null || (val >= 1 && val <= 2999), "ACL Number must be between 1 and 2999")
				.bind(IsisRoutingProtocol::getFilterPolicyEXAclNumber, IsisRoutingProtocol::setFilterPolicyEXAclNumber);

		binder.forField(aclNameExpField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 32, "ACL Name must be at most 32 characters")
				.bind(IsisRoutingProtocol::getFilterPolicyEXAclName, IsisRoutingProtocol::setFilterPolicyEXAclName);

		binder.forField(ipPrefixNameExpField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 169,
						"IP Prefix Name must be at most 169 characters")
				.bind(IsisRoutingProtocol::getFilterPolicyEXIpPrefixName,
						IsisRoutingProtocol::setFilterPolicyEXIpPrefixName);

		binder.forField(policyRoutePolicyExpComboBox).bind(IsisRoutingProtocol::getFilterPolicyEXRoutePolicy,
				IsisRoutingProtocol::setFilterPolicyEXRoutePolicy);

		binder.forField(protocolExpComboBox).bind(IsisRoutingProtocol::getFilterPolicyEXProtocol,
				IsisRoutingProtocol::setFilterPolicyEXProtocol);

		binder.forField(filterPolicyEXProcessIdField)
				.withValidator(val -> val == null || (val >= 1 && val <= 65535),
						"Process ID must be between 1 and 65535")
				.bind(IsisRoutingProtocol::getFilterPolicyEXProcessId, IsisRoutingProtocol::setFilterPolicyEXProcessId);

		// filter-policy-import
		binder.forField(aclNumberImpField)
				.withValidator(val -> val == null || (val >= 1 && val <= 2999), "ACL Number must be between 1 and 2999")
				.bind(IsisRoutingProtocol::getFilterPolicyIMAclNumber, IsisRoutingProtocol::setFilterPolicyIMAclNumber);

		binder.forField(aclNameImpField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 32, "ACL Name must be at most 32 characters")
				.bind(IsisRoutingProtocol::getFilterPolicyIMAclName, IsisRoutingProtocol::setFilterPolicyIMAclName);

		binder.forField(ipPrefixNameImpField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 169,
						"IP Prefix Name must be at most 169 characters")
				.bind(IsisRoutingProtocol::getFilterPolicyIMIpPrefixName,
						IsisRoutingProtocol::setFilterPolicyIMIpPrefixName);

		binder.forField(policyRoutePolicyImpComboBox).bind(IsisRoutingProtocol::getFilterPolicyIMRoutePolicy,
				IsisRoutingProtocol::setFilterPolicyIMRoutePolicy);

		// FRR
		binder.forField(frrCheckbox).bind(IsisRoutingProtocol::getFrrEnable, IsisRoutingProtocol::setFrrEnable);

		binder.forField(policyRoutePolicyFrrComboBox).bind(IsisRoutingProtocol::getFrrRoutePolicy,
				IsisRoutingProtocol::setFrrRoutePolicy);

		// import-route
		binder.forField(importRouteProtocolComboBox).bind(IsisRoutingProtocol::getImportRouteProtocol,
				IsisRoutingProtocol::setImportRouteProtocol);

		binder.forField(importRouteProcessIdField)
				.withValidator(val -> val == null || (val >= 1 && val <= 65535),
						"Process ID must be between 1 and 65535")
				.bind(IsisRoutingProtocol::getImportRouteProcessId, IsisRoutingProtocol::setImportRouteProcessId);

		binder.forField(importRouteCostField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 0 && val <= 4261412864L),
						"Cost must be between 0 and 4261412864")
				.bind(IsisRoutingProtocol::getImportRouteCost, IsisRoutingProtocol::setImportRouteCost);

		binder.forField(importRouteCostTypeComboBox).bind(IsisRoutingProtocol::getImportRouteCostType,
				IsisRoutingProtocol::setImportRouteCostType);

		binder.forField(importRouteTagField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 4294967295L),
						"Tag must be between 1 and 4294967295")
				.bind(IsisRoutingProtocol::getImportRouteTag, IsisRoutingProtocol::setImportRouteTag);

		binder.forField(importRoutePolicyComboBox).bind(IsisRoutingProtocol::getImportRoutePolicy,
				IsisRoutingProtocol::setImportRoutePolicy);

		binder.forField(importRouteLevelComboBox).bind(IsisRoutingProtocol::getImportRouteLevel,
				IsisRoutingProtocol::setImportRouteLevel);

		binder.forField(importRouteInheritCostCheckbox).bind(IsisRoutingProtocol::getImportRouteInheritCost,
				IsisRoutingProtocol::setImportRouteInheritCost);

		// import-route-isis
		binder.forField(importRouteIsisLevelComboBox).bind(IsisRoutingProtocol::getImportRouteIsisLevel,
				IsisRoutingProtocol::setImportRouteIsisLevel);

		binder.forField(aclNumberImpIsisField)
				.withValidator(val -> val == null || (val >= 1 && val <= 2999), "ACL Number must be between 1 and 2999")
				.bind(IsisRoutingProtocol::getImportRouteIsisAclNumber,
						IsisRoutingProtocol::setImportRouteIsisAclNumber);

		binder.forField(aclNameImpIsisField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 32, "ACL Name must be at most 32 characters")
				.bind(IsisRoutingProtocol::getImportRouteIsisAclName, IsisRoutingProtocol::setImportRouteIsisAclName);

		binder.forField(ipPrefixNameImpIsisField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 169,
						"IP Prefix Name must be at most 169 characters")
				.bind(IsisRoutingProtocol::getImportRouteIsisIpPrefixName,
						IsisRoutingProtocol::setImportRouteIsisIpPrefixName);

		binder.forField(policyRoutePolicyImpIsisComboBox).bind(IsisRoutingProtocol::getImportRouteIsisPolicy,
				IsisRoutingProtocol::setImportRouteIsisPolicy);

		binder.forField(importRouteTagIsisField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(val -> val == null || (val >= 1 && val <= 4294967295L),
						"Tag must be between 1 and 4294967295")
				.bind(IsisRoutingProtocol::getImportRouteIsisTag, IsisRoutingProtocol::setImportRouteIsisTag);

		// local-mt-filter-policy
		binder.forField(aclNumberLocalMtField)
				.withValidator(val -> val == null || (val >= 1 && val <= 2999), "ACL Number must be between 1 and 2999")
				.bind(IsisRoutingProtocol::getLocalMtFilterAclNumber, IsisRoutingProtocol::setLocalMtFilterAclNumber);

		binder.forField(aclNameLocalMtField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 32, "ACL Name must be at most 32 characters")
				.bind(IsisRoutingProtocol::getLocalMtFilterAclName, IsisRoutingProtocol::setLocalMtFilterAclName);

		binder.forField(ipPrefixNameLocalMtField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 169,
						"IP Prefix Name must be at most 169 characters")
				.bind(IsisRoutingProtocol::getLocalMtFilterAclIpName, IsisRoutingProtocol::setLocalMtFilterAclIpName);

		binder.forField(routeIsisLevelLoopFreeComboBox).bind(IsisRoutingProtocol::getLoopFreeAlternateLevel,
				IsisRoutingProtocol::setLoopFreeAlternateLevel);

		// loop-free-alternate
		binder.forField(routeIsisLevelLoopFreeComboBox).bind(IsisRoutingProtocol::getLoopFreeAlternateLevel,
				IsisRoutingProtocol::setLoopFreeAlternateLevel);

		// lsp-fragments-extend
		binder.forField(lspFragmentExtendModeComboBox).bind(IsisRoutingProtocol::getLspFragmentExtendMode,
				IsisRoutingProtocol::setLspFragmentExtendMode);

		binder.forField(lspRouteLevelComboBox).bind(IsisRoutingProtocol::getLspFragmentExtendLevel,
				IsisRoutingProtocol::setLspFragmentExtendLevel);

		// lsp-length
		binder.forField(lspLenghtType).bind(IsisRoutingProtocol::getLspLenghtType,
				IsisRoutingProtocol::setLspLenghtType);

		binder.forField(lspLenghtMaxSize)
				.withValidator(val -> val == null || (val >= 1 && val <= 16394), "Max Size must be between 1 and 16394")
				.bind(IsisRoutingProtocol::getLspLenghtMaxSize, IsisRoutingProtocol::setLspLenghtMaxSize);

		// maximum load-balancing
		binder.forField(maximumLoadBalancingNumber)
				.withValidator(val -> val == null || (val >= 1 && val <= 32), "Load Balancing must be between 1 and 32")
				.bind(IsisRoutingProtocol::getMaximumLoadBalancingNumber,
						IsisRoutingProtocol::setMaximumLoadBalancingNumber);

		// prefix priority
		binder.forField(prefixPriorityLevelComboBox).bind(IsisRoutingProtocol::getPrefixPriorityLevel,
				IsisRoutingProtocol::setPrefixPriorityLevel);

		binder.forField(prefixPriorityComboBox).bind(IsisRoutingProtocol::getPrefixPriority,
				IsisRoutingProtocol::setPrefixPriority);

		binder.forField(prefixPriorityNameField).withNullRepresentation("")
				.withValidator(val -> val == null || val.length() <= 32, "Prefix Name max length is 32")
				.bind(IsisRoutingProtocol::getPrefixPriorityName, IsisRoutingProtocol::setPrefixPriorityName);

		binder.forField(prefixPriorityTagField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(tag -> tag == null || (tag >= 1 && tag <= 4294967295L), "Tag must be 1 - 4294967295")
				.bind(IsisRoutingProtocol::getPrefixPriorityTag, IsisRoutingProtocol::setPrefixPriorityTag);

		// set overload
		binder.forField(setOverLoadTimeOut1Field)
				.withValidator(val -> val == null || (val >= 1 && val <= 86400), "Timeout1 must be 1 - 86400")
				.bind(IsisRoutingProtocol::getSetOverLoadTimeOut1, IsisRoutingProtocol::setSetOverLoadTimeOut1);

		binder.forField(setOverLoadTimeOut2Field)
				.withValidator(val -> val == null || (val >= 1 && val <= 86400), "Timeout2 must be 1 - 86400")
				.bind(IsisRoutingProtocol::getSetOverLoadTimeOut2, IsisRoutingProtocol::setSetOverLoadTimeOut2);

		binder.forField(setOverLoadNbrSysIdField).bind(IsisRoutingProtocol::getSetOverLoadNbrSysId,
				IsisRoutingProtocol::setSetOverLoadNbrSysId);

		binder.forField(setOverLoadAllowComboBox).bind(IsisRoutingProtocol::getSetOverLoadAllow,
				IsisRoutingProtocol::setSetOverLoadAllow);

		binder.forField(setOverLoadWaitForBgpCheckbox).bind(IsisRoutingProtocol::getSetOverLoadWaitForBgp,
				IsisRoutingProtocol::setSetOverLoadWaitForBgp);

		binder.forField(setOverLoadStartUpCheckbox).bind(IsisRoutingProtocol::getSetOverLoadStartUp,
				IsisRoutingProtocol::setSetOverLoadStartUp);

		// snmp-agent-trap
		binder.forField(snpAgentTrapNameField).withNullRepresentation("")
				.withValidator(val -> snpAgentEnabledCheckbox.getValue() && val != null && !val.isEmpty(),
						"SNMP Agent Trap Name cannot be empty")
				.bind(IsisRoutingProtocol::getSnpAgentTrapName, IsisRoutingProtocol::setSnpAgentTrapName);

		binder.forField(snpAgentEnabledCheckbox).bind(IsisRoutingProtocol::getSnpAgentEnabled,
				IsisRoutingProtocol::setSnpAgentEnabled);

		binder.forField(snpAgentIsisChangCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisChang,
				IsisRoutingProtocol::setSnpAgentIsisChang);

		binder.forField(snpAgentIsisMisMatchCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisMisMatch,
				IsisRoutingProtocol::setSnpAgentIsisMisMatch);

		binder.forField(snpAgentIsisAttemptCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisAttempt,
				IsisRoutingProtocol::setSnpAgentIsisAttempt);

		binder.forField(snpAgentIsisAthFailureCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisAthFailure,
				IsisRoutingProtocol::setSnpAgentIsisAthFailure);

		binder.forField(snpAgentIsisAthTypeFailureCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisAthTypeFailure,
				IsisRoutingProtocol::setSnpAgentIsisAthTypeFailure);

		binder.forField(snpAgentIsisCorruptedCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisCorrupted,
				IsisRoutingProtocol::setSnpAgentIsisCorrupted);

		binder.forField(snpAgentIsisDBOverLoadCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisDBOverLoad,
				IsisRoutingProtocol::setSnpAgentIsisDBOverLoad);

		binder.forField(snpAgentIsisDlenMismatchCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisDlenMismatch,
				IsisRoutingProtocol::setSnpAgentIsisDlenMismatch);

		binder.forField(snpAgentIsisLspToolCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisLspTool,
				IsisRoutingProtocol::setSnpAgentIsisLspTool);

		binder.forField(snpAgentIsisManualAddressCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisManualAddress,
				IsisRoutingProtocol::setSnpAgentIsisManualAddress);

		binder.forField(snpAgentIsisMaxAddressCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisMaxAddress,
				IsisRoutingProtocol::setSnpAgentIsisMaxAddress);

		binder.forField(snpAgentIsisOrigLspCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisOrigLsp,
				IsisRoutingProtocol::setSnpAgentIsisOrigLsp);

		binder.forField(snpAgentIsisOwnLspCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisOwnLsp,
				IsisRoutingProtocol::setSnpAgentIsisOwnLsp);

		binder.forField(snpAgentIsisProtocolSupportCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisProtocolSupport,
				IsisRoutingProtocol::setSnpAgentIsisProtocolSupport);

		binder.forField(snpAgentIsisRegectedCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisRegected,
				IsisRoutingProtocol::setSnpAgentIsisRegected);

		binder.forField(snpAgentIsisSequenceNumberCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisSequenceNumber,
				IsisRoutingProtocol::setSnpAgentIsisSequenceNumber);

		binder.forField(snpAgentIsisVersionSkewCheckbox).bind(IsisRoutingProtocol::getSnpAgentIsisVersionSkew,
				IsisRoutingProtocol::setSnpAgentIsisVersionSkew);

		// spf priority
		binder.forField(spfPriorityField)
				.withValidator(val -> val == null || (val >= 1 && val <= 127), "Priority must be 1 - 127")
				.bind(IsisRoutingProtocol::getSpfPriority, IsisRoutingProtocol::setSpfPriority);

		// spf duration
		binder.forField(spfDurationTimeField)
				.withValidator(val -> val == null || (val >= 1 && val <= 5000), "Duration must be 1 - 5000")
				.bind(IsisRoutingProtocol::getSpfDurationTime, IsisRoutingProtocol::setSpfDurationTime);

		// summary
		binder.forField(summaryIpAddressField).withNullRepresentation("").bind(IsisRoutingProtocol::getSummaryIpAddress,
				IsisRoutingProtocol::setSummaryIpAddress);

		binder.forField(summaryMaskField).withNullRepresentation("").bind(IsisRoutingProtocol::getSummaryMask,
				IsisRoutingProtocol::setSummaryMask);

		binder.forField(summaryTagField)
				.withConverter(value -> value == null ? null : value.longValue(),
						value -> value == null ? null : value.doubleValue())
				.withValidator(tag -> tag == null || (tag >= 1 && tag <= 4294967295L), "Tag must be 1 - 4294967295")
				.bind(IsisRoutingProtocol::getSummaryTag, IsisRoutingProtocol::setSummaryTag);

		binder.forField(summaryLevelComboBox).bind(IsisRoutingProtocol::getSummaryLevel,
				IsisRoutingProtocol::setSummaryLevel);

		binder.forField(summaryAvoidFeedBackCheckbox).bind(IsisRoutingProtocol::getSummaryAvoidFeedBack,
				IsisRoutingProtocol::setSummaryAvoidFeedBack);

		binder.forField(summaryGenerateNullRouteCheckbox).bind(IsisRoutingProtocol::getSummaryGenerateNullRoute,
				IsisRoutingProtocol::setSummaryGenerateNullRoute);

		// timer lsp max age
		binder.forField(timerLspMaxAgeField)
				.withValidator(val -> val == null || (val >= 1 && val <= 65535), "Max Age must be 1 - 65535")
				.bind(IsisRoutingProtocol::getTimerLspMaxAge, IsisRoutingProtocol::setTimerLspMaxAge);

		// timer lsp refresh
		binder.forField(timerLspRefreshField)
				.withValidator(val -> val == null || (val >= 1 && val <= 65535), "Refresh must be 1 - 65535")
				.bind(IsisRoutingProtocol::getTimerLspRefresh, IsisRoutingProtocol::setTimerLspRefresh);

		// virtual system
		binder.forField(virtualSystemField).withNullRepresentation("").bind(IsisRoutingProtocol::getVirtualSystem,
				IsisRoutingProtocol::setVirtualSystem);

		// log peer change
		binder.forField(logPeerChangeField).withNullRepresentation("").bind(IsisRoutingProtocol::getLogPeerChange,
				IsisRoutingProtocol::setLogPeerChange);

		binder.forField(logPeerChangeEnabledCheckbox).bind(IsisRoutingProtocol::getLogPeerChangeEnabled,
				IsisRoutingProtocol::setLogPeerChangeEnabled);

		binder.forField(logPeerChangeTopologyCheckbox).bind(IsisRoutingProtocol::getLogPeerChangeTopology,
				IsisRoutingProtocol::setLogPeerChangeTopology);

	}

	private FormLayout buildAttributesLayout() {
		processIdField = new IntegerField();
		processIdField.setWidthFull();
		vpnVrfCombobox = new ComboBox<String>();
		vpnVrfCombobox.setWidthFull();
		routerIdField = new TextField();
		routerIdField.setWidthFull();
		subDomainField = new TextField();
		subDomainField.setWidthFull();
		nsapField = new TextField();
		nsapField.setWidthFull();
		levelComboBox = createPossibleIsisLevelComboBox();
		levelComboBox.setWidthFull();
		levelComboBox.setItems(levels);
		levelComboBox.addValueChangeListener(event -> ddlLevelActionPerformed());
		netUsedCheckbox = new Checkbox();
		netUsedCheckbox.setWidthFull();
		anyIsCheckbox = new Checkbox();
		anyIsCheckbox.setWidthFull();

		// TODO: implement generate nsap button
		FormLayout formLayoutAttribute = new FormLayout();
		formLayoutAttribute.addFormItem(processIdField, PROCESS_ID);
		formLayoutAttribute.addFormItem(vpnVrfCombobox, VPN_VRF);
		formLayoutAttribute.addFormItem(routerIdField, ROUTER_ID);
		formLayoutAttribute.addFormItem(subDomainField, SUB_DOMAIN);
		formLayoutAttribute.addFormItem(nsapField, NSAP);
		formLayoutAttribute.addFormItem(levelComboBox, LEVEL);
		formLayoutAttribute.addFormItem(netUsedCheckbox, NET_USED);
		formLayoutAttribute.addFormItem(anyIsCheckbox, ANY_IS);

		return formLayoutAttribute;
	}

	private VerticalLayout buildGracefulRestartLayout() {
		gracefulRestartInternalValueField = new IntegerField();
		gracefulRestartInternalValueField.setWidthFull();
		gracefulRestartInternalValueField.setMin(1);
		gracefulRestartInternalValueField.setMax(1800);
		gracefulRestartSuppressSaCheckbox = new Checkbox();

		gracefulRestartCheckbox = new Checkbox();
		gracefulRestartCheckbox.addValueChangeListener(event -> handleGracefulRestartChange());
		gracefulRestartCheckbox.setValue(false);
		handleGracefulRestartChange();

		graceFulRestartsFormLayout = new FormLayout();
		graceFulRestartsFormLayout.addFormItem(gracefulRestartInternalValueField, GRACEFUL_RESTART_INTERNAL_VALUE);
//		graceFulRestartsFormLayout.addFormItem(gracefulRestartCheckbox, GRACEFUL_RESTART);
		graceFulRestartsFormLayout.addFormItem(gracefulRestartSuppressSaCheckbox, GRACEFUL_RESTART_SUPPRESS_SA);

		VerticalLayout garceFulRestartLayout = new VerticalLayout();
		garceFulRestartLayout.setMargin(false);
		garceFulRestartLayout.setPadding(false);
		garceFulRestartLayout.add(graceFulRestartsFormLayout);
		return garceFulRestartLayout;
	}

	private VerticalLayout buildCostSTyleLayout() {
		costStyleComboBox = new ComboBox<>();
		costStyleComboBox.setWidthFull();
		costStyleComboBox.setItems(CostStyle.getCostStyles());
		costStyleComboBox.addValueChangeListener(event -> handleCostStyleChange(event.getValue()));
		relaxSpfLimitCheckbox = new Checkbox();

		this.costStylesFormLayout = new FormLayout();
		costStylesFormLayout.addFormItem(costStyleComboBox, STYLE);
		costStylesFormLayout.addFormItem(relaxSpfLimitCheckbox, RELAX_SPF_LIMIT);

		VerticalLayout costStyleLayout = new VerticalLayout();
		costStyleLayout.setMargin(false);
		costStyleLayout.setPadding(false);
		costStyleLayout.add(costStylesFormLayout);
		return costStyleLayout;
	}

	private VerticalLayout buildTrafficEngLayout() {
		trafficEngLevelComboBox = new ComboBox<>();
		trafficEngLevelComboBox.setWidthFull();
		trafficEngLevelComboBox.setItems(levels12);
		this.trafficEngFormLayout = new FormLayout();
		trafficEngFormLayout.addFormItem(trafficEngLevelComboBox, LEVEL);

		VerticalLayout trafficEngLayout = new VerticalLayout();
		trafficEngLayout.setMargin(false);
		trafficEngLayout.setPadding(false);
		trafficEngLayout.add(trafficEngFormLayout);
		return trafficEngLayout;
	}

	private VerticalLayout buildLocalMtEnableLayout() {
		localMtEnableCheckbox = new Checkbox();

		this.localMtFormLayout = new FormLayout();
		localMtFormLayout.addFormItem(localMtEnableCheckbox, LOCAL_MT_ENABLE);

		VerticalLayout localMtLayout = new VerticalLayout();
		localMtLayout.setMargin(false);
		localMtLayout.setPadding(false);
		localMtLayout.add(localMtFormLayout);
		return localMtLayout;
	}

	private VerticalLayout buildTimerLspGenerationLayout() {
		cmbTimerLspGenerationLevelComboBox = new ComboBox<>();
		cmbTimerLspGenerationLevelComboBox.setWidthFull();
		cmbTimerLspGenerationLevelComboBox.setItems(levels12);
		timerLspGenerationMaxIntervalField = new NumberField();
		timerLspGenerationMaxIntervalField.setWidthFull();
		timerLspGenerationMaxIntervalField.setMin(1);
		timerLspGenerationMaxIntervalField.setMax(120);
		initIntervalField = new NumberField();
		initIntervalField.setWidthFull();
		initIntervalField.setMin(1);
		initIntervalField.setMax(60000);
		incrIntervalField = new NumberField();
		incrIntervalField.setWidthFull();
		incrIntervalField.setMin(1);
		incrIntervalField.setMax(60000);

		this.timerLspGenerationsFormLayout = new FormLayout();
		timerLspGenerationsFormLayout.addFormItem(timerLspGenerationMaxIntervalField, MAX_INTERVAL);
		timerLspGenerationsFormLayout.addFormItem(initIntervalField, INIT_INTERVAL);
		timerLspGenerationsFormLayout.addFormItem(incrIntervalField, INCR_INTERVAL);
		timerLspGenerationsFormLayout.addFormItem(cmbTimerLspGenerationLevelComboBox, LEVEL);

		VerticalLayout timerLspGenerationLayout = new VerticalLayout();
		timerLspGenerationLayout.add(timerLspGenerationsFormLayout);

		return timerLspGenerationLayout;
	}

	private VerticalLayout buildFlashFloodLayout() {
		lspCountField = new NumberField();
		lspCountField.setWidthFull();
		lspCountField.setMin(1);
		lspCountField.setMax(15);
		intervalField = new IntegerField();
		intervalField.setWidthFull();
		intervalField.setMin(1);
		intervalField.setMax(50000);

		cmbFlashFloodLevelComboBox = new ComboBox<>();
		cmbFlashFloodLevelComboBox.setWidthFull();
		cmbFlashFloodLevelComboBox.setItems(levels12);

		this.flashFloodsFormLayout = new FormLayout();
		flashFloodsFormLayout.addFormItem(lspCountField, LSP_COUNT);
		flashFloodsFormLayout.addFormItem(intervalField, INTERVAL);
		flashFloodsFormLayout.addFormItem(cmbFlashFloodLevelComboBox, LEVEL);

		VerticalLayout flashFloodLayout = new VerticalLayout();
		flashFloodLayout.add(flashFloodsFormLayout);
		return flashFloodLayout;
	}

	private VerticalLayout buildBfdAllInterfacePanel() {
		minRxIntervalField = new IntegerField();
		minRxIntervalField.setWidthFull();
		minRxIntervalField.setMin(1);
		minRxIntervalField.setMax(1000);
		minTxIntervalField = new IntegerField();
		minTxIntervalField.setWidthFull();
		minTxIntervalField.setMin(1);
		minTxIntervalField.setMax(1000);
		detectField = new IntegerField();
		detectField.setWidthFull();
		detectField.setMin(1);
		detectField.setMax(50);

		frrBindingCheckbox = new Checkbox();
		frrBindingCheckbox.getStyle().set("margin-left", "0");

		bfdAllInterfaceEnabledCheckbox = new Checkbox();
		bfdAllInterfaceEnabledCheckbox.addValueChangeListener(event -> handleBfdAllInterfacesChange());
		bfdAllInterfaceEnabledCheckbox.setValue(false);
		handleBfdAllInterfacesChange();

		this.bfdAllInterfacesFormLayout = new FormLayout();
		bfdAllInterfacesFormLayout.addFormItem(minRxIntervalField, MIN_RX);
		bfdAllInterfacesFormLayout.addFormItem(minTxIntervalField, MIN_TX);
		bfdAllInterfacesFormLayout.addFormItem(detectField, DETECT);
//		bfdAllInterfacesFormLayout.addFormItem(bfdAllInterfaceEnabledCheckbox, BFD_ALL_INTERFACES);
		bfdAllInterfacesFormLayout.addFormItem(frrBindingCheckbox, FRR_BINDING);

		VerticalLayout bfdAllInterfacesLayout = new VerticalLayout();
		bfdAllInterfacesLayout.setMargin(false);
		bfdAllInterfacesLayout.setPadding(false);
		bfdAllInterfacesLayout.add(bfdAllInterfacesFormLayout);
		return bfdAllInterfacesLayout;
	}

	private VerticalLayout buildIsNameLayout() {
		txtIsNameField = new TextField();
		txtIsNameField.setWidthFull();

		// no spaces
		preventSpaces(txtIsNameField);

		this.isNameFormLayout = new FormLayout();
		isNameFormLayout.addFormItem(txtIsNameField, IS_NAME);

		VerticalLayout isNameLayout = new VerticalLayout();
		isNameLayout.setMargin(false);
		isNameLayout.setPadding(false);
		isNameLayout.add(isNameFormLayout);
		return isNameLayout;
	}

	private VerticalLayout buildTimerSpfLayout() {
		timerSpfMaxIntervalField = new IntegerField();
		timerSpfMaxIntervalField.setWidthFull();
		timerSpfMaxIntervalField.setMin(1);
		timerSpfMaxIntervalField.setMax(120);
		timerSpfInitIntervalField = new IntegerField();
		timerSpfInitIntervalField.setWidthFull();
		timerSpfInitIntervalField.setMin(1);
		timerSpfInitIntervalField.setMax(60000);
		timerSpfIncrIntervalField = new IntegerField();
		timerSpfIncrIntervalField.setWidthFull();
		timerSpfIncrIntervalField.setMin(1);
		timerSpfIncrIntervalField.setMax(60000);

		this.timerSpfFormLayout = new FormLayout();
		timerSpfFormLayout.addFormItem(timerSpfMaxIntervalField, MAX_INTERVAL);
		timerSpfFormLayout.addFormItem(timerSpfInitIntervalField, INIT_INTERVAL);
		timerSpfFormLayout.addFormItem(timerSpfIncrIntervalField, INCR_INTERVAL);

		VerticalLayout timerSpfLayout = new VerticalLayout();
		timerSpfLayout.setSpacing(false);
		timerSpfLayout.setPadding(false);
		timerSpfLayout.add(timerSpfFormLayout);
		return timerSpfLayout;
	}

	private VerticalLayout buildAreaAthenticationModeLayout() {
		passwordTypeComboBox = new ComboBox<>();
		passwordTypeComboBox.setWidthFull();
		passwordTypeComboBox.setItems(
				Arrays.asList(PasswordType.None, PasswordType.Simple, PasswordType.MD5, PasswordType.KeyChain));
		passwordTypeComboBox.addValueChangeListener(event -> handleAreaAuthPasswordTypeSelection());
		passwordField = new TextField();
		passwordField.setWidthFull();
		passwordFieldRegistration = null;
		authenticationPasswordTypeComboBox = new ComboBox<>();
		authenticationPasswordTypeComboBox.setWidthFull();
		authenticationPasswordTypeComboBox.setItems(AuthenticationPasswordType.getAuthenticationPasswordTypes());
		authenticatedPacketsComboBox = new ComboBox<>();
		authenticatedPacketsComboBox.setWidthFull();
		authenticatedPacketsComboBox.setItems(AuthenticationPacket.getAuthenticationPackets());

		this.areaAuthentificationFormLayout = new FormLayout();
		areaAuthentificationFormLayout.addFormItem(passwordTypeComboBox, PASSWORD_TYPE);
		areaAuthentificationFormLayout.addFormItem(passwordField, PASSWORD);
		areaAuthentificationFormLayout.addFormItem(authenticationPasswordTypeComboBox, AUTHENTICATION_PASSWORD_TYPE);
		areaAuthentificationFormLayout.addFormItem(authenticatedPacketsComboBox, AUTHENTICATED_PACKET);

		VerticalLayout areaAuthentificationLayout = new VerticalLayout();
		areaAuthentificationLayout.setSpacing(false);
		areaAuthentificationLayout.setPadding(false);
		areaAuthentificationLayout.add(areaAuthentificationFormLayout);
		return areaAuthentificationLayout;
	}

	private VerticalLayout buildAutoCostLayout() {
		autoCostCheckbox = new Checkbox();

		this.autoCostFormLayout = new FormLayout();
		autoCostFormLayout.addFormItem(autoCostCheckbox, AUTO_COST);

		VerticalLayout autoCostLayout = new VerticalLayout();
		autoCostLayout.setMargin(false);
		autoCostLayout.setPadding(false);
		autoCostLayout.add(autoCostFormLayout);
		return autoCostLayout;
	}

	private VerticalLayout buildBandwidthReferenceLayout() {
		bandwidthReferenceField = new NumberField();
		bandwidthReferenceField.setWidthFull();

		this.bandwithReferenceFormLayout = new FormLayout();
		bandwithReferenceFormLayout.addFormItem(bandwidthReferenceField, BANDWITH_REFERENCE);

		VerticalLayout bandwithReferenceLayout = new VerticalLayout();
		bandwithReferenceLayout.setMargin(false);
		bandwithReferenceLayout.setPadding(false);
		bandwithReferenceLayout.add(bandwithReferenceFormLayout);
		return bandwithReferenceLayout;
	}

	private VerticalLayout buildCircuitCostLayout() {
		circuitCostField = new IntegerField();
		circuitCostField.setWidthFull();
		circuitCostField.setMin(1);
		circuitCostField.setMax(16777215);
		circuitLevelComboBox = new ComboBox<>();
		circuitLevelComboBox.setWidthFull();
		circuitLevelComboBox.setItems(levels12);

		this.circuitCostFormLayout = new FormLayout();
		circuitCostFormLayout.addFormItem(circuitCostField, COST);
		circuitCostFormLayout.addFormItem(circuitLevelComboBox, LEVEL);

		VerticalLayout circuitCostLayout = new VerticalLayout();
		circuitCostLayout.setMargin(false);
		circuitCostLayout.setPadding(false);
		circuitCostLayout.add(circuitCostFormLayout);
		return circuitCostLayout;
	}

	private VerticalLayout buildCircuitDefaultTagLayout() {
		circuitDefaultLevelComboBox = new ComboBox<>();
		circuitDefaultLevelComboBox.setWidthFull();
		circuitDefaultLevelComboBox.setItems(levels12);
		circuitDefaultTagField = new NumberField();
		circuitDefaultTagField.setWidthFull();
		circuitDefaultTagField.setMin(1);
		circuitDefaultTagField.setMax(4294967295l);

		this.circuitDefaultTagFormLayout = new FormLayout();
		circuitDefaultTagFormLayout.addFormItem(circuitDefaultTagField, TAG);
		circuitDefaultTagFormLayout.addFormItem(circuitDefaultLevelComboBox, LEVEL);

		VerticalLayout circuitDefaultTagLayout = new VerticalLayout();
		circuitDefaultTagLayout.setMargin(false);
		circuitDefaultTagLayout.setPadding(false);
		circuitDefaultTagLayout.add(circuitDefaultTagFormLayout);
		return circuitDefaultTagLayout;
	}

	private VerticalLayout buildDefaultRouteAdvLayout() {
		defaultRouteAdvComboBox = new ComboBox<>();
		defaultRouteAdvComboBox.setWidthFull();
		defaultRouteAdvComboBox.setRequiredIndicatorVisible(true);
		defaultRouteAdvComboBox.setItems(DefaultRouteAdvMethod.getDefaultRouteAdvMethods());
		defaultRouteAdvComboBox.setValue(null);
		defaultRouteAdvComboBox.addValueChangeListener(event -> handleDefaultRouteAdvMethod());

		defaultRouteAdvPolicyComboBox = new ComboBox<>();
		defaultRouteAdvPolicyComboBox.setWidthFull();
		defaultRouteAdvPolicyComboBox.setEnabled(false);
		defaultRouteAdvPolicyComboBox.setItems(routeMapNames);

		defaultRouteAdvCostField = new NumberField();
		defaultRouteAdvCostField.setWidthFull();
		defaultRouteAdvCostField.setMin(0);
		defaultRouteAdvCostField.setMax(4261412864l);
		defaultRouteAdvTagField = new NumberField();
		defaultRouteAdvTagField.setWidthFull();
		defaultRouteAdvTagField.setMin(1);
		defaultRouteAdvTagField.setMax(4294967295l);

		defaultRouteAdvLevelComboBox = new ComboBox<>();
		defaultRouteAdvLevelComboBox.setWidthFull();
		defaultRouteAdvLevelComboBox.setItems(levels);
		defaultRouteAdvLevelComboBox.setValue(null);
		defaultRouteAdvLearningCheckbox = new Checkbox();

		this.defaultRouteAdvertiseFormLayout = new FormLayout();
		defaultRouteAdvertiseFormLayout.addFormItem(defaultRouteAdvComboBox, METHOD);
		defaultRouteAdvertiseFormLayout.addFormItem(defaultRouteAdvPolicyComboBox, ROUTE_POLICY_NAME);
		defaultRouteAdvertiseFormLayout.addFormItem(defaultRouteAdvCostField, COST);
		defaultRouteAdvertiseFormLayout.addFormItem(defaultRouteAdvTagField, TAG);
		defaultRouteAdvertiseFormLayout.addFormItem(defaultRouteAdvLevelComboBox, LEVEL);
		defaultRouteAdvertiseFormLayout.addFormItem(defaultRouteAdvLearningCheckbox, AVOID_LEARNING);

		VerticalLayout defaultRouteAdvertiseLayout = new VerticalLayout();
		defaultRouteAdvertiseLayout.setMargin(false);
		defaultRouteAdvertiseLayout.setPadding(false);
		defaultRouteAdvertiseLayout.add(defaultRouteAdvertiseFormLayout);
		return defaultRouteAdvertiseLayout;
	}

	private VerticalLayout buildDescriptionLayout() {
		descriptionField = new TextField();
		descriptionField.setWidthFull();
		descriptionField.setMaxLength(80);

		this.descriptionFormLayout = new FormLayout();
		descriptionFormLayout.addFormItem(descriptionField, DESCRIPTION);

		VerticalLayout descriptionLayout = new VerticalLayout();
		descriptionLayout.setMargin(false);
		descriptionLayout.setPadding(false);
		descriptionLayout.add(descriptionFormLayout);
		return descriptionLayout;
	}

	private VerticalLayout buildDomainAuthModeLayout() {
		domainAthModePasswordTypeComboBox = new ComboBox<>();
		domainAthModePasswordTypeComboBox.setWidthFull();
		domainAthModePasswordTypeComboBox.setItems(
				Arrays.asList(PasswordType.None, PasswordType.Simple, PasswordType.MD5, PasswordType.KeyChain));
		domainAthModePasswordTypeComboBox.setValue(null);
		domainAthModePasswordTypeComboBox.addValueChangeListener(event -> handleDomainAuthModePasswordTypeSelection());

		domainAthModePasswordField = new TextField();
		domainAthModePasswordField.setWidthFull();
		domainAthModePasswordFieldRegistration = null;

		domainAthModeAthPasswordTypeComboBox = new ComboBox<>();
		domainAthModeAthPasswordTypeComboBox.setWidthFull();
		domainAthModeAthPasswordTypeComboBox.setItems(AuthenticationPasswordType.getAuthenticationPasswordTypes());
		domainAthModePasswordTypeComboBox.setValue(null);
		domainAthModeAthPacketsComboBox = new ComboBox<>();
		domainAthModeAthPacketsComboBox.setWidthFull();
		domainAthModeAthPacketsComboBox.setItems(AuthenticationPacket.getAuthenticationPackets());
		domainAthModeAthPacketsComboBox.setValue(null);

		this.domainAuthentificationModeFormLayout = new FormLayout();
		domainAuthentificationModeFormLayout.addFormItem(domainAthModePasswordTypeComboBox, PASSWORD_TYPE);
		domainAuthentificationModeFormLayout.addFormItem(domainAthModePasswordField, PASSWORD);
		domainAuthentificationModeFormLayout.addFormItem(domainAthModeAthPasswordTypeComboBox,
				AUTHENTICATION_PASSWORD_TYPE);
		domainAuthentificationModeFormLayout.addFormItem(domainAthModeAthPacketsComboBox, AUTHENTICATED_PACKET);

		VerticalLayout domainAuthentificationModeLayout = new VerticalLayout();
		domainAuthentificationModeLayout.setMargin(false);
		domainAuthentificationModeLayout.setPadding(false);
		domainAuthentificationModeLayout.add(domainAuthentificationModeFormLayout);
		return domainAuthentificationModeLayout;
	}

	private VerticalLayout buildFilterPolicyExportLayout() {
		// acl number
		aclNumberExpField = new IntegerField();
		aclNumberExpField.setWidthFull();
		aclNumberExpField.setMin(1);
		aclNumberExpField.setMax(2999);
		aclNumberExpField.setEnabled(false);

		// acl name
		aclNameExpField = new TextField();
		aclNameExpField.setWidthFull();
		aclNameExpField.setMaxLength(32);
		aclNameExpField.setEnabled(false);
		preventSpaces(aclNameExpField);

		ipPrefixNameExpField = new TextField();
		ipPrefixNameExpField.setWidthFull();
		ipPrefixNameExpField.setMaxLength(169);
		ipPrefixNameExpField.setEnabled(false);
		preventSpaces(ipPrefixNameExpField);

		policyRoutePolicyExpComboBox = new ComboBox<String>();
		policyRoutePolicyExpComboBox.setWidthFull();
		policyRoutePolicyExpComboBox.setItems(routeMapNames);
		policyRoutePolicyExpComboBox.setEnabled(false);

		protocolExpComboBox = new ComboBox<>();
		protocolExpComboBox.setWidthFull();
		protocolExpComboBox.setItems(FilterPolicyProtocol.getFilterPolicyProtocols());
		protocolExpComboBox.setValue(null);
		protocolExpComboBox.addValueChangeListener(event -> handleProtocolExpChange());

		filterPolicyEXProcessIdField = new IntegerField();
		filterPolicyEXProcessIdField.setWidthFull();
		filterPolicyEXProcessIdField.setMin(1);
		filterPolicyEXProcessIdField.setMax(65535);
		filterPolicyEXProcessIdField.setEnabled(false);

		expRadioGroup = new RadioButtonGroup<>();
		expRadioGroup.setItems(ACL_NUMBER, ACL_NAME, IP_PREFIX_NAME, ROUTE_POLICY_NAME);
		expRadioGroup.addValueChangeListener(event -> handleExpRadioGrp());
		expRadioGroup.setValue(ACL_NUMBER);

		this.filterPolicyExportFormLayout = new FormLayout();
		filterPolicyExportFormLayout.add(expRadioGroup);
		filterPolicyExportFormLayout.setColspan(expRadioGroup, 3);
		filterPolicyExportFormLayout.addFormItem(aclNumberExpField, ACL_NUMBER);
		filterPolicyExportFormLayout.addFormItem(aclNameExpField, ACL_NAME);
		filterPolicyExportFormLayout.addFormItem(ipPrefixNameExpField, IP_PREFIX_NAME);
		filterPolicyExportFormLayout.addFormItem(policyRoutePolicyExpComboBox, ROUTE_POLICY_NAME);
		filterPolicyExportFormLayout.addFormItem(protocolExpComboBox, PROTOCOL);
		filterPolicyExportFormLayout.addFormItem(filterPolicyEXProcessIdField, PROCESS_ID);

		VerticalLayout filterPolicyExportLayout = new VerticalLayout();
		filterPolicyExportLayout.setMargin(false);
		filterPolicyExportLayout.setPadding(false);
		filterPolicyExportLayout.add(filterPolicyExportFormLayout);
		return filterPolicyExportLayout;
	}

	private VerticalLayout buildFilterPolicyImportLayout() {
		// 1 - 2999
		aclNumberImpField = new IntegerField();
		aclNumberImpField.setWidthFull();

		// max 32
		aclNameImpField = new TextField();
		aclNameImpField.setWidthFull();
		preventSpaces(aclNameImpField);

		ipPrefixNameImpField = new TextField();
		ipPrefixNameImpField.setWidthFull();
		preventSpaces(ipPrefixNameImpField);

		policyRoutePolicyImpComboBox = new ComboBox<String>();
		policyRoutePolicyImpComboBox.setWidthFull();
		policyRoutePolicyImpComboBox.setItems(routeMapNames);

		impRadioGroup = new RadioButtonGroup<>();
		impRadioGroup.setItems(ACL_NUMBER, ACL_NAME, IP_PREFIX_NAME, ROUTE_POLICY_NAME);
		impRadioGroup.addValueChangeListener(event -> handleImpRadioGrp());
		impRadioGroup.setValue(ACL_NUMBER);

		this.filterPolicyImportFormLayout = new FormLayout();
		filterPolicyImportFormLayout.add(impRadioGroup);
		filterPolicyImportFormLayout.setColspan(impRadioGroup, 3);
		filterPolicyImportFormLayout.addFormItem(aclNumberImpField, ACL_NUMBER);
		filterPolicyImportFormLayout.addFormItem(aclNameImpField, ACL_NAME);
		filterPolicyImportFormLayout.addFormItem(ipPrefixNameImpField, IP_PREFIX_NAME);
		filterPolicyImportFormLayout.addFormItem(policyRoutePolicyImpComboBox, ROUTE_POLICY_NAME);

		VerticalLayout filterPolicyImportLayout = new VerticalLayout();
		filterPolicyImportLayout.setMargin(false);
		filterPolicyImportLayout.setPadding(false);
		filterPolicyImportLayout.add(filterPolicyImportFormLayout);
		return filterPolicyImportLayout;
	}

	private VerticalLayout buildFrrLayout() {
		policyRoutePolicyFrrComboBox = new ComboBox<String>();
		policyRoutePolicyFrrComboBox.setWidthFull();
		policyRoutePolicyFrrComboBox.setItems(routeMapNames);

		frrCheckbox = new Checkbox();
		frrCheckbox.addValueChangeListener(event -> handleFrrChange());
		frrCheckbox.setValue(false);
		handleFrrChange();

		this.frrFormLayout = new FormLayout();
		frrFormLayout.addFormItem(policyRoutePolicyFrrComboBox, ROUTE_POLICY_NAME);

		VerticalLayout frrLayout = new VerticalLayout();
		frrLayout.setMargin(false);
		frrLayout.setPadding(false);
		frrLayout.add(frrFormLayout);
		return frrLayout;
	}

	private VerticalLayout buildImportRouteLayout() {
		importRouteProtocolComboBox = new ComboBox<>();
		importRouteProtocolComboBox.setWidthFull();
		importRouteProtocolComboBox.setItems(FilterPolicyProtocol.getFilterPolicyProtocols());
		importRouteProtocolComboBox.setValue(null);

		// 1 - 65535
		importRouteProcessIdField = new IntegerField();
		importRouteProcessIdField.setWidthFull();

		// 0 - 4261412864l
		importRouteCostField = new NumberField();
		importRouteCostField.setWidthFull();

		importRouteCostTypeComboBox = new ComboBox<>();
		importRouteCostTypeComboBox.setWidthFull();
		importRouteCostTypeComboBox.setItems(CostType.getCostTypes());
		importRouteCostTypeComboBox.setValue(null);

		// 1 - 4294967295l
		importRouteTagField = new NumberField();
		importRouteTagField.setWidthFull();

		importRoutePolicyComboBox = new ComboBox<String>();
		importRoutePolicyComboBox.setWidthFull();
		importRoutePolicyComboBox.setItems(routeMapNames);
		importRoutePolicyComboBox.setValue(null);

		importRouteLevelComboBox = new ComboBox<>();
		importRouteLevelComboBox.setWidthFull();
		importRouteLevelComboBox.setItems(levels12);
		importRouteLevelComboBox.setValue(null);

		importRouteInheritCostCheckbox = new Checkbox();
		importRouteInheritCostCheckbox.setWidthFull();
		importRouteInheritCostCheckbox.addValueChangeListener(event -> handleImportInheritCostChange());

		this.importRouteFormLayout = new FormLayout();
		importRouteFormLayout.addFormItem(importRouteProtocolComboBox, PROTOCOL);
		importRouteFormLayout.addFormItem(importRouteProcessIdField, PROCESS_ID);
		importRouteFormLayout.addFormItem(importRouteCostField, COST);
		importRouteFormLayout.addFormItem(importRouteCostTypeComboBox, COSt_TYPE);
		importRouteFormLayout.addFormItem(importRouteTagField, TAG);
		importRouteFormLayout.addFormItem(importRoutePolicyComboBox, ROUTE_POLICY_NAME);
		importRouteFormLayout.addFormItem(importRouteLevelComboBox, LEVEL);
		importRouteFormLayout.addFormItem(importRouteInheritCostCheckbox, INHERIT_COST);

		VerticalLayout importRouteLayout = new VerticalLayout();
		importRouteLayout.setMargin(false);
		importRouteLayout.setPadding(false);
		importRouteLayout.add(importRouteFormLayout);
		return importRouteLayout;
	}

	private VerticalLayout buildImportRouteIsisLayout() {
		importRouteIsisLevelComboBox = new ComboBox<>();
		importRouteIsisLevelComboBox.setWidthFull();
		importRouteIsisLevelComboBox.setItems(IsisLevelIntoLevel.getIsisLevelIntoLevels());
		importRouteIsisLevelComboBox.setValue(null);

		// 1 - 2999
		aclNumberImpIsisField = new IntegerField();
		aclNumberImpIsisField.setWidthFull();

		// 32
		aclNameImpIsisField = new TextField();
		aclNameImpIsisField.setWidthFull();
		aclNameImpIsisField.setMaxLength(32);
		preventSpaces(aclNameImpIsisField);

		ipPrefixNameImpIsisField = new TextField();
		ipPrefixNameImpIsisField.setWidthFull();
		preventSpaces(ipPrefixNameImpIsisField);

		policyRoutePolicyImpIsisComboBox = new ComboBox<String>();
		policyRoutePolicyImpIsisComboBox.setWidthFull();
		policyRoutePolicyImpIsisComboBox.setItems(routeMapNames);

		// 1 - 4294967295l
		importRouteTagIsisField = new NumberField();
		importRouteTagIsisField.setWidthFull();

		impRouteIsisRadioGroup = new RadioButtonGroup<String>();
		impRouteIsisRadioGroup.setItems(ACL_NUMBER, ACL_NAME, IP_PREFIX_NAME, ROUTE_POLICY_NAME);
		impRouteIsisRadioGroup.addValueChangeListener(event -> handleImpRouteIsisRadioGrp());
		impRouteIsisRadioGroup.setValue(ACL_NUMBER);

		this.importRouteIsisFormLayout = new FormLayout();
		importRouteIsisFormLayout.addFormItem(importRouteIsisLevelComboBox, LEVEL);
		importRouteIsisFormLayout.add(impRouteIsisRadioGroup);
		importRouteIsisFormLayout.setColspan(impRouteIsisRadioGroup, 3);
		importRouteIsisFormLayout.addFormItem(aclNumberImpIsisField, ACL_NUMBER);
		importRouteIsisFormLayout.addFormItem(aclNameImpIsisField, ACL_NAME);
		importRouteIsisFormLayout.addFormItem(ipPrefixNameImpIsisField, IP_PREFIX_NAME);
		importRouteIsisFormLayout.addFormItem(policyRoutePolicyImpIsisComboBox, ROUTE_POLICY_NAME);
		importRouteIsisFormLayout.addFormItem(importRouteTagIsisField, TAG);

		VerticalLayout importRouteIsisLayout = new VerticalLayout();
		importRouteIsisLayout.setMargin(false);
		importRouteIsisLayout.setPadding(false);
		importRouteIsisLayout.add(importRouteIsisFormLayout);
		return importRouteIsisLayout;
	}

	private VerticalLayout buildLocalMtFilterPolicyLayout() {
		// 1 - 2999
		aclNumberLocalMtField = new IntegerField();
		aclNumberLocalMtField.setWidthFull();

		// 32
		aclNameLocalMtField = new TextField();
		aclNameLocalMtField.setWidthFull();
		aclNameLocalMtField.setMaxLength(32);

		ipPrefixNameLocalMtField = new TextField();
		ipPrefixNameLocalMtField.setWidthFull();
		preventSpaces(ipPrefixNameLocalMtField);

		localMtFilterPolicyRadioGroup = new RadioButtonGroup<String>();
		localMtFilterPolicyRadioGroup.setItems(ACL_NUMBER, ACL_NAME, IP_PREFIX_NAME);
		localMtFilterPolicyRadioGroup.addValueChangeListener(event -> handleLocalMtFilterPolicyRadioGrp());
		localMtFilterPolicyRadioGroup.setValue(ACL_NUMBER);

		this.localMtFilterPolicyFormLayout = new FormLayout();
		localMtFilterPolicyFormLayout.add(localMtFilterPolicyRadioGroup);
		localMtFilterPolicyFormLayout.setColspan(localMtFilterPolicyRadioGroup, 3);
		localMtFilterPolicyFormLayout.addFormItem(aclNumberLocalMtField, ACL_NUMBER);
		localMtFilterPolicyFormLayout.addFormItem(aclNameLocalMtField, ACL_NAME);
		localMtFilterPolicyFormLayout.addFormItem(ipPrefixNameLocalMtField, IP_PREFIX_NAME);

		VerticalLayout localMtFilterPolicyLayout = new VerticalLayout();
		localMtFilterPolicyLayout.setMargin(false);
		localMtFilterPolicyLayout.setPadding(false);
		localMtFilterPolicyLayout.add(localMtFilterPolicyFormLayout);
		return localMtFilterPolicyLayout;
	}

	private VerticalLayout buildLoopFreeAlternateLayout() {
		routeIsisLevelLoopFreeComboBox = new ComboBox<>();
		routeIsisLevelLoopFreeComboBox.setWidthFull();
		routeIsisLevelLoopFreeComboBox.setItems(levels);
		routeIsisLevelLoopFreeComboBox.setValue(null);

		this.loopFreeAlternateFormLayout = new FormLayout();
		loopFreeAlternateFormLayout.addFormItem(routeIsisLevelLoopFreeComboBox, LEVEL);

		VerticalLayout loopFreeAlternateLayout = new VerticalLayout();
		loopFreeAlternateLayout.setMargin(false);
		loopFreeAlternateLayout.setPadding(false);
		loopFreeAlternateLayout.add(loopFreeAlternateFormLayout);
		return loopFreeAlternateLayout;
	}

	private VerticalLayout buildLspFragmentsExtendLayout() {
		lspFragmentExtendModeComboBox = new ComboBox<>();
		lspFragmentExtendModeComboBox.setWidthFull();
		lspFragmentExtendModeComboBox.setItems(LspFragmentExtendMode.getLspFragmentExtendModes());
		lspFragmentExtendModeComboBox.setValue(null);

		lspRouteLevelComboBox = new ComboBox<>();
		lspRouteLevelComboBox.setWidthFull();
		lspRouteLevelComboBox.setItems(levels);
		lspRouteLevelComboBox.setValue(null);

		this.lspFragmentsExtendFormLayout = new FormLayout();
		lspFragmentsExtendFormLayout.addFormItem(lspFragmentExtendModeComboBox, MODE);
		lspFragmentsExtendFormLayout.addFormItem(lspRouteLevelComboBox, LEVEL);

		VerticalLayout lspFragmentsExtendLayout = new VerticalLayout();
		lspFragmentsExtendLayout.setMargin(false);
		lspFragmentsExtendLayout.setPadding(false);
		lspFragmentsExtendLayout.add(lspFragmentsExtendFormLayout);
		return lspFragmentsExtendLayout;
	}

	private VerticalLayout buildLspLengthLayout() {
		lspLenghtType = new ComboBox<>();
		lspLenghtType.setWidthFull();
		lspLenghtType.setItems(LspLenghtType.getLspLenghtTypes());
		lspLenghtType.setValue(null);

		// 1 - 16394
		lspLenghtMaxSize = new IntegerField();
		lspLenghtMaxSize.setWidthFull();

		this.lspLengthFormLayout = new FormLayout();
		lspLengthFormLayout.addFormItem(lspLenghtType, LSP_TYPE);
		lspLengthFormLayout.addFormItem(lspLenghtMaxSize, MAX_SIZE);

		VerticalLayout lspLengthLayout = new VerticalLayout();
		lspLengthLayout.setMargin(false);
		lspLengthLayout.setPadding(false);
		lspLengthLayout.add(lspLengthFormLayout);
		return lspLengthLayout;
	}

	private VerticalLayout buildMaximumLoadBalancingLayout() {
		// 1 - 32
		maximumLoadBalancingNumber = new IntegerField();
		maximumLoadBalancingNumber.setWidthFull();
		maximumLoadBalancingNumber.setValue(32);

		this.maximumLoadBalancingFormLayout = new FormLayout();
		maximumLoadBalancingFormLayout.addFormItem(maximumLoadBalancingNumber, MAXIMUM_LOAD_BALANCING);

		VerticalLayout maximumLoadBalancingLayout = new VerticalLayout();
		maximumLoadBalancingLayout.setMargin(false);
		maximumLoadBalancingLayout.setPadding(false);
		maximumLoadBalancingLayout.add(maximumLoadBalancingFormLayout);
		return maximumLoadBalancingLayout;
	}

	private VerticalLayout buildPrefixPriorityLayout() {
		prefixPriorityLevelComboBox = new ComboBox<>();
		prefixPriorityLevelComboBox.setWidthFull();
		prefixPriorityLevelComboBox.setItems(levels12);
		prefixPriorityLevelComboBox.setValue(null);

		prefixPriorityComboBox = new ComboBox<>();
		prefixPriorityComboBox.setWidthFull();
		prefixPriorityComboBox.setItems(PrefixPriority.getLspLenghtTypes());
		prefixPriorityComboBox.setValue(null);

		prefixPriorityNameField = new TextField();
		prefixPriorityNameField.setWidthFull();
		preventSpaces(prefixPriorityNameField);

		// 1 - 4294967295l
		prefixPriorityTagField = new NumberField();
		prefixPriorityTagField.setWidthFull();

		prefixPriorityRadioGroup = new RadioButtonGroup<String>();
		prefixPriorityRadioGroup.setItems(PREFIX_NAME, TAG_VALUE);
		prefixPriorityRadioGroup.addValueChangeListener(event -> handlePrefixPriorityRadioGrp());
		prefixPriorityRadioGroup.setValue(PREFIX_NAME);

		this.prefixPriorityFormLayout = new FormLayout();
		prefixPriorityFormLayout.addFormItem(prefixPriorityLevelComboBox, LEVEL);
		prefixPriorityFormLayout.addFormItem(prefixPriorityComboBox, PRIORITY);
		prefixPriorityFormLayout.add(prefixPriorityRadioGroup);
		prefixPriorityFormLayout.setColspan(prefixPriorityRadioGroup, 3);
		prefixPriorityFormLayout.addFormItem(prefixPriorityNameField, PREFIX_NAME);
		prefixPriorityFormLayout.addFormItem(prefixPriorityTagField, TAG_VALUE);

		VerticalLayout prefixPriorityLayout = new VerticalLayout();
		prefixPriorityLayout.setMargin(false);
		prefixPriorityLayout.setPadding(false);
		prefixPriorityLayout.add(prefixPriorityFormLayout);
		return prefixPriorityLayout;
	}

	private VerticalLayout buildSetOverloadLayout() {
		setOverLoadStartUpCheckbox = new Checkbox();

		// 1 - 86400
		setOverLoadTimeOut1Field = new IntegerField();
		setOverLoadTimeOut1Field.setWidthFull();
		setOverLoadTimeOut1Field.setValue(600);

		setOverLoadNbrSysIdField = new IntegerField();
		setOverLoadNbrSysIdField.setWidthFull();

		// 1 - 86400
		setOverLoadTimeOut2Field = new IntegerField();
		setOverLoadTimeOut2Field.setWidthFull();
		setOverLoadTimeOut2Field.setValue(1200);

		setOverLoadWaitForBgpCheckbox = new Checkbox();

		setOverLoadAllowComboBox = new ComboBox<>();
		setOverLoadAllowComboBox.setWidthFull();
		setOverLoadAllowComboBox.setItems(OverLoadAllow.getOverLoadAllows());

		this.setOverLoadFormLayout = new FormLayout();
		setOverLoadFormLayout.addFormItem(setOverLoadTimeOut1Field, TIMEOUT_1);
		setOverLoadFormLayout.addFormItem(setOverLoadNbrSysIdField, NBR_SYSTEM);
		setOverLoadFormLayout.addFormItem(setOverLoadTimeOut2Field, TIMEOUT_2);
		setOverLoadFormLayout.addFormItem(setOverLoadAllowComboBox, ALLOW);
		setOverLoadFormLayout.addFormItem(setOverLoadWaitForBgpCheckbox, WAIT_FOR);
		setOverLoadFormLayout.addFormItem(setOverLoadStartUpCheckbox, ON_STARTUP);

		VerticalLayout setOverLoadLayout = new VerticalLayout();
		setOverLoadLayout.setMargin(false);
		setOverLoadLayout.setPadding(false);
		setOverLoadLayout.add(setOverLoadFormLayout);
		return setOverLoadLayout;
	}

	private VerticalLayout buildSnpAgentTrapEnableFeatureNameLayout() {
		snpAgentTrapNameField = new TextField();
		snpAgentTrapNameField.setWidthFull();
		snpAgentIsisChangCheckbox = new Checkbox();
		snpAgentIsisMisMatchCheckbox = new Checkbox();
		snpAgentIsisAttemptCheckbox = new Checkbox();
		snpAgentIsisAthFailureCheckbox = new Checkbox();
		snpAgentIsisAthTypeFailureCheckbox = new Checkbox();
		snpAgentIsisCorruptedCheckbox = new Checkbox();
		snpAgentIsisDBOverLoadCheckbox = new Checkbox();
		snpAgentIsisDlenMismatchCheckbox = new Checkbox();
		snpAgentIsisLspToolCheckbox = new Checkbox();
		snpAgentIsisManualAddressCheckbox = new Checkbox();
		snpAgentIsisMaxAddressCheckbox = new Checkbox();
		snpAgentIsisOrigLspCheckbox = new Checkbox();
		snpAgentIsisOwnLspCheckbox = new Checkbox();
		snpAgentIsisProtocolSupportCheckbox = new Checkbox();
		snpAgentIsisRegectedCheckbox = new Checkbox();
		snpAgentIsisSequenceNumberCheckbox = new Checkbox();
		snpAgentIsisVersionSkewCheckbox = new Checkbox();

		snpAgentEnabledCheckbox = new Checkbox();
		snpAgentEnabledCheckbox.addValueChangeListener(event -> handleSnpAgentEnabledChange());
		snpAgentEnabledCheckbox.setValue(false);
		handleSnpAgentEnabledChange();

		this.snmpAgentTrapFormLayout = new FormLayout();
		snmpAgentTrapFormLayout.addFormItem(snpAgentTrapNameField, TRAP_NAME);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisChangCheckbox, ADJACENCY);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisMisMatchCheckbox, MISMATCH);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisAttemptCheckbox, ATTEMP);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisAthFailureCheckbox, AUTHENTICATION);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisAthTypeFailureCheckbox, AUTHENTICATION_TYPE);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisCorruptedCheckbox, CORRUPTED);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisDBOverLoadCheckbox, DATABASE_OVER);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisDlenMismatchCheckbox, IDLEN_MISMATCH);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisLspToolCheckbox, TOOL);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisManualAddressCheckbox, MANUAL_ADDRESS);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisMaxAddressCheckbox, AREA_ADDRESS);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisOrigLspCheckbox, BUFFSIZE);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisOwnLspCheckbox, LSP_PURGE);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisProtocolSupportCheckbox, PROTOCOL_SUPPORTED);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisRegectedCheckbox, REJECT_ADJACENCY);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisSequenceNumberCheckbox, SEQUENCE_NUMBER);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisVersionSkewCheckbox, VERSION_SKEW);
		snmpAgentTrapFormLayout.addFormItem(snpAgentIsisVersionSkewCheckbox, ALLOW);

		VerticalLayout snmpAgentTrapLayout = new VerticalLayout();
		snmpAgentTrapLayout.setMargin(false);
		snmpAgentTrapLayout.setPadding(false);
		snmpAgentTrapLayout.add(snmpAgentTrapFormLayout);
		return snmpAgentTrapLayout;
	}

	private VerticalLayout buildSpfPriorityLayout() {
		// 1 - 127
		spfPriorityField = new IntegerField();
		spfPriorityField.setWidthFull();

		this.spfPriorityFormLayout = new FormLayout();
		spfPriorityFormLayout.addFormItem(spfPriorityField, PRIORITY_VALUE);

		VerticalLayout spfPriorityLayout = new VerticalLayout();
		spfPriorityLayout.setMargin(false);
		spfPriorityLayout.setPadding(false);
		spfPriorityLayout.add(spfPriorityFormLayout);
		return spfPriorityLayout;
	}

	private VerticalLayout buildSpfDurationLayout() {
		// 1 - 5000
		spfDurationTimeField = new IntegerField();
		spfDurationTimeField.setWidthFull();
		spfDurationTimeField.setValue(2);

		this.spfDurationFormLayout = new FormLayout();
		spfDurationFormLayout.addFormItem(spfDurationTimeField, DURATION_TIME);

		VerticalLayout spfDurationLayout = new VerticalLayout();
		spfDurationLayout.setMargin(false);
		spfDurationLayout.setPadding(false);
		spfDurationLayout.add(spfDurationFormLayout);
		return spfDurationLayout;
	}

	private VerticalLayout buildSummaryLayout() {
		summaryIpAddressField = new TextField();
		summaryIpAddressField.setWidthFull();
		summaryMaskField = new TextField();
		summaryMaskField.setWidthFull();
		summaryAvoidFeedBackCheckbox = new Checkbox();
		summaryGenerateNullRouteCheckbox = new Checkbox();
		// 1 - 4294967295l
		summaryTagField = new NumberField();
		summaryTagField.setWidthFull();
		summaryLevelComboBox = new ComboBox<>();
		summaryLevelComboBox.setWidthFull();
		summaryLevelComboBox.setItems(levels);
		summaryLevelComboBox.setValue(null);

		this.summaryFormLayout = new FormLayout();
		summaryFormLayout.addFormItem(summaryIpAddressField, IP_ADDRESS);
		summaryFormLayout.addFormItem(summaryMaskField, MASK);
		summaryFormLayout.addFormItem(summaryTagField, TAG);
		summaryFormLayout.addFormItem(summaryLevelComboBox, LEVEL);
		summaryFormLayout.addFormItem(summaryAvoidFeedBackCheckbox, AVOID_FEEDBACK);
		summaryFormLayout.addFormItem(summaryGenerateNullRouteCheckbox, GENERATE_NULL_ROUTE);

		VerticalLayout summaryLayout = new VerticalLayout();
		summaryLayout.setMargin(false);
		summaryLayout.setPadding(false);
		summaryLayout.add(summaryFormLayout);
		return summaryLayout;
	}

	private VerticalLayout buildTimerLspMaxAgeLayout() {
		// 1 - 65535
		timerLspMaxAgeField = new IntegerField();
		timerLspMaxAgeField.setWidthFull();

		this.timerLspMaxAgeFormLayout = new FormLayout();
		timerLspMaxAgeFormLayout.addFormItem(timerLspMaxAgeField, AGE_TIME);

		VerticalLayout timerLspMaxAgeLayout = new VerticalLayout();
		timerLspMaxAgeLayout.setSpacing(false);
		timerLspMaxAgeLayout.setPadding(false);
		timerLspMaxAgeLayout.add(timerLspMaxAgeFormLayout);
		return timerLspMaxAgeLayout;
	}

	private VerticalLayout buildTimerLspRefreshLayout() {
		// 1 - 65535
		timerLspRefreshField = new IntegerField();
		timerLspRefreshField.setWidthFull();

		this.timerLspRefreshFormLayout = new FormLayout();
		timerLspRefreshFormLayout.addFormItem(timerLspRefreshField, REFRESH_TIME);

		VerticalLayout timerLspRefreshLayout = new VerticalLayout();
		timerLspRefreshLayout.setMargin(false);
		timerLspRefreshLayout.setPadding(false);
		timerLspRefreshLayout.add(timerLspRefreshFormLayout);
		return timerLspRefreshLayout;
	}

	private VerticalLayout buildVirutalSystemLayout() {
		virtualSystemField = new TextField();
		virtualSystemField.setWidthFull();

		this.virtualSystemFormLayout = new FormLayout();
		virtualSystemFormLayout.addFormItem(virtualSystemField, VIRTUAL_SYSTEM_ID);

		VerticalLayout virtualSystemLayout = new VerticalLayout();
		virtualSystemLayout.setSpacing(false);
		virtualSystemLayout.setPadding(false);
		virtualSystemLayout.add(virtualSystemFormLayout);
		return virtualSystemLayout;
	}

	private VerticalLayout buildNextHopLayout() {
		networkIpField = new TextField();
		networkIpField.setWidthFull();
		weightField = new TextField();
		weightField.setWidthFull();

		this.nextHopFormLayout = new FormLayout();
		nextHopFormLayout.addFormItem(networkIpField, NETWORK_IP);
		nextHopFormLayout.addFormItem(weightField, WEIGHT);

		nextHopLayout = new VerticalLayout();
		nextHopLayout.setSpacing(false);
		nextHopLayout.setPadding(false);
		nextHopLayout.add(nextHopFormLayout);

		HorizontalLayout nextHopHorizontalLayout = new HorizontalLayout();
		nextHopHorizontalLayout.setWidthFull();
		nextHopHorizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

//		 // Populate from DB
//		Set<IsisNextHop> existingHops = isisList.get(0).getNextHops();
//		for (IsisNextHop hop : existingHops) {
//			FormLayout row = createNewRow(hop.getNetworkIp(), hop.getWeight().toString());
//			nextHopLayout.add(row);
//		}

		Button addNextHopButton = new Button(ADD_NEW_ITEM);
		addNextHopButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		addNextHopButton.addClickListener(event -> {
			FormLayout newRow = createNewRow();
			nextHopLayout.addComponentAtIndex(nextHopLayout.getComponentCount() - 1, newRow);
		});
		nextHopHorizontalLayout.add(addNextHopButton);
		nextHopLayout.add(nextHopHorizontalLayout);

		return nextHopLayout;
	}

	private VerticalLayout buildFreeCommandslayout() {
		commandField = new TextField();
		commandField.setWidthFull();
		attributeField = new TextField();
		attributeField.setWidthFull();

		this.formLayoutFreeCommands = new FormLayout();
		formLayoutFreeCommands.addFormItem(commandField, COMMAND);
		formLayoutFreeCommands.addFormItem(attributeField, ATTRIBUTE);

		freeCommandsLayout = new VerticalLayout();
		freeCommandsLayout.setSpacing(false);
		freeCommandsLayout.setPadding(false);
		freeCommandsLayout.add(formLayoutFreeCommands);

		HorizontalLayout freeCommandsHorizontalLayout = new HorizontalLayout();
		freeCommandsHorizontalLayout.setWidthFull();
		freeCommandsHorizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

		Button addFreeCommandButton = new Button(ADD_NEW_ITEM);
		addFreeCommandButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		addFreeCommandButton.addClickListener(event -> {
			FormLayout newRow = createNewRow();
			freeCommandsLayout.addComponentAtIndex(freeCommandsLayout.getComponentCount() - 1, newRow);
		});

		freeCommandsHorizontalLayout.add(addFreeCommandButton);
		freeCommandsLayout.add(freeCommandsHorizontalLayout);
		return freeCommandsLayout;
	}

	private VerticalLayout buildPreferenceLayout() {
		preferenceField = new TextField();
		preferenceField.setWidthFull();
		policyNameField = new TextField();
		policyNameField.setWidthFull();

		this.formLayoutPreference = new FormLayout();
		formLayoutPreference.addFormItem(preferenceField, PREFERENCE);
		formLayoutPreference.addFormItem(policyNameField, POLICY_NAME);

		preferenceLayout = new VerticalLayout();
		preferenceLayout.setSpacing(false);
		preferenceLayout.setPadding(false);
		preferenceLayout.add(formLayoutPreference);

		HorizontalLayout preferenceHorizontalLayout = new HorizontalLayout();
		preferenceHorizontalLayout.setWidthFull();
		preferenceHorizontalLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

		Button preferenceButton = new Button(ADD_NEW_ITEM);
		preferenceButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		preferenceButton.addClickListener(event -> {
			FormLayout newRow = createNewRow();
			preferenceLayout.addComponentAtIndex(preferenceLayout.getComponentCount() - 1, newRow);
		});

		preferenceHorizontalLayout.add(preferenceButton);
		preferenceLayout.add(preferenceHorizontalLayout);
		return preferenceLayout;
	}

	private VerticalLayout buildLogPeerChangeLayout() {
		logPeerChangeField = new TextField();
		logPeerChangeField.setWidthFull();
		logPeerChangeTopologyCheckbox = new Checkbox();
		logPeerChangeTopologyCheckbox.setWidthFull();

		logPeerChangeEnabledCheckbox = new Checkbox();
		logPeerChangeEnabledCheckbox.setWidthFull();
		logPeerChangeEnabledCheckbox.addValueChangeListener(event -> handleLogPeerChangeChange());
		logPeerChangeEnabledCheckbox.setValue(false);
		handleLogPeerChangeChange();

		this.logPeerChangeFormLayout = new FormLayout();
		logPeerChangeFormLayout.addFormItem(logPeerChangeField, LOG_PEER_CHANGE);
		logPeerChangeFormLayout.addFormItem(logPeerChangeTopologyCheckbox, TOPOLOGY);

		VerticalLayout logPeerChangeLayout = new VerticalLayout();
		logPeerChangeLayout.setMargin(false);
		logPeerChangeLayout.setPadding(false);
		logPeerChangeLayout.add(logPeerChangeFormLayout);
		return logPeerChangeLayout;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private ComboBox<PossibleIsisLevel> createPossibleIsisLevelComboBox() {
		ComboBox<PossibleIsisLevel> possibleIsisLevelComboBox = new ComboBox<>();
		possibleIsisLevelComboBox.setWidthFull();
		possibleIsisLevelComboBox.setItems(PossibleIsisLevel.values());
		possibleIsisLevelComboBox.setItemLabelGenerator(
				item -> item != null && item.name().toString() != null ? item.name().toString() : "");
		return possibleIsisLevelComboBox;
	}

	public VerticalLayout getIsisLayout() {
		return isisLayout;
	}

	public String validate() {
		return null;
	}

	private void initRouteMapNames() {
//		if (routeMapNames == null)
//			routeMapNames = new ArrayList<String>();
//		else
		routeMapNames.clear();
		for (RouteMap routeMap : routeMapService.findByVersionIdAndNodeId(versionId, invNetworkElement.getId())) {
			routeMapNames.add(routeMap.toString());
		}

		refreshComboBoxes(defaultRouteAdvPolicyComboBox);
		refreshComboBoxes(policyRoutePolicyExpComboBox);
		refreshComboBoxes(policyRoutePolicyFrrComboBox);
		refreshComboBoxes(policyRoutePolicyImpComboBox);
		refreshComboBoxes(policyRoutePolicyImpIsisComboBox);
	}

	private void refreshComboBoxes(ComboBox<String> box) {
		if (box != null) {
			String selectedItem = box.getValue() != null ? box.getValue() : null;
			box.clear();
			box.setItems(routeMapNames);
			if (routeMapNames.contains(selectedItem))
				box.setValue(selectedItem);
		}
	}

	private void resetAttibutes(boolean clearList) {
//		this.isis = null;
//		
//		if(clearList)
//		{
//			listModel.removeAllElements();
//			isisMap.clear();
//		}
//		txtNasap.reset();
		refillVpns();
		nsapField.setValue(null);
		binder.setBean(new IsisRoutingProtocol());
	}

	private void fillData(IsisRoutingProtocol routingProtocol) {
		refillVpns();
		if (routingProtocol == null)
			return;

		// attributes
		processIdField.setValue(routingProtocol.getProcessId() != null ? routingProtocol.getProcessId() : null);
		vpnVrfCombobox.setValue(routingProtocol.getVpn() != null ? routingProtocol.getVpn() : "");
		routerIdField.setValue(routingProtocol.getRouterId() == null
				? (IPAddressValidation.validateAddressFormat(invNetworkElement.getObjectId()) ? invNetworkElement.getObjectId() : "")
				: routingProtocol.getRouterId());
		subDomainField.setValue(routingProtocol.getSubDomain() == null ? "" : routingProtocol.getSubDomain());
		nsapField.setValue(routingProtocol.getNsap() == null ? "" : routingProtocol.getNsap());
		fillNsapField(routingProtocol);
		levelComboBox.setValue(routingProtocol.getPossibleLevel());
		netUsedCheckbox.setValue(routingProtocol.getIsNetUsed() == null ? false : routingProtocol.getIsNetUsed());
		anyIsCheckbox.setValue((routingProtocol.getAnyIs() == null ? false : routingProtocol.getAnyIs()));

		// graceful restart
		gracefulRestartCheckbox.setValue(routingProtocol.getGracefulRestartEnable() == null ? false
				: routingProtocol.getGracefulRestartEnable());
		gracefulRestartInternalValueField.setValue(routingProtocol.getGracefulRestartInternalValue() != null
				? routingProtocol.getGracefulRestartInternalValue()
				: null);
		gracefulRestartSuppressSaCheckbox.setValue(routingProtocol.getGracefulRestartSuppressSa() == null ? false
				: routingProtocol.getGracefulRestartSuppressSa());

		// cost-style
		costStyleComboBox.setValue(routingProtocol.getCostStyle() == null ? null : routingProtocol.getCostStyle());
		relaxSpfLimitCheckbox.setValue(routingProtocol.getCodeStyleRelaxSpfLimit() == null ? false
				: routingProtocol.getCodeStyleRelaxSpfLimit());

		// traffic-eng
		trafficEngLevelComboBox
				.setValue(routingProtocol.getTrafficEngLevel() == null ? null : routingProtocol.getTrafficEngLevel());

		// local-mt enable
		localMtEnableCheckbox
				.setValue(routingProtocol.getLocalMtEnabled() == null ? false : routingProtocol.getLocalMtEnabled());

		// timer lsp-generation
		cmbTimerLspGenerationLevelComboBox.setValue(
				routingProtocol.getTimerLspGenerationLevel() != null ? routingProtocol.getTimerLspGenerationLevel()
						: null);
		timerLspGenerationMaxIntervalField.setValue(routingProtocol.getTimerLspGenerationMaxInterval() != null
				? routingProtocol.getTimerLspGenerationMaxInterval().doubleValue()
				: null);
		initIntervalField.setValue(routingProtocol.getTimerLspGenerationInitInterval() != null
				? routingProtocol.getTimerLspGenerationInitInterval().doubleValue()
				: null);
		incrIntervalField.setValue(routingProtocol.getTimerLspGenerationIncrInterval() != null
				? routingProtocol.getTimerLspGenerationIncrInterval().doubleValue()
				: null);

		// flash-flood
		lspCountField.setValue(
				routingProtocol.getFlashFloodLspCount() != null ? routingProtocol.getFlashFloodLspCount().doubleValue()
						: null);
		intervalField.setValue(
				routingProtocol.getFlashFloodInterval() != null ? routingProtocol.getFlashFloodInterval() : null);
		cmbFlashFloodLevelComboBox
				.setValue(routingProtocol.getFlashFloodLevel() != null ? routingProtocol.getFlashFloodLevel() : null);

		// bfd all-interfaces
		bfdAllInterfaceEnabledCheckbox.setValue(routingProtocol.getBfdAllInterfaceEnabled() == null ? false
				: routingProtocol.getBfdAllInterfaceEnabled());
		minRxIntervalField.setValue(routingProtocol.getBfdAllInterfaceMinRxInterval() != null
				? routingProtocol.getBfdAllInterfaceMinRxInterval()
				: null);
		minTxIntervalField.setValue(routingProtocol.getBfdAllInterfaceMinTxInterval() != null
				? routingProtocol.getBfdAllInterfaceMinTxInterval()
				: null);
		detectField.setValue(routingProtocol.getBfdAllInterfaceDetectMultip() != null
				? routingProtocol.getBfdAllInterfaceDetectMultip()
				: null);
		frrBindingCheckbox.setValue(
				routingProtocol.getBfdAllInterfaceFrrBinding() != null ? routingProtocol.getBfdAllInterfaceFrrBinding()
						: false);

		// Is-name
		txtIsNameField.setValue(routingProtocol.getIsName() != null ? routingProtocol.getIsName() : "");

		// timer-spf
		timerSpfMaxIntervalField.setValue(
				routingProtocol.getTimerSpfMaxInterval() != null ? routingProtocol.getTimerSpfMaxInterval() : null);
		timerSpfInitIntervalField.setValue(
				routingProtocol.getTimerSpfInitInterval() != null ? routingProtocol.getTimerSpfInitInterval() : null);
		timerSpfIncrIntervalField.setValue(
				routingProtocol.getTimerSpfIncrInterval() != null ? routingProtocol.getTimerSpfIncrInterval() : null);

		// area-authentication-mode
		passwordTypeComboBox.setItems(PasswordType.getPasswordTypes());
		passwordTypeComboBox.setValue(routingProtocol.getAreaAthModePWType() == null ? PasswordType.None
				: routingProtocol.getAreaAthModePWType());
		passwordField.setValue(
				routingProtocol.getAreaAthModePassword() != null ? routingProtocol.getAreaAthModePassword() : "");
		authenticationPasswordTypeComboBox.setValue(
				routingProtocol.getAreaAthModeAthPWType() != null ? routingProtocol.getAreaAthModeAthPWType() : null);
		authenticatedPacketsComboBox.setValue(
				routingProtocol.getAreaAthModeAthPackets() != null ? routingProtocol.getAreaAthModeAthPackets() : null);

		// auto-cost
		autoCostCheckbox
				.setValue(routingProtocol.getAutoCostEnabled() != null ? routingProtocol.getAutoCostEnabled() : false);

		// bandwidth-reference
		bandwidthReferenceField.setValue(
				routingProtocol.getBandwidthReference() != null ? routingProtocol.getBandwidthReference().doubleValue()
						: null);

		// circuit-cost
		circuitCostField.setValue(routingProtocol.getCircuitCost() != null ? routingProtocol.getCircuitCost() : null);
		circuitLevelComboBox
				.setValue(routingProtocol.getCircuitLevel() != null ? routingProtocol.getCircuitLevel() : null);

		// circuit default-tag
		circuitDefaultLevelComboBox.setValue(
				routingProtocol.getCircuitDefaultLevel() != null ? routingProtocol.getCircuitDefaultLevel() : null);
		circuitDefaultTagField.setValue(
				routingProtocol.getCircuitDefaultTag() != null ? routingProtocol.getCircuitDefaultTag().doubleValue()
						: null);

		// default-route-advertise
		defaultRouteAdvComboBox.setValue(
				routingProtocol.getDefaultRouteAdvMethod() != null ? routingProtocol.getDefaultRouteAdvMethod() : null);

		defaultRouteAdvPolicyComboBox.setValue(
				routingProtocol.getDefaultRouteAdvPolicy() != null ? routingProtocol.getDefaultRouteAdvPolicy() : null);

		defaultRouteAdvCostField.setValue(routingProtocol.getDefaultRouteAdvCost() != null
				? routingProtocol.getDefaultRouteAdvCost().doubleValue()
				: null);

		defaultRouteAdvTagField.setValue(
				routingProtocol.getDefaultRouteAdvTag() != null ? routingProtocol.getDefaultRouteAdvTag().doubleValue()
						: null);

		defaultRouteAdvLevelComboBox.setValue(
				routingProtocol.getDefaultRouteAdvLevel() != null ? routingProtocol.getDefaultRouteAdvLevel() : null);

		defaultRouteAdvLearningCheckbox.setValue(
				routingProtocol.getDefaultRouteAdvLearning() != null ? routingProtocol.getDefaultRouteAdvLearning()
						: false);

		// description
		descriptionField.setValue(routingProtocol.getDescription() != null ? routingProtocol.getDescription() : "");

		// domain-authentication-mode
		domainAthModePasswordTypeComboBox.setValue(
				routingProtocol.getDomainAthModePasswordType() != null ? routingProtocol.getDomainAthModePasswordType()
						: null);
		domainAthModePasswordField.setValue(
				routingProtocol.getDomainAthModePassword() != null ? routingProtocol.getDomainAthModePassword() : "");
		domainAthModeAthPasswordTypeComboBox.setValue(routingProtocol.getDomainAthModeAthPasswordType() != null
				? routingProtocol.getDomainAthModeAthPasswordType()
				: null);
		domainAthModeAthPacketsComboBox.setValue(
				routingProtocol.getDomainAthModeAthPackets() != null ? routingProtocol.getDomainAthModeAthPackets()
						: null);

		// filter-policy-export
		aclNumberExpField.setValue(
				routingProtocol.getFilterPolicyEXAclNumber() != null ? routingProtocol.getFilterPolicyEXAclNumber()
						: null);
		if (aclNumberExpField.getValue() != null)
			expRadioGroup.setValue(ACL_NUMBER);

		aclNameExpField.setValue(
				routingProtocol.getFilterPolicyEXAclName() != null ? routingProtocol.getFilterPolicyEXAclName() : "");
		if (!aclNameExpField.getValue().trim().isEmpty())
			expRadioGroup.setValue(ACL_NAME);

		ipPrefixNameExpField.setValue(routingProtocol.getFilterPolicyEXIpPrefixName() != null
				? routingProtocol.getFilterPolicyEXIpPrefixName()
				: "");
		if (!ipPrefixNameExpField.getValue().trim().isEmpty())
			expRadioGroup.setValue(IP_PREFIX_NAME);

		policyRoutePolicyExpComboBox.setValue(
				routingProtocol.getFilterPolicyEXRoutePolicy() != null ? routingProtocol.getFilterPolicyEXRoutePolicy()
						: null);
		if (policyRoutePolicyExpComboBox.getValue() != null)
			expRadioGroup.setValue(ROUTE_POLICY_NAME);

		protocolExpComboBox.setValue(
				routingProtocol.getFilterPolicyEXProtocol() != null ? routingProtocol.getFilterPolicyEXProtocol()
						: null);
		filterPolicyEXProcessIdField.setValue(
				routingProtocol.getFilterPolicyEXProcessId() != null ? routingProtocol.getFilterPolicyEXProcessId()
						: null);

		// filter-policy-import
		aclNumberImpField.setValue(
				routingProtocol.getFilterPolicyIMAclNumber() != null ? routingProtocol.getFilterPolicyIMAclNumber()
						: null);
		if (aclNumberImpField.getValue() != null)
			impRadioGroup.setValue(ACL_NUMBER);

		aclNameImpField.setValue(
				routingProtocol.getFilterPolicyIMAclName() != null ? routingProtocol.getFilterPolicyIMAclName() : "");
		if (!aclNameImpField.getValue().trim().isEmpty())
			impRadioGroup.setValue(ACL_NAME);

		ipPrefixNameImpField.setValue(routingProtocol.getFilterPolicyIMIpPrefixName() != null
				? routingProtocol.getFilterPolicyIMIpPrefixName()
				: "");
		if (!ipPrefixNameImpField.getValue().trim().isEmpty())
			impRadioGroup.setValue(IP_PREFIX_NAME);

		policyRoutePolicyImpComboBox.setValue(
				routingProtocol.getFilterPolicyIMRoutePolicy() != null ? routingProtocol.getFilterPolicyIMRoutePolicy()
						: null);
		if (policyRoutePolicyImpComboBox.getValue() != null)
			impRadioGroup.setValue(ROUTE_POLICY_NAME);

		// frr
		frrCheckbox.setValue(routingProtocol.getFrrEnable() != null ? routingProtocol.getFrrEnable() : false);
		policyRoutePolicyFrrComboBox
				.setValue(routingProtocol.getFrrRoutePolicy() != null ? routingProtocol.getFrrRoutePolicy() : null);

		// import-route
		importRouteProtocolComboBox.setValue(
				routingProtocol.getImportRouteProtocol() != null ? routingProtocol.getImportRouteProtocol() : null);
		importRouteProcessIdField.setValue(
				routingProtocol.getImportRouteProcessId() != null ? routingProtocol.getImportRouteProcessId() : null);
		importRouteCostField.setValue(
				routingProtocol.getImportRouteCost() != null ? routingProtocol.getImportRouteCost().doubleValue()
						: null);
		importRouteCostTypeComboBox.setValue(
				routingProtocol.getImportRouteCostType() != null ? routingProtocol.getImportRouteCostType() : null);
		importRouteTagField.setValue(
				routingProtocol.getImportRouteTag() != null ? routingProtocol.getImportRouteTag().doubleValue() : null);
		importRoutePolicyComboBox.setValue(
				routingProtocol.getImportRoutePolicy() != null ? routingProtocol.getImportRoutePolicy() : null);
		importRouteLevelComboBox
				.setValue(routingProtocol.getImportRouteLevel() != null ? routingProtocol.getImportRouteLevel() : null);
		importRouteInheritCostCheckbox.setValue(
				routingProtocol.getImportRouteInheritCost() != null ? routingProtocol.getImportRouteInheritCost()
						: false);

		// import-route-isis
		importRouteIsisLevelComboBox.setValue(
				routingProtocol.getImportRouteIsisLevel() != null ? routingProtocol.getImportRouteIsisLevel() : null);

		aclNumberImpIsisField.setValue(
				routingProtocol.getImportRouteIsisAclNumber() != null ? routingProtocol.getImportRouteIsisAclNumber()
						: null);
		if (aclNumberImpIsisField.getValue() != null)
			impRouteIsisRadioGroup.setValue(ACL_NUMBER);

		aclNameImpIsisField.setValue(
				routingProtocol.getImportRouteIsisAclName() != null ? routingProtocol.getImportRouteIsisAclName() : "");
		if (!aclNameImpIsisField.getValue().trim().isEmpty())
			impRouteIsisRadioGroup.setValue(ACL_NAME);

		ipPrefixNameImpIsisField.setValue(routingProtocol.getImportRouteIsisIpPrefixName() != null
				? routingProtocol.getImportRouteIsisIpPrefixName()
				: "");
		if (!ipPrefixNameImpIsisField.getValue().trim().isEmpty())
			impRouteIsisRadioGroup.setValue(IP_PREFIX_NAME);

		policyRoutePolicyImpIsisComboBox.setValue(
				routingProtocol.getImportRouteIsisPolicy() != null ? routingProtocol.getImportRouteIsisPolicy() : null);
		if (policyRoutePolicyImpIsisComboBox.getValue() != null)
			impRouteIsisRadioGroup.setValue(ROUTE_POLICY_NAME);

		importRouteTagIsisField.setValue(
				routingProtocol.getImportRouteIsisTag() != null ? routingProtocol.getImportRouteIsisTag().doubleValue()
						: null);

		// local-mt-filter-policy
		aclNumberLocalMtField.setValue(
				routingProtocol.getLocalMtFilterAclNumber() != null ? routingProtocol.getLocalMtFilterAclNumber()
						: null);
		if (aclNumberLocalMtField.getValue() != null)
			localMtFilterPolicyRadioGroup.setValue(ACL_NUMBER);

		aclNameLocalMtField.setValue(
				routingProtocol.getLocalMtFilterAclName() != null ? routingProtocol.getLocalMtFilterAclName() : "");
		if (!aclNameLocalMtField.getValue().trim().isEmpty())
			localMtFilterPolicyRadioGroup.setValue(ACL_NAME);

		ipPrefixNameLocalMtField.setValue(
				routingProtocol.getLocalMtFilterAclIpName() != null ? routingProtocol.getLocalMtFilterAclIpName() : "");
		if (!ipPrefixNameLocalMtField.getValue().trim().isEmpty())
			localMtFilterPolicyRadioGroup.setValue(IP_PREFIX_NAME);

		// loop-free-alternate
		routeIsisLevelLoopFreeComboBox.setValue(
				routingProtocol.getLoopFreeAlternateLevel() != null ? routingProtocol.getLoopFreeAlternateLevel()
						: null);

		// lsp-fragments-extend
		lspFragmentExtendModeComboBox.setValue(
				routingProtocol.getLspFragmentExtendMode() != null ? routingProtocol.getLspFragmentExtendMode() : null);
		lspRouteLevelComboBox.setValue(
				routingProtocol.getLspFragmentExtendLevel() != null ? routingProtocol.getLspFragmentExtendLevel()
						: null);

		// lsp-length
		lspLenghtType.setValue(routingProtocol.getLspLenghtType() != null ? routingProtocol.getLspLenghtType() : null);
		lspLenghtMaxSize
				.setValue(routingProtocol.getLspLenghtMaxSize() != null ? routingProtocol.getLspLenghtMaxSize() : null);

		// maximum load-balancing
		maximumLoadBalancingNumber.setValue(routingProtocol.getMaximumLoadBalancingNumber() != null
				? routingProtocol.getMaximumLoadBalancingNumber()
				: null);

		// prefix-priority
		prefixPriorityLevelComboBox.setValue(
				routingProtocol.getPrefixPriorityLevel() != null ? routingProtocol.getPrefixPriorityLevel() : null);
		prefixPriorityComboBox
				.setValue(routingProtocol.getPrefixPriority() != null ? routingProtocol.getPrefixPriority() : null);

		prefixPriorityNameField.setValue(
				routingProtocol.getPrefixPriorityName() != null ? routingProtocol.getPrefixPriorityName() : "");
		if (!prefixPriorityNameField.getValue().trim().isEmpty())
			prefixPriorityRadioGroup.setValue(PREFIX_NAME);

		prefixPriorityTagField.setValue(
				routingProtocol.getPrefixPriorityTag() != null ? routingProtocol.getPrefixPriorityTag().doubleValue()
						: null);
		if (prefixPriorityTagField.getValue() != null)
			prefixPriorityRadioGroup.setValue(TAG_VALUE);

		// set-overload
		setOverLoadStartUpCheckbox.setValue(
				routingProtocol.getSetOverLoadStartUp() != null ? routingProtocol.getSetOverLoadStartUp() : false);
		setOverLoadTimeOut1Field.setValue(
				routingProtocol.getSetOverLoadTimeOut1() != null ? routingProtocol.getSetOverLoadTimeOut1() : null);
		setOverLoadNbrSysIdField.setValue(
				routingProtocol.getSetOverLoadNbrSysId() != null ? routingProtocol.getSetOverLoadNbrSysId() : null);
		setOverLoadTimeOut2Field.setValue(
				routingProtocol.getSetOverLoadTimeOut2() != null ? routingProtocol.getSetOverLoadTimeOut2() : null);
		setOverLoadWaitForBgpCheckbox.setValue(
				routingProtocol.getSetOverLoadWaitForBgp() != null ? routingProtocol.getSetOverLoadWaitForBgp()
						: false);
		setOverLoadAllowComboBox
				.setValue(routingProtocol.getSetOverLoadAllow() != null ? routingProtocol.getSetOverLoadAllow() : null);

		// snp-agent trap enable feature-name
		snpAgentEnabledCheckbox
				.setValue(routingProtocol.getSnpAgentEnabled() != null ? routingProtocol.getSnpAgentEnabled() : false);
		snpAgentTrapNameField
				.setValue(routingProtocol.getSnpAgentTrapName() != null ? routingProtocol.getSnpAgentTrapName() : "");
		snpAgentIsisChangCheckbox.setValue(
				routingProtocol.getSnpAgentIsisChang() != null ? routingProtocol.getSnpAgentIsisChang() : false);
		snpAgentIsisMisMatchCheckbox.setValue(
				routingProtocol.getSnpAgentIsisMisMatch() != null ? routingProtocol.getSnpAgentIsisMisMatch() : false);
		snpAgentIsisAttemptCheckbox.setValue(
				routingProtocol.getSnpAgentIsisAttempt() != null ? routingProtocol.getSnpAgentIsisAttempt() : false);
		snpAgentIsisAthFailureCheckbox.setValue(
				routingProtocol.getSnpAgentIsisAthFailure() != null ? routingProtocol.getSnpAgentIsisAthFailure()
						: false);
		snpAgentIsisAthTypeFailureCheckbox.setValue(routingProtocol.getSnpAgentIsisAthTypeFailure() != null
				? routingProtocol.getSnpAgentIsisAthTypeFailure()
				: false);
		snpAgentIsisCorruptedCheckbox.setValue(
				routingProtocol.getSnpAgentIsisCorrupted() != null ? routingProtocol.getSnpAgentIsisCorrupted()
						: false);
		snpAgentIsisDBOverLoadCheckbox.setValue(
				routingProtocol.getSnpAgentIsisDBOverLoad() != null ? routingProtocol.getSnpAgentIsisDBOverLoad()
						: false);
		snpAgentIsisDlenMismatchCheckbox.setValue(
				routingProtocol.getSnpAgentIsisDlenMismatch() != null ? routingProtocol.getSnpAgentIsisDlenMismatch()
						: false);
		snpAgentIsisLspToolCheckbox.setValue(
				routingProtocol.getSnpAgentIsisLspTool() != null ? routingProtocol.getSnpAgentIsisLspTool() : false);
		snpAgentIsisManualAddressCheckbox.setValue(
				routingProtocol.getSnpAgentIsisManualAddress() != null ? routingProtocol.getSnpAgentIsisManualAddress()
						: false);
		snpAgentIsisMaxAddressCheckbox.setValue(
				routingProtocol.getSnpAgentIsisMaxAddress() != null ? routingProtocol.getSnpAgentIsisMaxAddress()
						: false);
		snpAgentIsisOrigLspCheckbox.setValue(
				routingProtocol.getSnpAgentIsisOrigLsp() != null ? routingProtocol.getSnpAgentIsisOrigLsp() : false);
		snpAgentIsisOwnLspCheckbox.setValue(
				routingProtocol.getSnpAgentIsisOwnLsp() != null ? routingProtocol.getSnpAgentIsisOwnLsp() : false);
		snpAgentIsisProtocolSupportCheckbox.setValue(routingProtocol.getSnpAgentIsisProtocolSupport() != null
				? routingProtocol.getSnpAgentIsisProtocolSupport()
				: false);
		snpAgentIsisRegectedCheckbox.setValue(
				routingProtocol.getSnpAgentIsisRegected() != null ? routingProtocol.getSnpAgentIsisRegected() : false);
		snpAgentIsisSequenceNumberCheckbox.setValue(routingProtocol.getSnpAgentIsisSequenceNumber() != null
				? routingProtocol.getSnpAgentIsisSequenceNumber()
				: false);
		snpAgentIsisVersionSkewCheckbox.setValue(
				routingProtocol.getSnpAgentIsisVersionSkew() != null ? routingProtocol.getSnpAgentIsisVersionSkew()
						: false);

		// spf-priority
		spfPriorityField.setValue(routingProtocol.getSpfPriority() != null ? routingProtocol.getSpfPriority() : null);

		// spf-splice-size
		spfDurationTimeField
				.setValue(routingProtocol.getSpfDurationTime() != null ? routingProtocol.getSpfDurationTime() : null);

		// summary
		summaryIpAddressField
				.setValue(routingProtocol.getSummaryIpAddress() != null ? routingProtocol.getSummaryIpAddress() : "");
		summaryMaskField.setValue(routingProtocol.getSummaryMask() != null ? routingProtocol.getSummaryMask() : "");
		summaryAvoidFeedBackCheckbox.setValue(
				routingProtocol.getSummaryAvoidFeedBack() != null ? routingProtocol.getSummaryAvoidFeedBack() : false);
		summaryGenerateNullRouteCheckbox.setValue(
				routingProtocol.getSummaryGenerateNullRoute() != null ? routingProtocol.getSummaryGenerateNullRoute()
						: false);
		summaryTagField.setValue(
				routingProtocol.getSummaryTag() != null ? routingProtocol.getSummaryTag().doubleValue() : null);
		summaryLevelComboBox
				.setValue(routingProtocol.getSummaryLevel() != null ? routingProtocol.getSummaryLevel() : null);

		// timer lsp-max-age
		timerLspMaxAgeField
				.setValue(routingProtocol.getTimerLspMaxAge() != null ? routingProtocol.getTimerLspMaxAge() : null);

		// timer lsp-refresh
		timerLspRefreshField
				.setValue(routingProtocol.getTimerLspRefresh() != null ? routingProtocol.getTimerLspRefresh() : null);

		// virtual-system
		virtualSystemField
				.setValue(routingProtocol.getVirtualSystem() != null ? routingProtocol.getVirtualSystem() : "");

		// next hop

		// command

		// pref

		// log peer
	}

	private void fillNsapField(IsisRoutingProtocol routingProtocol) {
		if (routingProtocol.getNsap() != null) {
			nsapField.setValue(routingProtocol.getNsap());
		} else if (IPAddressValidation.validateAddressFormat(invNetworkElement.getObjectId()) && isisAreaPreferences != null) {
			try {
				generateNSAP();
			} catch (Exception e) {
				getLogger().warn("Could not genearte NSAP: " + e.getMessage());
			}
		}
	}

	private String generateNSAP() throws Exception {
		String areaId = isisAreaPreferences != null ? isisAreaPreferences.getAreaId() : "";
		String selId = isisAreaPreferences != null ? isisAreaPreferences.getSelId() : "";

		String nsap = isisRoutingProtocolService.generateNSAP(routerIdField.getValue(), areaId, selId);
		nsapField.setValue(nsap);
		return nsap;
	}

	private void refillVpns() {

		List<String> vpnNames = new ArrayList<String>();
		vpnNames.add("");
		try {
			for (Vpn vpn : vpnService.getByVersionIdAndRouterId(versionId, invNetworkElement.getId())) {
				if (vpn.isL3Vpn())
					vpnNames.add(vpn.getName());
			}
		} catch (Exception e1) {
			NotificationManager.autoCloseableErrorNotification("Error while fetching vpns", 3000);
			e1.printStackTrace();
		}
		String name = vpnVrfCombobox.getValue();
		vpnVrfCombobox.clear();
		vpnVrfCombobox.setItems(vpnNames);
		if (name != null && vpnNames.contains(name))
			vpnVrfCombobox.setValue(name);
		else
			vpnVrfCombobox.setValue("");
	}

	private void ddlLevelActionPerformed() {
		if (levelComboBox.getValue() != null) {
			PossibleIsisLevel selectedLevel = levelComboBox.getValue();
			if (selectedLevel.equals(PossibleIsisLevel.L1)) {
				anyIsCheckbox.setEnabled(false);
				anyIsCheckbox.setValue(false);
			} else if (selectedLevel.equals(PossibleIsisLevel.L2) || selectedLevel.equals(PossibleIsisLevel.L1L2)) {
				anyIsCheckbox.setEnabled(true);
			}
		}
	}

	private void handleGracefulRestartChange() {
		boolean enabled = gracefulRestartCheckbox.getValue();
		gracefulRestartInternalValueField.setEnabled(enabled);
		gracefulRestartSuppressSaCheckbox.setEnabled(enabled);
	}

	private void handleCostStyleChange(CostStyle costStyle) {
		if (costStyle != null) {
			if (CostStyle.Compatible == costStyle || CostStyle.NarrowCompatible == costStyle)
				relaxSpfLimitCheckbox.setEnabled(true);
			else {
				relaxSpfLimitCheckbox.setValue(false);
				relaxSpfLimitCheckbox.setEnabled(false);
			}

			if (costStyle == CostStyle.WideCompatible)
				trafficEngLevelComboBox.setEnabled(true);

			if (costStyle == CostStyle.Wide || costStyle == CostStyle.WideCompatible) {
				circuitCostField.setMax(16777215);
				defaultRouteAdvCostField.setMax(4261412864L);
				importRouteCostField.setMax(4261412864L);
				trafficEngLevelComboBox.setEnabled(true);
			} else {
				circuitCostField.setMax(63);
				defaultRouteAdvCostField.setMax(63);
				importRouteCostField.setMax(63);
			}
		} else {
			trafficEngLevelComboBox.setEnabled(false);
			trafficEngLevelComboBox.setValue(null);
		}
	}

	private void handleBfdAllInterfacesChange() {
		boolean enabled = bfdAllInterfaceEnabledCheckbox.getValue();
		minRxIntervalField.setEnabled(enabled);
		minTxIntervalField.setEnabled(enabled);
		detectField.setEnabled(enabled);
		frrBindingCheckbox.setEnabled(enabled);
	}

	private void handleAreaAuthPasswordTypeSelection() {
		if (passwordTypeComboBox.getValue() != null) {
			PasswordType passwordType = passwordTypeComboBox.getValue();
			passwordField.setValue("");
			boolean enable = false;
			boolean disableSpace = false;

			if (passwordType == PasswordType.MD5 || passwordType == PasswordType.Cipher
					|| passwordType == PasswordType.Plain) {
				enable = true;
				passwordField.setMaxLength(255);
			} else if (passwordType == PasswordType.Simple) {
				passwordField.setMaxLength(16);
			} else if (passwordType == PasswordType.KeyChain) {
				passwordField.setMaxLength(47);
				disableSpace = true;
			}

			passwordFieldRegistration = togglePreventSpaces(passwordField, disableSpace, passwordFieldRegistration);
//			if (disableSpace)
//				passwordField.addValueChangeListener(event -> handlePasswordFieldSpaces(true));
//			else
//				passwordField.addValueChangeListener(event -> handlePasswordFieldSpaces(false));

			authenticationPasswordTypeComboBox.setEnabled(enable);
			if (!enable)
				authenticationPasswordTypeComboBox.setValue(null);

		}
	}

//	private void handlePasswordFieldSpaces(boolean disableSpace) {
//		String text = passwordField.getValue();
//		if (text != null && text.contains(" ")) {
//			passwordField.setValue(text.replace(" ", ""));
//		}
//	}

	private void handleDomainAuthModePasswordTypeSelection() {
		if (domainAthModePasswordTypeComboBox.getValue() != null) {
			PasswordType passwordType = domainAthModePasswordTypeComboBox.getValue();
			domainAthModePasswordField.setValue("");
			boolean enable = false;
			boolean disableSpace = false;

			if (passwordType == PasswordType.MD5 || passwordType == PasswordType.Cipher
					|| passwordType == PasswordType.Plain) {
				enable = true;
				domainAthModePasswordField.setMaxLength(255);
			} else if (passwordType == PasswordType.Simple) {
				domainAthModePasswordField.setMaxLength(16);
			} else if (passwordType == PasswordType.KeyChain) {
				domainAthModePasswordField.setMaxLength(47);
				disableSpace = true;
			}
			domainAthModePasswordFieldRegistration = togglePreventSpaces(domainAthModePasswordField, disableSpace,
					domainAthModePasswordFieldRegistration);
//			if (disableSpace)
//				domainAthModePasswordField
//						.addValueChangeListener(event -> handleDomainAuthModePasswordFieldSpaces(true));
//			else
//				domainAthModePasswordField
//						.addValueChangeListener(event -> handleDomainAuthModePasswordFieldSpaces(false));

			domainAthModeAthPasswordTypeComboBox.setEnabled(enable);
			if (!enable)
				domainAthModeAthPasswordTypeComboBox.setValue(null);
		}
	}

//	private void handleDomainAuthModePasswordFieldSpaces(boolean disableSpace) {
//		String text = domainAthModePasswordField.getValue();
//		if (text != null && text.contains(" ")) {
//			domainAthModePasswordField.setValue(text.replace(" ", ""));
//		}
//	}

	private void handleDefaultRouteAdvMethod() {
		if (defaultRouteAdvComboBox.getValue() == DefaultRouteAdvMethod.RoutePolicy) {
			defaultRouteAdvPolicyComboBox.setEnabled(true);
		} else {
			defaultRouteAdvPolicyComboBox.setEnabled(false);
			defaultRouteAdvPolicyComboBox.setValue(null);
		}
	}

	private void handleExpRadioGrp() {
		String value = expRadioGroup.getValue();
		if (value != null) {
			boolean aclNumberEnabled = false, aclNameEnabled = false, prefixNameEnabled = false,
					routePolicyNameEnabled = false;

			if (value.equals(ACL_NUMBER))
				aclNumberEnabled = true;
			else if (value.equals(ACL_NAME))
				aclNameEnabled = true;
			else if (value.equals(IP_PREFIX_NAME))
				prefixNameEnabled = true;
			else if (value.equals(ROUTE_POLICY_NAME))
				routePolicyNameEnabled = true;

			aclNumberExpField.setEnabled(aclNumberEnabled);
			aclNameExpField.setEnabled(aclNameEnabled);
			ipPrefixNameExpField.setEnabled(prefixNameEnabled);
			policyRoutePolicyExpComboBox.setEnabled(routePolicyNameEnabled);
		}
	}

	private void handleImpRadioGrp() {
		String value = impRadioGroup.getValue();
		if (value != null) {
			boolean aclNumberEnabled = false, aclNameEnabled = false, prefixNameEnabled = false,
					routePolicyNameEnabled = false;

			if (value.equals(ACL_NUMBER))
				aclNumberEnabled = true;
			else if (value.equals(ACL_NAME))
				aclNameEnabled = true;
			else if (value.equals(IP_PREFIX_NAME))
				prefixNameEnabled = true;
			else if (value.equals(ROUTE_POLICY_NAME))
				routePolicyNameEnabled = true;

			aclNumberImpField.setEnabled(aclNumberEnabled);
			aclNameImpField.setEnabled(aclNameEnabled);
			ipPrefixNameImpField.setEnabled(prefixNameEnabled);
			policyRoutePolicyImpComboBox.setEnabled(routePolicyNameEnabled);
			if (!routePolicyNameEnabled)
				policyRoutePolicyImpComboBox.setValue(null);
		}
	}

	private void handleProtocolExpChange() {
		FilterPolicyProtocol protocol = protocolExpComboBox.getValue();
		if (protocol == null)
			return;

		if (protocol == FilterPolicyProtocol.RIP || protocol == FilterPolicyProtocol.OSPF) {
			filterPolicyEXProcessIdField.setEnabled(true);
		} else {
			filterPolicyEXProcessIdField.setEnabled(false);
			filterPolicyEXProcessIdField.setValue(null);
		}
	}

	private void handleFrrChange() {
		policyRoutePolicyFrrComboBox.setEnabled(frrCheckbox.getValue());
		if (!frrCheckbox.getValue())
			policyRoutePolicyFrrComboBox.setValue(null);
	}

	private void handleImportInheritCostChange() {
		if (importRouteInheritCostCheckbox.getValue()) {
			importRouteCostField.setEnabled(false);
			importRouteCostField.setValue(null);
			importRouteCostTypeComboBox.setEnabled(false);
			importRouteCostTypeComboBox.setValue(null);
		} else {
			importRouteCostField.setEnabled(true);
			importRouteCostTypeComboBox.setEnabled(true);
		}
	}

	private void handleImpRouteIsisRadioGrp() {
		String value = impRouteIsisRadioGroup.getValue();
		if (value != null) {
			boolean aclNumberEnabled = false, aclNameEnabled = false, prefixNameEnabled = false,
					routePolicyNameEnabled = false;

			if (value.equals(ACL_NUMBER))
				aclNumberEnabled = true;
			else if (value.equals(ACL_NAME))
				aclNameEnabled = true;
			else if (value.equals(IP_PREFIX_NAME))
				prefixNameEnabled = true;
			else if (value.equals(ROUTE_POLICY_NAME))
				routePolicyNameEnabled = true;

			aclNumberImpIsisField.setEnabled(aclNumberEnabled);
			aclNameImpIsisField.setEnabled(aclNameEnabled);
			ipPrefixNameImpIsisField.setEnabled(prefixNameEnabled);
			policyRoutePolicyImpIsisComboBox.setEnabled(routePolicyNameEnabled);
			if (!routePolicyNameEnabled)
				policyRoutePolicyImpIsisComboBox.setValue(null);
		}
	}

	private void handleLocalMtFilterPolicyRadioGrp() {
		String value = localMtFilterPolicyRadioGroup.getValue();
		if (value != null) {
			boolean aclNumberEnabled = false, aclNameEnabled = false, prefixNameEnabled = false;

			if (value.equals(ACL_NUMBER))
				aclNumberEnabled = true;
			else if (value.equals(ACL_NAME))
				aclNameEnabled = true;
			else if (value.equals(IP_PREFIX_NAME))
				prefixNameEnabled = true;

			aclNumberLocalMtField.setEnabled(aclNumberEnabled);
			aclNameLocalMtField.setEnabled(aclNameEnabled);
			ipPrefixNameLocalMtField.setEnabled(prefixNameEnabled);
		}
	}

	private void handlePrefixPriorityRadioGrp() {
		String value = prefixPriorityRadioGroup.getValue();
		if (value != null) {
			boolean prefixNameEnabled = false, tagValueEnabled = false;
			if (value.equals(PREFIX_NAME))
				prefixNameEnabled = true;
			else if (value.equals(TAG_VALUE))
				tagValueEnabled = true;

			prefixPriorityNameField.setEnabled(prefixNameEnabled);
			prefixPriorityTagField.setEnabled(tagValueEnabled);
		}
	}

	private void handleSnpAgentEnabledChange() {
		boolean enabled = snpAgentEnabledCheckbox.getValue();

		// Text field
		snpAgentTrapNameField.setEnabled(enabled);

		// All checkboxes
		snpAgentIsisChangCheckbox.setEnabled(enabled);
		snpAgentIsisMisMatchCheckbox.setEnabled(enabled);
		snpAgentIsisAttemptCheckbox.setEnabled(enabled);
		snpAgentIsisAthFailureCheckbox.setEnabled(enabled);
		snpAgentIsisAthTypeFailureCheckbox.setEnabled(enabled);
		snpAgentIsisCorruptedCheckbox.setEnabled(enabled);
		snpAgentIsisDBOverLoadCheckbox.setEnabled(enabled);
		snpAgentIsisDlenMismatchCheckbox.setEnabled(enabled);
		snpAgentIsisLspToolCheckbox.setEnabled(enabled);
		snpAgentIsisManualAddressCheckbox.setEnabled(enabled);
		snpAgentIsisMaxAddressCheckbox.setEnabled(enabled);
		snpAgentIsisOrigLspCheckbox.setEnabled(enabled);
		snpAgentIsisOwnLspCheckbox.setEnabled(enabled);
		snpAgentIsisProtocolSupportCheckbox.setEnabled(enabled);
		snpAgentIsisRegectedCheckbox.setEnabled(enabled);
		snpAgentIsisSequenceNumberCheckbox.setEnabled(enabled);
		snpAgentIsisVersionSkewCheckbox.setEnabled(enabled);
	}

	private void handleLogPeerChangeChange() {
		boolean enabled = logPeerChangeEnabledCheckbox.getValue();
		logPeerChangeField.setEnabled(enabled);
		logPeerChangeTopologyCheckbox.setEnabled(enabled);
	}

	private Registration preventSpaces(TextField field) {
//		field.setValueChangeMode(ValueChangeMode.EAGER);
		return field.addValueChangeListener(event -> {
			String value = event.getValue();
			if (value != null && value.contains(" ")) {
				field.setValue(value.replace(" ", ""));
			}
		});
	}

	// Generic toggle for preventing spaces
	private Registration togglePreventSpaces(TextField field, boolean enable, Registration registration) {
		// Remove previous listener if it exists
		if (registration != null) {
			registration.remove();
			registration = null;
		}

		// Add listener if enabling
		if (enable) {
			registration = preventSpaces(field);
		}

		return registration;
	}

	private int getMaxPasswordLength(PasswordType type) {
		if (type == PasswordType.MD5 || type == PasswordType.Cipher || type == PasswordType.Plain)
			return 255;
		if (type == PasswordType.Simple)
			return 16;
		if (type == PasswordType.KeyChain)
			return 47;
		return 0;
	}

	private void updateLayoutsFromProtocol(IsisRoutingProtocol protocol) {
		Component header, addButtonLayout;

		// Update NextHops
		header = nextHopLayout.getComponentAt(0);
		addButtonLayout = nextHopLayout.getComponentAt(nextHopLayout.getComponentCount() - 1);
		nextHopLayout.removeAll();
		nextHopLayout.add(header);

		if (protocol.getNextHops() != null) {
			for (IsisNextHop hop : protocol.getNextHops()) {
				String weightStr = hop.getWeight() != null ? hop.getWeight().toString() : "";
				FormLayout row = createNewRow(hop.getNetworkIp(), weightStr);
				nextHopLayout.add(row);
			}
		}
		nextHopLayout.add(addButtonLayout);

		// Update Commands
		header = freeCommandsLayout.getComponentAt(0);
		addButtonLayout = freeCommandsLayout.getComponentAt(freeCommandsLayout.getComponentCount() - 1);
		freeCommandsLayout.removeAll();
		freeCommandsLayout.add(header);
		if (protocol.getCommands() != null) {
			for (IsisCommand cmd : protocol.getCommands()) {
				FormLayout row = createNewRow(cmd.getCommand(), cmd.getAttribute());
				freeCommandsLayout.add(row);
			}
		}
		freeCommandsLayout.add(addButtonLayout);

		// Update Preferences
		// Store the first element (form header)
		header = preferenceLayout.getComponentAt(0);

		// Store the last element (add button layout)
		addButtonLayout = preferenceLayout.getComponentAt(preferenceLayout.getComponentCount() - 1);

		// Clear everything
		preferenceLayout.removeAll();

		// Re-add the stored fixed components
		preferenceLayout.add(header);
		if (protocol.getIsisPreferences() != null) {
			for (IsisPreference pref : protocol.getIsisPreferences()) {
				String prefValue = pref.getPreference() != null ? pref.getPreference().toString() : "";
				FormLayout row = createNewRow(pref.getPreferencePolicyName(), prefValue);
				preferenceLayout.add(row);
			}
		}
		// re add the button
		preferenceLayout.add(addButtonLayout);
	}

	private void saveISIS() {
	    try {

	        IsisRoutingProtocol current = binder.getBean();

	        if (current.getNodeId() == null) {
	            current.setNodeId(invNetworkElement.getId());
	        }

	        if (current.getProcessId() == null) {
	            Notification.show("Process ID is required", 4000, Notification.Position.MIDDLE);
	            return;
	        }

	       
	        isisList.removeIf(p -> p.getProcessId().equals(current.getProcessId()));
	        isisList.add(current);

	      
	        isisRoutingProtocolService.saveIsis(
	        		invNetworkElement.getId(),
	            new ArrayList<>(isisList),
	            processToDelete,
	            true,
	            true,
	            versionId
	        );

	        refreshIsisListFromDatabase();
	        NotificationManager.autoCloseableSuccessNotification(
	            "ace.ucmdb.saving.compeleted.successfully", 3000
	        );

	    } catch (Exception ex) {
	        String msg = (ex instanceof UcmdbException) ? ex.getMessage() 
	                                                   : "Unexpected error: " + ex.getMessage();
	        Notification.show(msg, 5000, Notification.Position.MIDDLE);
	        getLogger().error(msg, ex);
	    }
	}

	
	public void refreshIsisListFromDatabase() {
	    try {
	        isisList = isisRoutingProtocolService
	                .findByNodeIdAndVersionId(invNetworkElement.getId(), versionId);

	        if (isisGrid != null) {
	            isisGrid.setItems(isisList);
	            isisGrid.getDataProvider().refreshAll();
	        }

	        if (!isisList.isEmpty()) {
	            binder.setBean(isisList.get(0));
	        }

	        processToDelete.clear();

	    } catch (Exception e) {
	        getLogger().error("Error refreshing ISIS list: " + e.getMessage(), e);
	    }
	}


	@SuppressWarnings("unchecked")
	public Grid<IsisRoutingProtocol> findIsisGrid() {
	    return isisLayout.getChildren()
	        .filter(c -> c instanceof VerticalLayout)
	        .flatMap(c -> ((VerticalLayout) c).getChildren())
	        .filter(child -> child instanceof Grid)
	        .map(child -> (Grid<IsisRoutingProtocol>) child)
	        .findFirst()
	        .orElse(null);
	}


	
	private void addDeleteButton(Grid<IsisRoutingProtocol> grid) {
	    Button deleteButton = new Button("Delete", event -> {
	        IsisRoutingProtocol selected = grid.asSingleSelect().getValue();
	        if (selected != null) {
	            // Ajout dans processToDelete
	            processToDelete.add(selected.getProcessId());

	            // Retrait de la liste affichée
	            isisList.remove(selected);
	            grid.setItems(isisList);

	            Notification.show("Process " + selected.getProcessId() + " marked for deletion");
	        }
	    });
	    deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
	    isisLayout.add(deleteButton);
	}

	private void undoDelete(Integer processId) {
	    processToDelete.remove(processId);
	    Notification.show("Process " + processId + " restored");
	}

	 public CrudEditor<IsisRoutingProtocol> getEditor() {
	        return new BinderCrudEditor<>(binder, form);
	 }
}
