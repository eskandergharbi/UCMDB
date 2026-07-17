package com.nettom.ace.ucmdb.ui.form;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustConfConstraint.CustomizedProperyElement;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.service.view.InvAdditionalInformationService;
import com.nettom.ace.ucmdb.domain.utils.ElementCustomizableAttributeUtils;
import com.nettom.ace.ucmdb.domain.validation.BeanConverter;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;

public class InvElementAdditionalInformationEditForm extends CommonEditForm<InvAdditionalInformation> {

	private static final long serialVersionUID = 1L;

	private InvAdditionalInformationService service;

	private static final String VALUE = getTranslation("ucmdb.qos-profile.value");
	private static final String CATEGORY = getTranslation("ucmdb.form.zone.category");
	private static final String NOTE = getTranslation("ucmdb.view.note");
	private static final String ATTRIBUTE = getTranslation("ucmdb.view.router.edit.routing-protocol.attribute");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String ELEMENT_ADDITIONAL_INFO = getTranslation("ucmdb.view.element.additional.info");
	private static final String NEW = getTranslation("ucmdb.views.new");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	TextField attribute = new TextField();
	TextField category = new TextField();
	TextField note = new TextField();
	H3 title = new H3();
	TextField id = new TextField();
	TextField elementId = new TextField();

	private List<String> comboItems = new ArrayList<>();
	private ComboBox<String> combo = new ComboBox<String>();
	private TextField textField = new TextField();

	public InvElementAdditionalInformationEditForm(InvAdditionalInformationService service) {
		super();
		this.service = service;

		id.setLabel("id");
		id.setVisible(false);

		elementId.setLabel("Element Id");
		elementId.setVisible(false);

		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);

		attribute.setLabel(ATTRIBUTE);

		category.setLabel(CATEGORY);

		note.setLabel(NOTE);

		binder.forField(id).bind(InvAdditionalInformation::getAdditionalInfoId, (invAdditionalInformation, value) -> {
			if (!"".equals(value.trim()))
				invAdditionalInformation.setAdditionalInfoId(value.trim());
		});

		binder.forField(elementId).bind(InvAdditionalInformation::getElementId, (invAdditionalInformation, value) -> {
			if (!"".equals(value.trim()))
				invAdditionalInformation.setElementId(value.trim());
		});

		binder.forField(category).bind(InvAdditionalInformation::getCategory, InvAdditionalInformation::setCategory);
//		binder.forField(note).bind(InvAdditionalInformation::getNote, InvAdditionalInformation::setNote);
		binder.forField(note).bind((invElement) -> invElement.getNote() != null ? invElement.getNote() : "",
				(invElement, value) -> {
					if (value != null && !value.trim().isEmpty())
						invElement.setNote(value);
					else
						invElement.setNote(null);
				});
	}

	private boolean isNull(String value) {
		return value == null || value.isEmpty();
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public TextField getAttribute() {
		return attribute;
	}

	public void setAttribute(TextField attribute) {
//		this.attribute = attribute;
	}

	public TextField getCategory() {
		return category;
	}

	public void setCategory(TextField category) {
//		this.category = category;
	}

	public TextField getNote() {
		return note;
	}

	public void setNote(TextField note) {
//		this.note = note;
	}

	public void setItem(InvAdditionalInformation item, PossibleNodeType nodeType, boolean newCase) {
		Optional<ElementCustomizedAttribute> customizedAttributeOptional = UcmdbServices.getInstance()
				.getElementCustomizedAttributeService().findElementByName(item.getAttribute());
		this.removeAll();

//		horizontalValue.removeAll();
		if (item.getId() == null) {
			title.setText(NEW + " " + ELEMENT_ADDITIONAL_INFO);

			if (!customizedAttributeOptional.isPresent()) {
				TextField c = new TextField();
				c.setLabel(VALUE);

				this.add(this.getLayoutTitle(), 2);
				this.add(this.getAttribute(), c, this.getCategory(), note);

				this.getBinder().forField(c).bind(InvAdditionalInformation::getValue,
						InvAdditionalInformation::setValue);

				if (item.getValue() != null)
					c.setValue(item.getValue());
				else
					item.setValue("");
			}

			this.getAttribute().setEnabled(true);
		} else {
			title.setText(EDIT + " " + ELEMENT_ADDITIONAL_INFO);
			this.getAttribute().setEnabled(false);

			ElementCustomizedAttribute customizedAttribute = customizedAttributeOptional.orElse(null);
			if (customizedAttribute == null)
				customizedAttribute = new ElementCustomizedAttribute();

			switch (customizedAttribute.getType()) {
			case Boolean:
				Checkbox checkBox = createCheckBox(item.getValue());
				checkBox.addValueChangeListener(event -> {
					checkBox.setReadOnly(true);
					item.setValue(checkBox.getValue().toString());
				});

				this.add(this.getLayoutTitle(), 2);
				this.add(this.getAttribute(), checkBox, this.getCategory(), note);

				this.getBinder().forField(checkBox)
						.withConverter(checked -> checked ? "true" : "false", string -> "true".equals(string))
						.bind(InvAdditionalInformation::getValue, InvAdditionalInformation::setValue);
				break;

			case String:
			    if (customizedAttribute == null || customizedAttribute.getName() == null) {
			        textField = createTextField(item.getValue());
			        textField.addValueChangeListener(event -> {
			            if (textField.getValue() != null)
			                item.setValue(textField.getValue());
			            else
			                item.setValue("");
			        });

			        this.add(this.getLayoutTitle(), 2);
			        this.add(this.getAttribute(), textField, this.getCategory(), note);

			        this.getBinder().forField(textField)
			            .bind(InvAdditionalInformation::getValue, InvAdditionalInformation::setValue);
			        break;
			    }

			    comboItems = ElementCustomizableAttributeUtils.getComboListValues(
			        CustomizedProperyElement.STRING_COMBO,
			        customizedAttribute
			    );
			    if (comboItems.isEmpty()) {
			        textField = createTextField(item.getValue());

			        textField.addValueChangeListener(event -> {
			            if (textField.getValue() != null)
			                item.setValue(textField.getValue());
			            else
			                item.setValue("");
			        });

			        this.add(this.getLayoutTitle(), 2);
			        this.add(this.getAttribute(), textField, this.getCategory(), note);

			        this.getBinder().forField(textField)
			            .bind(InvAdditionalInformation::getValue, InvAdditionalInformation::setValue);
			    } else {
			        combo = createStringComponent(customizedAttribute, item.getValue());

			        combo.addValueChangeListener(event -> {
			            if (combo.getValue() != null)
			                item.setValue(combo.getValue().toString());
			            else
			                item.setValue("");
			        });

			        this.add(this.getLayoutTitle(), 2);
			        this.add(this.getAttribute(), combo, this.getCategory(), note);

			        this.getBinder().forField(combo)
			            .bind(InvAdditionalInformation::getValue, InvAdditionalInformation::setValue);
			    }
			    break;

			case Date:
				DatePicker dateComboBox = createDateExComboBox(item.getValue());
				dateComboBox.addValueChangeListener(event -> {
					dateComboBox.setReadOnly(true);
					item.setValue(dateComboBox.getValue().toString());
				});

				this.add(this.getLayoutTitle(), 2);
				this.add(this.getAttribute(), dateComboBox, this.getCategory(), note);

				this.getBinder().forField(dateComboBox)
						.withConverter(localDate -> localDate != null ? localDate.toString() : "",
								string -> string != null && !string.isEmpty() ? LocalDate.parse(string) : null)
						.bind(InvAdditionalInformation::getValue, InvAdditionalInformation::setValue);
				break;
			default:
				TextField field = new TextField(item.getValue());
				field.setLabel(VALUE);

				this.add(this.getLayoutTitle(), 2);
				this.add(this.getAttribute(), field, this.getCategory(), note);

				this.getBinder().forField(field).bind(InvAdditionalInformation::getValue,
						InvAdditionalInformation::setValue);
				break;
			}
		}

		binder.forField(attribute).withValidator((value, context) -> {
			try {
				if (!(isNull(value) && isNull(id.getValue()) && isNull(elementId.getValue())))
					service.validateName(id.getValue(), value, elementId.getValue(), newCase);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}
		}).bind(InvAdditionalInformation::getAttribute, InvAdditionalInformation::setAttribute);

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		if (nodeType != null)
			item.setElementType(nodeType.toElementType().toString());
//		item.setElementId(elementId);
	}

	public InvAdditionalInformation getItem(InvAdditionalInformation item, String elementId,
			PossibleNodeType nodeType) {
		if (item != null) {
			item.setElementId(elementId);
			item.setElementType(nodeType.toElementType().toString());
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		}
		return item;
	}

	private Checkbox createCheckBox(String val) {
		Checkbox box = new Checkbox();
		box.setLabel(VALUE);
		box.setValue(BeanConverter.toBooleanPrimitive(val));
		return box;
	}

	private ComboBox<String> createStringComponent(ElementCustomizedAttribute customizedAttribute, String value) {
		if (value != null && !value.isEmpty() && !comboItems.contains(value))
			comboItems.add(value);

		ComboBox<String> valueComboBox = new ComboBox<>(VALUE);
		valueComboBox.setItems(comboItems);

		value = value == null || value.isEmpty() ? null : value;
		valueComboBox.setValue(value);

		return valueComboBox;
	}

	private TextField createTextField(String value) {
		TextField field = new TextField(value);
		field.setLabel(VALUE);
		return field;
	}

	private DatePicker createDateExComboBox(String val) {
		DatePicker comboDate = new DatePicker();
		comboDate.setLabel(VALUE);
		comboDate.addValueChangeListener(event -> {
			LocalDate selectedDate = event.getValue();
			if (selectedDate != null) {
				Date date = Date.from(selectedDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());

				System.out.println("Parsed Date: " + date);
			} else
				System.out.println("No date selected.");
		});
		return comboDate;
	}
}
