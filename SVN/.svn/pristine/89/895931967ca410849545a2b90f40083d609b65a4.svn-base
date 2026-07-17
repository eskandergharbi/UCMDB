package com.nettom.ace.ucmdb.ui.views;
 
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.dto.ConfigurationDTO;
import com.nettom.ace.ucmdb.domain.dto.PortFlowDirectionDTO;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.PathMw;
import com.nettom.ace.ucmdb.domain.model.QNepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.QPathMw;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.ParentProcess;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QTranceiver;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Tranceiver;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.DataProvider; 

public class TransmissionLinkEditComponent extends AbstractAceElementEditComponent<InvTransmissionLink> {

	private static final long serialVersionUID = 1L;
	private TextField objectId;
	private TextField linkName;
	private TextField linkId;
	private RadioButtonGroup<String> radioLinkProperties;
	private TextField requester;
	private NumberField routingMetric;
	private NumberField congestionThres;
	private NumberField capacity;
	private NumberField maxCapacityE1;
	private ComboBox<InvTransmissionLinkType> linkTypesCombo;
    private  ComboBox<InvSite> site1Combo;
    private  ComboBox<InvSite> site2Combo;
	private ComboBox<InvNetworkElement> node1;
	private Span nodes;
	private ComboBox<InvNetworkElement> node2;
	private Span nodes_boards;
	private ComboBox<InvBoard> board1;
	private ComboBox<InvBoard> board2;
	private Span nodes_board_interfaces;
	private ComboBox<InvNodeInterface> interface1;
	private ComboBox<InvNodeInterface> interface2;
	private Span nodeBoardProtectionInterfaces;
	private TextField protection1;
	private TextField protection2;
	private ComboBox<PortFlowDirection> directionCombo;
	/*private TextField ipProposal1;
	private TextField ipProposal2;*/
	private DatePicker linkDate;
	private Span xpicBoard ;
	private TextField xpic1;
	private TextField xpic2;
	private TextField configuration;
	private Checkbox enabledRlag;
	private HashMap<String, String> nameToValue;
	protected boolean isInternalLink = false;
	protected boolean isConfigurable = true;
	protected InvSite fromSite;
	protected InvSite toSite;
	protected String existingNode1ID, existingNode2ID, existingBoard1ID, existingBoard2ID;
	protected Integer existingInterface1Index, existingInterface2Index;
	private static final String LINK_ID = getTranslation("ucmdb.view.transmission.link.linkId");
	private static final String LINK_NAME = getTranslation("ucmdb.view.transmission.link.linkName");
	private static final String CHOOSE_LINK_PROPERTIES = getTranslation(
			"ucmdb.view.transmission.link.chooseLinkProperties");
	private static final String NON_LEASED_LINE = getTranslation("ucmdb.view.transmission.link.nonLeasedLine");
	private static final String LEASED_LINE = getTranslation("ucmdb.view.transmission.link.LeasedLine");
	private static final String REQUESTER = getTranslation("ucmdb.view.transmission.link.requester");
	private static final String ROUTING_METRIC = getTranslation("ucmdb.view.transmission.link.routingMetric");
	private static final String CONGESTION_THRES = getTranslation("ucmdb.view.transmission.link.congestionThres");
	private static final String NODES = getTranslation("ucmdb.view.transmission.link.nodes");
	private static final String NODE_BOARDS = getTranslation("ucmdb.view.transmission.link.nodeBoards");
	private static final String BOARD_INTERFACES = getTranslation("ucmdb.view.transmission.link.boardInterfaces");
	private static final String BOARD_PROTECTION = getTranslation("ucmdb.view.transmission.link.boardProtection");
	private static final String BOARD_XPIC = getTranslation("ucmdb.view.transmission.link.boardXPIC");
	private static final String NB_STRANDS = getTranslation("ucmdb.view.transmission.link.nbStrands");
	//private static final String PROPOSED_IPS = getTranslation("ucmdb.view.transmission.link.proposedIps");
	private static final String CAPACITY = getTranslation("ucmdb.view.transmission.link.capacity");
	private static final String LINK_TYPE = getTranslation("ucmdb.view.transmission.link.linkType");
	private static final String DATE = getTranslation("ucmdb.view.transmission.link.date");
	private static final String CONFIGURATION = getTranslation("ucmdb.view.transmission.link.configuration");
	private static final String ENABLED_RLAG = getTranslation("ucmdb.view.transmission.link.enabled_rlag");
	private static final String CAPACITY_MBPS = getTranslation("ucmdb.view.transmission.link.capacityMbps");
	private static final String CAPACITY_E1 = getTranslation("ucmdb.view.transmission.link.capacityE1");
	private static final String CAPACITY_MAX_E1 = getTranslation("ucmdb.view.transmission.link.maxE1CapacityText");
	private static final String ERROR_MSG = getTranslation("ucmdb.transmissionLink.selectLinkProperties");
	private static final String ERROR_NODE_DIFF=getTranslation("ucmdb.transmissionLink.node1AndNode2ShouldBeDifferent");
	private static final String BOARD_ERROR_MSG=getTranslation("ucmdb.transmissionLink.xpicBoardsShouldBeUsedOnTwoNodes");
	private static final String ERROR_MULTI_MODE=getTranslation("ucmdb.transmissionLink.multimode");
	private static final String INTERFACES_MODE= getTranslation("ucmdb.transmissionLink.interfaces.mode");
	private static final String CAPACITY_RULE= getTranslation("ucmdb.transmissionLink.capacityparameter.paramMustBeGreaterorEqual");
	private static final String PORT_HOMOGENEITY= getTranslation("ucmdb.transmissionLink.port.homogeneity");

	protected LinkConfigurationStatus panelStatus = LinkConfigurationStatus.Default;
	protected enum LinkConfigurationStatus {

		PhysicalCfgPanel, RoutePanel, InterfacePanel, Default;
	}

	public TransmissionLinkEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvTransmissionLinkService(), elementId, PossibleNodeType.trlink,
				mapBuilder,InvTransmissionLink.class, queryParameters);
				initMap();
	}




	@Override
	protected VerticalLayout getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		capacity = new NumberField(CAPACITY);

		maxCapacityE1 = new NumberField(CAPACITY_MAX_E1);

		enabledRlag = new Checkbox(ENABLED_RLAG);

		capacity.setVisible(false);
		maxCapacityE1.setVisible(false);
		enabledRlag.setVisible(false);
		objectId = new TextField(LINK_ID);
		linkName = new TextField(LINK_NAME);
		linkId = new TextField("id");
		linkId.setVisible(false);
		elementPropertiesformLayout.add(linkId);
		interface1 = new ComboBox<InvNodeInterface>();

		interface2 = new ComboBox<InvNodeInterface>();
		xpic1 = new TextField();

		xpic2 = new TextField();

		protection1 = new TextField();

		protection2 = new TextField();

		configuration = new TextField(CONFIGURATION);
		configuration.setEnabled(false);
		configuration.addValueChangeListener(listener -> {
			//TODO change with navigation fillGrid();
		});
		configuration.setValue(UcmdbServices.getInstance().getInvTransmissionLinkService()
				.getLinkConfiguration(getSelectedVersionId(), linkId.getValue()));
		
		invElementBinder.forField(linkId).bind(InvTransmissionLink::getId, (invTransmissionLink, value) -> {
			if (!"".equals(value.trim()))
				invTransmissionLink.setId(value.trim());

		});

		invElementBinder.forField(linkName).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServices.getInstance().getSiteService().validateName(linkId.getValue(), value,
						getSelectedVersionId());
				return ValidationResult.ok();
			} catch (UcmdbException ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvTransmissionLink::getName, InvTransmissionLink::setName);
		invElementBinder.forField(objectId).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServices.getInstance().getSiteService().validateObjectId(linkId.getValue(), value,
						getSelectedVersionId());
				return ValidationResult.ok();
			} catch (UcmdbException ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvTransmissionLink::getObjectId, InvTransmissionLink::setObjectId);
		linkTypesCombo = new ComboBox<InvTransmissionLinkType>();
		
		radioLinkProperties = new RadioButtonGroup<>();
		radioLinkProperties.setLabel(CHOOSE_LINK_PROPERTIES);
		radioLinkProperties.setItems(NON_LEASED_LINE, LEASED_LINE);
		radioLinkProperties.addValueChangeListener(lst->{
			if(lst.getValue().equals(NON_LEASED_LINE))
				editedElement.setTypeDtype("NonLeasedLineLink");
			else
				editedElement.setTypeDtype("LeasedLineOfferedCapacity");
			fillLinkTypes(editedElement.getTypeDtype(),radioLinkProperties.getValue(),editedElement.getType(),isConfigurable);
		});
		nameToValue = new HashMap<String, String>();
		nameToValue.put(LEASED_LINE, "LeasedLineOfferedCapacity");
		nameToValue.put(NON_LEASED_LINE, "NonLeasedLineLink");
		invElementBinder.forField(radioLinkProperties).asRequired().bind(InvTransmissionLink::getTypeDtype, InvTransmissionLink::setTypeDtype);

		requester = new TextField(REQUESTER);
		invElementBinder.forField(requester).bind(InvTransmissionLink::getRequester, InvTransmissionLink::setRequester);
		routingMetric = new NumberField(ROUTING_METRIC);
		invElementBinder.forField(routingMetric).bind((invTrLink) -> {
			if (invTrLink.getRoutingMetric() != null)
				return invTrLink.getRoutingMetric().doubleValue();
			return null;
		}, (invTrLink, value) -> {
			invTrLink.setRoutingMetric(value.floatValue());
		});
		congestionThres = new NumberField(CONGESTION_THRES);
		invElementBinder.forField(congestionThres).asRequired().bind((invTrLink) -> {
			if (invTrLink.getCongestionThreshold() != null)
				return invTrLink.getCongestionThreshold().doubleValue();
			return null;
		}, (invTrLink, value) -> {
			invTrLink.setCongestionThreshold(value.floatValue());
		});
		
		invElementBinder.forField(capacity).withValidator((value, context) -> {
			if (value != null && (value < 0))
				return ValidationResult.error(CAPACITY_RULE);
			else
				return ValidationResult.ok();
		}).bind((trLink) -> {

			if (trLink.getCapacity() != null)
				return trLink.getCapacity().doubleValue();
			return (double) 1;
		}, (trLink, value) -> {
			if (value != null)
				trLink.setCapacity(value.floatValue());
		});
		invElementBinder.forField(maxCapacityE1).withValidator((value, context) -> {
			if (value != null && (value < 0))
				return ValidationResult.error(CAPACITY_RULE);
			else
				return ValidationResult.ok();
		}).bind((trLink) -> {

			if (trLink.getMaxE1Capacity() != null)
				return trLink.getMaxE1Capacity().doubleValue();
			return (double) 1;
		}, (trLink, value) -> {
			if (value != null)
				trLink.setMaxE1Capacity(value.longValue());
		});
		directionCombo = new ComboBox<PortFlowDirection>(NB_STRANDS);
		directionCombo.setItems(PortFlowDirection.values());

		linkTypesCombo.setLabel(LINK_TYPE);

		linkTypesCombo.addValueChangeListener(listener -> {
			
			
			if (listener.getValue() != null 
			        && listener.getValue().getTransmissionTechnology() != null) {

			    UserTypes.TransmissionTechnology tech =
			            listener.getValue().getTransmissionTechnology();

			    switch (tech) {

			        case PDH:
			            capacity.setLabel(CAPACITY_E1);
			           capacity.setValue((double) (listener.getValue().getMaxE1Capacity()
			                    / listener.getValue().getTransmissionMode().getE1Number()));
			            break;

			        case SDH:
			        	capacity.setLabel(capacity.getLabel() + " ("
								+ listener.getValue().getTransmissionMode().toString() + ")");
			            break;

			        case HYBRID:
			            capacity.setLabel(CAPACITY_MBPS);
			            maxCapacityE1.setVisible(true);
			            maxCapacityE1.setValue(
			                    (double) listener.getValue().getMaxE1Capacity());
			            break;

			        default:
			            if (tech.hasEthernetRole()) {
			                capacity.setLabel(CAPACITY_MBPS);
			            }
			            maxCapacityE1.setVisible(false);
			            break;
			    }

			    capacity.setVisible(true);
			    capacity.setValue(editedElement.getCapacity().doubleValue());

			    // MW → RLAG
			    enabledRlag.setVisible(listener.getValue().getMediumType() == LinkType.MW);

			    // DWDM → disable fields
			    boolean enabled = !listener.getValue().isDWDMLink();
			    capacity.setEnabled(enabled);
			    maxCapacityE1.setEnabled(enabled);

				routingMetric.setValue((double)UcmdbServices.getInstance().getInvTransmissionLinkService()
						.getTrLinkMetric(editedElement.getId(), listener.getValue().getId(), getSelectedVersionId()));

			}

			if(interface1.getValue()!=null && interface2.getValue()!=null)
			{
			directionCombo.setValue(PortFlowDirection.TWO_Strands);
			directionCombo.setEnabled(false);
			
			PortFlowDirectionDTO portFlowDirectionDto=UcmdbServices.getInstance()
			.getInvTransmissionLinkService()
			.checkStrandsStatus(linkTypesCombo.getValue(),interface1.getValue(),interface2.getValue(),editedElement.getId(), getSelectedVersionId());
			if(portFlowDirectionDto.getDirection1() == PortFlowDirection.TWO_Strands && portFlowDirectionDto.getDirection2() == PortFlowDirection.TWO_Strands)
				directionCombo.setEnabled(true);
			else
				directionCombo.setValue(PortFlowDirection.ONE_Strand);
			}
		});
		invElementBinder.forField(linkTypesCombo).asRequired().bind(InvTransmissionLink::getInvTransmissionLinkType,
				InvTransmissionLink::setInvTransmissionLinkType);
		site1Combo =new ComboBox<InvSite>();
		site1Combo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightInvSites(getSelectedVersionId()));
		site1Combo.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		invElementBinder.forField(site1Combo).asRequired().bind(InvTransmissionLink::getLightFromSite
				,InvTransmissionLink::setLightFromSite);
		
		site2Combo =new ComboBox<InvSite>();
		site2Combo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightInvSites(getSelectedVersionId()));
		site2Combo.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		invElementBinder.forField(site2Combo).asRequired().bind(InvTransmissionLink::getLightToSite
				,InvTransmissionLink::setLightToSite);
		
         
		nodes = new Span(NODES);
		node1 = new ComboBox<InvNetworkElement>();
		node1DataProvider(editedElement.getFromSiteId(),getSelectedVersionId());
		node1.setItemLabelGenerator(new ItemLabelGenerator<InvNetworkElement>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvNetworkElement item) {
				if (item != null && item.getNodeName() != null && item.getNodeType() != null)
					return item.getNodeType() + " : " + item.getNodeName();

				return "";
			}
		});
		invElementBinder.forField(node1).asRequired().bind(InvTransmissionLink::getNodeFrom, InvTransmissionLink::setNodeFrom);
		node2 = new ComboBox<InvNetworkElement>();
		node2DataProvider(editedElement.getToSiteId(),getSelectedVersionId());
		node2.setItemLabelGenerator(new ItemLabelGenerator<InvNetworkElement>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvNetworkElement item) {
				if (item != null && item.getNodeName() != null && item.getNodeType() != null)
					return item.getNodeType() + " : " + item.getNodeName();

				return "";
			}
		});

		invElementBinder.forField(node2).asRequired().bind(InvTransmissionLink::getNodeTo, InvTransmissionLink::setNodeTo);

		nodes_boards = new Span(NODE_BOARDS);
		board1 = new ComboBox<InvBoard>();
		board1DataProvider(editedElement.getNode1Id(),getSelectedVersionId());
		board1.setItemLabelGenerator(new ItemLabelGenerator<InvBoard>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvBoard item) {
				if (item != null && item.getBoardCaption() != null)
					return item.getBoardCaption();

				return "";
			}
		});
		invElementBinder.forField(board1).bind(InvTransmissionLink::getNodeBoardFrom,
				InvTransmissionLink::setNodeBoardFrom);
		board2 = new ComboBox<InvBoard>();
		board2DataProvider(editedElement.getNode2Id(),getSelectedVersionId());
		board2.setItemLabelGenerator(new ItemLabelGenerator<InvBoard>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvBoard item) {
				if (item != null && item.getBoardCaption() != null)
					return item.getBoardCaption();

				return "";
			}
		});

		invElementBinder.forField(board2).bind(InvTransmissionLink::getNodeBoardTo,
				InvTransmissionLink::setNodeBoardTo);
		site1Combo.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				node1DataProvider(listener.getValue().getId(),getSelectedVersionId());
				node1.clear();
				
			}
		});
		site2Combo.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				node2DataProvider(listener.getValue().getId(),getSelectedVersionId());
				 node2.clear();
				
			}
		});
		node1.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				board1DataProvider(listener.getValue().getId(),getSelectedVersionId());
				
				board1.clear();
				interface1.clear();
			}
		});
		node2.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				board2DataProvider(listener.getValue().getId(),getSelectedVersionId());
				
				board2.clear();
				interface2.clear();
			}
		});
		  nodes_board_interfaces = new Span(BOARD_INTERFACES);
		  interface1DataProvider(editedElement.getBoard1Id(), editedElement.getNode1Id(), getSelectedVersionId());
	 	interface1.setItemLabelGenerator(new ItemLabelGenerator<InvNodeInterface>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvNodeInterface item) {
				if (item != null && item.getInterfaceName() != null)
					return item.getInterfaceName();

				return "";
			}
		});
		invElementBinder.forField(interface1).asRequired().bind(InvTransmissionLink::getInvNodeInterfaceFrom,
				InvTransmissionLink::setInvNodeInterfaceFrom);
		xpic1.setEnabled(false);
		xpic2.setEnabled(false);
		interface2DataProvider( editedElement.getBoard2Id(), editedElement.getNode2Id(),getSelectedVersionId());
		 
		interface2.setItemLabelGenerator(new ItemLabelGenerator<InvNodeInterface>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvNodeInterface item) {
				if (item != null && item.getInterfaceName() != null)
					return item.getInterfaceName();

				return "";
			}
		});

		invElementBinder.forField(interface2).asRequired().bind(InvTransmissionLink::getInvNodeInterfaceTo,
				InvTransmissionLink::setInvNodeInterfaceTo);
		board1.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {

				interface1DataProvider(listener.getValue().getId(),editedElement.getNode1Id(),getSelectedVersionId());

				if (listener.getValue().getXpicBoardId() != null) {
					InvBoard xpicBoard = UcmdbServices.getInstance().getInvBoardService()
							.loadById(listener.getValue().getXpicBoardId());
					if (xpicBoard != null)
						xpic1.setValue(xpicBoard.getBoardCaption());
				}
			}
		});
		board2.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				interface2DataProvider(listener.getValue().getId(), editedElement.getNode2Id(),getSelectedVersionId());
				 
				if (listener.getValue().getXpicBoardId() != null) {
					InvBoard xpicBoard = UcmdbServices.getInstance().getInvBoardService()
							.loadById(listener.getValue().getXpicBoardId());
					if (xpicBoard != null)
						xpic2.setValue(xpicBoard.getBoardCaption());
				}
			}
		});
		/*Span ipProposals = new Span(PROPOSED_IPS);
		ipProposal1 = new TextField();
		ipProposal1.setEnabled(false);
		ipProposal2 = new TextField();
		ipProposal2.setEnabled(false);*/
		if(!isInternalLink)
		{
			invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvTransmissionLink::getInvNetStatus,
					InvTransmissionLink::setInvNetStatus);
			invElementBinder.forField(netStatusComponent.getProvisionnedDate())
			.withConverter(new LocalDateToLocalDateTimeConverter())
			.bind(InvTransmissionLink::getProvisionedDate, InvTransmissionLink::setProvisionedDate);

		}
		  nodeBoardProtectionInterfaces = new Span(BOARD_PROTECTION);
		protection1.setEnabled(false);
		interface1.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {

				String boardCaption = UcmdbServices.getInstance().getInvBoardService()
						.findByVersionIdAndNodeIdAndNodeIndex(getSelectedVersionId(), listener.getValue().getNodeId(),
								listener.getValue().getNodeIndex());
				if (boardCaption != null)
					protection1.setValue(boardCaption);
/*
				if (protection1.getValue() != null)
					protection1.clear();
				if (protection2.getValue() != null)
					protection2.clear();
			*/
				ConfigurationDTO configurationDTO = UcmdbServiceProvider.getInstance().getInvTransmissionLinkService()
				.setConfiguration(protection1.getValue() != null,protection2.getValue() != null
				,xpic1.getValue() != null && xpic2.getValue() != null,interface1.getValue(),interface2.getValue(),getSelectedVersionId());
				if(configurationDTO.getProtection1()!=null)
				protection1.setValue(configurationDTO.getProtection1());
				if(configurationDTO.getProtection2()!=null)
				protection2.setValue(configurationDTO.getProtection2());
				if(configurationDTO.getConfiguration()!=null)
				configuration.setValue(configurationDTO.getConfiguration());
			/**/
			}
			
		});
		protection2.setEnabled(false);
		interface2.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {

				String boardCaption = UcmdbServices.getInstance().getInvBoardService()
						.findByVersionIdAndNodeIdAndNodeIndex(getSelectedVersionId(), listener.getValue().getNodeId(),
								listener.getValue().getNodeIndex());
				if (boardCaption != null)
					protection2.setValue(boardCaption);
				
				ConfigurationDTO configurationDTO = UcmdbServiceProvider.getInstance().getInvTransmissionLinkService()
				.setConfiguration(protection1.getValue() != null,protection2.getValue() != null
				,xpic1.getValue() != null && xpic2.getValue() != null,interface1.getValue(),interface2.getValue(),getSelectedVersionId());
				if(configurationDTO.getProtection1()!=null)
				protection1.setValue(configurationDTO.getProtection1());
				if(configurationDTO.getProtection2()!=null)
				protection2.setValue(configurationDTO.getProtection2());
				if(configurationDTO.getConfiguration()!=null)
				configuration.setValue(configurationDTO.getConfiguration());
			/**/
			}
			 
		});
		  xpicBoard = new Span(BOARD_XPIC);

		invElementBinder.forField(directionCombo).bind(InvTransmissionLink::getDirection,
				InvTransmissionLink::setDirection);
		elementPropertiesformLayout.add(radioLinkProperties, 3);
		linkDate = new DatePicker(DATE);
		invElementBinder.forField(linkDate).withConverter(new LocalDateToLocalDateTimeConverter())
		.bind(InvTransmissionLink::getLinkDate, InvTransmissionLink::setLinkDate);
		enabledRlag.setVisible(false);
		enabledRlag.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				ConfigurationDTO configurationDTO = UcmdbServiceProvider.getInstance().getInvTransmissionLinkService()
						.setConfiguration(protection1.getValue() != null,protection2.getValue() != null
						,xpic1.getValue() != null && xpic2.getValue() != null,interface1.getValue(),interface2.getValue(),getSelectedVersionId());
						if(configurationDTO.getProtection1()!=null)
						protection1.setValue(configurationDTO.getProtection1());
						if(configurationDTO.getProtection2()!=null)
						protection2.setValue(configurationDTO.getProtection2());
						if(configurationDTO.getConfiguration()!=null)
						configuration.setValue(configurationDTO.getConfiguration());
			}
		});
		invElementBinder.forField(enabledRlag).bind(InvTransmissionLink::isMwLinkAndEnabledRlag,
				InvTransmissionLink::setEnabledRlag);
		if(editedElement.getId() != null) {
			//edit case

			if(editedElement.getFromSiteId()!=null && editedElement.getToSiteId()!=null) {
				this.isInternalLink = (editedElement.getFromSiteId().equals(editedElement.getToSiteId()));
			}
			this.isConfigurable = editedElement.isConfigured();
			getCurrentConnectionElements();
			// set the current trlink state in the UI
			setCurrentTrLinkValues();
		}else {
			//create case
			setDefaultValues();
			capacity.setVisible(false);
			maxCapacityE1.setVisible(false);
			enabledRlag.setVisible(false);
		}
		elementPropertiesformLayout.add(objectId, linkName, linkTypesCombo,new Span( "Sites"), site1Combo, site2Combo, nodes, node1,
				node2, nodes_boards, board1, board2, nodes_board_interfaces, interface1, interface2,
				nodeBoardProtectionInterfaces, protection1, protection2, xpicBoard, xpic1, xpic2, /*ipProposals,
				ipProposal1, ipProposal2,*/ linkDate, directionCombo, capacity, maxCapacityE1, requester, routingMetric,
				congestionThres, configuration);
		if(!isInternalLink) {
			elementPropertiesformLayout.add(netStatusComponent.getNepStatusCombo(),netStatusComponent.getProvisionnedDate());
		}
		storeOriginalValues(elementPropertiesformLayout.getChildren());

		return elementDetailsLayout;
	}



	
	private void setDefaultValues() {
		// select non-leased line by default for the new tr-link
		radioLinkProperties.setValue(NON_LEASED_LINE);

		if(isInternalLink)
			fillLinkTypes(editedElement.getTypeDtype(),radioLinkProperties.getValue(),editedElement.getType(),isConfigurable);

	}

	@Override
	protected void saveAction() throws UcmdbException {
		Float metric = -1f;

		if(radioLinkProperties.getValue()==null &&  !isInternalLink)
		{
			NotificationManager.autoCloseableErrorNotification(
					ERROR_MSG, 3000);
			return;
		}
		if(node1.getValue().getId().equals(node2.getValue().getId()))

		{
			NotificationManager.autoCloseableErrorNotification(
					ERROR_NODE_DIFF, 3000);
			return;
		}
		if((xpic1.getValue() != null && !xpic1.getValue().equals("") && (xpic2.getValue() == null || xpic2.getValue()
				.equals("")))
				|| (xpic2.getValue() != null && !xpic2.getValue().equals("") && (xpic1.getValue() == null || xpic1
				.getValue().equals(""))))
		{
			NotificationManager.autoCloseableErrorNotification(
					BOARD_ERROR_MSG, 3000);
			return;
		}
		if(!checkTrLinkSfpMode(interface1.getValue(), interface2.getValue()))
			return;
		boolean isRlagEnabled = false;

		if(enabledRlag.isVisible())
			isRlagEnabled = enabledRlag.getValue();
		try {
			UcmdbServices.getInstance().getTransmissionLinkService().validatePortHomogeneity(interface1.getValue(), interface1.getValue(), editedElement, editedElement.getObjectId(), getSelectedVersionId());
		}
		catch(UcmdbException e)
		{
			NotificationManager.autoCloseableErrorNotification(
					PORT_HOMOGENEITY, 3000);
			return;
		}
		ParentProcess parentProcess=null;
		if(editedElement.getId()==null) {
			parentProcess=ParentProcess.MANUAL;
			//net status


			NepStatusAttribute nepStatusAttribute =UcmdbServices.getInstance().getNepStatusAttributeService()
					.findAnyMatching(QNepStatusAttribute.nepStatusAttribute.defaultManual.eq(true)
							.and(QNepStatusAttribute.nepStatusAttribute.elementType.eq(PointElementType.trlink))).stream().findFirst().orElse(null);
			String netStatus=null;
			if(nepStatusAttribute!=null)

				netStatus=nepStatusAttribute.getNepStatus();
			editedElement.setNetStatus(netStatus);


		}

		try
		{
			UcmdbServices.getInstance().getTransmissionLinkService()
			.saveTrLink(this.editedElement, getSelectedVersionId(),false,false,false,null,null,parentProcess);
		}
		catch(UcmdbException confExc)
		{

			UcmdbServices.getInstance().getTransmissionLinkService()
			.saveTrLink(this.editedElement, getSelectedVersionId(),false,true,false,null,null,parentProcess);
		};


	}
	private boolean checkTrLinkSfpMode(InvNodeInterface interface1, InvNodeInterface interface2) {

		TranceiverMode mode1 = TranceiverMode.MONOMODE, mode2 = TranceiverMode.MONOMODE;

		if(interface1.getSfpDescription() != null)
		{
			Tranceiver tranceiver = UcmdbServices.getInstance().getTranceiverService().findAnyMatching(QTranceiver
					.tranceiver.tranceiverCode.equalsIgnoreCase(interface1.getSfpDescription())).stream().findFirst().orElse(null);
			if(tranceiver != null && tranceiver.getMode() != null)
				mode1 = tranceiver.getMode();
		}
		if(interface2.getSfpDescription() != null)
		{
			Tranceiver tranceiver = UcmdbServices.getInstance().getTranceiverService().findAnyMatching(QTranceiver
					.tranceiver.tranceiverCode.equalsIgnoreCase(interface2.getSfpDescription())).stream().findFirst().orElse(null);

			if(tranceiver != null && tranceiver.getMode() != null)
				mode2 = tranceiver.getMode();
		}

		if(mode1 != mode2)
		{
			if(getMomodeMultimodeSFPPreferences())
			{
				NotificationManager.autoCloseableErrorNotification(
						ERROR_MULTI_MODE, 3000);
				return false;
			}
			Dialog dialog = new Dialog();
			dialog.getElement().getStyle().set("padding", "0");
			dialog.getElement().getStyle().set("margin", "0");

			HorizontalLayout layoutTitle;

			Div header = new Div();
			H3 heading = new H3("Notification");
			header.add(heading);


			layoutTitle = new HorizontalLayout(header);


			layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
			layoutTitle.getStyle().set("margin-top", "-14px");
			layoutTitle.getStyle().set("height", "30px");
			VerticalLayout globalLayout = new VerticalLayout();
			globalLayout.setSpacing(false);
			globalLayout.setPadding(false);
			globalLayout.setWidthFull();

			Hr hr = new Hr();
			hr.getStyle().set("border", "1px solid #ccc");
			hr.getStyle().set("width", "100%");

			globalLayout.add(hr);
			AtomicBoolean result = new AtomicBoolean(false);
			Button confirmButton = new Button("YES", event -> {
				result.set(true);
				dialog.close();
			});

			confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
			Button cancelButton = new Button("No", event -> {
				result.set(false);
				dialog.close();
			});
			HorizontalLayout footerLayout = new HorizontalLayout();
			footerLayout.setWidthFull();
			footerLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
			footerLayout.setSpacing(true);
			footerLayout.getStyle().set("background-color", "#f8f9fa");
			footerLayout.getStyle().set("padding", "1rem");
			cancelButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
			footerLayout.add(cancelButton, confirmButton);

			VerticalLayout contentLayout = new VerticalLayout(
					layoutTitle,globalLayout,new Span(INTERFACES_MODE));
			contentLayout.setPadding(true);
			contentLayout.setSpacing(true);
			dialog.setMinWidth("40%");
			dialog.add(contentLayout, footerLayout);
			dialog.open();
			// Use UI access to handle async decision
			dialog.addDetachListener(event -> {
				UI.getCurrent().access(() -> {
					if (!result.get()) {
						NotificationManager.autoCloseableErrorNotification(
								"User canceled the operation", 3000);
					}
				});
			});

			return result.get();


		}
		return true;
	}
	public boolean getMomodeMultimodeSFPPreferences() {
		return UcmdbServices.getInstance().getNepGeneralPreferencesService().findAll().stream()
				.filter(p -> PreferencesType.MonomodeMultiModeSFP.toString().equalsIgnoreCase(p.getPreferencesType().toString()))
				.map(p -> "true".equalsIgnoreCase(p.getPreferencesValue()))
				.findAny()
				.orElse(false);
	}

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	@Override
	protected void initMap() {
 
	    if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getTransmissionLinkLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setStrokeColor("red");
			});
		}
	}

	




	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvTransmissionLink loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvTransmissionLinkService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			this.isEditView=true;
		} else {
			this.isEditView=false;
			editedElement = new InvTransmissionLink();
			if(isInternalLink)
				editedElement.setTypeDtype("InternalLinkType");
			else
				editedElement.setTypeDtype("NonLeasedLineLink");
		}

		invElementBinder = new Binder<InvTransmissionLink>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	private void setCurrentTrLinkValues() {

		if(editedElement.getId() != null)
		{
			// set transmission link type
			InvTransmissionLinkType linkType = null;

			if(editedElement.getId() != null)
				if(editedElement.getType() != null)
					linkType =UcmdbServices.getInstance().getInvTransmissionLinkTypeService().loadById(editedElement.getType());

			if(linkType != null)
			{

				if("LeasedLineOfferedCapacity".equals(linkType.getDtype()))
					radioLinkProperties.setValue(LEASED_LINE);
				else if("NonLeasedLineLink".equals(linkType.getDtype()))
					radioLinkProperties.setValue(NON_LEASED_LINE);
				else if("InternalLinkType".equals(linkType.getDtype()))
					fillLinkTypes(editedElement.getTypeDtype(),radioLinkProperties.getValue(),editedElement.getType(),isConfigurable);

				else
				{
					radioLinkProperties.clear();
				}

				linkTypesCombo.setValue(linkType);
			}
			else
			{
				linkTypesCombo.clear();;
				radioLinkProperties.clear();
			}

			// it's not allowed to change trlink type having microwave equipment it could be modified from microwave only
			PathMw oPathMw =null;
			if(editedElement.getId()!=null)
				oPathMw = UcmdbServices.getInstance().getPathMWService()
					
					.findAnyMatching(QPathMw.pathMw.pathidx.eq(editedElement.getId()))
					.stream().findFirst().orElse(null);
			if(oPathMw != null && oPathMw.getIsMwConfigured())
				linkTypesCombo.setEnabled(false);



			if(linkType != null)
				if(linkType.getTransmissionTechnology() == TransmissionTechnology.PDH)
					capacity.setValue((double) (editedElement.getMaxE1Capacity() / linkType.getTransmissionMode().getE1Number()));

		}
	}

	private void getCurrentConnectionElements() {

		if(editedElement.getNode1() != null)
			existingNode1ID = editedElement.getNode1();

		if(editedElement.getNode2() != null)
			existingNode2ID = editedElement.getNode2();

		if(editedElement.getNodeInterface1Id() != null)
		{
			existingBoard1ID = editedElement.getBoard1Id();
			existingInterface1Index = UcmdbServices.getInstance().getInvNodeInterfaceService().loadById(editedElement.getNodeInterface1Id()).getInterfaceIndex();
		}
		if(editedElement.getNodeInterface2Id() != null)
		{
			existingBoard2ID =  editedElement.getBoard2Id();
			existingInterface2Index = UcmdbServices.getInstance().getInvNodeInterfaceService().loadById(editedElement.getNodeInterface2Id()).getInterfaceIndex();

		}
	}
	private void fillLinkTypes(String dtype,String radioLinkProperties,String type,boolean isConfigurable) {
		List<InvTransmissionLinkType > trLinkTypes= UcmdbServices
				.getInstance()
				.getInvTransmissionLinkTypeService()
				.fillLinkTypes(dtype,radioLinkProperties,type,isConfigurable);
	
		linkTypesCombo.setDataProvider(DataProvider.ofCollection(trLinkTypes));
		linkTypesCombo.setItemLabelGenerator(new ItemLabelGenerator<InvTransmissionLinkType>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvTransmissionLinkType item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
	}
					
 
		
	
	private void interface1DataProvider(String board1Id,String node1Id,String versionId) {
		interface1.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchNodeBoardInterfaces(
				versionId,node1Id , board1Id));
		
	}

	private void interface2DataProvider(String board2Id,String node2Id,String versionId) {
		interface2.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchNodeBoardInterfaces(
				versionId,node2Id , board2Id));
		
	}


	private void board1DataProvider(String node1Id, String selectedVersionId) {
		board1.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchNodeBoards(getSelectedVersionId(), node1Id));
		
	}
	private void board2DataProvider(String node2Id, String selectedVersionId) {
	board2.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
			.fetchNodeBoards(getSelectedVersionId(),node2Id));
	
	}

	private void node1DataProvider(String fromSite,String versionId) {
		node1.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchNodes(versionId,fromSite));
		
	}

	private void node2DataProvider(String toSite,String versionId) {
		node2.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchNodes(versionId,toSite));
		
	}
	  }
