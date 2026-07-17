package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.L2VpnType;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.SignalingProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.QInvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.QInvVpnCommand;
import com.nettom.ace.ucmdb.domain.rt.RtExport;
import com.nettom.ace.ucmdb.domain.rt.RtImport;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.PeersIpAddressGrid;
import com.nettom.ace.ucmdb.ui.utils.QoscirGrid;
import com.nettom.ace.ucmdb.ui.utils.RtExportGrid;
import com.nettom.ace.ucmdb.ui.utils.RtImportGrid;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.utils.VpnCommandGrid;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.Query;
import com.vaadin.flow.router.QueryParameters;

public class VpnEditComponent extends AbstractAceElementEditComponent<InvVpn> {

	private TextField vpnNameField;
//	private TextField vpnIdField;
	private DatePicker insertDateField;
	private DatePicker changeDateField;
	private TextField insertByField;
	private TextField changedByField;
	private TextField netStatusField;
	private ComboBox<SignalingProtocol> signalingCombo;
	private ComboBox<CloudTechnology> layerTechnologyCombo;
	private ComboBox<L2VpnType> l2VpnTypeCombo;
	private IntegerField ceIdField;
	private IntegerField rangeField;
	private IntegerField defaultOffsetField;
	private IntegerField multihomingField;
	private TextField ownerField;
	private TextField assignedByField;
	private ComboBox<VrfStatus> managementStatusCombo;
	private DatePicker dateField;
	private ComboBox<String> zoneCombo;
	private ComboBox<VpnMode> modeCombo;
	private ComboBox<VpnCos> cosCombo;
	private ComboBox<VpnColor> colorCombo;
	private TextField domainField;
	private Checkbox applyLabelCheckbox;
	private IntegerField vsiIdField;
	private HorizontalLayout horizontalProperties;
	private HorizontalLayout horizontalAttributes;
	private HorizontalLayout horizontalQos_Cir;
	private HorizontalLayout horizontalDiffserv_mode;
	private HorizontalLayout horizontalFreeCommands;
	private HorizontalLayout horizontalVpnManagement;
	private HorizontalLayout horizontalRt;
	private IntegerField rdIntegerField;
	private TextField rdTextField;
	private Label rdLabel;
	private TextField rtImportField;
	private TextField rtExportField;
	private Button editImportField;
	private Button editExportField;
	private HorizontalLayout rtImportLayout;
	private HorizontalLayout rtExportLayout;
	private RtImportGrid rtImportGrid;
	private RtExportGrid rtExportGrid;
	private QoscirGrid qoscirGrid;
	private VpnCommandGrid vpnCommandGrid;
	private HorizontalLayout peersLayout;
	private TextField peersField;
	private Button editPeersField;
	private PeersIpAddressGrid peersIpAddressGrid;
	private Accordion qosCirAccordion;
	private Accordion freeCommandAccordion;
	private TextField descriptionField;

	private List<String> ipAddressList = new ArrayList<>();;
	private Map<String, List<String>> queryParameters;
	private String vpnName;
	private String elementId;

	private static final String VPN_NAME = getTranslation("ucmdb.page.tab.vpn.name");
	private static final String VPN_ID = getTranslation("ucmdb.page.tab.vpn.id");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	private static final String INSERT_BY = getTranslation("ucmdb.form.insertedBy");
	private static final String CHANGED_BY = getTranslation("ucmdb.form.updatedBy");
	private static final String NET_STATUS = getTranslation("ucmdb.view.status");
	private static final String LAYER_TECHNOLOGY = getTranslation("ucmdb.view.layer.technology");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.ipv4.description");
	private static final String RD = getTranslation("ucmdb.view.rd");
	private static final String RT_IMPORT = getTranslation("ucmdb.view.rt.import");
	private static final String RT_EXPORT = getTranslation("ucmdb.view.rt.export");
	private static final String APPLY_LABEL = getTranslation("ucmdb.view.apply.label");
	private static final String SIGNALING_PROTOCOL = getTranslation("ucmdb.view.signaling.protocol");
	private static final String L2_VPN_TYPE = getTranslation("ucmdb.view.l2.vpn.type");
	private static final String MULTI_HOMING_PREFERENCE = getTranslation("ucmdb.view.multi.homing.preference");
	private static final String DEFAULT_OFFSET = getTranslation("ucmdb.view.default.offset");
	private static final String RANGE = getTranslation("ucmdb.view.range");
	private static final String CE_ID = getTranslation("ucmdb.view.ce.id");
	private static final String MANAGEMENT_STATUS = getTranslation("ucmdb.view.vpn.management.status");
	private static final String OWNER = getTranslation("ucmdb.view.vpn.owner");
	private static final String ASSIGNED_BY = getTranslation("ucmdb.view.vpn.assigned.by");
	private static final String DATE = getTranslation("ucmdb.view.vpn.date");
	private static final String ZONE = getTranslation("ucmdb.view.vpn.zone");
	private static final String MODE = getTranslation("ucmdb.view.vpn.mode");
	private static final String COS = getTranslation("ucmdb.view.vpn.cos");
	private static final String COLOR = getTranslation("ucmdb.view.vpn.color");
	private static final String DOMAIN = getTranslation("ucmdb.view.vpn.domain");
	private static final String VPN_PROPERTIES = getTranslation("ucmdb.view.vpn.properties");
	private static final String VPN_ATTRIBUTES = getTranslation("ucmdb.view.vpn.attributes");
	private static final String VSI_ID = getTranslation("ucmdb.view.vpn.vsi.id");
	private static final String PEERS = getTranslation("ucmdb.view.vpn.peers");
	private static final String PEERS_IP_ADDRESS = getTranslation("ucmdb.view.vpn.valid.routing.peers.ip.address");
	private static final String QOS_CIR = getTranslation("ucmdb.view.vpn.qos.cir");
	private static final String DIFFSERV_MODE = getTranslation("ucmdb.view.vpn.diffserv.mode");
	private static final String FREE_COMMANDS = getTranslation("ucmdb.view.vpn.free.commands");
	private static final String VPN_MANAGEMENT = getTranslation("ucmdb.view.vpn.management");
	private static final String REQUIRED_ITEM = getTranslation("ucmdb.view.vpn.required");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String COMMANDS = getTranslation("ucmdb.view.command");
	private static final String COS_IN_DIFFSERV = getTranslation("ucmdb.view.vpn.cos.in.diffserv");
	private static final String COLOR_IN_DIFFSERV = getTranslation("ucmdb.view.vpn.color.in.diffserv");

	private static final long serialVersionUID = 6953197871662760510L;

	public VpnEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvVpnService(), elementId, PossibleNodeType.VPN, mapBuilder,
				InvVpn.class, queryParameters);
		this.queryParameters = queryParameters;
		this.elementId = elementId;
		if(queryParameters.containsKey(UcmdbConstant.ROUTER_NAME)) {
			layerTechnologyCombo = createLayerTechnologyComboBox();
			
			elementPropertiesformLayout.removeAll();
			elementPropertiesformLayout.add(horizontalProperties, 3);
			elementPropertiesformLayout.add(layerTechnologyCombo, l2VpnTypeCombo, vpnNameField,
					/* vpnIdField, */ descriptionField);
			elementPropertiesformLayout.add(horizontalAttributes, 3);
			elementPropertiesformLayout.add(signalingCombo, horizontalRt, rtImportLayout, rtExportLayout, vsiIdField,
					peersLayout, applyLabelCheckbox, ceIdField, rangeField, defaultOffsetField, multihomingField);
			elementPropertiesformLayout.add(horizontalQos_Cir, 3);
			elementPropertiesformLayout.add(qosCirAccordion, 3);
			elementPropertiesformLayout.add(horizontalDiffserv_mode, 3);
			elementPropertiesformLayout.add(modeCombo, cosCombo, colorCombo, domainField);
			elementPropertiesformLayout.add(horizontalFreeCommands, 3);
			elementPropertiesformLayout.add(freeCommandAccordion, 3);
			elementPropertiesformLayout.add(horizontalVpnManagement, 3);
			elementPropertiesformLayout.add(ownerField, assignedByField, managementStatusCombo, dateField, zoneCombo,
					dateField, changedByField, insertDateField, changeDateField);
			netStatusComponent.getFollowedAttLayout().add(dateField, changeDateField, insertByField, changedByField);
			elementDetailsLayout
					.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
//			elementDetailsLayout.addClassName("verticalLayout-resize");

			storeOriginalValues(elementPropertiesformLayout.getChildren());
		}
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getInvVpnService().saveVpn(this.editedElement, getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
			if (queryParameters.containsKey(UcmdbConstant.ROUTER_NAME)) {
				QueryParameters param = new QueryParameters(queryParameters);
				UcmdbUIUtils.navigate(AppRouteConstant.INV + AppRouteConstant.ROUTER_VPN + "/general", param);
			} else
				UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_VPN);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
//		return PointElementType.VPN;
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		// TODO
		// in old code we managed

//		if(!isVrfManagement)
//			jideTabbedPane.add(trafficConfiguration, new JScrollPane(trafficConfigPanel));
//		comboLayerTechnology.setEnabled(!isVrfManagement);
//		if(!isVrfManagement)
//			frame.setTitle(frameTitle);
//		
//		frame.setLayout(new BorderLayout());

		horizontalProperties = new HorizontalLayout();
		H4 textProperties = new H4(VPN_PROPERTIES);
		Hr hrProperties = new Hr();
		horizontalProperties.add(textProperties, hrProperties);
		horizontalProperties.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalProperties.setWidthFull();

		horizontalAttributes = new HorizontalLayout();
		H4 textAttributes = new H4(VPN_ATTRIBUTES);
		Hr hrAttributes = new Hr();
		horizontalAttributes.add(textAttributes, hrAttributes);
		horizontalAttributes.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalAttributes.setWidthFull();

		horizontalQos_Cir = new HorizontalLayout();
		H4 textQos_Cir = new H4(QOS_CIR);
		Hr hrQos_Cir = new Hr();
		horizontalQos_Cir.add(textQos_Cir, hrQos_Cir);
		horizontalQos_Cir.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalQos_Cir.setWidthFull();

		horizontalDiffserv_mode = new HorizontalLayout();
		H4 textDiffserv_mode = new H4(DIFFSERV_MODE);
		Hr hrDiffserv_mode = new Hr();
		horizontalDiffserv_mode.add(textDiffserv_mode, hrDiffserv_mode);
		horizontalDiffserv_mode.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalDiffserv_mode.setWidthFull();

		horizontalFreeCommands = new HorizontalLayout();
		H4 textFreeCommands = new H4(FREE_COMMANDS);
		Hr hrFreeCommands = new Hr();
		horizontalFreeCommands.add(textFreeCommands, hrFreeCommands);
		horizontalFreeCommands.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalFreeCommands.setWidthFull();

		horizontalVpnManagement = new HorizontalLayout();
		H4 textVpnManagement = new H4(VPN_MANAGEMENT);
		Hr hrVpnManagement = new Hr();
		horizontalVpnManagement.add(textVpnManagement, hrVpnManagement);
		horizontalVpnManagement.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalVpnManagement.setWidthFull();

		super.getElementPropertiesLayout();
		vpnNameField = new TextField(VPN_NAME);
		vpnNameField.setWidthFull();

//		vpnIdField = new TextField(VPN_ID);
//		vpnIdField.setWidthFull();

		applyLabelCheckbox = new Checkbox(APPLY_LABEL);
		applyLabelCheckbox.setWidthFull();
		applyLabelCheckbox.setVisible(false);

		vsiIdField = new IntegerField(VSI_ID);
		vsiIdField.setWidthFull();
		vsiIdField.setVisible(false);

		ceIdField = new IntegerField(CE_ID);
		ceIdField.setWidthFull();
		ceIdField.setVisible(false);

		rangeField = new IntegerField(RANGE);
		rangeField.setWidthFull();
		rangeField.setVisible(false);

		defaultOffsetField = new IntegerField(DEFAULT_OFFSET);
		defaultOffsetField.setWidthFull();
		defaultOffsetField.setVisible(false);

		multihomingField = new IntegerField(MULTI_HOMING_PREFERENCE);
		multihomingField.setWidthFull();
		multihomingField.setVisible(false);

		modeCombo = createModeComboBox();

		cosCombo = createCosComboBox();
		cosCombo.setEnabled(false);

		colorCombo = createColorComboBox();
		colorCombo.setEnabled(false);

		domainField = new TextField(DOMAIN);
		domainField.setWidthFull();
		domainField.setEnabled(false);

		l2VpnTypeCombo = createL2VpnTypeComboBox();
		l2VpnTypeCombo.setVisible(false);

		signalingCombo = createSignalingProtocolComboBox();
		signalingCombo.setVisible(false);

		managementStatusCombo = createManagementStatusComboBox();

		layerTechnologyCombo = createLayerTechnologyComboBox();

		zoneCombo = createZoneComboBox();

		peersField = new TextField();
		peersField.setWidth("70%");
		peersField.setLabel(PEERS);
		peersField.setEnabled(false);

		ownerField = new TextField(OWNER);
		ownerField.setWidthFull();

		assignedByField = new TextField(ASSIGNED_BY);
		assignedByField.setWidthFull();

		descriptionField = new TextField(DESCRIPTION);
		descriptionField.setWidthFull();

		insertDateField = new DatePicker(INSERT_DATE);
		insertDateField.setWidthFull();
		insertDateField.setReadOnly(true);

		changeDateField = new DatePicker(CHANGE_DATE);
		changeDateField.setWidthFull();
		changeDateField.setReadOnly(true);

		insertByField = new TextField(INSERT_BY);
		insertByField.setWidthFull();
		insertByField.setReadOnly(true);

		changedByField = new TextField(CHANGED_BY);
		changedByField.setWidthFull();
		changedByField.setReadOnly(true);

		netStatusField = new TextField(NET_STATUS);
		netStatusField.setWidthFull();

		rdIntegerField = new IntegerField();
		rdIntegerField.setWidth("25%");

		rdLabel = new Label();
		rdLabel.add(":");

		rdTextField = new TextField();
		rdTextField.setWidth("60%");
		rdTextField.setLabel(RD);

		horizontalRt = new HorizontalLayout(rdTextField, rdLabel, rdIntegerField);
		horizontalRt.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
		horizontalRt.setWidthFull();
		horizontalRt.setVisible(false);

		rtImportField = new TextField();
		rtImportField.setWidth("70%");
		rtImportField.setLabel(RT_IMPORT);
		rtImportField.setEnabled(false);

		editImportField = new Button(EDIT);
		editImportField.setWidth("30%");

		rtImportLayout = new HorizontalLayout(rtImportField, editImportField);
		rtImportLayout.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
		rtImportLayout.setWidthFull();
		rtImportLayout.setVisible(false);

		rtExportField = new TextField();
		rtExportField.setWidth("70%");
		rtExportField.setLabel(RT_EXPORT);
		rtExportField.setEnabled(false);

		editExportField = new Button(EDIT);
		editExportField.setWidth("30%");

		rtExportLayout = new HorizontalLayout(rtExportField, editExportField);
		rtExportLayout.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
		rtExportLayout.setWidthFull();
		rtExportLayout.setVisible(false);

		editImportField.addClickListener(listener -> {
			Dialog dialog = new Dialog();
			dialog.setWidth("60%");

			String rtContent = this.editedElement.getRtImport();

			rtImportGrid = new RtImportGrid(RT_IMPORT, RT_IMPORT, rtContent);

			Button cancel = new Button("Cancel", event -> {
				dialog.close();
			});

			Button confirm = new Button("Confirm", event -> {
				List<RtImport> rtImportList = rtImportGrid.getItems();

				String rtString = "";

				for (int i = 0; i < rtImportList.size(); i++) {
					rtString = rtString + rtImportList.get(i).getFirstRt() + ":" + rtImportList.get(i).getSecondRt();
					System.out.println(rtImportList.size() - i);
					if ((rtImportList.size() - i - 1) >= 1)
						rtString = rtString + "|";
				}

				dialog.close();

				rtImportField.setValue(rtString);
				this.editedElement.setRtImport(rtString);
			});

			confirm.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

			HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
			layout.setJustifyContentMode(JustifyContentMode.END);

			dialog.add(rtImportGrid, layout);
			dialog.open();
		});

		editExportField.addClickListener(listener -> {
			Dialog dialog = new Dialog();
			dialog.setWidth("60%");

			String rtContent = this.editedElement.getRtExport();

			rtExportGrid = new RtExportGrid(RT_EXPORT, RT_EXPORT, rtContent);

			Button cancel = new Button("Cancel", event -> {
				dialog.close();
			});

			Button confirm = new Button("Confirm", event -> {
				List<RtExport> rtExportList = rtExportGrid.getItems();

				String rtString = "";

				for (int i = 0; i < rtExportList.size(); i++) {
					rtString = rtString + rtExportList.get(i).getFirstRt() + ":" + rtExportList.get(i).getSecondRt();
					if ((rtExportList.size() - i - 1) >= 1)
						rtString = rtString + "|";
				}

				dialog.close();

				rtExportField.setValue(rtString);
				this.editedElement.setRtExport(rtString);
			});

			confirm.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

			HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
			layout.setJustifyContentMode(JustifyContentMode.END);

			dialog.add(rtExportGrid, layout);
			dialog.open();
		});

		qoscirGrid = new QoscirGrid(QOS_CIR, QOS_CIR);
		
		if(editedElement != null && editedElement.getQosCir() != null)
			qoscirGrid.setItems(editedElement.getQosCir());

		vpnCommandGrid = new VpnCommandGrid(COMMANDS, COMMANDS);
		vpnCommandGrid.setItems(editedElement.getFreeCommand());

		qosCirAccordion = new Accordion();
		qosCirAccordion.add(QOS_CIR, qoscirGrid);
		qosCirAccordion.close();

		freeCommandAccordion = new Accordion();
		freeCommandAccordion.add(FREE_COMMANDS, vpnCommandGrid);
		freeCommandAccordion.close();

		String ipAddress = this.editedElement.getPeerIpAddress();
		ipAddressList = new ArrayList<String>();

		if (!ipAddressList.isEmpty())
			ipAddressList = Arrays.asList(ipAddress.split("//|"));

		peersIpAddressGrid = new PeersIpAddressGrid(PEERS_IP_ADDRESS, PEERS_IP_ADDRESS, ipAddressList);

		dateField = new DatePicker(DATE);
		dateField.setWidthFull();

		domainField.setPreventInvalidInput(true);

		domainField.addValueChangeListener(event -> {
			String input = domainField.getValue();
			if (input.length() > 31)
				domainField.setValue(input.substring(0, 31));
		});

		if (isL3Vpn())
			applyLabelCheckbox.setVisible(true);

		if (modeCombo.getValue() != null) {
			if (modeCombo.getValue().equals(VpnMode.PIPE) || modeCombo.getValue().equals(VpnMode.SHORTPIPE))
				cosCombo.setEnabled(true);

			if (modeCombo.getValue().equals(VpnMode.EMPTY)) {
				cosCombo.setValue(VpnCos.empty);
				cosCombo.setEnabled(false);
				colorCombo.setValue(VpnColor.empty);
				colorCombo.setEnabled(false);
				domainField.setValue("");
				domainField.setEnabled(false);
			}
		}

		modeCombo.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (modeCombo.getValue().equals(VpnMode.PIPE) || modeCombo.getValue().equals(VpnMode.SHORTPIPE))
					cosCombo.setEnabled(true);

				if (modeCombo.getValue().equals(VpnMode.EMPTY)) {
					cosCombo.setValue(VpnCos.empty);
					cosCombo.setEnabled(false);
					colorCombo.setValue(VpnColor.empty);
					colorCombo.setEnabled(false);
					domainField.setValue("");
					domainField.setEnabled(false);
				}
			}
		});

		if (cosCombo.getValue() != null) {
			colorCombo.setEnabled(true);

			if (cosCombo.getValue().equals(VpnCos.empty)) {
				colorCombo.setValue(VpnColor.empty);
				colorCombo.setEnabled(false);
				domainField.setValue("");
				domainField.setEnabled(false);
			}
		}

		cosCombo.addValueChangeListener(listener -> {
			if (cosCombo.getValue() != null) {
				colorCombo.setEnabled(true);

				if (cosCombo.getValue().equals(VpnCos.empty)) {
					colorCombo.setValue(VpnColor.empty);
					colorCombo.setEnabled(false);
					domainField.setValue("");
					domainField.setEnabled(false);
				}
			}
		});

		if (colorCombo.getValue() != null)
			domainField.setEnabled(true);

		colorCombo.addValueChangeListener(listener -> {
			if (colorCombo.getValue() != null)
				domainField.setEnabled(true);
		});

		if (CloudTechnology.defaultValues().length == 1) {
			layerTechnologyCombo.setValue(CloudTechnology.values()[0]);
			layerTechnologyCombo.setEnabled(false);
		} else
			layerTechnologyCombo.setEnabled(true);

		layerTechnologyCombo.addValueChangeListener(listener -> {
			if (isL2Vpn()) {
				signalingCombo.setVisible(true);
				if (signalingCombo.getValue() == null)
					signalingCombo.setValue(SignalingProtocol.bgp);
				l2VpnTypeCombo.setVisible(true);
				if (l2VpnTypeCombo.getValue() == null)
					l2VpnTypeCombo.setValue(L2VpnType.Kompella);
			} else {
				signalingCombo.setVisible(false);
				l2VpnTypeCombo.setVisible(false);
			}

			if (isL3Vpn()) {
				applyLabelCheckbox.setVisible(true);
			} else
				applyLabelCheckbox.setVisible(false);

			if (isKompella()) {
				rangeField.setVisible(true);
				ceIdField.setVisible(true);
				defaultOffsetField.setVisible(true);
				multihomingField.setVisible(true);
				if (signalingCombo.getValue() == null)
					signalingCombo.setValue(SignalingProtocol.bgp);
			} else {
				rangeField.setVisible(false);
				ceIdField.setVisible(false);
				defaultOffsetField.setVisible(false);
				multihomingField.setVisible(false);
			}

			if (isMartini()) {
				vsiIdField.setVisible(true);
				peersLayout.setVisible(true);
				if (signalingCombo.getValue() == null)
					signalingCombo.setValue(SignalingProtocol.ldp);
			} else {
				vsiIdField.setVisible(false);
				peersLayout.setVisible(false);
			}

			if (isRdRtVisible()) {
				horizontalRt.setVisible(true);
				rtImportLayout.setVisible(true);
				rtExportLayout.setVisible(true);
			} else {
				horizontalRt.setVisible(false);
				rtImportLayout.setVisible(false);
				rtExportLayout.setVisible(false);
			}
		});

		if (signalingCombo.getValue() != null) {
			if (signalingCombo.getValue().equals(SignalingProtocol.bgp))
				l2VpnTypeCombo.setValue(L2VpnType.Kompella);
			if (signalingCombo.getValue().equals(SignalingProtocol.ldp))
				l2VpnTypeCombo.setValue(L2VpnType.Martini);
		}

		editPeersField = new Button(EDIT);
		editPeersField.setWidth("30%");

		peersLayout = new HorizontalLayout(peersField, editPeersField);
		peersLayout.setDefaultVerticalComponentAlignment(Alignment.BASELINE);
		peersLayout.setWidthFull();
		peersLayout.setVisible(false);

		editPeersField.addClickListener(listener -> {
			Dialog dialog = new Dialog();
			dialog.setWidth("60%");

			String concatenatedIPs = this.editedElement.getPeerIpAddress();
			List<String> ipList = new ArrayList<>();
			if (concatenatedIPs != null && !concatenatedIPs.isEmpty()) {
				ipList = Arrays.asList(concatenatedIPs.split("\\|"));
			}

			peersIpAddressGrid = new PeersIpAddressGrid(PEERS_IP_ADDRESS, PEERS_IP_ADDRESS, ipList);

			Button cancel = new Button("Cancel", event -> {
				dialog.close();
			});

			Button confirm = new Button("Confirm", event -> {
				List<String> ipAddressList = new ArrayList<>();
				peersIpAddressGrid.getGrid().getDataProvider().fetch(new Query<>()).forEach(item -> {
					ipAddressList.add(item.getPeerIpAddress());
				});

				String rtString = String.join("|", ipAddressList);

				dialog.close();

				peersField.setValue(rtString);
			});

			confirm.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

			HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
			layout.setJustifyContentMode(JustifyContentMode.END);

			dialog.add(peersIpAddressGrid, layout);
			dialog.open();
		});

		l2VpnTypeCombo.addValueChangeListener(listener -> {
			if (isKompella()) {
				rangeField.setVisible(true);
				ceIdField.setVisible(true);
				defaultOffsetField.setVisible(true);
				multihomingField.setVisible(true);
				signalingCombo.setValue(SignalingProtocol.bgp);
			} else {
				rangeField.setVisible(false);
				ceIdField.setVisible(false);
				defaultOffsetField.setVisible(false);
				multihomingField.setVisible(false);
			}

			if (isMartini()) {
				vsiIdField.setVisible(true);
				peersLayout.setVisible(true);
				signalingCombo.setValue(SignalingProtocol.ldp);
			} else {
				vsiIdField.setVisible(false);
				peersLayout.setVisible(false);
			}

			if (isRdRtVisible()) {
				horizontalRt.setVisible(true);
				rtImportLayout.setVisible(true);
				rtExportLayout.setVisible(true);
			} else {
				horizontalRt.setVisible(false);
				rtImportLayout.setVisible(false);
				rtExportLayout.setVisible(false);
			}
		});

		signalingCombo.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				if (listener.getValue().equals(SignalingProtocol.bgp)) {
					l2VpnTypeCombo.setValue(L2VpnType.Kompella);
					isKompella();
				}

				if (listener.getValue().equals(SignalingProtocol.ldp)) {
					l2VpnTypeCombo.setValue(L2VpnType.Martini);
					isMartini();
				}
			}
		});

		if (isKompella()) {
			rangeField.setVisible(true);
			ceIdField.setVisible(true);
			defaultOffsetField.setVisible(true);
			multihomingField.setVisible(true);
			signalingCombo.setValue(SignalingProtocol.bgp);
		}

		if (isMartini()) {
			vsiIdField.setVisible(true);
			peersLayout.setVisible(true);
			signalingCombo.setValue(SignalingProtocol.ldp);
		}

		if (isRdRtVisible()) {
			horizontalRt.setVisible(true);
			rtImportLayout.setVisible(true);
			rtExportLayout.setVisible(true);
		} else {
			horizontalRt.setVisible(false);
			rtImportLayout.setVisible(false);
			rtExportLayout.setVisible(false);
		}

		invElementBinder.forField(layerTechnologyCombo).bind(InvVpn::getTechnology, ((invVpn, value) -> {
			if (value == null)
				invVpn.setTechnology(CloudTechnology.L3VPN);
			invVpn.setTechnology(value);
		}));

		invElementBinder.forField(l2VpnTypeCombo).bind(InvVpn::getL2VpnType, InvVpn::setL2VpnType);

		invElementBinder.forField(vpnNameField).asRequired().withValidator((value, context) -> {
			if (value != null)
				return ValidationResult.ok();
			return ValidationResult.error(VPN_NAME + " " + REQUIRED_ITEM);
		}).bind(InvVpn::getName, InvVpn::setName);

//		invElementBinder.forField(vpnIdField).asRequired().bind(InvVpn::getObjectId, InvVpn::setObjectId);
		invElementBinder.forField(descriptionField).bind(InvVpn::getDescription, InvVpn::setDescription);

		invElementBinder.forField(multihomingField).bind(InvVpn::getMultiHomingPreference,
				InvVpn::setMultiHomingPreference);

		invElementBinder.forField(peersField).withValidator((value, context) -> { // same for peers
			if (value == null || "".equals(value)) {
				if (isMartini())
					return ValidationResult.error(PEERS_IP_ADDRESS + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getPeerIpAddress, InvVpn::setPeerIpAddress);

		invElementBinder.forField(vsiIdField).withValidator((value, context) -> { // same for peers
			if (value == null) {
				if (isMartini())
					return ValidationResult.error(VSI_ID + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getVsiId, InvVpn::setVsiId);

		invElementBinder.forField(ceIdField).withValidator((value, context) -> {
			if (value == null) {
				if (isKompella())
					return ValidationResult.error(CE_ID + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getCeId, InvVpn::setCeId);

		invElementBinder.forField(rangeField).withValidator((value, context) -> {
			if (value == null) {
				if (isKompella())
					return ValidationResult.error(RANGE + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getRange, InvVpn::setRange);

		invElementBinder.forField(defaultOffsetField).withValidator((value, context) -> {
			if (value == null) {
				if (isKompella())
					return ValidationResult.error(DEFAULT_OFFSET + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getDefaultOffset, InvVpn::setDefaultOffset);

		invElementBinder.forField(modeCombo).withValidator((value, context) -> {
			if (value != null && (value.equals(VpnMode.PIPE) || value.equals(VpnMode.SHORTPIPE))) {
				if (cosCombo.getValue() == null)
					cosCombo.setValue(VpnCos.empty);
				if (cosCombo.getValue() != null) {
					if (cosCombo.getValue().equals(VpnCos.empty)) {
						cosCombo.setErrorMessage(COS_IN_DIFFSERV + " " + REQUIRED_ITEM);
						cosCombo.setInvalid(true);
						return ValidationResult.error("");
					}
				}
			}
			if (value != null && (value.equals(VpnMode.EMPTY) || value.equals(VpnMode.UNIFORM))) {
				cosCombo.setInvalid(false);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getVpnmode, InvVpn::setVpnmode);

		invElementBinder.forField(cosCombo).withValidator((value, context) -> {
			if (modeCombo.getValue() != null && value != null
					&& (modeCombo.getValue().equals(VpnMode.PIPE) || modeCombo.getValue().equals(VpnMode.SHORTPIPE))
					&& value.equals(VpnCos.empty)) {
				if (!colorCombo.isEnabled())
					colorCombo.setInvalid(false);
				return ValidationResult.error(COS_IN_DIFFSERV + " " + REQUIRED_ITEM);
			}
			if (colorCombo.getValue() == null)
				colorCombo.setValue(VpnColor.empty);
			if (colorCombo.getValue() != null) {
				if (colorCombo.getValue().equals(VpnColor.empty) && colorCombo.isEnabled()) {
					colorCombo.setErrorMessage(COLOR_IN_DIFFSERV + " " + REQUIRED_ITEM);
					colorCombo.setInvalid(true);
					return ValidationResult.error("");
				}
			}
			if (modeCombo.getValue() != null && value != null)
				cosCombo.setInvalid(false);
			return ValidationResult.ok();
		}).bind(InvVpn::getVpncos, InvVpn::setVpncos);
		invElementBinder.forField(colorCombo).withValidator((value, context) -> {
			if (cosCombo.getValue() != null && value != null && (!cosCombo.getValue().equals(VpnCos.empty))
					&& value.equals(VpnColor.empty))
				return ValidationResult.error(COLOR_IN_DIFFSERV + " " + REQUIRED_ITEM);
			if (cosCombo.getValue() != null && value != null)
				colorCombo.setInvalid(false);
			return ValidationResult.ok();
		}).bind(InvVpn::getVpncolor, InvVpn::setVpncolor);

		invElementBinder.forField(domainField).bind(InvVpn::getVpndomain, InvVpn::setVpndomain);
		invElementBinder.forField(ownerField).bind(InvVpn::getOwner, InvVpn::setOwner);
		invElementBinder.forField(managementStatusCombo).bind(InvVpn::getVrfStatus, InvVpn::setVrfStatus);
		invElementBinder.forField(assignedByField).bind(InvVpn::getAssignedBy, InvVpn::setAssignedBy);
		invElementBinder.forField(rtImportField).bind(InvVpn::getRtImport, InvVpn::setRtImport);
		invElementBinder.forField(rtExportField).bind(InvVpn::getRtExport, InvVpn::setRtExport);
		invElementBinder.forField(applyLabelCheckbox).bind(InvVpn::getApplyLabel, InvVpn::setApplyLabel);
		invElementBinder.forField(signalingCombo).withValidator((value, context) -> {
			if (value == null) {
				if (isL2Vpn())
					return ValidationResult.error(SIGNALING_PROTOCOL + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind(InvVpn::getSignalingProtocol, InvVpn::setSignalingProtocol);

		invElementBinder.forField(rdIntegerField).withValidator((value, context) -> {
			if (value == null) {
				if (isL3Vpn() || isKompella())
					return ValidationResult.error(RD + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind((invVpn) -> {
			if (invVpn.getRd() != null) {
				try {
					String[] parts = invVpn.getRd().split(":");
					if (!invVpn.getRd().split(":")[1].equals(null)) {
						Integer firstRd = Integer.parseInt(parts[1]);
						return firstRd;
					}
					return null;
				} catch (NumberFormatException e) {
					NotificationManager.autoCloseableErrorNotification("Invalid input: Please enter a valid number",
							3000);
				}
			}
			return null;
		}, (invVpn, value) -> {
			if (rdTextField.getValue() != null)
				invVpn.setRd(rdTextField.getValue() + ":" + value);
		});

		invElementBinder.forField(zoneCombo).bind((invVpn) -> {
			if (invVpn.getZone() != null)
				return invVpn.getZone();
			return null;
		}, (invVpn, value) -> {
			if (zoneCombo.getValue() != null)
				invVpn.setZone(zoneCombo.getValue());
		});

		invElementBinder.forField(rdTextField).withValidator((value, context) -> {
			if (value == null || "".equals(value)) {
				if (isL3Vpn() || isKompella())
					return ValidationResult.error(RD + " " + REQUIRED_ITEM);
				return ValidationResult.ok();
			}
			return ValidationResult.ok();
		}).bind((invVpn) -> {
			if (invVpn.getRd() != null) {
				String[] parts = invVpn.getRd().split(":");
				return parts[0];
			}
			return "";
		}, (invVpn, value) -> {
			if (rdIntegerField.getValue() != null)
				invVpn.setRd(value + ":" + rdIntegerField.getValue());
		});

//		invElementBinder.forField(dateField)
//		.withConverter(localDate -> localDate != null ? localDate.atStartOfDay() : null,
//				localDateTime -> localDateTime != null ? localDateTime.toLocalDate() : null)
//		.bind(InvVpn::getInsertdate, InvVpn::setInsertdate);

//		invElementBinder.forField(peersField).withValidator((value, context) -> { // same for peers
//			if (value == null) {
//				if (isMartini())
//					return ValidationResult.error(VSI_ID + " " + REQUIRED_ITEM);
//				return ValidationResult.ok();
//			}
//			return ValidationResult.ok();
//		}).bind(InvVpn::getPeerIpAddress, InvVpn::setPeerIpAddress);

//		invElementBinder.forField(dateField).bind(InvVpn::getDate, InvVpn::setDate);
		invElementBinder.forField(dateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvVpn::getInsertdate, InvVpn::setInsertdate);
		invElementBinder.forField(changeDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvVpn::getChangedate, InvVpn::setChangedate);
		invElementBinder.forField(insertByField).bind(InvVpn::getInsertBy, InvVpn::setInsertBy);
		invElementBinder.forField(changedByField).bind(InvVpn::getChangedby, InvVpn::setChangedby);
		invElementBinder.forField(netStatusField).bind(InvVpn::getNetStatus, InvVpn::setNetStatus);

//		addCommonFields();
		elementPropertiesformLayout.add(horizontalProperties, 3);
		elementPropertiesformLayout.add(layerTechnologyCombo, l2VpnTypeCombo, vpnNameField,
				/* vpnIdField, */ descriptionField);
		elementPropertiesformLayout.add(horizontalAttributes, 3);
		elementPropertiesformLayout.add(signalingCombo, horizontalRt, rtImportLayout, rtExportLayout, vsiIdField,
				peersLayout, applyLabelCheckbox, ceIdField, rangeField, defaultOffsetField, multihomingField);
		elementPropertiesformLayout.add(horizontalQos_Cir, 3);
		elementPropertiesformLayout.add(qosCirAccordion, 3);
		elementPropertiesformLayout.add(horizontalDiffserv_mode, 3);
		elementPropertiesformLayout.add(modeCombo, cosCombo, colorCombo, domainField);
		elementPropertiesformLayout.add(horizontalFreeCommands, 3);
		elementPropertiesformLayout.add(freeCommandAccordion, 3);
		elementPropertiesformLayout.add(horizontalVpnManagement, 3);
		elementPropertiesformLayout.add(ownerField, assignedByField, managementStatusCombo, dateField, zoneCombo,
				dateField, changedByField, insertDateField, changeDateField);
		netStatusComponent.getFollowedAttLayout().add(dateField, changeDateField, insertByField, changedByField);
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
//		elementDetailsLayout.addClassName("verticalLayout-resize");

		storeOriginalValues(elementPropertiesformLayout.getChildren());

		return elementDetailsLayout;

	}

	@Override
	protected InvVpn loadElementDataById(String elementId) {
		if (elementId != null) {
			editedElement = UcmdbServices.getInstance().getInvVpnService().findByNameAndVersionId(elementId,
					getSelectedVersionId());

			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvVpn();
		}

		invElementBinder = new Binder<InvVpn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected InvVpn loadElement(String elementId) {
		List<InvVpnCommand> lstCommnad = new ArrayList<>();
		List<InvQosCir> lstQosCir = new ArrayList<>();
		InvRouter router = null;

		if (elementId != null) {
			if (UcmdbServices.getInstance().getInvVpnService().findByNameAndVersionId(elementId,
					getSelectedVersionId()) != null) {
				editedElement = UcmdbServices.getInstance().getInvVpnService().findByNameAndVersionId(elementId,
						getSelectedVersionId());

				lstCommnad = UcmdbServiceProvider.getInstance().getInvVpnCommandService()
						.findAnyMatching(QInvVpnCommand.invVpnCommand.parentVpnId.eq(this.editedElement.getId())
								.and(QInvVpnCommand.invVpnCommand.versionId.eq(this.editedElement.getVersionId())));

				lstQosCir = UcmdbServiceProvider.getInstance().getInvQosCirService()
						.findAnyMatching(QInvQosCir.invQosCir.parentVpnId.eq(this.editedElement.getId())
								.and(QInvQosCir.invQosCir.versionId.eq(this.editedElement.getVersionId())));
				if (editedElement.getZone() != null)
					editedElement.setZone(UcmdbServiceProvider.getInstance().getNpsZoneService()
							.loadById(editedElement.getZone()).getName());
			} else
				this.editedElement = new InvVpn();
		} else
			this.editedElement = new InvVpn();

		editedElement.setFreeCommand(lstCommnad);
		editedElement.setQosCir(lstQosCir);

		layerTechnologyCombo = createLayerTechnologyComboBox();
		if (editedElement != null && editedElement.getId() == null)
			layerTechnologyCombo.setValue(CloudTechnology.L3VPN);

		invElementBinder = new Binder<InvVpn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	private L2VpnType getL2VpnType() {

		if (isL2Vpn() && l2VpnTypeCombo.getValue() != null)
			return (L2VpnType) l2VpnTypeCombo.getValue();
		return null;
	}

	private boolean isL2Vpn() {
		return (layerTechnologyCombo.getValue() != null && (layerTechnologyCombo.getValue() == CloudTechnology.L2VPLS
				|| layerTechnologyCombo.getValue() == CloudTechnology.L2VPWS));
	}

	private boolean isL3Vpn() {
		return (layerTechnologyCombo.getValue() != null && layerTechnologyCombo.getValue() == CloudTechnology.L3VPN);
	}

	private boolean isKompella() {
		return (isL2Vpn() && l2VpnTypeCombo.getValue() != null && l2VpnTypeCombo.getValue() == L2VpnType.Kompella);
	}

	private boolean isMartini() {
		return (isL2Vpn() && l2VpnTypeCombo.getValue() != null && l2VpnTypeCombo.getValue() == L2VpnType.Martini);
	}

	private ComboBox<SignalingProtocol> createSignalingProtocolComboBox() {
		ComboBox<SignalingProtocol> signalingComboBox = new ComboBox<SignalingProtocol>();
		signalingComboBox.setLabel(SIGNALING_PROTOCOL);
		signalingComboBox.setItems(SignalingProtocol.values());
		return signalingComboBox;
	}

	private ComboBox<CloudTechnology> createLayerTechnologyComboBox() {
		ComboBox<CloudTechnology> cloudTechnologyComboBox = new ComboBox<CloudTechnology>();
		cloudTechnologyComboBox.setLabel(LAYER_TECHNOLOGY);

		if (queryParameters != null && queryParameters.containsKey(UcmdbConstant.VPN_TECHNOLOGY)) {
			List<String> technologies = queryParameters.get(UcmdbConstant.VPN_TECHNOLOGY);
			cloudTechnologyComboBox.clear();
			if (technologies != null && (technologies.contains(CloudTechnology.L2VPLS.toString())
					|| technologies.contains(CloudTechnology.L2VPWS.toString()))) {
				cloudTechnologyComboBox = new ComboBox<CloudTechnology>();
				cloudTechnologyComboBox
						.setItems(new CloudTechnology[] { CloudTechnology.L2VPLS, CloudTechnology.L2VPWS });
				cloudTechnologyComboBox.setValue(CloudTechnology.fromString(technologies.get(0)));
			}
			if (technologies != null && (technologies.contains(CloudTechnology.L3VPN.toString()))) {
				cloudTechnologyComboBox = new ComboBox<CloudTechnology>();
				cloudTechnologyComboBox.setItems(new CloudTechnology[] { CloudTechnology.L3VPN });
				cloudTechnologyComboBox.setValue(CloudTechnology.fromString(technologies.get(0)));
			}
		} else
		cloudTechnologyComboBox.setItems(
				new CloudTechnology[] { CloudTechnology.L3VPN, CloudTechnology.L2VPLS, CloudTechnology.L2VPWS });
		return cloudTechnologyComboBox;
	}

	private ComboBox<L2VpnType> createL2VpnTypeComboBox() {
		ComboBox<L2VpnType> L2VpnTypeComboBox = new ComboBox<L2VpnType>();
		L2VpnTypeComboBox.setLabel(L2_VPN_TYPE);
		L2VpnTypeComboBox.setItems(L2VpnType.values());
		return L2VpnTypeComboBox;
	}

	private ComboBox<String> createZoneComboBox() {
		ComboBox<String> zoneComboBox = new ComboBox<String>();
		zoneComboBox.setLabel(ZONE);
		zoneComboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchZones());
		zoneComboBox.setWidthFull();
		return zoneComboBox;
	}

	private ComboBox<VrfStatus> createManagementStatusComboBox() {
		ComboBox<VrfStatus> managementStatusComboBox = new ComboBox<VrfStatus>();
		managementStatusComboBox.setLabel(MANAGEMENT_STATUS);
		managementStatusComboBox.setWidthFull();
		managementStatusComboBox.setItems(new VrfStatus[] { VrfStatus.Free, VrfStatus.Reserved });
		return managementStatusComboBox;
	}

	private ComboBox<VpnMode> createModeComboBox() {
		ComboBox<VpnMode> modeComboBox = new ComboBox<VpnMode>();
		modeComboBox.setLabel(MODE);
		modeComboBox.setItems(VpnMode.values());
		modeComboBox.setWidthFull();
		return modeComboBox;
	}

	private ComboBox<VpnColor> createColorComboBox() {
		ComboBox<VpnColor> colorComboBox = new ComboBox<VpnColor>();
		colorComboBox.setLabel(COLOR);
		colorComboBox.setItems(VpnColor.values());
		colorComboBox.setWidthFull();
		return colorComboBox;
	}

	private ComboBox<VpnCos> createCosComboBox() {
		ComboBox<VpnCos> cosComboBox = new ComboBox<VpnCos>();
		cosComboBox.setLabel(COS);
		cosComboBox.setItems(VpnCos.values());
		cosComboBox.setWidthFull();
		return cosComboBox;
	}

	private boolean isRdRtVisible() {
		return isL3Vpn() || isKompella();
	}

	private Integer getCeId() {
		if (isKompella())
			return ceIdField.getValue();
		else
			return null;
	}

	private Integer getRange() {
		if (isKompella())
			return rangeField.getValue();
		else
			return null;
	}

	private Integer getDefaultOffset() {
		if (isKompella())
			return defaultOffsetField.getValue();
		else
			return null;
	}

	private Integer getMultiHomingPreference() {
		if (isKompella())
			return multihomingField.getValue();
		else
			return null;
	}

	private Integer getVsiId() {
		if (isMartini())
			return vsiIdField.getValue();
		else
			return null;
	}
}