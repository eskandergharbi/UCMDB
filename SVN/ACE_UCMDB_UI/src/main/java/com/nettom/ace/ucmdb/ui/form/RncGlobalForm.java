package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class RncGlobalForm extends AbstractAceElementEditComponent<InvRnc> {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private TextField objectIdField;
	private TextField RncNameField;
	private RncType rncType;
	public RncGlobalForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvRncService(),elementObjectId,possibleNodeType);
		objectIdField = new TextField(UcmdbConstant.OBJECT_ID);
		RncNameField = new TextField(UcmdbConstant.Rnc_NAME);
		objectIdField.setWidthFull();
		RncNameField.setWidthFull();
		invElementBinder.forField(objectIdField).bind(InvRnc::getObjectId, InvRnc::setObjectId);
		invElementBinder.forField(RncNameField).bind(InvRnc::getName, InvRnc::setName);

		if(editedElement!=null) {
			invElementBinder.readBean(editedElement);
		}

		else if (editedElement == null && rncType != null) {
			RncNameField.setValue("");
			objectIdField.setValue("");
		}
		elementPropertiesformLayout.add(RncNameField,objectIdField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}
	@Override
	protected PointElementType getPointElementType() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	protected InvRnc loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			if(PossibleNodeType.SRanController.equals(nodeType)) {
				InvSRanController sranController =  UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());

				editedElement = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(sranController.getId(), getSelectedVersionId());
				if(editedElement == null) {
					editedElement = new InvRnc();
				}
				/* if(editedElement.getTypeId()!=null) */
					rncType = UcmdbServices.getInstance().getRncTypeService().findByRoleTypeContainer(sranController.getTypeId());
			}
		}
		invElementBinder = new Binder<InvRnc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	@Override
	protected void saveAction() throws UcmdbException {
		// TODO Auto-generated method stub

	}
}
