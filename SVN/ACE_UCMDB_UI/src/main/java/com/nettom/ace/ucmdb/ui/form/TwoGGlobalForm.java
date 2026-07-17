package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NetStatusComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class TwoGGlobalForm extends AbstractAceElementEditComponent<InvBts> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TextField objectIdField;
	private TextField btsNameField;
	private BtsType btsType;
 	
	public TwoGGlobalForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvBtsService(),elementObjectId,possibleNodeType);
	}
	
	public BtsType getBtsType() {
		return btsType;
	}

	public void setBtsType(BtsType btsType) {
		this.btsType = btsType;
	}

	@Override
	protected Component getElementPropertiesLayout() {
 		super.getElementPropertiesLayout();
 		
 		objectIdField = new TextField(UcmdbConstant.BTS_NAME);
        btsNameField = new TextField(UcmdbConstant.OBJECT_ID);
        
        objectIdField.setWidthFull();
        btsNameField.setWidthFull();
        
        
        invElementBinder.forField(objectIdField).bind(InvBts::getObjectId, InvBts::setObjectId);
        invElementBinder.forField(btsNameField).bind(InvBts::getName, InvBts::setName);
 
		
		if (editedElement == null && btsType != null) {
			btsNameField.setValue("");
			objectIdField.setValue("");
		}
		
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		elementPropertiesformLayout.add(btsNameField,objectIdField);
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
	protected PointElementType getPointElementType() {
 		return PointElementType.BTS;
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
	protected InvBts loadElement(String elementObjectId) {
		
		if (elementObjectId != null) {
			 if(PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs =  UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(ranBs.getId(), getSelectedVersionId());
			    if(editedElement==null)
			    	this.editedElement=new InvBts();
				btsType = UcmdbServices.getInstance().getBtsTypeService().findByRoleTypeContainer(ranBs.getTypeId());
				
				this.editedElement.setType(btsType);
				this.editedElement.setInvSite(ranBs.getInvSite());
			} 
		}
		invElementBinder = new Binder<InvBts>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
