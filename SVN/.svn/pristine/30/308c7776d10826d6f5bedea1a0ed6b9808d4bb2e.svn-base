package com.nettom.ace.ucmdb.ui.form.osp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.OspConnectionNodeDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.router.BeforeEnterEvent;

public class OspConnectionEditComponent extends AbstractAceElementEditComponent<InvOspConnection> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private TextField node1Type;
	private TextField node1Name;
	private ComboBox<OspConnectionNodeDto> element1Field;

	private ComboBox<String> node2Type;
	private ComboBox<LightNode> node2Name;
	private ComboBox<OspConnectionNodeDto> element2Field;
	private TextField textFieldInfo;

	private RadioButtonGroup<String> radioGroupElement1End;
	private RadioButtonGroup<String> radioGroupElement2End;

	private InvNode sourceNe;
	private Map<String, String[]> nodeTypeMapping = new HashMap<>();

	public OspConnectionEditComponent(String ospConnectionId, PossibleNodeType nodeType, String neObjectId,
			Map<String, List<String>> paramsValues) {
		super(UcmdbServiceProvider.getInstance().getInvOspConnectionService(), ospConnectionId, nodeType, neObjectId,paramsValues);

	}

	private void initNeMapping() {
		nodeTypeMapping = new HashMap<>();

		// outside connection
		if (isOutsideConnection()) {
			nodeTypeMapping.put(MTATypeCategory.MSAN.toString(),
					new String[] { CopperDistributionCategoryType.MDF.toString() });
			nodeTypeMapping.put(MTATypeCategory.DSLAM.toString(),
					new String[] { CopperDistributionCategoryType.MDF.toString() });
			nodeTypeMapping.put(MTATypeCategory.MTAN.toString(),
					new String[] { CopperDistributionCategoryType.MDF.toString() });
			nodeTypeMapping.put(PossibleNodeType.MDU.toString(),
					new String[] { CopperDistributionCategoryType.MDF.toString() });
			nodeTypeMapping.put(OntTypeCategory.BONT.toString(),
					new String[] { CopperDistributionCategoryType.MDF.toString() });

			nodeTypeMapping.put(CopperDistributionCategoryType.MDF.toString(),
					new String[] { CopperDistributionCategoryType.IDF.toString(), MTATypeCategory.MSAN.toString(),
							MTATypeCategory.MTAN.toString(), PossibleNodeType.MDU.toString(),
							MTATypeCategory.DSLAM.toString(), OntTypeCategory.BONT.toString(),
							MTATypeCategory.OLT.toString() });

			nodeTypeMapping.put(CopperDistributionCategoryType.IDF.toString(), new String[] {
					CopperDistributionCategoryType.MDF.toString(), CopperDistributionCategoryType.DP.toString() });
			nodeTypeMapping.put(CopperDistributionCategoryType.DP.toString(),
					new String[] { CopperDistributionCategoryType.IDF.toString() });

			nodeTypeMapping.put(MTATypeCategory.OLT.toString(), new String[] {
					FiberDistributionCategoryType.ODF.toString(), CopperDistributionCategoryType.MDF.toString() });
			nodeTypeMapping.put(FiberDistributionCategoryType.ODF.toString(),
					new String[] { PossibleNodeType.Optical_Splitter.toString(), MTATypeCategory.OLT.toString() });
			nodeTypeMapping.put(PossibleNodeType.Optical_Splitter.toString(), new String[] {
					FiberDistributionCategoryType.AP.toString(), FiberDistributionCategoryType.ODF.toString() });

			nodeTypeMapping.put(FiberDistributionCategoryType.FTP.toString(), new String[] {
					FiberDistributionCategoryType.AP.toString(), FiberDistributionCategoryType.ATB.toString() });
			nodeTypeMapping.put(FiberDistributionCategoryType.AP.toString(), new String[] {
					FiberDistributionCategoryType.FTP.toString(), PossibleNodeType.Optical_Splitter.toString() });
		} else {
			nodeTypeMapping.put(FiberDistributionCategoryType.FTP.toString(),
					new String[] { FiberDistributionCategoryType.FTP.toString(), PossibleNodeType.FoCable.toString(), "Active NE" });
			nodeTypeMapping.put(FiberDistributionCategoryType.AP.toString(),
					new String[] { FiberDistributionCategoryType.AP.toString(), PossibleNodeType.FoCable.toString(), "Active NE" });
			nodeTypeMapping.put(FiberDistributionCategoryType.ODF.toString(),
					new String[] { FiberDistributionCategoryType.ODF.toString(), PossibleNodeType.FoCable.toString(),  "Active NE" });

			nodeTypeMapping.put(CopperDistributionCategoryType.DP.toString(), new String[] {
					CopperDistributionCategoryType.DP.toString(), PossibleNodeType.CopperCable.toString(),
					PossibleNodeType.COAX_CABLE.toString(), "Active NE" });
			nodeTypeMapping.put(CopperDistributionCategoryType.IDF.toString(), new String[] {
					CopperDistributionCategoryType.IDF.toString(), PossibleNodeType.CopperCable.toString(),
					PossibleNodeType.COAX_CABLE.toString(), "Active NE" });
			nodeTypeMapping.put(CopperDistributionCategoryType.MDF.toString(), new String[] {
					CopperDistributionCategoryType.MDF.toString(), PossibleNodeType.CopperCable.toString(),
					PossibleNodeType.COAX_CABLE.toString(), "Active NE" });

		}
	}

	@Override
	protected Component getElementPropertiesLayout() {
		initNeMapping();
		{
			// init data

			if (isEdit()) {
				String connectionNode1 = UcmdbServiceProvider.getInstance().getInvOspConnectionService()
						.findElement(this.editedElement.getElement1Id(), this.editedElement.getElement1Type());
				String connectionNode2 = UcmdbServiceProvider.getInstance().getInvOspConnectionService()
						.findElement(this.editedElement.getElement2Id(), this.editedElement.getElement2Type());
				this.editedElement.setElement1Name(connectionNode1);
				this.editedElement.setElement2Name(connectionNode2);
			}
		}
		super.getElementPropertiesLayout();
		elementPropertiesformLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));

		radioGroupElement1End = new RadioButtonGroup<>();
		radioGroupElement2End = new RadioButtonGroup<>();
		radioGroupElement1End.setItems(Arrays.asList(OspConnection.FRONT, OspConnection.BACK));
		radioGroupElement2End.setItems(Arrays.asList(OspConnection.FRONT, OspConnection.BACK));
		radioGroupElement1End.setValue(this.editedElement.getElement1End());
		radioGroupElement2End.setValue(this.editedElement.getElement2End());

		{
			node1Type = new TextField();
			node1Type.setRequired(true);
			node1Type.setEnabled(false);
			node1Type.setWidthFull();
			node1Name = new TextField();
			node1Name.setWidthFull();
			node1Name.setRequired(true);
			node1Name.setEnabled(false);
			if (this.editedElement.getId() != null && sourceNe != null
					&& this.editedElement.getNodeId().equals(sourceNe.getId())) {
				node1Name.setEnabled(false);
				node1Type.setEnabled(false);
			}
			if (this.editedElement.getNodeType() != null)
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightNetworkElements(getSelectedVersionId(),
						this.editedElement.getNodeType());

			element1Field = new ComboBox<OspConnectionNodeDto>();
			element1Field.setWidthFull();
			element1Field.setRequired(true);
			element1Field.setItemLabelGenerator(new OspConnectionNodeLabelGenerator());

		}

		{
			node2Type = new ComboBox<String>();
			node2Type.setItems(getOspConnectionNodeTypes());
			node2Type.setRequired(true);
			node2Type.setWidthFull();
			String[] types = nodeTypeMapping.containsKey(this.editedElement.getNodeTypeCategory()) 
				    ? nodeTypeMapping.get(this.editedElement.getNodeTypeCategory()) 
				    : new String[] { this.editedElement.getNodeTypeCategory() };
			node2Type.setItems(types);
			node2Name = new ComboBox<LightNode>();
			node2Name.setWidthFull();
			node2Type.setRequired(true);
			node2Name.setItemLabelGenerator(new ItemLabelGenerator<LightNode>() {
				
				/**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				public String apply(LightNode item) {
					if(item!=null && item.getName()!=null)
							return item.getNodeType() + ": " + item.getName();
						return "";
				}
			});
			element2Field = new ComboBox<OspConnectionNodeDto>();
			element2Field.setWidthFull();
			element2Field.setRequired(true);
			element2Field.setItemLabelGenerator(new OspConnectionNodeLabelGenerator());

			if (this.editedElement.getId() != null && sourceNe != null
					&& this.editedElement.getNode2Id().equals(sourceNe.getId()) && isEdit()) {
 				node2Type.setEnabled(false);
			}

			if(isEdit())
			{
				node2Name.setItems(Arrays.asList(this.editedElement.getNode2()));
 			}
			else
			{
					node2Name.setDataProvider(new ListDataProvider<LightNode>(Arrays.asList()));
			}

		}

		textFieldInfo = new TextField();
		textFieldInfo.setWidthFull();

		elementPropertiesformLayout.addFormItem(node1Type, "Node 1 Type");
		elementPropertiesformLayout.addFormItem(node1Name, "Node 1 Name");
		if ((PossibleNodeType.MDF.equals(this.editedElement.getNodeType())
				|| PossibleNodeType.ODF.equals(this.editedElement.getNodeType())) && !isOutsideConnection()) {
			elementPropertiesformLayout.addFormItem(radioGroupElement1End, "Element 1 End");
			elementPropertiesformLayout.addFormItem(element1Field, "Element 1");

		} else {
			elementPropertiesformLayout.addFormItem(element1Field, "Element 1");
			elementPropertiesformLayout.addFormItem(new Span(), "");

		}

		elementPropertiesformLayout.addFormItem(node2Type, "Node 2 Type");
		elementPropertiesformLayout.addFormItem(node2Name, "Node 2 Name");

		if ((PossibleNodeType.MDF.equals(this.editedElement.getNodeType2())
				|| PossibleNodeType.ODF.equals(this.editedElement.getNodeType2())) && !isOutsideConnection()) {
			elementPropertiesformLayout.addFormItem(radioGroupElement2End, "Element 2 End");
			elementPropertiesformLayout.addFormItem(element2Field, "Element 2");

		}else
		{
			elementPropertiesformLayout.addFormItem(element2Field, "Element 2");
			elementPropertiesformLayout.addFormItem(new Span(), "");
		}
		
		elementPropertiesformLayout.addFormItem(textFieldInfo, "Info");

		addCommonFields();

		updateDate = new DatePicker(UcmdbConstant.UPDATE_DATE);
		updateDate.setWidthFull();

		updatedBy = new TextField(UcmdbConstant.UPDATED_BY);
		updatedBy.setWidthFull();

		netStatusComponent.getFollowedAttLayout().add(updatedBy, updateDate);
		elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());

		// main status handling
		if (editedElement.getMainStatus() != null) {

			if (OspConnection.RESERVED.equals(editedElement.getMainStatus().getName())
					|| OspConnection.WORKING.equals(editedElement.getMainStatus().getName())
					|| OspConnection.WORKING.equals(editedElement.getMainStatus().getName())) {
				netStatusComponent.getNepStatusCombo().setEnabled(false);
			}
			netStatusComponent.getNepStatusCombo().setValue(editedElement.getMainStatus());
		} else {
			netStatusComponent.getNepStatusCombo().setValue(null);

		}
		
		setPortDataProvider(element1Field, this.editedElement.getNodeId(), this.editedElement.getNodeType());
		setPortDataProvider(element2Field, this.editedElement.getNode2Id(), this.editedElement.getNodeType2());
		initListener();
		initBinder();
		
		if (isEdit()) {
			node2Name.setEnabled(false);
			node2Type.setEnabled(false);
			element1Field.setEnabled(false);
			element2Field.setEnabled(false);
			radioGroupElement1End.setEnabled(false);
			radioGroupElement2End.setEnabled(false);
			
		}

		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());

		return elementDetailsLayout;
	}

	private void initBinder() {

		getBinder().forField(node1Type).bind(InvOspConnection::getNodeTypeCategory,
				InvOspConnection::setNodeTypeCategory);
		getBinder().forField(node2Type).bind(InvOspConnection::getNode2TypeCategory,
				InvOspConnection::setNode2TypeCategory);

		getBinder().forField(node1Name).bind(InvOspConnection::getNodeName, InvOspConnection::setNodeName);
		getBinder().forField(node2Name).bind(InvOspConnection::getNode2, InvOspConnection::setNode2);

		getBinder().forField(element1Field).asRequired().bind(InvOspConnection::getElement1, InvOspConnection::setElement1);
		getBinder().forField(element2Field).asRequired().bind(InvOspConnection::getElement2, InvOspConnection::setElement2);

		getBinder().forField(netStatusComponent.getNepStatusCombo()).bind(InvOspConnection::getInvNetStatus,
				InvOspConnection::setInvNetStatus);
		getBinder().forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvOspConnection::getChangedate, InvOspConnection::setChangedate);
		getBinder().forField(netStatusComponent.getProvisionnedDate())
				.withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvOspConnection::getProvisionedDate, InvOspConnection::setProvisionedDate);
		getBinder().forField(updatedBy).bind(InvOspConnection::getChangedby, InvOspConnection::setChangedby);

		getBinder().forField(radioGroupElement1End).bind(InvOspConnection::getElement1End,
				InvOspConnection::setElement1End);
		getBinder().forField(radioGroupElement2End).bind(InvOspConnection::getElement2End,
				InvOspConnection::setElement2End);
		
		getBinder().forField(textFieldInfo).bind(InvOspConnection::getInfo,
				InvOspConnection::setInfo);

	}

	private void initListener() {
		node1Name.addValueChangeListener(listener -> {

			setPortDataProvider(element1Field, this.editedElement.getNodeId(), this.editedElement.getNodeType());

		});
		node2Type.addValueChangeListener(listener -> {
			if(listener.getValue().equals("Active NE"))
			this.editedElement.setElement2Type(OspConnectionNodeType.NodeInterface);
			else
			this.editedElement.setElement2Type(deduceOspConnectionNodeType(getPossibleNodeType(listener.getValue())));
			element2Field.setValue(null);
			element2Field
					.setDataProvider(new ListDataProvider<OspConnectionNodeDto>(new ArrayList<OspConnectionNodeDto>()));
 			setNodeDataProvider(node2Name, listener.getValue(), sourceNe.getSiteId());

		});
		node2Name.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				setPortDataProvider(element2Field, listener.getValue().getId(), listener.getValue().getNodeType());
			else
				setPortDataProvider(element2Field, this.editedElement.getNode2Id(), this.editedElement.getNodeType2());
		});

	}

	private void setNodeDataProvider(ComboBox<LightNode> nodeComboBox, String nodeType, String siteId) {
		if (nodeType == null)
			return;
		nodeComboBox.setDataProvider(new ListDataProvider<LightNode>(new ArrayList<>()));
		if (PossibleNodeType.FoCable.equals(getPossibleNodeType(nodeType))) {

			List<LightNode> lightNodes = (List<LightNode>) UcmdbServices.getInstance().getFoCableService()
					.findOnSameSitebByNeId(sourceNe.getId());
			nodeComboBox.setItems(lightNodes);

		} else if (PossibleNodeType.COAX_CABLE.equals(getPossibleNodeType(nodeType))) {
			List<LightNode> lightNodes = (List<LightNode>) UcmdbServices.getInstance().getCoaxCableService()
					.findOnSameSitebByNeId(sourceNe.getId());
			nodeComboBox.setItems(lightNodes);
		} else if (PossibleNodeType.CopperCable.equals(getPossibleNodeType(nodeType))) {
			List<LightNode> lightNodes = (List<LightNode>) UcmdbServices.getInstance().getCopperCableService()
					.findOnSameSitebByNeId(sourceNe.getId());
			nodeComboBox.setItems(lightNodes);
		} else {
			List<Predicate> predicates = new ArrayList<Predicate>();

			if (isOutsideConnection()) {
				predicates.add(QInvNetworkElement.invNetworkElement.typeCategory.isNotNull()
						.and(QInvNetworkElement.invNetworkElement.typeCategory.eq(nodeType))
						.or(QInvNetworkElement.invNetworkElement.nodeType.eq(getPossibleNodeType(nodeType))));
			} else {
				if(sourceNe.getNodeType().equals(getPossibleNodeType(nodeType)))
				{
					predicates.add(QInvNetworkElement.invNetworkElement.id.eq(sourceNe.getId()));
				}
				
				else
				{
					predicates.add(QInvNetworkElement.invNetworkElement.siteId.eq(sourceNe.getSiteId()).and(QInvNetworkElement.invNetworkElement.nodeType.ne(sourceNe.getNodeType())));
					if(sourceNe.getNodeType().equals(PossibleNodeType.MDF))
					{
						predicates.add(QInvNetworkElement.invNetworkElement.nodeType.ne(PossibleNodeType.ODF));

					}else if(sourceNe.getNodeType().equals(PossibleNodeType.ODF))
					{
						predicates.add(QInvNetworkElement.invNetworkElement.nodeType.ne(PossibleNodeType.MDF));
					}
						
				}
			}
			nodeComboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightNetworkElements(getSelectedVersionId(), predicates));
		}

	}

	private void setPortDataProvider(ComboBox<OspConnectionNodeDto> portKeyField, String nodeId,
			PossibleNodeType nodeType) {
		
		portKeyField.setItems(new ArrayList<OspConnectionNodeDto>());
		portKeyField.setValue(null);
		if (nodeId == null)
			portKeyField.setItems(Arrays.asList());
		else
			portKeyField.setItems(getFreePorts(nodeId, nodeType));
	}

	private Collection<OspConnectionNodeDto> getFreePorts(String nodeId, PossibleNodeType nodeType) {
		if(isOutsideConnection())
		return UcmdbServiceProvider.getInstance().getVersionService().getFreeOspEndPorts(nodeId, nodeType,
				getSelectedVersionId());
		else
		{
			return UcmdbServiceProvider.getInstance().getVersionService().getFreeOspEndPortsForMdfAndOdf(nodeId, nodeType,this.sourceNe.getNodeType(),
					getSelectedVersionId());
		}
	}

	private Collection<String> getOspConnectionNodeTypes() {
		List<String> nodeTypes = new ArrayList<String>();
		nodeTypes.add(CopperDistributionCategoryType.MDF.toString());
		nodeTypes.add(CopperDistributionCategoryType.IDF.toString());
		nodeTypes.add(CopperDistributionCategoryType.DP.toString());

		nodeTypes.add(FiberDistributionCategoryType.ODF.toString());
		nodeTypes.add(FiberDistributionCategoryType.AP.toString());
		nodeTypes.add(FiberDistributionCategoryType.ATB.toString());
		nodeTypes.add(FiberDistributionCategoryType.FTP.toString());

		nodeTypes.add(MTATypeCategory.MSAN.toString());
		nodeTypes.add(MTATypeCategory.DSLAM.toString());
		nodeTypes.add(MTATypeCategory.MTAN.toString());
		nodeTypes.add(MTATypeCategory.OLT.toString());

		nodeTypes.add(PossibleNodeType.MDU.toString());
		nodeTypes.add(PossibleNodeType.Optical_Splitter.toString());

		nodeTypes.addAll(Arrays.asList(PossibleNodeType.FoCable.toString(), PossibleNodeType.CopperCable.toString(),
				PossibleNodeType.COAX_CABLE.toString()));

		return nodeTypes;

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Pair;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {

		OspConnection saveConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
				.saveOspConnection(this.sourceNe.getId(), this.editedElement, getSelectedVersionId());
		this.editedElement = UcmdbServiceProvider.getInstance().getInvOspConnectionService()
				.loadById(saveConnection.getId());
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate(OspConnectionView.buildEditFormPath(this.editedElement, nodeType, neObjectId));
		UcmdbUIUtils.navigateToFormPath(this.editedElement, nodeType, neObjectId);	
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvOspConnection loadElement(String elementId) {
		sourceNe = (InvNode) UcmdbServiceProvider.getInstance().getVersionService().loadNepObject(this.nodeType,
				this.neObjectId, getSelectedVersionId());
		if(sourceNe==null)
		{
			// redirect to not found page
		}
		if (elementId != null)
			editedElement = UcmdbServiceProvider.getInstance().getInvOspConnectionService().loadById(elementId);
		else {
			editedElement = new InvOspConnection();
			editedElement.setVersionId(getSelectedVersionId());
			if (sourceNe != null) {
				this.editedElement.setNodeId(this.sourceNe.getId());
				this.editedElement.setNodeName(this.sourceNe.getName());
				this.editedElement.setNodeType(this.sourceNe.getNodeType());
				this.editedElement.setNodeTypeCategory(this.sourceNe.getTypeCategory());
				this.editedElement.setElement1End(OspConnection.BACK);
				this.editedElement.setElement2End(OspConnection.BACK);
			}
		}
		this.invElementBinder = new Binder<InvOspConnection>(InvOspConnection.class);
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	private PossibleNodeType getPossibleNodeType(String neType) {
		PossibleNodeType possibleNodeType = null;
		if (neType == null)
			return null;
		if (neType.equalsIgnoreCase("MSAN") || neType.equalsIgnoreCase("DSLAM") || neType.equalsIgnoreCase("MTAN")
				|| neType.equalsIgnoreCase("OLT"))
			possibleNodeType = PossibleNodeType.MultiTechnologyAccess;
		else if (neType.equalsIgnoreCase("ODF") || neType.equalsIgnoreCase("AP") || neType.equalsIgnoreCase("ATB")
				|| neType.equalsIgnoreCase("FTP"))
			possibleNodeType = PossibleNodeType.ODF;
		else if (neType.equalsIgnoreCase("MDF") || neType.equalsIgnoreCase("IDF") || neType.equalsIgnoreCase("DP"))
			possibleNodeType = PossibleNodeType.MDF;
		else
			possibleNodeType = PossibleNodeType.valueOfType(neType);
		return possibleNodeType;
	}

	private OspConnectionNodeType deduceOspConnectionNodeType(PossibleNodeType nodeType) {

		if (nodeType == null)
			return null;
		switch (nodeType) {
		case ODF:
		case FIBER_DISTRIBUTION_FRAME:
			return OspConnectionNodeType.OdfPort;
		case MDF:
		case COPPER_DISTRIBUTION_FRAME:
			return OspConnectionNodeType.MdfPort;

		default:
			return OspConnectionNodeType.NodeInterface;
		}
	}

	private String getExchangeCode(InvNode node) {
		if (node != null) {
			if (node instanceof InvCopperDistributionFrame)
				return ((InvCopperDistributionFrame) node).getExchangeCode();
			else if (node instanceof InvFiberDistributionFrame)
				return ((InvFiberDistributionFrame) node).getExchangeCode();
			else if (node instanceof InvMultiTechnologyAccess)
				return ((InvMultiTechnologyAccess) node).getExchangeCode();
			else if (node instanceof InvMdu)
				return ((InvMdu) node).getExchangeCode();
			else if (node instanceof InvOpticalSplitter)
				return ((InvOpticalSplitter) node).getExchangeCode();
		}
		return null;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	protected boolean isOutsideConnection() {
		return paramValues.containsKey(AppConst.IS_OUT_SIDE)
				&& Boolean.valueOf(paramValues.get(AppConst.IS_OUT_SIDE).get(0)).equals(true);
	}
}
