package com.nettom.ace.ucmdb.ui.views;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.InterfacesTypes;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.network.logical.PointCode;
import com.nettom.ace.ucmdb.domain.model.network.logical.QPointCode;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanInterfaceParticipant;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterfacePort;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.validator.IntegerRangeValidator;
import com.vaadin.flow.router.QueryParameters;
public class InvRanInterfaceEditComponent extends AbstractAceElementEditComponent<InvRanInterface> implements HasLogger {

	/**
	 *
	 */
	private static final long serialVersionUID = 842523926715788664L;

	private static final String NAME = getTranslation("ucmdb.form.ran.interface.name");

	private static final String TYPE = getTranslation("ucmdb.form.ran.interface.type");

	private static final String TECHNOLOGY = getTranslation("ucmdb.form.ran.interface.technology");

	private static final String DESTINATION_NAME = getTranslation("ucmdb.form.ran.interface.destination.name");

	private static final String TXBW = getTranslation("ucmdb.form.ran.interface.txbw");

	private static final String RXBW = getTranslation("ucmdb.form.ran.interface.rxbw");

	private static final String INTERFACE_PROPERTIES = getTranslation("ucmdb.form.ran.interface.properties");

	private static final String DESTINATION_PORT_PHYSICAL = getTranslation("ucmdb.form.ran.interface.destination.port.physical");

	private static final String SOURCE_PORT_PHYSICAL = getTranslation("ucmdb.form.ran.interface.source.port.physical");

	private static final String DESTINATION_PORT_LOGICAL = getTranslation("ucmdb.form.ran.interface.destination.port.logical");

	private static final String SOURCE_PORT_LOGICAL = getTranslation("ucmdb.form.ran.interface.source.port.logical");
	private static final String OPCS = getTranslation("ucmdb.form.ran.interface.opcs");
	private static final String DPCS =getTranslation("ucmdb.form.ran.interface.dpcs");
	private static final String TECHNOLOGY_REQUIRED=getTranslation("ucmdb.technology.required");
	private static final String OPC=getTranslation("ucmdb.opc");
	private static final String DPC=getTranslation("ucmdb.dpc");
	private static final String SOURCE_PORT=getTranslation("ucmdb.source.port");
	private static final String DESTINATION_PORT=getTranslation("ucmdb.destination.port");
	private static final String  SUB_INTERFACE =getTranslation("ucmdb.sub.interface.name");
	private static final String ERROR=getTranslation("ucmdb.ran.interface.same.name");
	private static final String IP_NOT_NULL =getTranslation("ucmdb.ran.interface.message.ipAddress.notNull");
	private TextField nameField;
	private ComboBox<InterfacesTypes> typeField;
	private ComboBox<RanInterfaceTransmissionTechnology> technologyField;
	private ComboBox<InvNode> destinationNameField;
	private IntegerField txbwField;
	private IntegerField rxbwField;
	private InvRanInterfacePortComponent invRanInterfacePortSource;
	private InvRanInterfacePortComponent invRanInterfacePortDestination;
	private InvRanInterfacePointCodeComponent opcGrid;
	private InvRanInterfacePointCodeComponent dpcGrid;
	private List<PointCode> opcPointCodes = new ArrayList<PointCode>();
	private List<PointCode> dpcPointCodes = new ArrayList<PointCode>();
	private String sourceParticipantId;
	private String destinationParticipantId;
	private String sourceNodeId;
	private String destinationNodeId;
	private Span error;
	private Span errorGridSrc;
	private Span errorGridDes;
	private InvNetworkElement sourceNetworkElement;
	private InvNetworkElement destinationNetworkElement;
	private String invNodeSourceId;
	private String invNodeDestinationId;
	private PossibleNodeType rlSourceNodeType;
	private PossibleNodeType destinationNodeType;
	private PossibleNodeType rlDestinationNodeType;
	private NepObject editedNetworkElement;
	public InvRanInterfaceEditComponent(String elementObjectId, String interfaceName, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvRanInterfaceService(),interfaceName,possibleNodeType,elementObjectId);

	}
	@Override
	protected VerticalLayout getElementPropertiesLayout() {
		removeAll();
		super.getElementPropertiesLayout();
		error = new Span();
		error.getStyle().set("color", "red");
		errorGridSrc = new Span();
		errorGridSrc.getStyle().set("color", "red");
		errorGridDes = new Span();
		errorGridDes.getStyle().set("color", "red");
		if (sourceNetworkElement.getId().equals(this.editedElement.getNode1Id())) {
			sourceParticipantId = editedElement.getParticipant1Id();

			sourceNodeId= editedElement.getNode1Id();
			destinationParticipantId =editedElement.getParticipant2Id();

			destinationNodeId= editedElement.getNode2Id();
			if(editedElement.getNode2Id()!=null) {
				rlDestinationNodeType=PossibleNodeType.valueOf(editedElement.getNode2Type());

				updateDestinationNetworkElement(editedElement.getNode2Id());
			}
		}else {
			sourceParticipantId = editedElement.getParticipant2Id();
			sourceNodeId= editedElement.getNode2Id();
			destinationParticipantId = editedElement.getParticipant1Id();
			destinationNodeId= editedElement.getNode1Id();
			if(editedElement.getNode1Id()!=null) {
				destinationNodeType=PossibleNodeType.valueOf(editedElement.getNode1Type());
				updateDestinationNetworkElement(editedElement.getNode1Id());
			}

		}

		H5 mainTitle=new H5(INTERFACE_PROPERTIES);
		elementPropertiesformLayout.add(mainTitle,3);
		nameField = new TextField(NAME);
		invElementBinder.forField(nameField).asRequired().bind(InvRanInterface::getName, InvRanInterface::setName);
		opcPointCodes = new ArrayList<PointCode>();
		dpcPointCodes = new ArrayList<PointCode>();
		if(editedElement.getId()!=null) {
			findRelatedPoints();
			findRelatedDesPoints();
		}
		opcGrid = new InvRanInterfacePointCodeComponent(OPC,OPCS,opcPointCodes);
		dpcGrid = new InvRanInterfacePointCodeComponent(DPC,DPCS,dpcPointCodes);
		typeField = new ComboBox<InterfacesTypes>(TYPE);
		typeField.setItems(InterfacesTypes.getInterfacesTypesByPossibleNodeType(rlSourceNodeType));


		invElementBinder.forField(typeField).asRequired().bind(InvRanInterface::getType, InvRanInterface::setType);

		technologyField = new ComboBox<RanInterfaceTransmissionTechnology>(TECHNOLOGY);
		technologyField.setItems(UcmdbServices.getInstance().getVersionService().getTechnologyModel(typeField.getValue(), rlSourceNodeType));
		invElementBinder.forField(technologyField).bind(InvRanInterface::getTechnology,InvRanInterface::setTechnology);

		destinationNameField = new ComboBox<InvNode>(DESTINATION_NAME);


		destinationNameField.setEnabled(typeField.getValue()!=null);

		txbwField = new IntegerField(TXBW);
		invElementBinder.forField(txbwField).withValidator(
				new IntegerRangeValidator(UcmdbConstant.GREATER_OR_EQUALS_TO_ZERO, 0, Integer.MAX_VALUE))
		.bind(InvRanInterface::getTxbw,InvRanInterface::setTxbw);

		rxbwField = new IntegerField(RXBW);
		invElementBinder.forField(rxbwField).withValidator(
				new IntegerRangeValidator(UcmdbConstant.GREATER_OR_EQUALS_TO_ZERO, 0, Integer.MAX_VALUE))
		.bind(InvRanInterface::getRxbw,InvRanInterface::setRxbw);
		invRanInterfacePortSource = new InvRanInterfacePortComponent(SOURCE_PORT_PHYSICAL,SUB_INTERFACE,SOURCE_PORT_LOGICAL,SOURCE_PORT,SUB_INTERFACE,sourceParticipantId,sourceNetworkElement,technologyField.getValue(),invNodeSourceId,nodeType);
		invRanInterfacePortDestination = new InvRanInterfacePortComponent(DESTINATION_PORT_PHYSICAL,SUB_INTERFACE,DESTINATION_PORT_LOGICAL,DESTINATION_PORT,SUB_INTERFACE,destinationParticipantId,destinationNetworkElement,technologyField.getValue(),invNodeDestinationId,destinationNodeType);
		if(destinationNodeId==null) {
			invRanInterfacePortDestination.setEnabledPort(false);
		}
		FormLayout odPcsLayout = new FormLayout();
		odPcsLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		odPcsLayout.add(opcGrid,dpcGrid);
		elementPropertiesformLayout.add(nameField, typeField, technologyField);
		nameField.addFocusListener(listener->{
			error.setVisible(false);

		});
		technologyField.addFocusListener(listener->{
			technologyField.setInvalid(false);
			error.setVisible(false);

		});
		typeField.addFocusListener(listener->{

			error.setVisible(false);

		});
		destinationNameField.addFocusListener(listener->{

			error.setVisible(false);

		});
		elementPropertiesformLayout.add(error,3);
		elementPropertiesformLayout.add(destinationNameField, txbwField, rxbwField,odPcsLayout);
		elementPropertiesformLayout.add(odPcsLayout,3);
		typeField.addValueChangeListener(listener->{
			if(listener.getValue()!=null) {
				technologyField.setEnabled(true);
				destinationNameField.setItems(UcmdbServices.getInstance().getVersionService()
						.getConnectionMaps(listener.getValue(),rlSourceNodeType,getSelectedVersionId()).values().stream()
						.flatMap(List::stream)
						.collect(Collectors.toList()));
				destinationNameField.setEnabled(true);
				dpcGrid.setEnabled(false);
				dpcGrid.isGridEnabled(false);
			}else {
				destinationNameField.setEnabled(false);
				technologyField.setEnabled(false);
				destinationNameField.clear();
			}

			enableForm(true);
			technologyField.clear();
			ArrayList<RanInterfaceTransmissionTechnology> items = new ArrayList<RanInterfaceTransmissionTechnology>(Arrays.asList(
					UcmdbServices.getInstance().getVersionService()
					.getTechnologyModel(listener.getValue(), rlSourceNodeType)));
			technologyField.setItems(items);
			if(!items.isEmpty())
				technologyField.setValue(items.get(0));
			if(rlSourceNodeType == PossibleNodeType.eNodeB)
			{
				technologyField.setEnabled(false);
			}
			hideRxTx(listener.getValue());
			resetOpcDpcEditBtn();
		});
		technologyField.addValueChangeListener(listener->{
			if(listener.getValue() != null)
			{
				if(typeField.getValue() != null)
				{
					destinationNameField.setEnabled(true);
				}
				invRanInterfacePortSource.updateGrid();
				invRanInterfacePortDestination.updateGrid();
			}
			else
			{
				destinationNameField.clear();
			}
		});
		destinationNameField.setItemLabelGenerator(new ItemLabelGenerator<InvNode>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvNode item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		destinationNameField.addValueChangeListener(listener->{

			invRanInterfacePortDestination.setEnabledPort(listener.getValue()!=null);
			resetOpcDpcEditBtn();



		});
		elementPropertiesformLayout.add(invRanInterfacePortSource,3);
		elementPropertiesformLayout.add(errorGridSrc,3);
		elementPropertiesformLayout.add(invRanInterfacePortDestination,3);
		elementPropertiesformLayout.add(errorGridDes,3);

		if(editedElement.getId()!=null) {
			destinationNameField.setItems(
					UcmdbServices.getInstance().getVersionService().getConnectionMaps(editedElement.getType(), rlSourceNodeType, getSelectedVersionId())
					.values().stream()
					.flatMap(List::stream)
					.collect(Collectors.toList())  );
			disableTypeAndTechnology();
			hideRxTx(editedElement.getType());
		}else {
			destinationNameField.setItems(Collections.emptyList());
		}
		if (!sourceNetworkElement.getId().equals(editedElement.getNode1Id()))
			invElementBinder.forField(destinationNameField).bind(InvRanInterface::getSource,
					(el,val)->{

						destinationNodeType=val.getNodeType();
						findDesComboNetworkElement(val.getId());
						InvNode invNode= new InvNode();
						invNode.setId(destinationNetworkElement.getId());
						invNode.setNodeType(rlDestinationNodeType);
						invNode.setName(destinationNetworkElement.getNodeName());
						if(editedElement.getNode1Id()!=null && destinationNetworkElement !=null &&  editedElement.getNode1Id()!=destinationNetworkElement.getId()) {
							destinationParticipantId=null;
							editedElement.setParticipant1Id(null);
						}
						el.setSource(invNode);
						destinationNodeId=editedElement.getNode1Id();


						invRanInterfacePortDestination.refresh(destinationParticipantId,destinationNetworkElement,invNodeDestinationId,destinationNodeType);

					});
		else
			invElementBinder.forField(destinationNameField).bind(InvRanInterface::getDestination,
					(el,val)->{
						destinationNodeType=val.getNodeType();
						findDesComboNetworkElement(val.getId());
						InvNode invNode= new InvNode();
						invNode.setId(destinationNetworkElement.getId());
						invNode.setNodeType(rlDestinationNodeType);
						invNode.setName(destinationNetworkElement.getNodeName());
						if(editedElement.getNode2Id()!=null && destinationNetworkElement !=null && editedElement.getNode2Id()!=destinationNetworkElement.getId()) {
							destinationParticipantId=null;
							editedElement.setParticipant2Id(null);
						}
						el.setDestination(invNode);
						destinationNodeId=editedElement.getNode2Id();


						invRanInterfacePortDestination.refresh(destinationParticipantId,destinationNetworkElement,invNodeDestinationId,destinationNodeType);


					}
					);


		storeOriginalValues(elementPropertiesformLayout.getChildren());
		invRanInterfacePortSource.logicalPortCombo.addFocusListener(listener->{
			errorGridSrc.setVisible(false);
		});
		invRanInterfacePortDestination.logicalPortCombo.addFocusListener(listener->{
			errorGridDes.setVisible(false);
		});
		return elementDetailsLayout;
	}
	private void findRelatedPoints() {
		opcPointCodes = UcmdbServices.getInstance()
				.getPointCodeService()
				.findAnyMatching(QPointCode.pointCode.participant.eq(sourceParticipantId));
		//_updatePointCodePanel(opcPanel,opcPointCodes);


		if(destinationParticipantId!=null){
			dpcPointCodes = UcmdbServices.getInstance()
					.getPointCodeService()
					.findAnyMatching(QPointCode.pointCode.participant.eq(destinationParticipantId));
			//_updatePointCodePanel(dpcPanel,dpcPointCodes);
		}

	}
	private void findRelatedDesPoints() {
		if(destinationParticipantId!=null){
			dpcPointCodes = UcmdbServices.getInstance()
					.getPointCodeService()
					.findAnyMatching(QPointCode.pointCode.participant.eq(destinationParticipantId));
			//_updatePointCodePanel(dpcPanel,dpcPointCodes);
		}

	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}


	@Override
	protected PointElementType getPointElementType() {
 		return null;
	}

	@Override
	public CompletableFuture<Boolean> handleSaveAction() {


		if((technologyField.getValue() == null || technologyField.getValue().toString().isEmpty()) && !rlSourceNodeType.equals(PossibleNodeType.eNodeB))
		{
			technologyField.setInvalid(true);
			technologyField.setErrorMessage(TECHNOLOGY_REQUIRED);
			CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
			resultFuture.complete(false);
			return resultFuture;
		}else
			if(UcmdbServices.getInstance().getInvRanInterfaceService().ranLogicalInterfaceExist(editedElement.getId(),getSelectedVersionId(),editedElement.getName(),
					editedElement.getType(),editedElement.getTechnology(),sourceNodeId, destinationNodeId)) {
				error.setText(ERROR);
				error.setVisible(true);
				CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
				resultFuture.complete(false);
				return resultFuture;

			}
		Map<String, List<PointCode>> pointCodes = new HashMap<>();
		Map<String, List<InvRanInterfacePort>> physicalPorts= new HashMap<>();
		Map<String, List<InvRanInterfacePort>>  virtualPorts= new HashMap<>();
		List<PointCode> opcs_ = opcGrid.getGridItems();
		if(sourceParticipantId!=null) {
			opcs_.forEach(opc ->{
				opc.setParticipant(sourceParticipantId);
			});
		}
		pointCodes.put(sourceNetworkElement.getId(),opcs_ );
		List<PointCode> dpcs_ = dpcGrid.getGridItems();

		if(destinationNameField.getValue()!=null) {
			if(destinationParticipantId!=null) {
				dpcs_.forEach(dpc ->{
					dpc.setParticipant(destinationParticipantId);
				});
			}
			pointCodes.put(destinationNameField.getValue().getId(),dpcs_ );
		}
		editedElement.setPointCodes(pointCodes);
		HashMap<String,RanInterfaceParticipant> participants=new HashMap<>();

		if (sourceNetworkElement.getId().equals(this.editedElement.getNode1Id())) {
			//1 source et 2 destination
			RanInterfaceParticipant participantA = new RanInterfaceParticipant();
			participantA.setId(editedElement.getParticipant1Id());
			participantA.setInstanceId(editedElement.getNode1Id());
			participantA.setInterfaceRef(editedElement.getId());
			participantA.setNodeType(PossibleNodeType.valueOfType(editedElement.getNode1Type()));
			participants.put("source",participantA);
			if(editedElement.getNode2Id()!=null) {
				RanInterfaceParticipant participantB = new RanInterfaceParticipant();
				participantB.setId(editedElement.getParticipant2Id());
				participantB.setInstanceId(editedElement.getNode2Id());
				participantB.setInterfaceRef(editedElement.getId());
				participantB.setNodeType(PossibleNodeType.valueOfType(editedElement.getNode2Type()));
				participants.put("destination",participantB);

			}

		}else {
			//1 destination et 2 source
			RanInterfaceParticipant participantA = new RanInterfaceParticipant();
			participantA.setId(editedElement.getParticipant2Id());
			participantA.setInstanceId(editedElement.getNode2Id());
			participantA.setInterfaceRef(editedElement.getId());
			participantA.setNodeType(PossibleNodeType.valueOfType(editedElement.getNode2Type()));
			participants.put("source",participantA);
			if(editedElement.getNode1Id()!=null) {
				RanInterfaceParticipant participantB = new RanInterfaceParticipant();
				participantB.setId(editedElement.getParticipant1Id());
				participantB.setInstanceId(editedElement.getNode1Id());
				participantB.setInterfaceRef(editedElement.getId());
				participantB.setNodeType(PossibleNodeType.valueOfType(editedElement.getNode1Type()));
				participants.put("destination",participantB);

			}

		}

		editedElement.setParticipants(participants);
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {
			physicalPorts.put(invNodeSourceId,invRanInterfacePortSource.getPhysicalPort());

		}else {
			physicalPorts.put(sourceNetworkElement.getId(),invRanInterfacePortSource.getPhysicalPort());

		}
		if(destinationNameField.getValue()!=null) {
			if (PossibleNodeType.SRanController.equals(destinationNodeType) || PossibleNodeType.RanBs.equals(destinationNodeType))  {
				physicalPorts.put(invNodeDestinationId,invRanInterfacePortDestination.getPhysicalPort());
			}else {
				physicalPorts.put(destinationNameField.getValue().getId(),invRanInterfacePortDestination.getPhysicalPort());
			}
		}
		editedElement.setPhysicalPorts(physicalPorts);
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {
			virtualPorts.put(invNodeSourceId,invRanInterfacePortSource.getVirtualPort());
		}else {
			virtualPorts.put(sourceNetworkElement.getId(),invRanInterfacePortSource.getVirtualPort());
		}
		if(destinationNameField.getValue()!=null) {
			if (PossibleNodeType.SRanController.equals(destinationNodeType) || PossibleNodeType.RanBs.equals(destinationNodeType))  {
				virtualPorts.put(invNodeDestinationId,invRanInterfacePortDestination.getVirtualPort());
			}else {
				virtualPorts.put(destinationNameField.getValue().getId(),invRanInterfacePortDestination.getVirtualPort());
			}
		}

		editedElement.setVirtualPorts(virtualPorts);

		try
		{
			for (InvRanInterfacePort port : invRanInterfacePortSource.getVirtualPort())
			{
				validateIP(port.getIp(), port.getSubnet(),  port.isVirtual());
			}


		}
		catch(Exception e)
		{
			errorGridSrc.setText(IP_NOT_NULL+" "+e.getMessage());
			CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
			resultFuture.complete(false);
			return resultFuture;
		}
		try
		{
			for (InvRanInterfacePort port : invRanInterfacePortDestination.getVirtualPort())
			{
				validateIP(port.getIp(), port.getSubnet(), port.isVirtual());
			}

		}
		catch(Exception e)
		{
			errorGridDes.setText(IP_NOT_NULL+" "+e.getMessage());
			CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
			resultFuture.complete(false);
			return resultFuture;
		}



		return super.handleSaveAction();
	}
	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getInvRanInterfaceService().saveInvRanInterface(this.editedElement, getSelectedVersionId(),false);

		this.forcePageLeaving = true;
		String url=UcmdbServices.getInstance().getVersionService().getElementPrefixUrl(nodeType);
		Map<String, List<String>> parameters = new HashMap<>();
		parameters.put(AppConst.ELEMENT_ID, Arrays.asList(neObjectId));      
		parameters.put(AppConst.INTERFACE_NAME, Arrays.asList(editedElement.getName())); 
		QueryParameters param = new QueryParameters(parameters);

		UcmdbUIUtils.navigate(url + AppRouteConstant.RAN_INTERFACE_GENERAL, param);

	}

	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return false;
	}

	private void hideRxTx(InterfacesTypes interfaceType) {
		if(isRxTxHidden(interfaceType))
		{
			txbwField.setVisible(false);
			rxbwField.setVisible(false);
			txbwField.clear();
			rxbwField.clear();
		}
		else
		{
			txbwField.setVisible(true);
			rxbwField.setVisible(true);
		}
	}
	private boolean isRxTxHidden(InterfacesTypes interfaceType) {
		if(interfaceType == InterfacesTypes.IUCSC)
			return true;
		switch (nodeType)
		{
		case MGW:
			return interfaceType == InterfacesTypes.MC || interfaceType == InterfacesTypes.IUCSC || interfaceType == InterfacesTypes.AC;
		case SGSN:
			return interfaceType == InterfacesTypes.GS || interfaceType == InterfacesTypes.S3 || interfaceType == InterfacesTypes.GRS6D;
		case BSC:
			return interfaceType == InterfacesTypes.AC;
		case GGSN:
			return interfaceType == InterfacesTypes.GC;
		case SGW:
			return interfaceType == InterfacesTypes.S11;
		case HLR:
			return true;
		case HSS:
			return true;
		default:
			break;
		}

		return false;
	}
	private void resetOpcDpcEditBtn(){
		if(typeField.getValue() != null)
		{
			if(typeField.getValue().isPointCodeType()){
				opcGrid.isGridEnabled(true);
				opcGrid.setEnabled(true);
				dpcGrid.isGridEnabled(destinationNameField.getValue()!=null);
				dpcGrid.setEnabled(destinationNameField.getValue()!=null);
			}else{
				opcGrid.isGridEnabled(false);
				opcGrid.setEnabled(false);
				dpcGrid.isGridEnabled(false);
				dpcGrid.setEnabled(false);
			}
		}
	}
	private void disableTypeAndTechnology() {
		typeField.setEnabled(false);
		technologyField.setEnabled(false);

	}
	private void enableForm(boolean enable) {
		nameField.setEnabled(enable);
		typeField.setEnabled(enable);
		technologyField.setEnabled((enable && typeField.getValue() != null && nodeType != PossibleNodeType.eNodeB));
		destinationNameField.setEnabled((enable && typeField.getValue() != null));
		txbwField.setEnabled(enable);
		rxbwField.setEnabled(enable);
		//addSrcBtn.setEnabled(enable);
		//addDestBtn.setEnabled(enable && isDestinationSelected());
		//deleteDestBtn.setEnabled(enable && isDestinationSelected());
		//destPortsTable.setEnabled(enable && isDestinationSelected());
		//deleteSrcBtn.setEnabled(enable);
		//srcPortsTable.setEnabled(enable);
		//btnAddVirtualSource.setEnabled(enable);
		//btnAddVirtualDestination.setEnabled(enable && isDestinationSelected());
		resetOpcDpcEditBtn();
	}
	@Override
	protected InvRanInterface loadElement(String invRanInterfaceName) {
		rlSourceNodeType=nodeType;
		editedNetworkElement = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, neObjectId, UcmdbConstantUtils.getSelectedVersionId());
		if(editedNetworkElement==null)
			UcmdbUIUtils.navigate(InventoryHomeView.class);
		sourceNetworkElement=null;invNodeSourceId=null;destinationNetworkElement=null;invNodeDestinationId=null;
		if (PossibleNodeType.SRanController.equals(nodeType) || PossibleNodeType.RanBs.equals(nodeType))  {

			InvNode invNode = findSourceNetworkElement(editedNetworkElement.getId());

			if(invNode!=null) {
				invNodeSourceId=editedNetworkElement.getId();
				sourceNetworkElement =UcmdbServices.getInstance().getInvNetworkElementService().loadById(invNode.getId());
			}
		}else {
			sourceNetworkElement = UcmdbServices.getInstance().getInvNetworkElementService().loadById(editedNetworkElement.getId());
		}

		if (invRanInterfaceName != null && !"".equals(invRanInterfaceName)) {
			editedElement =UcmdbServices.getInstance().getInvRanInterfaceService()
					.findByNameAndVersionId(invRanInterfaceName, getSelectedVersionId());
			this.isEditView = true;
		} else {
			this.editedElement = new InvRanInterface();
			this.editedElement.setNode1Id(sourceNetworkElement.getId());
			this.editedElement.setNode1Name(sourceNetworkElement.getNodeName());
			this.editedElement.setNode1Type(rlSourceNodeType.toString());
			this.isEditView = false;
			this.editedElement.setVersionId(getSelectedVersionId());
		}

		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	private void validateIP(String ipAddr, String mask, boolean isVirtual) throws Exception {
		boolean hasEmptyIp = false, hasEmptyMask = false;
		if(ipAddr == null || ipAddr.trim().isEmpty())
			hasEmptyIp = true;
		if(mask == null || mask.trim().isEmpty())
			hasEmptyMask = true;
		if(hasEmptyIp != hasEmptyMask)
		{
			throw new UcmdbException("");
		}

		IPAddressValidation.validateIpAndMask(ipAddr, mask, isVirtual);
	}
	public InvNode findSourceNetworkElement(String elementId){
		if (PossibleNodeType.SRanController.equals(nodeType)) {
			InvBsc role2G = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(elementId,getSelectedVersionId());
			if (role2G != null) {
				rlSourceNodeType=PossibleNodeType.BSC;
				return role2G;
			}
			InvRnc role3G = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(elementId,getSelectedVersionId());
			if (role3G != null) {
				rlSourceNodeType=PossibleNodeType.RNC;
				return role3G;
			}

		}
		if (PossibleNodeType.RanBs.equals(nodeType)) {
			InvBts role2G = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(elementId,
					getSelectedVersionId());
			if (role2G != null) {
				rlSourceNodeType=PossibleNodeType.BTS;
				return role2G;
			}
			InvNodeB role3G = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(elementId,
					getSelectedVersionId());
			if (role3G != null) {
				rlSourceNodeType=PossibleNodeType.NodeB;
				return role3G;
			}
			InvENodeB role4G = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(elementId,getSelectedVersionId());
			if (role4G != null) {
				rlSourceNodeType=PossibleNodeType.eNodeB;
				return role4G;
			}

		}
		return null;
	}
	public void updateDestinationNetworkElement(String elementId){
		destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(elementId);

		destinationNodeType=rlDestinationNodeType;invNodeDestinationId=null;
		switch(destinationNetworkElement.getNodeType()) {
		case Role2GController:
			InvBsc bsc = UcmdbServices.getInstance().getInvBscService().loadById(elementId);
			if (bsc != null && bsc.getRoleContainer()!=null) {
				destinationNodeType=PossibleNodeType.SRanController;
				rlDestinationNodeType=PossibleNodeType.BSC;
				invNodeDestinationId=bsc.getRoleContainer();

			}
			break;
		case Role3GController:
			InvRnc rnc = UcmdbServices.getInstance().getInvRncService().loadById(elementId);
			if (rnc != null && rnc.getRoleContainer()!=null) {
				destinationNodeType=PossibleNodeType.SRanController;
				rlDestinationNodeType=PossibleNodeType.RNC;
				invNodeDestinationId= rnc.getRoleContainer();

			}
			break;
		case Role2G:
			InvBts bts = UcmdbServices.getInstance().getInvBtsService().loadById(elementId);
			if (bts != null && bts.getRoleContainer()!=null) {
				destinationNodeType=PossibleNodeType.RanBs;
				rlDestinationNodeType=PossibleNodeType.BTS;
				invNodeDestinationId=bts.getRoleContainer();

			}
			break;
		case Role3G:
			InvNodeB nodeb = UcmdbServices.getInstance().getInvNodeBService().loadById(elementId);
			if (nodeb != null && nodeb.getRoleContainer()!=null) {
				destinationNodeType=PossibleNodeType.RanBs;
				rlDestinationNodeType=PossibleNodeType.NodeB;
				invNodeDestinationId=nodeb.getRoleContainer();

			}
			break;
		case Role4G:
			InvENodeB enodeb = UcmdbServices.getInstance().getInvENodeBService().loadById(elementId);
			if (enodeb != null && enodeb.getRoleContainer()!=null) {
				destinationNodeType=PossibleNodeType.RanBs;
				rlDestinationNodeType=PossibleNodeType.eNodeB;
				invNodeDestinationId =enodeb.getRoleContainer();


			}
			break;
		default:
			break;

		}
	}
	public void findDesComboNetworkElement(String elementId){
		destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(elementId);
		rlDestinationNodeType=destinationNodeType;
		if (PossibleNodeType.SRanController.equals(destinationNodeType)) {
			invNodeDestinationId=elementId;
			InvBsc role2G = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(elementId,getSelectedVersionId());
			if (role2G != null) {
				rlDestinationNodeType=PossibleNodeType.BSC;
				destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(role2G.getId());
			}
			InvRnc role3G = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(elementId,getSelectedVersionId());
			if (role3G != null) {
				rlDestinationNodeType=PossibleNodeType.RNC;
				destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(role3G.getId());
			}

		}
		if (PossibleNodeType.RanBs.equals(destinationNodeType)) {
			invNodeDestinationId=elementId;
			InvBts role2G = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(elementId,
					getSelectedVersionId());
			if (role2G != null) {
				rlDestinationNodeType=PossibleNodeType.BTS;
				destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(role2G.getId());
			}
			InvNodeB role3G = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(elementId,
					getSelectedVersionId());
			if (role3G != null) {
				rlDestinationNodeType=PossibleNodeType.NodeB;
				destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(role3G.getId());
			}
			InvENodeB role4G = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(elementId,getSelectedVersionId());
			if (role4G != null) {
				rlDestinationNodeType=PossibleNodeType.eNodeB;
				destinationNetworkElement=UcmdbServices.getInstance().getInvNetworkElementService().loadById(role4G.getId());
			}

		}
	}
}
