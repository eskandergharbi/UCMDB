package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class BscGlobalForm extends AbstractAceElementEditComponent<InvBsc>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private TextField bscNameField;
	private BscType bscType;
	private TextField objectIdField;

	public BscGlobalForm(String elementObjectId,PossibleNodeType possibleNodeType ) {
		super(UcmdbServices.getInstance().getInvBscService(),elementObjectId,possibleNodeType);
		objectIdField = new TextField(UcmdbConstant.OBJECT_ID);
		bscNameField = new TextField(UcmdbConstant.Bsc_NAME);
		objectIdField.setWidthFull();
		bscNameField.setWidthFull();
		invElementBinder.forField(objectIdField).bind(InvBsc::getObjectId, InvBsc::setObjectId);
		invElementBinder.forField(bscNameField).bind(InvBsc::getName, InvBsc::setName);
		if(editedElement!=null) {
			invElementBinder.readBean(editedElement);
		}else if (editedElement == null && bscType != null) {
			bscNameField.setValue("");
			objectIdField.setValue("");
		}
		elementPropertiesformLayout.add(bscNameField,objectIdField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public BscType getbscType() {
		return bscType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvBsc loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if(PossibleNodeType.SRanController.equals(nodeType)) {
				InvSRanController sranController =  UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(sranController.getId(), getSelectedVersionId());
				if(editedElement == null) {
					editedElement = new InvBsc();
				}
			}
		}
		invElementBinder = new Binder<InvBsc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {

	}
	public void setbscType(BscType bscType) {
		this.bscType = bscType;
	}
}
