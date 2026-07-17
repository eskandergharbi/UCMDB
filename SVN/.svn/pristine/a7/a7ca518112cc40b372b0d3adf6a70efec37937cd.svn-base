package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.GroupType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.BGPRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.IPDataService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VpnService;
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
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.radiobutton.RadioGroupVariant;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.server.StreamResource;

public class BGPForm implements HasLogger {

	private static final String BGP_AS_NUMBER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-number");
	private static final String ROUTER_ID = getTranslation("ucmdb.view.router.edit.routing-protocol.router-id");
	private static final String IPV4_ADDRESS = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.ipv4-address");
	private static final String VPN_INSTANCE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.vpn-instance");
	private static final String GRACEFUL_RESTART = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.graceful-restart");
	private static final String GROUP = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.group");
	private static final String PEER = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.peers");

	// validation
	private static final String CONFIRM_TITLE = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.confirm.title");
	private static final String CONTINUE_SAVING = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.confirm.continue.saving");
	public static final String ASN_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.as.number.needed");
	public static final String ASN_FORMAT = getTranslation("ucmdb.view.router.edit.bgp.as.number.format.validation");
	public static final String ASN_RANGE = getTranslation("ucmdb.view.router.edit.bgp.as.number.range.validation");
	public static final String IP_FORMAT = getTranslation("ucmdb.view.router.edit.bgp.ip.address.format.validation");
	public static final String GROUP_NAME_RANGE = getTranslation(
			"ucmdb.view.router.edit.bgp.group.name.range.validation");
	public static final String IP_NOT_FOUND = getTranslation("ucmdb.view.router.edit.bgp.ip.not.found");

	private InvNetworkElement invRouter;
	private TextField bgpField;
	private VerticalLayout bgpLayout;
	private FormLayout globalAttributeFormLayout, routerIdFormLayout, gracefulRestartFormLayout;
	private FormLayout gracefulFormLayout;
	private FormLayout groupFormLayout;
	private TextField ipv4AddressField;
	private RadioButtonGroup<String> routerIdRadioGroup;
	private ComboBox<String> vpnInstanceComboBox;
	private Checkbox gracefulRestartCheckbox;
	private TextField groupNameTxtField;
	private ComboBox<String> groupTypeComboBox;
	private Binder<BGPRoutingProtocol> binder;
	private VpnService vpnService;
	private BGPRoutingProtocolService bgpRoutingProtocolService;
	private LogicalInterfaceService logicalInterfaceService;
	private NodeInterfaceService nodeInterfaceService;
	private IPDataService ipDataService;
	private String versionId;
	private BGPRoutingProtocol bgpRoutingProtocol;
	private Pattern singleNumberPattern = Pattern.compile("^([0-9]+)?$");
	private String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");
	private BGPPeerView bgpPeerView;

	public BGPForm(InvNetworkElement invRouter) {
		this.invRouter = invRouter;
		this.vpnService = UcmdbServiceProvider.getInstance().getVpnService();
		this.bgpRoutingProtocolService = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService();
		this.logicalInterfaceService = UcmdbServiceProvider.getInstance().getLogicalInterfaceService();
		this.nodeInterfaceService = UcmdbServiceProvider.getInstance().getNodeInterfaceService();
		this.versionId = UcmdbConstantUtils.getSelectedVersionId();
		this.ipDataService = UcmdbServiceProvider.getInstance().getIpDataService();
		this.bgpRoutingProtocol = bgpRoutingProtocolService.findByNodeIdAndVersionId(invRouter.getId(), versionId);
		if (bgpRoutingProtocol == null)
			bgpRoutingProtocol = new BGPRoutingProtocol();

		this.bgpPeerView = new BGPPeerView(bgpRoutingProtocol.getId(), null);

		// getting interfaces for the combo box of the edit form
		List<String> interfaces = new ArrayList<String>();
		List<String> logicalInterfaces = logicalInterfaceService.getInterfaceNamessByVersionIdAndNodeId(versionId,
				invRouter.getId());
		if (logicalInterfaces != null)
			interfaces.addAll(logicalInterfaces);
		List<String> ipInterfaces = nodeInterfaceService.getNodeInterfacesList(invRouter).stream()
				.map(NodeInterfaceBean::getInterfaceCaption).collect(Collectors.toList());
		if (ipInterfaces != null)
			interfaces.addAll(ipInterfaces);

		this.bgpPeerView.getEditForm().fillInterfaceCBox(interfaces);
		this.bgpPeerView.getEditForm().fillCommandCBox(BGPRoutingProtocol.getAcceptablePeerCommand());
		this.globalAttributeFormLayout = new FormLayout();
		this.routerIdFormLayout = new FormLayout();
		this.bgpLayout = new VerticalLayout();
		this.gracefulRestartFormLayout = new FormLayout();
		this.gracefulFormLayout = new FormLayout();
		this.groupFormLayout = new FormLayout();

		bgpField = new TextField();
		ipv4AddressField = new TextField();
		vpnInstanceComboBox = new ComboBox<String>();
		gracefulRestartCheckbox = new Checkbox();
		gracefulRestartCheckbox.setValue(true);
		groupNameTxtField = new TextField();
		groupNameTxtField.setMaxLength(47);
		groupTypeComboBox = new ComboBox<String>();
		bgpField.setWidthFull();
		groupNameTxtField.setWidthFull();
		ipv4AddressField.setWidthFull();
		vpnInstanceComboBox.setWidthFull();
		groupTypeComboBox.setWidthFull();
		groupTypeComboBox.setItems(GroupType.getAllValues());

		routerIdRadioGroup = new RadioButtonGroup<String>();
		routerIdRadioGroup.setItems(IPV4_ADDRESS, VPN_INSTANCE);
		routerIdRadioGroup.addThemeVariants(RadioGroupVariant.LUMO_VERTICAL);
		routerIdRadioGroup.addValueChangeListener(event -> handleRouterIdRadioGroupChange());
		routerIdRadioGroup.setValue(IPV4_ADDRESS);
		handleRouterIdRadioGroupChange();

		configureBinder();

		globalAttributeFormLayout.getStyle().set("margin", "0");
		routerIdFormLayout.getStyle().set("margin", "0");
		gracefulFormLayout.getStyle().set("margin", "0");
		groupFormLayout.getStyle().set("margin", "0");
		this.globalAttributeFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		this.routerIdFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));
		this.gracefulRestartFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.gracefulFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.groupFormLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));

		VerticalLayout actionLayout = new VerticalLayout();
		actionLayout.setPadding(false);
		actionLayout.setSpacing(false);
		actionLayout.getThemeList().add("spacing-xs");

		actionLayout.add(ipv4AddressField, vpnInstanceComboBox);

		globalAttributeFormLayout.addFormItem(bgpField, BGP_AS_NUMBER);
		routerIdFormLayout.addFormItem(routerIdRadioGroup, ROUTER_ID);
		routerIdFormLayout.add(actionLayout);
		gracefulRestartFormLayout.addFormItem(gracefulRestartCheckbox, GRACEFUL_RESTART);
		groupFormLayout.addFormItem(groupNameTxtField, GROUP);
		groupFormLayout.addFormItem(groupTypeComboBox, "");

		

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));

		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");


		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		bgpSaveButton.addClickListener(event -> {
			saveBgpRoutingProtocol();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		bgpLayout.setPadding(false);
		bgpLayout.setSpacing(false);
		bgpLayout.setMargin(false);

		this.bgpLayout.add(actionsLayout, globalAttributeFormLayout, routerIdFormLayout, gracefulRestartFormLayout,
				groupFormLayout, createAccordion(PEER, bgpPeerView));
		fillVpns();
		fillComponentsWithValues();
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

	public VerticalLayout getBgpLayout() {
		return bgpLayout;
	}

	public void setBgpLayout(VerticalLayout bgpLayout) {
		this.bgpLayout = bgpLayout;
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

	private void fillVpns() {
		List<String> vpnNames = new ArrayList<String>();
		vpnNames.add("");
		try {
			vpnNames.addAll(vpnService.getVpnNamesByVersionIdAndRouterIdAndTechnology(versionId, invRouter.getId(),
					CloudTechnology.L3VPN));
		} catch (Exception e1) {
			NotificationManager.autoCloseableErrorNotification("Error while fetching vpns", 3000);
			e1.printStackTrace();
		}
		String name = vpnInstanceComboBox.getValue();
		vpnInstanceComboBox.clear();
		vpnInstanceComboBox.setItems(vpnNames);
		if (name != null && vpnNames.contains(name))
			vpnInstanceComboBox.setValue(name);
		else
			vpnInstanceComboBox.setValue("");
	}

	private void configureBinder() {
		binder = new Binder<BGPRoutingProtocol>();

		binder.forField(bgpField).asRequired(ASN_NEEDED)
				.withValidator(value -> singleNumberPattern.matcher(value).matches(), ASN_FORMAT)
				.withValidator(value -> {
					try {
						int asn = Integer.parseInt(value);
						return asn >= 1 && asn <= 65535;
					} catch (NumberFormatException e) {
						return false;
					}
				}, ASN_RANGE).bind(BGPRoutingProtocol::getBgp, BGPRoutingProtocol::setBgp);

		binder.forField(ipv4AddressField).withNullRepresentation("")
				.withValidator(ip -> ip == null || ip.isEmpty() || ipPattern.matcher(ip).matches(),
						"Invalid IPv4 address")
				.bind(BGPRoutingProtocol::getRouterId, (bean, value) -> {
					if (IPV4_ADDRESS.equals(routerIdRadioGroup.getValue())) {
						bean.setRouterId(value);
					}
				});

		binder.forField(vpnInstanceComboBox).bind(BGPRoutingProtocol::getRouterId, (bean, value) -> {
			if (VPN_INSTANCE.equals(routerIdRadioGroup.getValue())) {
				bean.setRouterId(value);
			}
		});

		binder.forField(gracefulRestartCheckbox).bind(BGPRoutingProtocol::getGraceFullRestrat,
				BGPRoutingProtocol::setGraceFullRestrat);

		binder.forField(groupNameTxtField).withNullRepresentation("")
				.withValidator(value -> validateStringWithoutSpaces(value, 47), GROUP_NAME_RANGE)
				.bind(routingProtocol -> {
					String group = routingProtocol.getGroup();
					if (group == null)
						return "";
					String[] parts = group.split("\\" + BGPRoutingProtocol.FIELDSEPARATOR);
					return parts.length > 0 ? parts[0] : "";
				}, (routingProtocol, value) -> {
					String newGroup = concatenateGroup(value, groupTypeComboBox.getValue());
					routingProtocol.setGroup(newGroup);
				});

		binder.forField(groupTypeComboBox).bind(routingProtocol -> {
			String group = routingProtocol.getGroup();
			if (group == null)
				return null;
			String[] parts = group.split("\\" + BGPRoutingProtocol.FIELDSEPARATOR);
			return parts.length > 1 ? parts[1] : null;
		}, (routingProtocol, value) -> {
			String newGroup = concatenateGroup(groupNameTxtField.getValue(), value);
			routingProtocol.setGroup(newGroup);
		});
	}

	private void handleRouterIdRadioGroupChange() {
		String value = routerIdRadioGroup.getValue();
		if (value.equals(IPV4_ADDRESS)) {
			ipv4AddressField.setEnabled(true);
			vpnInstanceComboBox.setEnabled(false);
			vpnInstanceComboBox.setValue(null);
		} else if (value.equals(VPN_INSTANCE)) {
			ipv4AddressField.setEnabled(false);
			ipv4AddressField.clear();
			vpnInstanceComboBox.setEnabled(true);
		}
	}

	private String concatenateGroup(String param1, String param2) {
	    String p1 = param1 == null ? "" : param1;
	    String p2 = param2 == null ? "" : param2;

	    if (!p1.isEmpty() && !p2.isEmpty())
	        return p1 + BGPRoutingProtocol.FIELDSEPARATOR + p2;

	    if (!p1.isEmpty())
	        return p1;

	    if (!p2.isEmpty())
	        return p2;

	    return "";
	}

	private void fillComponentsWithValues() {
		if (bgpRoutingProtocol == null)
			return;
		binder.setBean(bgpRoutingProtocol);
		if (bgpRoutingProtocol.getRouterId() != null) {
			Matcher ipMatcher = ipPattern.matcher(bgpRoutingProtocol.getRouterId());
			if (ipMatcher.find()) {
				routerIdRadioGroup.setValue(IPV4_ADDRESS);
				ipv4AddressField.setValue(bgpRoutingProtocol.getRouterId());
			} else {
				routerIdRadioGroup.setValue(VPN_INSTANCE);
				vpnInstanceComboBox.setValue(bgpRoutingProtocol.getRouterId());
			}
		}
	}

	public BGPPeerView getBgpPeerView() {
		return bgpPeerView;
	}

	private boolean validateStringWithoutSpaces(String value, int length) {
		if (value == null || value.isEmpty())
			return true;

		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(value);
		if (matcher.find())
			return false;
		if (value.length() > length)
			return false;
		return true;
	}

	private void saveBgpRoutingProtocol() {
		if (binder.validate().isOk()) {
			try {
				BGPRoutingProtocol bean = binder.getBean();
				if ((groupNameTxtField.getValue() == null || groupNameTxtField.getValue().isEmpty())
						&& !groupTypeComboBox.getValue().isEmpty()) {
					bean.setGroup(groupTypeComboBox.getValue() + BGPRoutingProtocol.FIELDSEPARATOR
							+ groupTypeComboBox.getValue());
					groupNameTxtField.setValue(groupTypeComboBox.getValue());
				}

				// check if ip exists
				if (ipv4AddressField.isEnabled() && !ipDataService.doesIpExit(bean.getRouterId(), versionId)) {
					DialogUtils.createConfirmationDialog(CONFIRM_TITLE, IP_NOT_FOUND + " " + CONTINUE_SAVING, s -> {
						doSave(bean);
					});
				}
			} catch (Exception ex) {
				getLogger().error("Error while Saving BGP Routing Protocol: ", ex);
				NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
			}
		}
	}

	private void doSave(BGPRoutingProtocol protocol) {
		protocol.setNodeId(invRouter.getId());
		protocol.setVersionId(versionId);
		protocol.setNodeType(invRouter.getNodeType());
		bgpRoutingProtocolService.saveBGPProtocol(protocol);
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}
}
