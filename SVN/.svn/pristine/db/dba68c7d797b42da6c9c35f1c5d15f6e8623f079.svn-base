package com.nettom.ace.ucmdb.ui.form.hqce;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.binder.Binder;

public class AdditionalInfoSection {

	private static final Logger logger = LoggerFactory.getLogger(AdditionalInfoSection.class);

	private static final String VALIDATION_MAX_LENGTH_KEY = "ucmdb.validation.maxlength";

	private final TextArea description;
	private final ComboBox<ActivationStatus> status;

	public AdditionalInfoSection(Binder<InvHqCeRelation> binder) {
		this.description = FieldFactory.createTextArea(getTranslation("ucmdb.form.hqce.description"),
				UcmdbConstant.MAX_DESCRIPTION_LENGTH);

		this.status = FieldFactory.createComboBox(getTranslation("ucmdb.form.hqce.status"));
		status.setItems(ActivationStatus.values());
		status.setItemLabelGenerator(item -> item != null ? item.name() : "");

		setupBindings(binder);
	}

	private void setupBindings(Binder<InvHqCeRelation> binder) {
		binder.forField(description)
				.withValidator(value -> value == null || value.length() <= description.getMaxLength(),
						(e) -> getTranslationWithParams(VALIDATION_MAX_LENGTH_KEY, description.getMaxLength()))
				.bind(InvHqCeRelation::getDescription, InvHqCeRelation::setDescription);

		binder.forField(status).withConverter(
				activationStatus -> activationStatus != null ? activationStatus.name() : null, stringValue -> {
					if (stringValue == null || stringValue.isEmpty()) {
						return null;
					}
					try {
						return ActivationStatus.valueOf(stringValue);
					} catch (IllegalArgumentException e) {
						logger.warn("Invalid status value: {}", stringValue);
						return null;
					}
				}).bind(InvHqCeRelation::getStatusName, InvHqCeRelation::setStatusName);
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private static String getTranslationWithParams(String key, Object... params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	public TextArea getDescription() {
		return description;
	}

	public ComboBox<ActivationStatus> getStatus() {
		return status;
	}
}
