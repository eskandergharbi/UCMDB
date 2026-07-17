package com.nettom.ace.ucmdb.ui.form;

import java.util.Arrays;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.validator.StringLengthValidator;

public class PassiveCategoryStatusConfigurationEditForm extends AbstractAceElementEditComponent<PassiveElementStatus> {

	private static final long serialVersionUID = -3973255299552827269L;

	private TextField categoryNameField;
	private TextField descriptionField;
	private TextField id;

	private static final String NAME = getTranslation("ucmdb.view.edit.passive-category.staus.configuration.name");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.invpassive-category.catalog.description");

	public PassiveCategoryStatusConfigurationEditForm(String elementObjectId) {
		super(UcmdbServices.getInstance().getPassiveElementStatusService(), elementObjectId,
				PossibleNodeType.PassiveCategory);
	}

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		List<PassiveElementStatus> lst = Arrays.asList(this.editedElement);

		UcmdbServices.getInstance().getPassiveElementStatusService().savePassiveElementStatus(lst,
				getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate(
//					"settings/passive_category/status-configuration/" + this.editedElement.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.SETTINGS_PASSIVE_STATUS_CONFIGURATION);
		}
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		id = new TextField("id");
		id.setVisible(false);

		categoryNameField = new TextField(NAME);
		categoryNameField.setWidthFull();

		descriptionField = new TextField(DESCRIPTION);
		descriptionField.setWidthFull();

		invElementBinder.forField(id).bind(PassiveElementStatus::getId, (passiveElementStatus, value) -> {
			if (!"".equals(value.trim()))
				passiveElementStatus.setId(value.trim());
		});

		invElementBinder.forField(categoryNameField)
				.withValidator((new StringLengthValidator("Category name cannot be empty", 1, null)))
				.bind(PassiveElementStatus::getName, PassiveElementStatus::setName);

		invElementBinder.forField(descriptionField).bind(PassiveElementStatus::getDescription,
				PassiveElementStatus::setDescription);
		setWidthFull();
		elementPropertiesformLayout.add(categoryNameField, descriptionField);

		return elementDetailsLayout;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected PassiveElementStatus loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			this.editedElement = UcmdbServiceProvider.getInstance().getPassiveElementStatusService()
					.findByName(elementObjectId);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			this.editedElement = new PassiveElementStatus();
		}

		this.invElementBinder = new Binder<>();
		this.invElementBinder.setBean(editedElement);
		return editedElement;
	}

}
