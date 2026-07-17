package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class SgwDimensioningForm extends AbstractAceElementEditComponent<InvSgw>{

	public static final String MAX_THROUGHPUT = getTranslation("ucmdb.form.sgw.max_throughput");
	/**
	 *
	 */
	private static final long serialVersionUID = -1755769276823920192L;
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private SgwType sgwType;


	private NumberField txtMaxThroughput;

	public SgwDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvSgwService(), elementObjectId, possibleNodeType);

		txtMaxThroughput = new NumberField(MAX_THROUGHPUT);
		txtMaxThroughput.setWidthFull();
		invElementBinder = new Binder<>(InvSgw.class);

		invElementBinder.forField(txtMaxThroughput)
		 	.withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields",MAX_THROUGHPUT))
		    .bind(InvSgw::getMaxNbThroughput, InvSgw::setMaxNbThroughput);
		
		
		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && sgwType != null) {
			if (sgwType.getMaxNbThroughput() != null) txtMaxThroughput.setValue(sgwType.getMaxNbThroughput());
		}

		elementPropertiesformLayout.add(txtMaxThroughput);
		storeOriginalValues(elementPropertiesformLayout.getChildren());

	}
	public Binder<InvSgw> getBinder() {
		return invElementBinder;
	}

	public InvSgw getInvSgw() {
		return editedElement;
	}
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SGW;
	}

	public SgwType getSgwType() {
		return sgwType;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvSgw loadElement(String elementObjectId) {
		if(PossibleNodeType.SGW.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvSgwService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			if(editedElement.getTypeId()!=null)
				sgwType = UcmdbServices.getInstance().getSgwTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvSgw>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getsGWService().saveDimensioningSgw(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvSgw(InvSgw invSgw) {
		this.editedElement = invSgw;
	}

	public void setSgwType(SgwType sgwType) {
		this.sgwType = sgwType;
	}

}
