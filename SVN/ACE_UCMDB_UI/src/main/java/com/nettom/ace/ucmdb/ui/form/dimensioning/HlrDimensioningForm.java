package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.binder.Binder;

public class HlrDimensioningForm extends AbstractAceElementEditComponent<InvHlr> {

	public static final String MAX_THROUGHPUT = getTranslation("ucmdb.form.hlr.max_subscribers");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private HlrType hlrType;

	private IntegerField txtMaxSubscribers;
	public HlrDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvHlrService(), elementObjectId, possibleNodeType);
		txtMaxSubscribers = new IntegerField(MAX_THROUGHPUT);
		txtMaxSubscribers.setWidthFull();

		invElementBinder.forField(txtMaxSubscribers)
		.withNullRepresentation(null)
		.withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields",MAX_THROUGHPUT))
		.bind(InvHlr::getMaxNbSubscribers, InvHlr::setMaxNbSubscribers);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && hlrType != null) {
			if (hlrType.getMaxNbSubscribers() != null)
				txtMaxSubscribers.setValue(hlrType.getMaxNbSubscribers());
		}

		elementPropertiesformLayout.add(txtMaxSubscribers);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public Binder<InvHlr> getBinder() {
		return invElementBinder;
	}

	public HlrType gethlrType() {
		return hlrType;
	}

	public InvHlr getInvHlr() {
		return editedElement;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.HLR;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvHlr loadElement(String elementObjectId) {

		if (PossibleNodeType.HLR.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvHlrService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				hlrType = UcmdbServices.getInstance().getHlrTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvHlr>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		if (invElementBinder.isValid()) {
			invElementBinder.writeBeanIfValid(editedElement);
			UcmdbServices.getInstance().getHlrService().saveDimensioningHlr(editedElement, getSelectedVersionId());
		}
	}

	public void sethlrType(HlrType hlrType) {
		this.hlrType = hlrType;
	}

	public void setInvHlr(InvHlr invHlr) {
		this.editedElement = invHlr;
	}

}
