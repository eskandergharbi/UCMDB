package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.binder.Binder;

public class GgsnDimensioningForm extends AbstractAceElementEditComponent<InvGgsn> {

	public static final String MAX_THROUGHPUT = getTranslation("ucmdb.form.ggsn.max_throughput");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private GgsnType GgsnType;

	private IntegerField txtMaxThroughput;
	public GgsnDimensioningForm(String elementObjectId) {
		super(UcmdbServices.getInstance().getInvGgsnService(),elementObjectId,PossibleNodeType.GGSN);

		txtMaxThroughput = new IntegerField(MAX_THROUGHPUT);
		txtMaxThroughput.setWidthFull();

		invElementBinder.forField(txtMaxThroughput)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	       UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_THROUGHPUT))
		.bind(InvGgsn::getMaxNbThroughput, InvGgsn::setMaxNbThroughput);
		
		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && GgsnType != null) {
			if (GgsnType.getMaxNbThroughput() != null) txtMaxThroughput.setValue(GgsnType.getMaxNbThroughput());
		}

		elementPropertiesformLayout.add(txtMaxThroughput);
		storeOriginalValues(elementPropertiesformLayout.getChildren());

	}
	public Binder<InvGgsn> getBinder() {
		return invElementBinder;
	}

	public GgsnType getGgsnType() {
		return GgsnType;
	}
	public InvGgsn getInvGgsn() {
		return editedElement;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.GGSN;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvGgsn loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvGgsnService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
		if(editedElement.getTypeId()!=null)
			GgsnType = UcmdbServices.getInstance().getGgsnTypeService().loadById(editedElement.getTypeId());

		invElementBinder = new Binder<InvGgsn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getGgsnService().saveDimensioningGgsn(editedElement, getSelectedVersionId());
	    }
	}

	public void setGgsnType(GgsnType GgsnType) {
		this.GgsnType = GgsnType;
	}

	public void setInvGgsn(InvGgsn invGgsn) {
		this.editedElement = invGgsn;
	}

}
