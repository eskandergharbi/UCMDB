	package com.nettom.ace.ucmdb.ui.form.networkserviceprovisioning;
	
	import java.util.HashSet;
	import java.util.Set;
	
	import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceTrafficPlan;
	import com.nettom.ace.ucmdb.domain.dto.LightNode;
	import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
	import com.nettom.ace.ucmdb.domain.dto.LightShelf;
	import com.nettom.ace.ucmdb.domain.dto.LightSlot;
	import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
	import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
	import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
	import com.nettom.ace.ucmdb.ui.ScreenSize;
	import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
	import com.nettom.ace.ucmdb.ui.form.KlmTributarySelectionComponent;
	import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
	import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
	import com.vaadin.flow.component.Component;
	import com.vaadin.flow.component.UI;
	import com.vaadin.flow.component.accordion.Accordion;
	import com.vaadin.flow.component.combobox.ComboBox;
	import com.vaadin.flow.component.formlayout.FormLayout;
	import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
	import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
	import com.vaadin.flow.component.textfield.TextField;
	import com.vaadin.flow.data.binder.Binder;
	
	public class AEndConnectionSection {
	
		private static final String NE_NAME = getTranslation("ucmdb.view.network.service.ne-name");
		private static final String TRIB_PORT = getTranslation("ucmdb.view.network.service.trib-port");
		private static final String TRIB_KLM = getTranslation("ucmdb.view.network.service.trib-klm");
		private static final String USER_SIDE_DESC = getTranslation("ucmdb.view.network.service.user-side-desc");
		private static final String AGGR_PORT = getTranslation("ucmdb.view.network.service.aggr-port");
		private static final String AGG_PORT_DESC = getTranslation("ucmdb.view.network.service.agg-port-desc");
		private static final String AGG_KLM = getTranslation("ucmdb.view.network.service.agg-klm");
		private static final String OPERATOR_MDF_PORT = getTranslation("ucmdb.view.network.service.operator-ddf-port");
		private static final String OPERATOR_MDF_PORT_DESC = getTranslation(
				"ucmdb.view.network.service.operator-ddf-port-desc");
		private static final String VENDOR_MDF_PORT = getTranslation("ucmdb.view.network.service.vendor-ddf-port");
		private static final String VENDOR_MDF_PORT_DESC = getTranslation(
				"ucmdb.view.network.service.vendor-ddf-port-desc");
		private static final String SHELF_NUMBER = getTranslation("ucmdb.view.network.shelf.number");
		private static final String SLOT_NUMBER = getTranslation("ucmdb.view.network.slot.number");
		private static final String PORT = getTranslation("ucmdb.view.network.port");
		private static final String PHOTONIC_P = getTranslation("ucmdb.view.network.service.photonicp");
		private static final String PHOTONIC_W = getTranslation("ucmdb.view.network.service.photonicw");
		private static final String OPERATOR_ODF_PORT = getTranslation("ucmdb.view.network.service.operator-odf-port");
		private static final String OPERATOR_ODF_PORT_DESC = getTranslation(
				"ucmdb.view.network.service.operator-odf-port-desc");
		private static final String PORT_DESCRIPTION = getTranslation("ucmdb.view.network.service.port-description");
		private static final String VENDOR_ODF_PORT = getTranslation("ucmdb.view.network.service.vendor-odf-port");
		private static final String VENDOR_ODF_PORT_DESC = getTranslation(
				"ucmdb.view.network.service.vendor-odf-port-desc");
		
		private static final String REQUIRED = "ucmdb.validation.required";

	
		private ComboBox<LightNode> neNameCbx;
		private TextField userSideDesc;
	
		private ComboBox<LightNodeInterface> tribPortCmp;
		private ComboBox<LightNodeInterface> tribKlmCbx;
		private KlmTributarySelectionComponent klmTributarySelectionComponent;
		private ComboBox<LightNodeInterface> aggrPortCbx;
		private TextField aggPortDesc;
		private ComboBox<LightNodeInterface> aggKlmCmp;
		private ComboBox<LightNetworkServiceTrafficPlan> operatorMdfPortCmp;
		private TextField operatorMdfPortDesc;
		private ComboBox<LightNetworkServiceTrafficPlan> vendorMdfPortCmp;
		private TextField vendorMdfPortDesc;
	
		private ComboBox<LightNodeInterface> portIPCmp;
		private TextField portCustomDescIP;
	
		private ComboBox<LightShelf> shelfCmp;
		private ComboBox<LightSlot> slotCmp;
		private ComboBox<LightNodeInterface> portDWDMCmp;
		private TextField ochPhotonicP;
		private TextField ochPhotonicW;
		private TextField operatorOdfPort;
		private TextField operatorOdfPortDesc;
		private TextField vendorOdfPortDWDM;
		private TextField vendorOdfPortDesc;
	
		private NetworkServiceTechnology technology;
		private String selectedVersionId;
		private InvNetworkServiceProvisionning editedElement;
		private Binder<InvNetworkServiceProvisionning> binder;
	
		private static String getTranslation(String key) {
			return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
		}
	
		public AEndConnectionSection(NetworkServiceTechnology technology, String selectedVersionId,
				InvNetworkServiceProvisionning editedElement, Binder<InvNetworkServiceProvisionning> binder) {
	
			this.technology = technology;
			this.selectedVersionId = selectedVersionId;
			this.editedElement = editedElement;
			this.binder = binder;
		}
	
		public Component build(String accordionLabel) {
			if (technology == null) {
				return new Accordion();
			}
	
			switch (technology) {
			case SDH:
			case SDH_HP:
				return buildForSDH(accordionLabel);
			case IP:
				return buildForIP(accordionLabel);
			case DWDM:
				return buildForDWDM(accordionLabel);
			default:
				return new Accordion();
			}
		}
	
		private Component buildForIP(String accordionLabel) {
			initializeIPComponents();
			configureIPDataProviders();
			configureIPBindings();
	
			FormLayout formLayout = createFormLayout();
			formLayout.add(neNameCbx, portIPCmp, portCustomDescIP);

			return createAccordion(accordionLabel, formLayout);
		}
	
		private void initializeIPComponents() {
			neNameCbx = FieldFactory.createNodeComboBox(NE_NAME);
	
			portIPCmp = FieldFactory.createNodeInterfacePortComboBox(PORT);
			portCustomDescIP = FieldFactory.createTextField(PORT_DESCRIPTION);
		}
	
		private void configureIPBindings() {
			binder.forField(neNameCbx).asRequired(e->getTranslationWithParams(REQUIRED,NE_NAME)).bind(
					InvNetworkServiceProvisionning::getAEndNetworkElement,
					InvNetworkServiceProvisionning::setAEndNetworkElement);
	
			binder.forField(portIPCmp).bind(InvNetworkServiceProvisionning::getInvAIPEndNode,
					InvNetworkServiceProvisionning::setInvAIPEndNode);
	
			binder.forField(portCustomDescIP).bind(InvNetworkServiceProvisionning::getaEndPortCustomDesc,
					InvNetworkServiceProvisionning::setaEndPortCustomDesc);
	

		}
	
		private void configureIPDataProviders() {
			neNameCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightNetworkElements(selectedVersionId, getSupportedNetworkElements()));
	
			portIPCmp.setItems();
	
			if (editedElement.getAEndNetworkElement() != null) {
				portIPCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchLightNodeInterfaces(selectedVersionId, editedElement.getAEndNetworkElement().getId()));
			}
	
			neNameCbx.addValueChangeListener(event -> {
				if (event.getValue() != null) {
					portIPCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, event.getValue().getId()));
				} else {
					portIPCmp.setItems();
				}
			});
		}
	
		private Component buildForSDH(String accordionLabel) {
			initializeSDHComponents();
			configureSDHDataProviders();
			configureSDHBindings();
			configureSDHKlmEnabledStates();
	
			FormLayout formLayout = createFormLayout();
			formLayout.add(neNameCbx, tribPortCmp, klmTributarySelectionComponent);
			formLayout.add(userSideDesc, aggrPortCbx, aggPortDesc);
			formLayout.add(aggKlmCmp, operatorMdfPortCmp, operatorMdfPortDesc);
			formLayout.add(vendorMdfPortCmp, vendorMdfPortDesc);
	
			return createAccordion(accordionLabel, formLayout);
		}
	
		private void initializeSDHComponents() {
			neNameCbx = FieldFactory.createNodeComboBox(NE_NAME);
			tribPortCmp = FieldFactory.createNodeInterfacePortComboBox(TRIB_PORT);
	
			userSideDesc = FieldFactory.createTextField(USER_SIDE_DESC);
			aggrPortCbx = FieldFactory.createNodeInterfacePortComboBox(AGGR_PORT);
			aggPortDesc = FieldFactory.createTextField(AGG_PORT_DESC);
			aggKlmCmp = FieldFactory.createNodeInterfacePortComboBox(AGG_KLM);
			operatorMdfPortCmp = FieldFactory.createTrafficPlanAEndComboBox(OPERATOR_MDF_PORT);
			operatorMdfPortDesc = FieldFactory.createTextField(OPERATOR_MDF_PORT_DESC);
			vendorMdfPortCmp = FieldFactory.createTrafficPlanAEndComboBox(VENDOR_MDF_PORT);
			vendorMdfPortDesc = FieldFactory.createTextField(VENDOR_MDF_PORT_DESC);
	
			klmTributarySelectionComponent = new KlmTributarySelectionComponent(editedElement.getNstpTransmissionMode(),
					editedElement.getAEndNetworkElement(), editedElement.getaEndTribNoKey());
	
			tribKlmCbx = FieldFactory.createNodeInterfacePortComboBox(TRIB_KLM);
		}
	
		private void configureSDHBindings() {
			binder.forField(neNameCbx).asRequired(e -> getTranslationWithParams(REQUIRED, NE_NAME)).bind(
			        InvNetworkServiceProvisionning::getAEndNetworkElement,
			        InvNetworkServiceProvisionning::setAEndNetworkElement);
	
			binder.forField(tribPortCmp).asRequired(e -> getTranslationWithParams(REQUIRED, TRIB_PORT))
	        .bind(InvNetworkServiceProvisionning::getATribPort, InvNetworkServiceProvisionning::setATribPort);
	
			binder.forField(tribKlmCbx).bind(InvNetworkServiceProvisionning::getInvAEndKlm,
					InvNetworkServiceProvisionning::setInvAEndKlm);
	
			binder.forField(userSideDesc).bind(InvNetworkServiceProvisionning::getaEndUserSideDesc,
					InvNetworkServiceProvisionning::setaEndUserSideDesc);
	
			binder.forField(aggrPortCbx).bind(InvNetworkServiceProvisionning::getInvAEndNode,
					InvNetworkServiceProvisionning::setInvAEndNode);
	
			binder.forField(aggPortDesc).bind(InvNetworkServiceProvisionning::getaEndAggPortCustomDesc,
					InvNetworkServiceProvisionning::setaEndAggPortCustomDesc);
	
			binder.forField(aggKlmCmp).bind(InvNetworkServiceProvisionning::getInvAEndNode,
					InvNetworkServiceProvisionning::setInvAEndNode);
	
			binder.forField(operatorMdfPortCmp).bind(InvNetworkServiceProvisionning::getAEndOperatorOdfPortTrafficPlan,
					InvNetworkServiceProvisionning::setAEndOperatorOdfPortTrafficPlan);
	
			binder.forField(operatorMdfPortDesc).bind(InvNetworkServiceProvisionning::getaEndMainMdfPortDesc,
					InvNetworkServiceProvisionning::setaEndMainMdfPortDesc);
	
			binder.forField(vendorMdfPortCmp).bind(InvNetworkServiceProvisionning::getAEndVendorMdfPortTrafficPlan,
					InvNetworkServiceProvisionning::setAEndVendorMdfPortTrafficPlan);
	
			binder.forField(vendorMdfPortDesc).bind(InvNetworkServiceProvisionning::getaEndVendorMdfPortDesc,
					InvNetworkServiceProvisionning::setaEndVendorMdfPortDesc);
		}
	
		private void configureSDHDataProviders() {
			neNameCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightNetworkElements(selectedVersionId, getSupportedNetworkElements()));
	
			tribPortCmp.setItems();
			aggrPortCbx.setItems();
			aggKlmCmp.setItems();
			tribKlmCbx.setItems();
			operatorMdfPortCmp.setItems();
	
			if (editedElement.getAEndNetworkElement() != null) {
				String nodeId = editedElement.getAEndNetworkElement().getId();
				tribPortCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchLightNodeInterfaces(selectedVersionId, nodeId));
				aggrPortCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchLightNodeInterfaces(selectedVersionId, nodeId));
				aggKlmCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchLightNodeInterfaces(selectedVersionId, nodeId));
	
				if (editedElement.getATribPort() != null) {
					tribKlmCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, editedElement.getATribPort().getId()));
				}
			}
	
			vendorMdfPortCmp.setDataProvider(
					UcmdbServices.getInstance().getUcmdbDataProvider().fetchAVendorDdfPort(selectedVersionId));
	
			neNameCbx.addValueChangeListener(event -> {
				if (event.getValue() != null) {
					String nodeId = event.getValue().getId();
					tribPortCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, nodeId));
					aggrPortCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, nodeId));
					aggKlmCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, nodeId));
				} else {
					tribPortCmp.setItems();
					aggrPortCbx.setItems();
					aggKlmCmp.setItems();
				}
			});
	
			tribPortCmp.addValueChangeListener(event -> {
				if (event.getValue() != null) {
					tribKlmCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, event.getValue().getId()));
	
					updateKlmEnabledState(tribKlmCbx, event.getValue());
				} else {
					tribKlmCbx.setItems();
					tribKlmCbx.setEnabled(false);
				}
			});
	
			aggrPortCbx.addValueChangeListener(event -> {
				if (event.getValue() != null) {
					updateKlmEnabledState(aggKlmCmp, event.getValue());
				} else {
					aggKlmCmp.setEnabled(false);
				}
			});
		}
	
		private void configureSDHKlmEnabledStates() {
			operatorMdfPortCmp.setEnabled(false);
			vendorMdfPortCmp.setEnabled(false);
	
			if (editedElement.getATribPort() != null) {
				updateKlmEnabledState(tribKlmCbx, editedElement.getATribPort());
			} else {
				tribKlmCbx.setEnabled(false);
			}
	
			if (editedElement.getInvAEndNode() != null) {
				updateKlmEnabledState(aggKlmCmp, editedElement.getInvAEndNode());
			} else {
				aggKlmCmp.setEnabled(false);
			}
		}
	
		private void updateKlmEnabledState(ComboBox<LightNodeInterface> klmField, LightNodeInterface selectedInterface) {
			boolean hasTransmissionMode = editedElement.getNstpTransmissionMode() != null;
			boolean isPhysicalInterface = selectedInterface != null;
	
			boolean shouldEnable = hasTransmissionMode && isPhysicalInterface;
			klmField.setEnabled(shouldEnable);
	
			if (!shouldEnable) {
				klmField.clear();
			}
		}
	
		private Component buildForDWDM(String accordionLabel) {
			initializeDWDMComponents();
			configureDWDMDataProviders();
			configureDWDMBindings();
	
			FormLayout formLayout = createFormLayout();
			formLayout.add(neNameCbx, shelfCmp, slotCmp);
			formLayout.add(portDWDMCmp, userSideDesc, ochPhotonicP);
			formLayout.add(ochPhotonicW, operatorOdfPort, operatorOdfPortDesc);
			formLayout.add(vendorOdfPortDWDM, vendorOdfPortDesc);
	
			return createAccordion(accordionLabel, formLayout);
		}
	
		private void initializeDWDMComponents() {
			neNameCbx = FieldFactory.createNodeComboBox(NE_NAME);
	
			shelfCmp = FieldFactory.createShelfComboBox(SHELF_NUMBER);
			slotCmp = FieldFactory.createSlotComboBox(SLOT_NUMBER);
			portDWDMCmp = FieldFactory.createNodeInterfacePortComboBox(PORT);
			userSideDesc = FieldFactory.createTextField(USER_SIDE_DESC);
			ochPhotonicP = FieldFactory.createTextField(PHOTONIC_P);
			ochPhotonicW = FieldFactory.createTextField(PHOTONIC_W);
			operatorOdfPort = FieldFactory.createTextField(OPERATOR_ODF_PORT);
			operatorOdfPortDesc = FieldFactory.createTextField(OPERATOR_ODF_PORT_DESC);
			vendorOdfPortDWDM = FieldFactory.createTextField(VENDOR_ODF_PORT);
			vendorOdfPortDesc = FieldFactory.createTextField(VENDOR_ODF_PORT_DESC);
		}
	
		private void configureDWDMBindings() {
			binder.forField(neNameCbx).asRequired(e -> getTranslationWithParams(REQUIRED, NE_NAME)).bind(
			        InvNetworkServiceProvisionning::getAEndNetworkElement,
			        InvNetworkServiceProvisionning::setAEndNetworkElement);
	
			binder.forField(shelfCmp).bind(InvNetworkServiceProvisionning::getInvAEndShelfIndex,
					InvNetworkServiceProvisionning::setInvAEndShelfIndex);
	
			binder.forField(slotCmp).bind(InvNetworkServiceProvisionning::getInvAEndSlotIndex,
					InvNetworkServiceProvisionning::setInvAEndSlotIndex);
	
			binder.forField(portDWDMCmp).bind(InvNetworkServiceProvisionning::getATribPort,
					InvNetworkServiceProvisionning::setATribPort);
	
			binder.forField(userSideDesc).bind(InvNetworkServiceProvisionning::getaEndUserSideDesc,
					InvNetworkServiceProvisionning::setaEndUserSideDesc);
	
			binder.forField(ochPhotonicP).bind(InvNetworkServiceProvisionning::getaEndOchPhotonicP,
					InvNetworkServiceProvisionning::setaEndOchPhotonicP);
	
			binder.forField(ochPhotonicW).bind(InvNetworkServiceProvisionning::getaEndOchPhotonicW,
					InvNetworkServiceProvisionning::setaEndOchPhotonicW);
	
			binder.forField(operatorOdfPort).bind(InvNetworkServiceProvisionning::getaEndOperatorOdfPort,
					InvNetworkServiceProvisionning::setaEndOperatorOdfPort);
	
			binder.forField(operatorOdfPortDesc).bind(InvNetworkServiceProvisionning::getaEndOperatorOdfPortDesc,
					InvNetworkServiceProvisionning::setaEndOperatorOdfPortDesc);
	
			binder.forField(vendorOdfPortDWDM).bind(InvNetworkServiceProvisionning::getaEndVendorOdfPort,
					InvNetworkServiceProvisionning::setaEndVendorOdfPort);
	
			binder.forField(vendorOdfPortDesc).bind(InvNetworkServiceProvisionning::getaEndVendorOdfPortDesc,
					InvNetworkServiceProvisionning::setaEndVendorOdfPortDesc);
		}
	
		private void configureDWDMDataProviders() {
	
			neNameCbx.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightNetworkElements(selectedVersionId, getSupportedNetworkElements()));
	
			shelfCmp.setItems();
			slotCmp.setItems();
			portDWDMCmp.setItems();
	
			if (editedElement.getAEndNetworkElement() != null) {
				String nodeId = editedElement.getAEndNetworkElement().getId();
	
				shelfCmp.setDataProvider(
						UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvNodeShelfs(selectedVersionId, nodeId));
	
				portDWDMCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchLightNodeInterfaces(selectedVersionId, nodeId));
	
				if (editedElement.getInvAEndShelfIndex() != null) {
					slotCmp.clear();
					slotCmp.setItems();
					slotCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchNodeSlots(selectedVersionId, editedElement.getInvAEndShelfIndex().getShelfId()));
				}
			}
	
			neNameCbx.addValueChangeListener(event -> {
				if (event.getValue() != null) {
					String nodeId = event.getValue().getId();
					shelfCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchInvNodeShelfs(selectedVersionId, nodeId));
					portDWDMCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchLightNodeInterfaces(selectedVersionId, nodeId));
				} else {
					shelfCmp.setItems();
					portDWDMCmp.setItems();
				}
			});
	
			shelfCmp.addValueChangeListener( event -> {
				if (event.getValue() != null && event.getValue().getShelfId()!=null) {
					slotCmp.clear();
					slotCmp.setItems();
					slotCmp.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
							.fetchNodeSlots(selectedVersionId, event.getValue().getShelfId()));
				} else {
					slotCmp.setItems();
				}
			});
		}
	
		private FormLayout createFormLayout() {
			FormLayout formLayout = new FormLayout();
			formLayout.setWidthFull();
			formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.ASIDE));
			return formLayout;
		}
	
		private Accordion createAccordion(String label, Component content) {
			Accordion accordion = new Accordion();
			accordion.getStyle().set("margin", "0");
			accordion.add(label, content);
			accordion.close();
			return accordion;
		}
	
		private PossibleNodeType[] getSupportedNetworkElements() {
			if (technology == null) {
				return new PossibleNodeType[0];
			}
	
			Set<PossibleNodeType> neTypes = new HashSet<>();
	
			switch (technology) {
			case IP:
				neTypes.add(PossibleNodeType.Router);
				break;
			case SDH:
			case SDH_HP:
				neTypes.add(PossibleNodeType.ADM);
				neTypes.add(PossibleNodeType.WDM);
				neTypes.add(PossibleNodeType.IDU);
				break;
			case DWDM:
				neTypes.add(PossibleNodeType.WDM);
				break;
			default:
				break;
			}
	
			return neTypes.toArray(new PossibleNodeType[0]);
		}
		
		private static String getTranslationWithParams(String key, Object... params) {
			return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
		}
	
		public ComboBox<LightNode> getNeNameCbx() {
			return neNameCbx;
		}
	
		public ComboBox<LightNodeInterface> getTribPortCmp() {
			return tribPortCmp;
		}
	
		public ComboBox<LightNodeInterface> getTribKlmCbx() {
			return tribKlmCbx;
		}
	
		public KlmTributarySelectionComponent getKlmTributarySelectionComponent() {
			return klmTributarySelectionComponent;
		}
	
		public ComboBox<LightNodeInterface> getAggrPortCbx() {
			return aggrPortCbx;
		}
	
		public ComboBox<LightNetworkServiceTrafficPlan> getVendorMdfPortCmp() {
			return vendorMdfPortCmp;
		}
	
		public ComboBox<LightNodeInterface> getPortIPCmp() {
			return portIPCmp;
		}
	
		public ComboBox<LightShelf> getShelfCmp() {
			return shelfCmp;
		}
		
	}
