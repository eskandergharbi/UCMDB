package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NetStatusComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class FourGGlobalForm extends AbstractAceElementEditComponent<InvENodeB>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TextField objectIdField;
	private TextField nodeBNameField;
	private ENodeBType eNodeBType;
 	
	public FourGGlobalForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvENodeBService(),elementObjectId,possibleNodeType); 
		
		
	}
	
	public ENodeBType geteNodeBType() {
		return eNodeBType;
	}

	public void seteNodeBType(ENodeBType eNodeBType) {
		this.eNodeBType = eNodeBType;
	}

	@Override
	protected PointElementType getPointElementType() {
 		return PointElementType.eNodeB;
	}

	@Override
	protected Component getElementPropertiesLayout() {
 		 super.getElementPropertiesLayout();
 		objectIdField = new TextField(UcmdbConstant.OBJECT_ID);
        nodeBNameField = new TextField(UcmdbConstant.ENODEB_NAME);
        
        objectIdField.setWidthFull();
        nodeBNameField.setWidthFull();
        
        
       invElementBinder.forField(objectIdField).bind(InvENodeB::getObjectId, InvENodeB::setObjectId);
       invElementBinder.forField(nodeBNameField).bind(InvENodeB::getName, InvENodeB::setName);
		
		if(editedElement!=null) {
			invElementBinder.readBean(editedElement);
		}
		
		else if (editedElement == null && eNodeBType != null) {
			nodeBNameField.setValue("");
			objectIdField.setValue("");
		}
		elementPropertiesformLayout.add(nodeBNameField,objectIdField);
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
      	addCommonFields();
      	
      	invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvNode::getInvNetStatus,
				InvNode::setInvNetStatus);
		invElementBinder.forField(netStatusComponent.getProvisionnedDate())
		.withConverter(new LocalDateTimeToLocalDateConverter())
		.bind(InvNode::getProvisionedDate, InvNode::setProvisionedDate);
		
      	
		elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());

		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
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
	protected InvENodeB loadElement(String elementObjectId) {
		
		if (elementObjectId != null) {
			 if(PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs =  UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(ranBs.getId(), getSelectedVersionId());
				  if(this.editedElement==null)
				    	this.editedElement=new InvENodeB();
				eNodeBType = UcmdbServices.getInstance().geteNodeBTypeService().findByRoleTypeContainer(ranBs.getTypeId());
				this.editedElement.setType(eNodeBType);
				this.editedElement.setInvSite(ranBs.getInvSite());
			 }
		}
		
		invElementBinder = new Binder<InvENodeB>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	
	
}
