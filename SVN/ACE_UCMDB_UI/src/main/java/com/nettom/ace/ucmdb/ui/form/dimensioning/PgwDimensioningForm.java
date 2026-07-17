package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.binder.Binder;

public class PgwDimensioningForm extends AbstractAceElementEditComponent<InvPgw>{

	public static final String MAX_THROUGHPUT = getTranslation("ucmdb.form.pgw.max_throughput");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private PgwType pgwType;

	private IntegerField txtMaxThroughput;

	public PgwDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvPgwService(), elementObjectId, possibleNodeType);
		txtMaxThroughput = new IntegerField(MAX_THROUGHPUT);
		txtMaxThroughput.setWidthFull();

		
		invElementBinder.forField(txtMaxThroughput)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	      UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_THROUGHPUT))
		.bind(InvPgw::getMaxNbThroughput, InvPgw::setMaxNbThroughput);
		
		
		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && pgwType != null) {
			if (pgwType.getMaxNbThroughput() != null) txtMaxThroughput.setValue(pgwType.getMaxNbThroughput());
		}

		elementPropertiesformLayout.add(txtMaxThroughput);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}
	public Binder<InvPgw> getBinder() {
		return invElementBinder;
	}

	public InvPgw getInvPgw() {
		return editedElement;
	}
	public PgwType getPgwType() {
		return pgwType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.PGW;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvPgw loadElement(String elementObjectId) {
		if(PossibleNodeType.PGW.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvPgwService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			if(editedElement.getTypeId()!=null)
				pgwType = UcmdbServices.getInstance().getPgwTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvPgw>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getPgwService().saveDimensioningPgw(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvPgw(InvPgw editedElement) {
		this.editedElement = editedElement;
	}

	public void setPgwType(PgwType pgwType) {
		this.pgwType = pgwType;
	}
}
