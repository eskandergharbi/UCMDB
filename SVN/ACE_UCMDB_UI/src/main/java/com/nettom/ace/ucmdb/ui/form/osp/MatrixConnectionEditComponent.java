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
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.LightNodeItemLabelGenerator;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.dwdm.OspConnectionView;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.ListDataProvider;

public class MatrixConnectionEditComponent extends AbstractAceElementEditComponent<InvOspConnection> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private TextField node1Type;
	private TextField node1Name;
	private ComboBox<OspConnectionNodeDto> portKey1Field;

	private ComboBox<String> node2Type;
	private ComboBox<LightNode> node2Name;
	private ComboBox<OspConnectionNodeDto> portKey2Field;

	private TextField textFieldInfo;

	private InvNetworkElement sourceNe;
	private Map<String, String[]> nodeTypeMapping = new HashMap<>();

	public MatrixConnectionEditComponent(String ospConnectionId, PossibleNodeType nodeType, String neObjectId) {
		super(UcmdbServiceProvider.getInstance().getInvOspConnectionService(), ospConnectionId, nodeType, neObjectId);
	}

	private void initNeMapping() {
		nodeTypeMapping = new HashMap<>();
		
		// outside connection
		nodeTypeMapping.put(MTATypeCategory.MSAN.toString(), new String[] { CopperDistributionCategoryType.MDF.toString() });
		nodeTypeMapping.put(MTATypeCategory.DSLAM.toString(), new String[] { CopperDistributionCategoryType.MDF.toString() });
		nodeTypeMapping.put(MTATypeCategory.MTAN.toString(), new String[] { CopperDistributionCategoryType.MDF.toString() });
		nodeTypeMapping.put(PossibleNodeType.MDU.toString(), new String[] { CopperDistributionCategoryType.MDF.toString() });
		nodeTypeMapping.put(OntTypeCategory.BONT.toString(), new String[] { CopperDistributionCategoryType.MDF.toString() });
		
		nodeTypeMapping.put(CopperDistributionCategoryType.MDF.toString(), new String[] { CopperDistributionCategoryType.IDF.toString(), MTATypeCategory.MSAN.toString(),
		        MTATypeCategory.MTAN.toString(), PossibleNodeType.MDU.toString(), MTATypeCategory.DSLAM.toString(), OntTypeCategory.BONT.toString() , MTATypeCategory.OLT.toString() });
		
		nodeTypeMapping.put(CopperDistributionCategoryType.IDF.toString(), new String[] { CopperDistributionCategoryType.MDF.toString(), CopperDistributionCategoryType.DP.toString() });
		nodeTypeMapping.put(CopperDistributionCategoryType.DP.toString(), new String[] { CopperDistributionCategoryType.IDF.toString() });
		
		nodeTypeMapping.put(MTATypeCategory.OLT.toString(), new String[] { FiberDistributionCategoryType.ODF.toString()  , CopperDistributionCategoryType.MDF.toString()});
		nodeTypeMapping.put(FiberDistributionCategoryType.ODF.toString(), new String[] { PossibleNodeType.Optical_Splitter.toString(), MTATypeCategory.OLT.toString() });
		nodeTypeMapping.put(PossibleNodeType.Optical_Splitter.toString(), new String[] { FiberDistributionCategoryType.AP.toString(), FiberDistributionCategoryType.ODF.toString() });
		
		nodeTypeMapping.put(FiberDistributionCategoryType.FTP.toString(), new String[] { FiberDistributionCategoryType.AP.toString(), FiberDistributionCategoryType.ATB.toString() });
		nodeTypeMapping.put(FiberDistributionCategoryType.AP.toString(), new String[] { FiberDistributionCategoryType.FTP.toString(), PossibleNodeType.Optical_Splitter.toString() });
	}

	@Override
	protected Component getElementPropertiesLayout() {
		initNeMapping();
		super.getElementPropertiesLayout();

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
			 
			portKey1Field = new ComboBox<OspConnectionNodeDto>();
			portKey1Field.setWidthFull();
			portKey1Field.setRequired(true);
			portKey1Field.setItemLabelGenerator(new ItemLabelGenerator<OspConnectionNodeDto>() {

				/**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				public String apply(OspConnectionNodeDto item) {
					if (item != null && item.getName() != null)
						return item.getName();
					else
						return "";
				}
			});

		}

		{
			node2Type = new ComboBox<String>();
			node2Type.setItems(getOspConnectionNodeTypes());
			node2Type.setRequired(true);
			node2Type.setWidthFull();
			String[] types = nodeTypeMapping.get(this.editedElement.getNodeTypeCategory()!= null ? this.editedElement.getNodeTypeCategory().toString() : this.editedElement.getNodeType().toString());
			node2Type.setItems(types);
			node2Name = new ComboBox<LightNode>();
			node2Name.setWidthFull();
			node2Type.setRequired(true);
			node2Name.setItemLabelGenerator(new LightNodeItemLabelGenerator());
			portKey2Field = new ComboBox<OspConnectionNodeDto>();
			portKey2Field.setWidthFull();
			portKey2Field.setRequired(true);
			portKey2Field.setItemLabelGenerator(new ItemLabelGenerator<OspConnectionNodeDto>() {

				/**
				 * 
				 */
				private static final long serialVersionUID = 1L;

				@Override
				public String apply(OspConnectionNodeDto item) {
					if (item != null && item.getName() != null)
						return item.getName();
					else
						return "";
				}
			});

			if (this.editedElement.getId() != null && sourceNe != null
					&& this.editedElement.getNode2Id().equals(sourceNe.getId()) && isEdit()) {
				//node2Name.setEnabled(false);
				node2Type.setEnabled(false);
			}

			if (this.editedElement.getNodeType2() != null) {

				setNodeDataProvider(node2Name, this.editedElement.getNode2TypeCategory(),sourceNe.getSiteId());
			} else {
				node2Name.setDataProvider(new ListDataProvider<LightNode>(Arrays.asList()));
			}

		}

		textFieldInfo = new TextField();
		textFieldInfo.setWidthFull();

		elementPropertiesformLayout.addFormItem(node1Type, "Node 1 Type");
		elementPropertiesformLayout.addFormItem(node1Name, "Node 1 Name");
		elementPropertiesformLayout.addFormItem(portKey1Field, "Port 1 Key");

		elementPropertiesformLayout.addFormItem(node2Type, "Node 2 Type");
		elementPropertiesformLayout.addFormItem(node2Name, "Node 2 Name");
		elementPropertiesformLayout.addFormItem(portKey2Field, "Port 2 Key");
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

		initListener();
		initBinder();

		if (isEdit()) {

 			//node2Name.setEnabled(false);
 			node2Type.setEnabled(false);

			 

		}  

		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());

		return elementDetailsLayout;
	}

	private void initBinder() {
		getBinder().forField(node1Name).bind(InvOspConnection::getNodeName, InvOspConnection::setNodeName);
		getBinder().forField(node2Name).bind(InvOspConnection::getNode2, InvOspConnection::setNode2);

		getBinder().forField(node1Type).bind(InvOspConnection::getNodeTypeCategory,
				InvOspConnection::setNodeTypeCategory);
		getBinder().forField(node2Type).bind(InvOspConnection::getNode2TypeCategory,
				InvOspConnection::setNode2TypeCategory);

		getBinder().forField(netStatusComponent.getNepStatusCombo()).bind(InvOspConnection::getInvNetStatus,
				InvOspConnection::setInvNetStatus);
		getBinder().forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvOspConnection::getChangedate, InvOspConnection::setChangedate);
		getBinder().forField(netStatusComponent.getProvisionnedDate())
				.withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvOspConnection::getProvisionedDate, InvOspConnection::setProvisionedDate);
		getBinder().forField(updatedBy).bind(InvOspConnection::getChangedby, InvOspConnection::setChangedby);

	}

	private void initListener() {
		node1Name.addValueChangeListener(listener -> {

			setPortDataProvider(portKey1Field, this.editedElement.getNodeId(), this.editedElement.getNodeType());

		});
		node2Type.addValueChangeListener(listener -> {

			portKey2Field.setValue(null);
			portKey2Field.setDataProvider(new ListDataProvider<OspConnectionNodeDto>(new ArrayList<OspConnectionNodeDto>()));
			node2Name.setDataProvider(new ListDataProvider<LightNode>(new ArrayList<>()));
			setNodeDataProvider(node2Name, listener.getValue(),sourceNe.getSiteId());
			this.editedElement.setElement2Type(deduceOspConnectionNodeType(getPossibleNodeType(listener.getValue())));
			
		});
		node2Name.addValueChangeListener(listener -> {

			setPortDataProvider(portKey2Field, this.editedElement.getNode2Id(), this.editedElement.getNodeType2());

		});

	}

	private void setNodeDataProvider(ComboBox<LightNode> nodeComboBox, String nodeType,String siteId) {
		if (nodeType == null)
			return;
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
		} else
		{
			List<Predicate> predicates=new ArrayList<Predicate>();
			predicates.add(QInvNetworkElement.invNetworkElement.siteId.eq(sourceNe.getSiteId()));
			predicates.add(QInvNetworkElement.invNetworkElement.typeCategory.isNotNull().and(QInvNetworkElement.invNetworkElement.typeCategory.eq(nodeType)).or(QInvNetworkElement.invNetworkElement.nodeType.eq(getPossibleNodeType(nodeType))));
 			if(nodeType.equals(sourceNe.getTypeCategory()) &&( PossibleNodeType.MDF.equals(getPossibleNodeType(nodeType)) || PossibleNodeType.ODF.equals(getPossibleNodeType(nodeType))))
			{
				predicates.add(QInvNetworkElement.invNetworkElement.id.eq(sourceNe.getId()));
			}
			nodeComboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightNetworkElements(
					getSelectedVersionId(), predicates));
		}

	}

	 
	private void setPortDataProvider(ComboBox<OspConnectionNodeDto> portKeyField, String nodeId, PossibleNodeType nodeType) {

		if (nodeId == null)
			return;
		portKeyField.setItems(getFreePorts(nodeId,nodeType));
	}

	private Collection<OspConnectionNodeDto> getFreePorts(String nodeId, PossibleNodeType nodeType) {
		return UcmdbServiceProvider.getInstance().getVersionService().getFreeOspEndPorts(nodeId,nodeType, getSelectedVersionId());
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

		UcmdbServiceProvider.getInstance().getOspConnectionService().saveOspConnection(this.sourceNe.getId(),
				this.editedElement, getSelectedVersionId());
		this.forcePageLeaving = true;
		UcmdbUIUtils.navigate(OspConnectionView.buildEditFormPath(this.editedElement, nodeType, neObjectId));

	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvOspConnection loadElement(String elementId) {
		sourceNe = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.findByObjectIdAndNodeType(neObjectId, nodeType, getSelectedVersionId());
		if (elementId != null)
			editedElement = UcmdbServiceProvider.getInstance().getInvOspConnectionService().loadById(elementId);
		else {
			editedElement = new InvOspConnection();
			editedElement.setVersionId(getSelectedVersionId());
			if (sourceNe != null) {
				this.editedElement.setNodeId(this.sourceNe.getId());
				this.editedElement.setNodeName(this.sourceNe.getNodeName());
				this.editedElement.setNodeType(this.sourceNe.getNodeType());
				this.editedElement.setNodeTypeCategory(this.sourceNe.getTypeCategory());
			}
		}
		this.invElementBinder = new Binder<InvOspConnection>(InvOspConnection.class);
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	private String getNodeType(String nodeType) {
		String node2Type = "";

		if (MTATypeCategory.MSAN.toString().equals(nodeType) || MTATypeCategory.DSLAM.toString().equals(nodeType)
				|| MTATypeCategory.MTAN.toString().equals(nodeType) || PossibleNodeType.MDU.toString().equals(nodeType))
			node2Type = CopperDistributionCategoryType.MDF.toString();

		else if (MTATypeCategory.OLT.toString().equals(nodeType))
			node2Type = FiberDistributionCategoryType.ODF.toString();

		else if (FiberDistributionCategoryType.ODF.toString().equals(nodeType))
			node2Type = OspParentType.OPTICALSPLITTER.toString();

		else if (PossibleNodeType.Optical_Splitter.toString().equals(nodeType))
			node2Type = FiberDistributionCategoryType.AP.toString();

		else if (FiberDistributionCategoryType.AP.toString().equals(nodeType))
			node2Type = FiberDistributionCategoryType.FTP.toString();

		else if (FiberDistributionCategoryType.FTP.toString().equals(nodeType))
			node2Type = FiberDistributionCategoryType.ATB.toString();

		else if (CopperDistributionCategoryType.MDF.toString().equals(nodeType))
			node2Type = CopperDistributionCategoryType.IDF.toString();

		else if (CopperDistributionCategoryType.IDF.toString().equals(nodeType))
			node2Type = CopperDistributionCategoryType.DP.toString();

		return node2Type;
	}

	private PossibleNodeType getPossibleNodeType(String neType) {
		PossibleNodeType possibleNodeType = null;
		if(neType==null)
			return null ;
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

		if(nodeType==null)
			return null ;
		switch (nodeType) {
		case ODF:
			return OspConnectionNodeType.OdfPort;
		case MDF:
			return OspConnectionNodeType.MdfPort;

		default:
			return OspConnectionNodeType.NodeInterface;
		}
	}
}
