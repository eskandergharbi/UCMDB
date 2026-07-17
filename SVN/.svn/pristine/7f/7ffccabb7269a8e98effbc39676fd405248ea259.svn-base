package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.binder.Binder;

public class HssDimensioningForm extends AbstractAceElementEditComponent<InvHss> {

	public static final String MAX_THROUGHPUT = getTranslation("ucmdb.form.hss.max_subscribers");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private HssType hssType;

	private IntegerField txtMaxSubscribers;
	public HssDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvHssService(), elementObjectId, possibleNodeType);
		txtMaxSubscribers = new IntegerField(MAX_THROUGHPUT);
		txtMaxSubscribers.setWidthFull();

		invElementBinder.forField(txtMaxSubscribers)
		.withNullRepresentation(null)
		.withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields",MAX_THROUGHPUT))
		.bind(InvHss::getMaxNbSubscribers, InvHss::setMaxNbSubscribers);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && hssType != null) {
			if (hssType.getMaxNbSubscribers() != null)
				txtMaxSubscribers.setValue(hssType.getMaxNbSubscribers());
		}

		elementPropertiesformLayout.add(txtMaxSubscribers);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public Binder<InvHss> getBinder() {
		return invElementBinder;
	}

	public HssType gethssType() {
		return hssType;
	}

	public InvHss getInvHss() {
		return editedElement;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.HSS;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvHss loadElement(String elementObjectId) {

		if (PossibleNodeType.HSS.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvHssService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				hssType = UcmdbServices.getInstance().getHssTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvHss>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		if (invElementBinder.isValid()) {
			invElementBinder.writeBeanIfValid(editedElement);
			UcmdbServices.getInstance().getHssService().saveDimensioningHss(editedElement, getSelectedVersionId());
		}
	}

	public void sethssType(HssType hssType) {
		this.hssType = hssType;
	}

	public void setInvHss(InvHss invHss) {
		this.editedElement = invHss;
	}

}

