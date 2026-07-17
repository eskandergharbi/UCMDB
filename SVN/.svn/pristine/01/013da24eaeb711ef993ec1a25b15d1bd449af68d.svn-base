package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NetStatusComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class ThreeGGlobalForm extends AbstractAceElementEditComponent<InvNodeB>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TextField objectIdField;
	private TextField nodeBNameField;
	private NodeBType nodeBType;
 	
	public ThreeGGlobalForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvNodeBService(), elementObjectId, possibleNodeType);
		

	}


	public NodeBType getNodeBType() {
		return nodeBType;
	}

	public void setNodeBType(NodeBType nodeBType) {
		this.nodeBType = nodeBType;
	}

	

	@Override
	protected PointElementType getPointElementType() {
 		return PointElementType.NodeB;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean includeMap() {
 		return false;
	}


	@Override
	protected InvNodeB loadElement(String elementObjectId) {
		
		if (elementObjectId != null) {
			 if(PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs =  UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(ranBs.getId(), getSelectedVersionId());
			    if(this.editedElement==null)
			    	this.editedElement=new InvNodeB();
				nodeBType = UcmdbServices.getInstance().getNodeBTypeService().findByRoleTypeContainer(ranBs.getTypeId());
			
				this.editedElement.setType(nodeBType);
				this.editedElement.setInvSite(ranBs.getInvSite());
			 }
		}
		invElementBinder = new Binder<InvNodeB>();
		invElementBinder.setBean
		(editedElement);
		return editedElement;
	}
	
	@Override
	protected Component getElementPropertiesLayout() {
 		 super.getElementPropertiesLayout();
 		objectIdField = new TextField(UcmdbConstant.OBJECT_ID);
		nodeBNameField = new TextField(UcmdbConstant.NODEB_NAME);

		objectIdField.setWidthFull();
		nodeBNameField.setWidthFull();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		elementPropertiesformLayout.add(nodeBNameField, objectIdField);
		addCommonFields();
		
		invElementBinder.forField(objectIdField).bind(InvNodeB::getObjectId, InvNodeB::setObjectId);
		invElementBinder.forField(nodeBNameField).bind(InvNodeB::getName, InvNodeB::setName);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		}

		else if (editedElement == null && nodeBType != null) {
			nodeBNameField.setValue("");
			objectIdField.setValue("");
		}
	
		invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvNode::getInvNetStatus,
				InvNode::setInvNetStatus);
		invElementBinder.forField(netStatusComponent.getProvisionnedDate())
		.withConverter(new LocalDateTimeToLocalDateConverter())
		.bind(InvNode::getProvisionedDate, InvNode::setProvisionedDate);
		
		elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());
		storeOriginalValues(elementPropertiesformLayout.getChildren());

		return elementDetailsLayout;
	}

}
