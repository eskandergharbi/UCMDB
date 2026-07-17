package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RepeaterType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.MultiValueFieldView;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class RepeaterEditComponent extends AbstractAceElementEditComponent<InvRepeater>{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6025917839609190769L;
	private TextField nameField,elementnodeIdField,objectIdField,vswrTextField;
	private ComboBox<RepeaterType> repeaterTypeComboBox;
	private DatePicker insertDate;
	private DatePicker updateDate;
	private TextField insertedBy;
	private TextField updatedBy;
	private ComboBox<InvSite> siteObjectdField;
	private static final String NAME = getTranslation("ucmdb.form.repeater.name");
	private static final String OBJECTID = getTranslation("ucmdb.form.repeater.object.id");
	private static final String TYPE_OF_REPEATER = getTranslation("ucmdb.form.repeater.type");
	private static final String ID = getTranslation("ucmdb.form.repeater.id");
	private static final String VSWR = getTranslation("ucmdb.form.repeater.vswr");
	private static final String TYPE_REQUIRED = getTranslation("ucmdb.form.repeater.type.required");
	private static final String SITE_REQUIRED = getTranslation("ucmdb.form.repeater.site.required");
	private static final String NAME_REQUIRED = getTranslation("ucmdb.form.repeater.name.required");
	private static final String OBJECT_ID_REQUIRED = getTranslation("ucmdb.form.repeater.objectid.required");
	
	
	
	public RepeaterEditComponent(String elementObjectId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvRepeaterService(),elementObjectId,PossibleNodeType.Repeater,gmapBuilder,InvRepeater.class);

	}

	@Override
	protected void saveAction() throws UcmdbException {
		
			UcmdbServices.getInstance().getRepeaterService().saveRepeater(editedElement, getSelectedVersionId(),false);
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/repeater/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_REPEATER);
		 
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		nameField = new TextField(NAME);
		nameField.setWidthFull();
		elementnodeIdField = new TextField(ID);
		elementnodeIdField.setWidthFull();
		objectIdField = new TextField(OBJECTID);
		objectIdField.setWidthFull();
		vswrTextField = new TextField(VSWR);
		vswrTextField.setWidthFull();
		
		repeaterTypeComboBox = new ComboBox<RepeaterType>(TYPE_OF_REPEATER); 
		repeaterTypeComboBox.setWidthFull();
		
		repeaterTypeComboBox.setItemLabelGenerator(new ItemLabelGenerator<RepeaterType>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(RepeaterType item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		repeaterTypeComboBox.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchRepeaterTypes());

		insertDate = new DatePicker(UcmdbConstant.INSERT_DATE);
		insertDate.setWidthFull();
		insertDate.setReadOnly(true);

		updateDate = new DatePicker(UcmdbConstant.UPDATE_DATE);
		updateDate.setWidthFull();
		updateDate.setReadOnly(true);

		insertedBy = new TextField(UcmdbConstant.INSERTED_BY);
		insertedBy.setWidthFull();
		insertedBy.setReadOnly(true);

		updatedBy = new TextField(UcmdbConstant.UPDATED_BY);
		updatedBy.setWidthFull();
		updatedBy.setReadOnly(true);
		
		siteObjectdField = new ComboBox<InvSite>(UcmdbConstant.SITE_OBJECT_ID); 
		siteObjectdField.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		siteObjectdField.setWidthFull();
		siteObjectdField.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId()));
		siteObjectdField.setValue(editedElement.getInvSite());
		siteObjectdField.addValueChangeListener(listener -> {
			initMap();
		});
		
		invElementBinder.forField(siteObjectdField).asRequired().withValidator((v, c) -> {
			if (v == null || v.getId() == null)
				return ValidationResult.error(SITE_REQUIRED);
			return ValidationResult.ok();
		}).bind(InvNode::getInvSite, InvNode::setInvSite);

		invElementBinder.forField(repeaterTypeComboBox).asRequired().withValidator((v, c) -> {
			if (v == null || v.getId() == null)
				return ValidationResult.error(TYPE_REQUIRED);
			return ValidationResult.ok();
		}).bind(InvRepeater::getRepeaterType, InvRepeater::setRepeaterType);
		
		invElementBinder.forField(nameField).asRequired(NAME_REQUIRED).bind(InvRepeater::getName, InvRepeater::setName);
		invElementBinder.forField(objectIdField).asRequired(OBJECT_ID_REQUIRED).bind(InvRepeater::getObjectId, InvRepeater::setObjectId);
		invElementBinder.forField(elementnodeIdField).bind(InvRepeater::getElementNodeId, InvRepeater::setElementNodeId);
		invElementBinder.forField(vswrTextField).bind(InvRepeater::getVswr, InvRepeater::setVswr);
	    invElementBinder.forField(insertedBy).bind(InvRepeater::getInsertBy, InvRepeater::setInsertBy);
		invElementBinder.forField(updatedBy).bind(InvRepeater::getChangedby, InvRepeater::setChangedby);
		invElementBinder.forField(insertDate).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvRepeater::getInsertdate, InvRepeater::setInsertdate);
		invElementBinder.forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvRepeater::getChangedate, InvRepeater::setChangedate);
		
		elementPropertiesformLayout.add(nameField, objectIdField, elementnodeIdField,siteObjectdField, repeaterTypeComboBox,
				vswrTextField);
		
		addCommonFields();
		elementPropertiesformLayout.add(insertDate,updateDate,insertedBy,updatedBy,new MultiValueFieldView());
		elementPropertiesformLayout.add();
		elementDetailsLayout.add( new VerticalLayout(elementPropertiesformLayout));
		elementDetailsLayout.addClassName("verticalLayout-resize");
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		return editedElement.getInvNetStatus();
	}
	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Repeater;
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvRepeater loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvRepeaterService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			this.isEditView=true;
		} else {
			this.isEditView=false;
			editedElement = new InvRepeater();
		}
		invElementBinder = new Binder<InvRepeater>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	@Override
	protected InvRepeater loadElementDataById(String elementId) {
		if (elementId != null)
			editedElement = this.entityService.loadById(elementId);
		invElementBinder = new Binder<InvRepeater>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
