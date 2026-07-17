package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.io.File;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.nodeinterface.ElementCustomizedAttributeDto;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class CustomizedConfigurationTemplateEditComponent
		extends AbstractAceElementEditComponent<ElementCustomizedAttribute> {

	private TextField nameField;
	private TextField idField;
	private ComboBox<ElementCustomizedAttributeType> typeComboBox;
	private ComboBox<Role> roleComboBox;
	private Component defaultValueComponent;
	private TextField defaultCategoryField;
	private Checkbox autoImportedCheckBox;
	private Checkbox exportedCheckBox;
	private MultiComboBox<PossibleNodeType> attachedElementMultiCombo;

	private static final String NAME = getTranslation("ucmdb.customized.configuration.template.name");
	private static final String TYPE = getTranslation("ucmdb.customized.configuration.template.type");
	private static final String DEFAULT_VALUE = getTranslation("ucmdb.customized.configuration.template.default.value");
	private static final String DEFAULT_CATEGORY = getTranslation(
			"ucmdb.customized.configuration.template.default.category");
	private static final String ROLE = getTranslation("ucmdb.customized.configuration.template.role");
	private static final String AUTO_IMPORTED = getTranslation("ucmdb.customized.configuration.template.auto.imported");
	private static final String EXPORTED = getTranslation("ucmdb.customized.configuration.template.exported");
	private static final String ATTACHED_ELEMENT = getTranslation(
			"ucmdb.customized.configuration.template.attached.element");

	private static final long serialVersionUID = 5092358537040033938L;

	private ElementCustomizedAttributeDto dto;

	Set<PossibleNodeType> possibleNodeTypes;

	public CustomizedConfigurationTemplateEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getElementCustomizedAttributeService(), elementId, PossibleNodeType.GSM_LAC,
				gmapBuilder, ElementCustomizedAttribute.class);
		dto = new ElementCustomizedAttributeDto();
		possibleNodeTypes = new HashSet<>();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		Set<String> extensions = new HashSet<String>();

		if (editedElement.getDocumentExtensions() != null) {
			StringTokenizer st = new StringTokenizer(editedElement.getDocumentExtensions(), ",");
			while (st.hasMoreTokens())
				extensions.add(st.nextToken());
		}

		if (editedElement.getId() != null) {
			Set<ElementAdditionalInfoFixed> infos = UcmdbServices.getInstance().getElementAdditionalInfoFixedService()
					.findByFixedRefAndVersionId(editedElement.getId(), getSelectedVersionId()).stream()
					.collect(Collectors.toSet());

			for (ElementAdditionalInfoFixed info : infos)
				if (info.getDocument() != null) {
					String extension = getFileNameSuffix(info.getValue());
					if (!extensions.isEmpty() && !extensions.contains(extension) && !extensions.contains("*"))
						throw new UcmdbException(UcmdbI18nManager.getTextParam(
								"message.CustomizedConfigurationTemplatePanelManager.invalidExtensions", extension));
				}
		}

		if (editedElement.getId() != null) {
			dto.setId(editedElement.getId());
			if (dto.getName() == null)
				dto.setName(editedElement.getName());
			if (dto.getType() == null)
				dto.setType(editedElement.getType());
			if (dto.getDefaultValue() == null)
				dto.setDefaultValue(editedElement.getDefaultValue());
			if (dto.getDefaultCategory() == null)
				dto.setDefaultCategory(editedElement.getDefaultCategory());
			if (dto.getRole() == null)
				dto.setRole(editedElement.getRole());
			if (dto.getDocumentExtensions() == null)
				dto.setDocumentExtensions(editedElement.getDocumentExtensions());
			dto.setAutoImported(editedElement.isAutoImported());
			dto.setDefaultImportedAndExported(editedElement.isDefaultImportedAndExported());

			if (possibleNodeTypes != null && possibleNodeTypes.size() > 0)
				dto.setNodeTypes(possibleNodeTypes);
			else
				dto.setNodeTypes(UcmdbServiceProvider.getInstance().getAdditionalInfoAttributeTypeService()
						.getAttachedElements(editedElement.getId()));
		}

		UcmdbServices.getInstance().getElementCustomizedAttributeService().saveElementCustomizedAttribute(dto);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("settings/templates/customized-configuration-templates/"
//					+ this.editedElement.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.SETTINGS_TEMPLATES_CUSTOMIZED_CONFIGURATION);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Gsm_Lac;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		possibleNodeTypes = new HashSet<>();

		idField = new TextField();
		idField.setVisible(false);

		nameField = new TextField(NAME);
		nameField.setWidthFull();

		typeComboBox = new ComboBox<ElementCustomizedAttributeType>(TYPE);
		typeComboBox.setItems(ElementCustomizedAttributeType.values());
		typeComboBox.setWidthFull();

		defaultCategoryField = new TextField(DEFAULT_CATEGORY);
		defaultCategoryField.setWidthFull();

		roleComboBox = new ComboBox<Role>(ROLE);
		roleComboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchRole());
		roleComboBox.setWidthFull();

		autoImportedCheckBox = new Checkbox(AUTO_IMPORTED);
		exportedCheckBox = new Checkbox(EXPORTED);

		attachedElementMultiCombo = new MultiComboBox<PossibleNodeType>(ATTACHED_ELEMENT);
		attachedElementMultiCombo.setItems(PossibleNodeType.values());
		attachedElementMultiCombo.setWidthFull();

		invElementBinder.forField(idField).bind(ElementCustomizedAttribute::getId, (item, value) -> {
			item.setId(value);
			if (dto != null)
				dto.setId(value);
		});

		invElementBinder.forField(nameField).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServices.getInstance().getElementCustomizedAttributeService().validateName(idField.getValue(),
						value);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}
		}).bind(ElementCustomizedAttribute::getName, (item, value) -> {
			item.setName(value);
			if (dto != null)
				dto.setName(value);
		});

		invElementBinder.forField(typeComboBox).asRequired().withValidator((value, context) -> {
			if (value != null)
				return ValidationResult.ok();
			else
				return ValidationResult.error("Type Should be filled");
		}).bind(ElementCustomizedAttribute::getType, (item, value) -> {
			item.setType(value);
			if (dto != null)
				dto.setType(value);
		});
		invElementBinder.forField(defaultCategoryField).bind(ElementCustomizedAttribute::getDefaultCategory,
				(item, value) -> {
					item.setDefaultCategory(value);
					if (dto != null)
						dto.setDefaultCategory(value);
				});
		invElementBinder.forField(roleComboBox).bind(item -> {
			if (item.getRole() != null)
				if (UcmdbServiceProvider.getInstance().getRoleService().findByRoleName(item.getRole()) != null)
					return UcmdbServiceProvider.getInstance().getRoleService().findByRoleName(item.getRole());
				else
					return UcmdbServiceProvider.getInstance().getRoleService().loadById(item.getRole());
			return null;
		}, (item, value) -> {

			item.setRole(value.getRoleName());
			if (dto != null)
				dto.setRole(value.getRoleName());
		});
		invElementBinder.forField(autoImportedCheckBox).bind(ElementCustomizedAttribute::isAutoImported,
				(item, value) -> {
					item.setAutoImported(value);
					if (dto != null)
						dto.setAutoImported(value);
				});
		invElementBinder.forField(exportedCheckBox).bind(ElementCustomizedAttribute::isDefaultImportedAndExported,
				(item, value) -> {
					item.setDefaultImportedAndExported(value);
					if (dto != null)
						dto.setDefaultImportedAndExported(value);
				});

		invElementBinder.forField(attachedElementMultiCombo).bind(item -> {
			possibleNodeTypes.addAll(UcmdbServiceProvider.getInstance().getAdditionalInfoAttributeTypeService()
					.getAttachedElements(item.getId()));

			return possibleNodeTypes;
		}, (item, value) -> {
			possibleNodeTypes.addAll(value);
			if (dto != null)
				dto.setNodeTypes(possibleNodeTypes);
		});

		typeComboBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				elementPropertiesformLayout.removeAll();

				if (listener.getValue().equals(ElementCustomizedAttributeType.Document))
					elementPropertiesformLayout.add(nameField, typeComboBox, defaultCategoryField, roleComboBox,
							autoImportedCheckBox, exportedCheckBox, attachedElementMultiCombo);
				else {
					if (listener.getValue().equals(ElementCustomizedAttributeType.Integer)) {
						getIntDefaultValue().clear();
						defaultValueComponent = getIntDefaultValue();
					} else if (listener.getValue().equals(ElementCustomizedAttributeType.Real)) {
						getDoubleDefaultValue().clear();
						defaultValueComponent = getDoubleDefaultValue();
					} else if (listener.getValue().equals(ElementCustomizedAttributeType.String)) {
						getTextDefaultValue().clear();
						defaultValueComponent = getTextDefaultValue();
					} else if (listener.getValue().equals(ElementCustomizedAttributeType.Date)) {
						getDateDefaultValue().clear();
						defaultValueComponent = getDateDefaultValue();
					} else if (listener.getValue().equals(ElementCustomizedAttributeType.Boolean)) {
						getBooleanDefaultValue().clear();
						defaultValueComponent = getBooleanDefaultValue();
					}
				}
				elementPropertiesformLayout.add(nameField, typeComboBox, defaultValueComponent, defaultCategoryField,
						roleComboBox, autoImportedCheckBox, exportedCheckBox, attachedElementMultiCombo);
			}
		});

		defaultValueComponent = new TextField(DEFAULT_VALUE);

		if (editedElement.getType() == null) {
			typeComboBox.setValue(ElementCustomizedAttributeType.String);

			elementPropertiesformLayout.add(nameField, typeComboBox, defaultValueComponent, defaultCategoryField,
					roleComboBox, autoImportedCheckBox, exportedCheckBox, attachedElementMultiCombo);
		} else {
			if (typeComboBox.getValue().equals(ElementCustomizedAttributeType.String))
				defaultValueComponent = fillTextDefaultValue();
			else if (typeComboBox.getValue().equals(ElementCustomizedAttributeType.Integer))
				defaultValueComponent = fillIntDefaultValue();
			else if (typeComboBox.getValue().equals(ElementCustomizedAttributeType.Real))
				defaultValueComponent = fillDoubleDefaultValue();
			else if (typeComboBox.getValue().equals(ElementCustomizedAttributeType.Boolean))
				defaultValueComponent = fillBooleanDefaultValue();
			else if (typeComboBox.getValue().equals(ElementCustomizedAttributeType.Date))
				defaultValueComponent = fillDateDefaultValue();

			elementPropertiesformLayout.add(nameField, typeComboBox, defaultValueComponent, defaultCategoryField,
					roleComboBox, autoImportedCheckBox, exportedCheckBox, attachedElementMultiCombo);
		}

		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected ElementCustomizedAttribute loadElementDataById(String elementId) {
		if (elementId != null) {
			editedElement = UcmdbServices.getInstance().getElementCustomizedAttributeService()
					.findElementByName(elementId).orElse(null);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new ElementCustomizedAttribute();
		}
		invElementBinder = new Binder<ElementCustomizedAttribute>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected ElementCustomizedAttribute loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getElementCustomizedAttributeService()
					.findElementByName(elementObjectId).orElse(null);
		else
			this.editedElement = new ElementCustomizedAttribute();

		invElementBinder = new Binder<ElementCustomizedAttribute>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public static String getFileNameSuffix(String sFilename) {
		File pOriginalFile = new File(sFilename);
		String sPrefix = pOriginalFile.getName();
		int indexlastDot = sPrefix.lastIndexOf('.');

		if (indexlastDot > -1)
			return sPrefix.substring(indexlastDot + 1);

		return "";
	}

	private IntegerField getIntDefaultValue() {
		IntegerField data = new IntegerField(DEFAULT_VALUE);

		data.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (dto != null)
					dto.setDefaultValue(listener.getValue().toString());
		});

		return data;
	}

	private IntegerField fillIntDefaultValue() {
		IntegerField data = getIntDefaultValue();
		data.setValue(Integer.parseInt(editedElement.getDefaultValue()));
		return data;
	}

	private NumberField getDoubleDefaultValue() {
		NumberField data = new NumberField(DEFAULT_VALUE);

		data.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (dto != null)
					dto.setDefaultValue(listener.getValue().toString());
		});

		return data;
	}

	private NumberField fillDoubleDefaultValue() {
		NumberField data = getDoubleDefaultValue();
		data.setValue(Double.parseDouble(editedElement.getDefaultValue()));
		return data;
	}

	private TextField getTextDefaultValue() {
		TextField data = new TextField(DEFAULT_VALUE);

		data.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (dto != null)
					dto.setDefaultValue(listener.getValue().toString());
		});

		return data;
	}

	private TextField fillTextDefaultValue() {
		TextField data = getTextDefaultValue();
		if (editedElement.getDefaultValue() != null)
			data.setValue(editedElement.getDefaultValue());
		return data;
	}

	private Checkbox getBooleanDefaultValue() {
		Checkbox data = new Checkbox(DEFAULT_VALUE);

		data.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (dto != null)
					dto.setDefaultValue(listener.getValue().toString());
		});

		return data;
	}

	private Checkbox fillBooleanDefaultValue() {
		Checkbox data = getBooleanDefaultValue();
		data.setValue(Boolean.parseBoolean(editedElement.getDefaultValue()));
		return data;
	}

	private DatePicker getDateDefaultValue() {
		DatePicker data = new DatePicker(DEFAULT_VALUE);

		data.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (dto != null)
					dto.setDefaultValue(listener.getValue().toString());
		});

		return data;
	}

	private DatePicker fillDateDefaultValue() {
		DatePicker data = getDateDefaultValue();
		data.setValue(LocalDate.parse(editedElement.getDefaultValue()));
		return data;
	}
}