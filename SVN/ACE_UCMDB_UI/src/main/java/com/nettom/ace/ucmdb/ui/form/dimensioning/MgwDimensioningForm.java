package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class MgwDimensioningForm extends AbstractAceElementEditComponent<InvMgw> {

	public static final String MAX_ERLANGS = getTranslation("ucmdb.form.mgw.maxErlangs");
	public static final String MGWBHCA = getTranslation("ucmdb.form.mgw.mgwbhca");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	public static final String SIMCALLSPERMGW = getTranslation("ucmdb.form.mgw.maxBscs");

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private NumberField MaxErlangs;
	private NumberField MgwBhca;
	private MgwType mgwType;

	private NumberField Simcallspermgw;
	public MgwDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMgwService(), elementObjectId, possibleNodeType);

		MaxErlangs = new NumberField(MAX_ERLANGS);
		MgwBhca = new NumberField(MGWBHCA);
		Simcallspermgw = new NumberField(SIMCALLSPERMGW);

		MaxErlangs.setWidthFull();
		MgwBhca.setWidthFull();
		Simcallspermgw.setWidthFull();

		invElementBinder.forField(MaxErlangs)
	    .withNullRepresentation(null)
	    .withConverter(
	        doubleValue -> doubleValue == null ? null : doubleValue.floatValue(),
	        floatValue -> floatValue == null ? null : floatValue.doubleValue()
	    )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_ERLANGS))
	    .bind(InvMgw::getMaxNbErlangs, InvMgw::setMaxNbErlangs);

		
		invElementBinder.forField(MgwBhca)
	    .withNullRepresentation(null)
	    .withConverter(
	        doubleValue -> doubleValue == null ? null : doubleValue.intValue(),
	        intValue -> intValue == null ? null : intValue.doubleValue()
	    )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MGWBHCA))
	    .bind(InvMgw::getMgwBhca, InvMgw::setMgwBhca);

		
		invElementBinder.forField(Simcallspermgw)
	    .withNullRepresentation(null)
	    .withConverter(
	        doubleValue -> doubleValue == null ? null : doubleValue.intValue(),
	        intValue -> intValue == null ? null : intValue.doubleValue()
	    )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", SIMCALLSPERMGW))
	    .bind(InvMgw::getSimCallsMgw, InvMgw::setSimCallsMgw);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && mgwType != null) {
			if (mgwType.getMaxNbErlangs() != null)
				MaxErlangs.setValue(mgwType.getMaxNbErlangs());
			if (mgwType.getMgwBhca() != null)
				MgwBhca.setValue(mgwType.getMgwBhca());
			if (mgwType.getSimCallsMgw() != null)
				Simcallspermgw.setValue(mgwType.getSimCallsMgw());
		}
		elementPropertiesformLayout.add(MaxErlangs);
		elementPropertiesformLayout.add(MgwBhca);
		elementPropertiesformLayout.add(Simcallspermgw);
		storeOriginalValues(elementPropertiesformLayout.getChildren());

	}

	public Binder<InvMgw> getBinder() {
		return invElementBinder;
	}

	public InvMgw getInvMgw() {
		return editedElement;
	}

	public MgwType getMgwType() {
		return mgwType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MGW;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvMgw loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvMgwService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				mgwType = UcmdbServices.getInstance().getMgwTypeService().loadById(editedElement.getTypeId());
		}
		invElementBinder = new Binder<InvMgw>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMgwService().saveDimensioningMgw(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvMgw(InvMgw invMgw) {
		this.editedElement = invMgw;
	}

	public void setMgwType(MgwType MgwType) {
		this.mgwType = MgwType;
	}
}
