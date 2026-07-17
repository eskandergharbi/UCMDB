package com.nettom.ace.ucmdb.ui.form;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.AccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QIpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.QRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCostType;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCriteria;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutePolicy;
import com.nettom.ace.ucmdb.domain.service.view.InvRoutePolicyService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.IfMatchGrid;
import com.nettom.ace.ucmdb.ui.utils.RouteMapCommandGrid;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.accordion.AccordionPanel;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.data.binder.Result;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.binder.ValueContext;
import com.vaadin.flow.data.converter.Converter;

public class RoutePolicyForm extends CommonEditForm<InvRoutePolicy> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_ROUTE_POLICY = getTranslation("ucmdb.view.router.new.route.policy");
	private static final String EDIT_ROUTE_POLICY = getTranslation("ucmdb.view.router.edit.route.policy");
	private static final String ROUTE_MAP_CONFIGURATION_PANEL = getTranslation(
			"ucmdb.page.tab.route.policy.route.map.configuration.panel");
	private static final String NAME = getTranslation("ucmdb.page.tab.route.policy.name");
	private static final String SEQUENCE = getTranslation("ucmdb.page.tab.route.policy.sequence");
	private static final String DESCRIPTION = getTranslation("ucmdb.page.tab.route.policy.description");
	private static final String IPS = getTranslation("ucmdb.page.tab.route.policy.ips");
	private static final String NEXT_HOP_IP = getTranslation("ucmdb.page.tab.route.policy.next.hop.ip");
	private static final String ACTIONS = getTranslation("ucmdb.page.tab.route.policy.actions");
	private static final String ACTION = getTranslation("ucmdb.page.tab.route.policy.action");
	private static final String STATUS = getTranslation("ucmdb.page.tab.route.policy.status");
	private static final String CRITERIA = getTranslation("ucmdb.page.tab.route.policy.criteria");
	private static final String ACCESS_LIST_IDENTIFIER = getTranslation(
			"ucmdb.page.tab.route.policy.access.list.identifier");
	private static final String IP_PREFIX_NAME = getTranslation("ucmdb.page.tab.route.policy.ip.prefix.name");
	private static final String APPLY = getTranslation("ucmdb.page.tab.route.policy.apply");
	private static final String PREFERENCE = getTranslation("ucmdb.page.tab.route.policy.preference");
	private static final String LOCAL_PREFERENCE = getTranslation("ucmdb.page.tab.route.policy.local.preference");
	private static final String COST = getTranslation("ucmdb.page.tab.route.policy.cost");
	private static final String COMMUNITY = getTranslation("ucmdb.page.tab.route.policy.community");
	private static final String EXTENDED_COMMUNITY = getTranslation("ucmdb.page.tab.route.policy.extended.community");
	private static final String COST_TYPE = getTranslation("ucmdb.page.tab.route.policy.cost.type");
	private static final String BACKUP_NEXTHOP = getTranslation("ucmdb.page.tab.route.policy.backup.nexthop");
	private static final String IF_MATCH = getTranslation("ucmdb.page.tab.route.policy.if.match");
	private static final String FREE_COMMANDS = getTranslation("ucmdb.page.tab.route.policy.free.commands");
	private static final String COMMANDS = getTranslation("ucmdb.page.tab.route.policy.command");
	private static final String VALIDATE_COMMUNITY = getTranslation("ucmdb.exception.community.should.be.an.integer");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private IntegerField sequenceField, preferenceField, localPreferenceField, costField, communityField;
	private TextField identifierField, descriptionField, extendedCommunityField;
	private HorizontalLayout standardLayout, ipsLayout, actionsLayout, criteriaLayout;
	private ComboBox<IpAction> actionComboBox;
	private ComboBox<DataStatus> statusComboBox;
	private ComboBox<RouteMapCriteria> criteriaComboBox;
	private MultiComboBox<String> accessListIdentifierComboBox;
	private MultiComboBox<String> ipPrefixNameComboBox;
	private ComboBox<String> costComboBox, communityComboBox;
	private ComboBox<RouteMapCostType> costTypeComboBox;
	private RadioButtonGroup<String> communityGroup, backupNexthopGroup;
	private IpAddressField nextHopIpField, bakcupNextHopField;
	private AccordionPanel accordion;
	private Accordion freeCommandAccordion, ifMatchCommandAccordion;
	private H3 title = new H3();
	private FormLayout applyLayout;
	private TextField autoSpan;

	private InvRoutePolicy editedElement;

	private RouteMapCommandGrid routeMapCommandGrid;
	private IfMatchGrid ifMatchGrid;

	public RoutePolicyForm(InvRoutePolicyService service, String nodeId) {
		super();

		TextField id = new TextField("id");
		id.setVisible(false);

		editedElement = service.findByIdAndVersionId(id.getValue(), UcmdbConstantUtils.getSelectedVersionId());

		TextField elementId = new TextField("Element Id");
		elementId.setVisible(false);

		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);

		standardLayout = new HorizontalLayout();
		H4 standardTitle = new H4(ROUTE_MAP_CONFIGURATION_PANEL);
		Hr standardHr = new Hr();
		standardHr.setWidth("80%");

		standardLayout.add(standardTitle, standardHr);
		standardLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		standardLayout.setWidthFull();

		identifierField = new TextField(NAME);
		identifierField.setWidthFull();

		sequenceField = new IntegerField(SEQUENCE);
		sequenceField.setWidthFull();

		descriptionField = new TextField(DESCRIPTION);
		descriptionField.setWidthFull();

		ipsLayout = new HorizontalLayout();
		H4 sourceTitle = new H4(IPS);
		Hr sourceHr = new Hr();
		sourceHr.setWidth("95%");

		ipsLayout.add(sourceTitle, sourceHr);
		ipsLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		ipsLayout.setWidthFull();

		nextHopIpField = new IpAddressField(NEXT_HOP_IP);
		nextHopIpField.setShowPrefix(false);

		actionsLayout = new HorizontalLayout();
		H4 actionsTitle = new H4(ACTIONS);
		Hr actionsHr = new Hr();
		actionsHr.setWidth("90%");

		actionsLayout.add(actionsTitle, actionsHr);
		actionsLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		actionsLayout.setWidthFull();

		actionComboBox = new ComboBox<IpAction>(ACTION);
		actionComboBox.setItems(IpAction.DENY, IpAction.PERMIT);
		actionComboBox.setWidthFull();

		statusComboBox = new ComboBox<DataStatus>(STATUS);
		statusComboBox.setItems(DataStatus.PLANNED, DataStatus.VALID);
		statusComboBox.setWidthFull();

		criteriaLayout = new HorizontalLayout();
		H4 criteriaTitle = new H4(CRITERIA);
		Hr criteriaHr = new Hr();
		criteriaHr.setWidth("90%");

		criteriaLayout.add(criteriaTitle, criteriaHr);
		criteriaLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		criteriaLayout.setWidthFull();

		if (criteriaComboBox != null && criteriaComboBox.getValue() != null) {
			if (criteriaComboBox.getValue().equals(RouteMapCriteria.MATCH)) {
				accessListIdentifierComboBox.setEnabled(true);
				ipPrefixNameComboBox.setEnabled(true);
			} else {
				accessListIdentifierComboBox.setEnabled(false);
				ipPrefixNameComboBox.setEnabled(false);
			}
		}
		criteriaComboBox = new ComboBox<RouteMapCriteria>(CRITERIA);
		criteriaComboBox.setItems(RouteMapCriteria.MATCH, RouteMapCriteria.SET);
		criteriaComboBox.setWidthFull();

		accessListIdentifierComboBox = new MultiComboBox<String>(ACCESS_LIST_IDENTIFIER);
		accessListIdentifierComboBox.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchAccessList(nodeId, getSelectedVersionId()));
		accessListIdentifierComboBox.setWidthFull();
		accessListIdentifierComboBox.setEnabled(false);

		ipPrefixNameComboBox = new MultiComboBox<String>(IP_PREFIX_NAME);
		ipPrefixNameComboBox.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchIPPrefix(nodeId, getSelectedVersionId()));
		ipPrefixNameComboBox.setWidthFull();
		ipPrefixNameComboBox.setEnabled(false);

		accordion = new AccordionPanel();

		applyLayout = new FormLayout();
		applyLayout.setResponsiveSteps(new ResponsiveStep("0", 1, LabelsPosition.ASIDE),
				new ResponsiveStep("400px", 2, LabelsPosition.ASIDE));

		preferenceField = new IntegerField(PREFERENCE);
		preferenceField.setWidthFull();

		localPreferenceField = new IntegerField(LOCAL_PREFERENCE);
		localPreferenceField.setWidthFull();

		costComboBox = new ComboBox<String>(COST);
		costComboBox.setItems("+", "-");
		costComboBox.setWidthFull();

		costField = new IntegerField();
		costField.setWidthFull();

		communityComboBox = new ComboBox<String>();
		communityComboBox.setItems("internet", "no-advertise", "no-export", "no-export-subconfed");
		communityComboBox.setWidthFull();

		communityField = new IntegerField();
		communityField.setWidthFull();

		communityGroup = new RadioButtonGroup<String>();
		communityGroup.setLabel(COMMUNITY);
		communityGroup.setItems("communityCombo", "communityField");
		communityGroup.setValue("communityCombo");

		if (communityGroup.getValue() != null) {
			if (communityGroup.getValue().equals("communityCombo")) {
				communityComboBox.setEnabled(true);
				communityField.setEnabled(false);
			} else {
				communityComboBox.setEnabled(false);
				communityField.setEnabled(true);
			}
		}

		extendedCommunityField = new TextField(EXTENDED_COMMUNITY);
		extendedCommunityField.setWidthFull();

		costTypeComboBox = new ComboBox<RouteMapCostType>(COST_TYPE);
		costTypeComboBox.setItems(RouteMapCostType.external, RouteMapCostType.internal, RouteMapCostType.type1,
				RouteMapCostType.type2);
		costTypeComboBox.setWidthFull();

		bakcupNextHopField = new IpAddressField();
		bakcupNextHopField.setShowPrefix(false);
		bakcupNextHopField.setWidthFull();

		backupNexthopGroup = new RadioButtonGroup<String>();
		backupNexthopGroup.setLabel(BACKUP_NEXTHOP);
		backupNexthopGroup.setItems("backupNexthopComboBox", "auto");

		autoSpan = new TextField();
		autoSpan.setEnabled(false);
		autoSpan.addThemeVariants(TextFieldVariant.MATERIAL_ALWAYS_FLOAT_LABEL);
		autoSpan.setWidthFull();

		if (backupNexthopGroup.getValue() != null) {
			if (backupNexthopGroup.getValue().equals("backupNexthopComboBox"))
				bakcupNextHopField.setEnabled(true);
			else
				bakcupNextHopField.setEnabled(false);
		}

		applyLayout.add(preferenceField, localPreferenceField, costComboBox, costField);
		applyLayout.add(communityGroup, 2);
		applyLayout.add(communityComboBox, communityField);
		applyLayout.add(extendedCommunityField, costTypeComboBox);
		applyLayout.add(backupNexthopGroup, 2);
		applyLayout.add(bakcupNextHopField, autoSpan);
		applyLayout.setWidthFull();

		accordion = new AccordionPanel(APPLY, applyLayout);

		routeMapCommandGrid = new RouteMapCommandGrid(COMMANDS, COMMANDS);
//		routeMapCommandGrid.setItems(editedElement.getFreeCommand());

		freeCommandAccordion = new Accordion();
		freeCommandAccordion.add(FREE_COMMANDS, routeMapCommandGrid);
		freeCommandAccordion.close();

//		ifMatchCommandGrid = new IfMatchCommandGrid("Commands", "Commands");
//		ifMatchCommandGrid.setItems(editedElement.getFreeCommand());
		ifMatchGrid = new IfMatchGrid(id.getValue());

		ifMatchCommandAccordion = new Accordion();
		ifMatchCommandAccordion.add(IF_MATCH, ifMatchGrid);
		ifMatchCommandAccordion.close();

		criteriaComboBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(RouteMapCriteria.MATCH)) {
					if (accessListIdentifierComboBox.getValue() != null
							&& !accessListIdentifierComboBox.getValue().isEmpty()
							&& !"".equals(accessListIdentifierComboBox.getValue().toString())) {
						accessListIdentifierComboBox.setEnabled(true);
						ipPrefixNameComboBox.setEnabled(false);
					} else {
						accessListIdentifierComboBox.setEnabled(true);
						ipPrefixNameComboBox.setEnabled(true);
					}
				} else {
					accessListIdentifierComboBox.setEnabled(false);
					ipPrefixNameComboBox.setEnabled(false);
				}
			}
		});

		backupNexthopGroup.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals("backupNexthopComboBox")) {
					bakcupNextHopField.setEnabled(true);
					autoSpan.clear();
				} else {
					bakcupNextHopField.setEnabled(false);
					bakcupNextHopField.clear();
					autoSpan.setValue("auto");
				}
			}
		});

		communityGroup.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals("communityCombo")) {
					communityComboBox.setEnabled(true);
					communityField.setEnabled(false);
					communityField.clear();
				} else {
					communityComboBox.setEnabled(false);
					communityComboBox.setValue("");
					communityField.setEnabled(true);
				}
			}
		});

		accessListIdentifierComboBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (!listener.getValue().isEmpty() && !"".equals(listener.getValue().toString()))
					ipPrefixNameComboBox.setEnabled(false);
				else
					ipPrefixNameComboBox.setEnabled(true);
			}
		});

//		binder.forField(id).asRequired().bind(InvRoutePolicy::getId, InvRoutePolicy::setId);
		binder.forField(identifierField).asRequired().bind(InvRoutePolicy::getIdentifier,
				InvRoutePolicy::setIdentifier);
		binder.forField(sequenceField).asRequired().bind(InvRoutePolicy::getSequence, InvRoutePolicy::setSequence);
		binder.forField(descriptionField).bind(InvRoutePolicy::getDescription, InvRoutePolicy::setDescription);
		binder.forField(nextHopIpField).bind(invRoutePolicy -> {
			if (invRoutePolicy.getNextHopIp() != null)
				return invRoutePolicy.getNextHopIp();
			return "0.0.0.0";
		}, InvRoutePolicy::setNextHopIp);

		binder.forField(actionComboBox).bind(invRoutePolicy -> {
			if (invRoutePolicy.getAction() != null)
				return invRoutePolicy.getAction();
			return IpAction.DENY;
		}, InvRoutePolicy::setAction);

		binder.forField(statusComboBox).bind(invRoutePolicy -> {
			if (invRoutePolicy.getStatus() != null)
				return invRoutePolicy.getStatus();
			return DataStatus.PLANNED;
		}, InvRoutePolicy::setStatus);

		binder.forField(criteriaComboBox).bind(InvRoutePolicy::getCriteria, InvRoutePolicy::setCriteria);

		Converter<Set<String>, String> setCsvConverter = new Converter<Set<String>, String>() {
			@Override
			public Result<String> convertToModel(Set<String> fieldValue, ValueContext context) {
				String csv = (fieldValue == null || fieldValue.isEmpty()) ? null : String.join(",", fieldValue);
				return Result.ok(csv);
			}

			@Override
			public Set<String> convertToPresentation(String modelValue, ValueContext context) {
				if (modelValue == null || modelValue.isEmpty()) {
					return Collections.emptySet();
				}
				return Arrays.stream(modelValue.split(",")).map(String::trim).filter(s -> !s.isEmpty())
						.collect(Collectors.toCollection(LinkedHashSet::new));
			}
		};

//		binder.forField(accessListIdentifierComboBox).withConverter(setCsvConverter)
//				.bind(InvRoutePolicy::getIpPrefListNames, InvRoutePolicy::setIpPrefListNames);
//
//		binder.forField(ipPrefixNameComboBox).withConverter(setCsvConverter)
//				.bind(InvRoutePolicy::getAccessListIdentifiers, InvRoutePolicy::setAccessListIdentifiers);

		binder.forField(preferenceField).bind(InvRoutePolicy::getPreference, InvRoutePolicy::setPreference);
		binder.forField(localPreferenceField).bind(invRoutePolicy -> {
			if (invRoutePolicy.getLocalPreference() != null)
				return invRoutePolicy.getLocalPreference().intValue();
			return null;
		}, (invRoutePolicy, value) -> {
			if (value != null)
				invRoutePolicy.setLocalPreference(Long.parseLong(value.toString()));
		});

		binder.forField(extendedCommunityField).bind(InvRoutePolicy::getExtendedCommunity,
				InvRoutePolicy::setExtendedCommunity);
		binder.forField(costTypeComboBox).bind(InvRoutePolicy::getCostType, InvRoutePolicy::setCostType);
		binder.forField(costComboBox).bind(invRoutePolicy -> {
			if (invRoutePolicy.getCostSign() != null)
				return invRoutePolicy.getCostSign().toString();
			return null;
		}, (invRoutePolicy, value) -> {
			if (value != null)
				invRoutePolicy.setCostSign(value.charAt(0));
		});

		binder.forField(costField).bind(invRoutePolicy -> {
			if (invRoutePolicy.getCostValue() != null)
				return invRoutePolicy.getCostValue().intValue();
			return null;
		}, (invRoutePolicy, value) -> {
			if (value != null)
				invRoutePolicy.setCostValue(Long.valueOf(value));
		});

//		binder.forField(communityField).withValidator((value, context) -> {
//			try {
//				if (value != null)
//					if (value < 0 || value > Integer.MAX_VALUE)
//						return ValidationResult.error(VALIDATE_COMMUNITY);
//
//				return ValidationResult.ok();
//			} catch (NumberFormatException ex) {
//				return ValidationResult.error(VALIDATE_COMMUNITY);
//			}
//		}).bind(invRoutePolicy -> {
//			if (invRoutePolicy.getCommunity() != null)
//				try {
//					return Integer.parseInt(invRoutePolicy.getCommunity());
//				} catch (NumberFormatException ex) {
//					System.out.println(ex.getMessage());
//				}
//			return null;
//		}, (invRoutePolicy, value) -> {
//			if (value != null)
//				invRoutePolicy.setCommunity(value.toString());
//		});
//
//		binder.forField(communityComboBox).bind(InvRoutePolicy::getCommunity, InvRoutePolicy::setCommunity);
//		binder.forField(autoSpan).bind(InvRoutePolicy::getIp, InvRoutePolicy::setIp);
//		binder.forField(bakcupNextHopField).bind(InvRoutePolicy::getIp, InvRoutePolicy::setIp);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvRoutePolicy item, String nodeId) {
		this.removeAll();

		ifMatchGrid.initGrid();
		ifMatchGrid.getErrorConfigBands().setVisible(false);
		ifMatchGrid.initValues();

		if (item.getId() == null)
			title.setText(NEW_ROUTE_POLICY);
		else {
			title.setText(EDIT_ROUTE_POLICY);

			List<IfMatchRouteMapCommand> lstIfMatch = UcmdbServiceProvider.getInstance()
					.getIfMatchRouteMapCommandService()
					.findAnyMatching(QIfMatchRouteMapCommand.ifMatchRouteMapCommand.routeMapId.eq(item.getId()));

			item.setIfMatchRouteMapCommands(lstIfMatch.stream().collect(Collectors.toSet()));

			for (IfMatchRouteMapCommand ifMatchRouteMapCommand : item.getIfMatchRouteMapCommands())
				ifMatchGrid.createBandRow(ifMatchRouteMapCommand);
		}

		this.add(layoutTitle, 2);
		this.add(standardLayout, 2);
		this.add(identifierField, sequenceField, descriptionField);
		this.add(ipsLayout, 2);
		this.add(nextHopIpField, 2);
		this.add(actionsLayout, 2);
		this.add(actionComboBox, statusComboBox);
		this.add(criteriaLayout, 2);
		this.add(criteriaComboBox, accessListIdentifierComboBox, ipPrefixNameComboBox);
		this.add(accordion, 2);
		this.add(freeCommandAccordion, 2);
		this.add(ifMatchCommandAccordion, 2);

		if (item != null && item.getId() != null) {
			List<RouteMapCommand> lstcmd = UcmdbServiceProvider.getInstance().getRouteMapCommandService()
					.findAnyMatching(QRouteMapCommand.routeMapCommand.routeMapId.eq(item.getId()));

			routeMapCommandGrid.setItems(lstcmd);
		}

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setNodeId(nodeId);

		if (item.getAccessListIdentifiers() != null) {
			AccessList access = UcmdbServiceProvider.getInstance().getAccessListService()
					.findByIdentifierAndVersionIdAndNodeId(item.getAccessListIdentifiers(), item.getVersionId(),
							item.getNodeId());

			if (access != null && access.getId() != null) {
				List<String> accLst = UcmdbServiceProvider.getInstance().getAccessListService()
						.findAnyMatching(QAccessList.accessList.id.eq(access.getId())
								.and(QAccessList.accessList.versionId.eq(item.getVersionId()))
								.and(QAccessList.accessList.nodeId.eq(item.getNodeId())))
						.stream().map(o -> o.getIdentifier()).collect(Collectors.toList());

				accessListIdentifierComboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchAccessList(nodeId, getSelectedVersionId()));
				accessListIdentifierComboBox.setValue(accLst.stream().collect(Collectors.toSet()));
			}
		}

		if (item.getIpPrefListNames() != null) {
			IpPrefixList ipPrefix = UcmdbServiceProvider.getInstance().getIpPrefixListService()
					.findByNameAndVersionIdAndNodeId(item.getIpPrefListNames(), item.getVersionId(), item.getNodeId());

			if (ipPrefix != null && ipPrefix.getId() != null) {
				List<String> ipLists = UcmdbServiceProvider.getInstance().getIpPrefixListService()
						.findAnyMatching(QIpPrefixList.ipPrefixList.id.eq(ipPrefix.getId())
								.and(QIpPrefixList.ipPrefixList.versionId.eq(item.getVersionId()))
								.and(QIpPrefixList.ipPrefixList.nodeId.eq(item.getNodeId())))
						.stream().map(o -> o.getName()).collect(Collectors.toList());

				ipPrefixNameComboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchIPPrefix(nodeId, getSelectedVersionId()));
				ipPrefixNameComboBox.setValue(ipLists.stream().collect(Collectors.toSet()));
			}
		}

		String community = item.getCommunity();

		boolean isInteger = false;
		if (community != null) {
			try {
				Integer.parseInt(community);
				isInteger = true;
			} catch (NumberFormatException e) {
				isInteger = false;
			}
		}

		if (isInteger) {
			communityGroup.setValue("communityField");

			binder.forField(communityField).withValidator((value, context) -> {
				try {
					if (value != null)
						if (value < 0 || value > Integer.MAX_VALUE)
							return ValidationResult.error(VALIDATE_COMMUNITY);

					return ValidationResult.ok();
				} catch (NumberFormatException ex) {
					return ValidationResult.error(VALIDATE_COMMUNITY);
				}
			}).bind(invRoutePolicy -> {
				if (invRoutePolicy.getCommunity() != null)
					return Integer.parseInt(invRoutePolicy.getCommunity());
				return null;
			}, (invRoutePolicy, value) -> {
				if (value != null)
					invRoutePolicy.setCommunity(value.toString());
			});

			communityComboBox.clear();
		} else {
			communityGroup.setValue("communityCombo");
			binder.forField(communityComboBox).bind(InvRoutePolicy::getCommunity, InvRoutePolicy::setCommunity);
			communityField.clear();
		}

		if (item.getIp() != null) {
			if (item.getIp().equals("auto")) {
				backupNexthopGroup.setValue("auto");
				binder.forField(autoSpan).bind(InvRoutePolicy::getIp, InvRoutePolicy::setIp);
			} else {
				backupNexthopGroup.setValue("backupNexthopComboBox");
				binder.forField(bakcupNextHopField).bind(InvRoutePolicy::getIp, InvRoutePolicy::setIp);
			}
		}

		descriptionField.setValue(nodeId);
	}

	public InvRoutePolicy getItem(InvRoutePolicy item, String elementId) {
		if (item != null) {
			Set<String> accessLst = accessListIdentifierComboBox.getValue();

			String mergeAccess = String.join(", ", accessLst);

			item.setAccessListIdentifiers(mergeAccess);

			Set<String> ipPrefixs = ipPrefixNameComboBox.getValue();

			String mergeIps = String.join(", ", ipPrefixs);

			item.setIpPrefListNames(mergeIps);

			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());

			item.setIfMatchRouteMapCommands(new HashSet<>());

			if (ifMatchGrid.getIfMatchRouteMapCommands() != null)
				item.getIfMatchRouteMapCommands().addAll(ifMatchGrid.getIfMatchRouteMapCommands());

			item.setRouteMapCommands(routeMapCommandGrid.getItems().stream().collect(Collectors.toSet()));
			item.setIfMatchRouteMapCommands(ifMatchGrid.getIfMatchRouteMapCommands());

			if (communityGroup.getValue() != null) {
				if (communityGroup.getValue().equals("communityCombo"))
					item.setCommunity(communityComboBox.getValue());
				else if (communityGroup.getValue().equals("communityField"))
					item.setCommunity(communityField.getValue().toString());
			}
			
			if (backupNexthopGroup.getValue() != null) {
				if (backupNexthopGroup.getValue().equals("backupNexthopComboBox"))
					item.setIp(bakcupNextHopField.getValue());
				else if (backupNexthopGroup.getValue().equals("auto"))
					item.setIp(autoSpan.getValue());
			}
		}
		return item;
	}
}