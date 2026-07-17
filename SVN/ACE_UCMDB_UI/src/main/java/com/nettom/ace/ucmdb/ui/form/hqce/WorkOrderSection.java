package com.nettom.ace.ucmdb.ui.form.hqce;

import com.nettom.ace.ucmdb.domain.model.WOStatus;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class WorkOrderSection {

	private static final String VALIDATION_REQUIRED_KEY = "ucmdb.validation.required";

	private final TextField requestId;
	private final DatePicker createdDate;
	private final DatePicker lastModifiedDate;
	private final TextField submitter;
	private final TextField lastModifiedBy;
	private final ComboBox<WOStatus> woStatusDescription;

	public WorkOrderSection(Binder<InvHqCeRelation> binder) {
		this.requestId = FieldFactory.createTextField(getTranslation("ucmdb.form.hqce.request-id"));
		this.createdDate = new DatePicker(getTranslation("ucmdb.form.hqce.created-date"));
		this.lastModifiedDate = new DatePicker(getTranslation("ucmdb.form.hqce.last-modified-date"));
		this.submitter = FieldFactory.createReadOnlyTextField(getTranslation("ucmdb.form.hqce.submitter"));
		this.lastModifiedBy = FieldFactory.createReadOnlyTextField(getTranslation("ucmdb.form.hqce.last-modified-by"));
		this.woStatusDescription = FieldFactory.createComboBox(getTranslation("ucmdb.form.hqce.wo-status"));

		createdDate.setWidthFull();
		lastModifiedDate.setWidthFull();

		woStatusDescription.setItems(WOStatus.values());

		setupBindings(binder);
	}

	private void setupBindings(Binder<InvHqCeRelation> binder) {
		binder.forField(requestId).asRequired(
				e -> getTranslationWithParams(VALIDATION_REQUIRED_KEY, getTranslation("ucmdb.form.hqce.request-id")))
				.bind(InvHqCeRelation::getRequestId, InvHqCeRelation::setRequestId);

		binder.forField(createdDate).withConverter(new LocalDateToLocalDateTimeConverter())
				.bind(InvHqCeRelation::getInsertdate, InvHqCeRelation::setInsertdate);

		binder.forField(submitter).asRequired(
				e -> getTranslationWithParams(VALIDATION_REQUIRED_KEY, getTranslation("ucmdb.form.hqce.submitter")))
				.bind(InvHqCeRelation::getSubmitter, InvHqCeRelation::setSubmitter);

		binder.forField(lastModifiedBy)
				.asRequired(e -> getTranslationWithParams(VALIDATION_REQUIRED_KEY,
						getTranslation("ucmdb.form.hqce.last-modified-by")))
				.bind(InvHqCeRelation::getChangedby, InvHqCeRelation::setChangedby);

		binder.forField(woStatusDescription).bind(InvHqCeRelation::getWostatusdescription,
				InvHqCeRelation::setWostatusdescription);

		binder.forField(lastModifiedDate).withConverter(new LocalDateToLocalDateTimeConverter())
				.bind(InvHqCeRelation::getChangedate, InvHqCeRelation::setChangedate);
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private static String getTranslationWithParams(String key, Object... params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	public TextField getRequestId() {
		return requestId;
	}

	public DatePicker getCreatedDate() {
		return createdDate;
	}

	public DatePicker getLastModifiedDate() {
		return lastModifiedDate;
	}

	public TextField getSubmitter() {
		return submitter;
	}

	public TextField getLastModifiedBy() {
		return lastModifiedBy;
	}

	public ComboBox<WOStatus> getWoStatusDescription() {
		return woStatusDescription;
	}
}
