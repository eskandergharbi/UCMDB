package com.nettom.ace.ucmdb.ui.form.networkserviceprovisioning;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class RequestDetailsSection {

	private static final String REQUEST_DETAILS = getTranslation("ucmdb.view.network.service.request-details");
	private static final String TECHNOLOGY = getTranslation("ucmdb.view.network.service.provisioning.technology");
	private static final String WO_NUMBER = getTranslation("ucmdb.view.network.service.provisioning.workorder-number");
	private static final String REQUEST_DATE = getTranslation("ucmdb.view.network.service.provisioning.request-date");
	private static final String WO_STATUS = getTranslation("ucmdb.view.network.service.provisioning.wo-status");
	private static final String SUBJECT = getTranslation("ucmdb.view.network.service.subject");
	private static final String REF_NO = getTranslation("ucmdb.view.network.service.ref-no");
	private static final String REQUEST_FROM = getTranslation("ucmdb.view.network.service.request-from");
	private static final String LETTER_REG_NO = getTranslation("ucmdb.view.network.service.letter-reg-no");
	private static final String REQUEST_VIA = getTranslation("ucmdb.view.network.service.request-via");
	private static final String NETWORK_VENDOR = getTranslation("ucmdb.view.network.service.network-vendor");

	private final TextField technology;
	private final NumberField workorderNumber;
	private final DateTimePicker requestDate;
	private final TextField networkVendor;
	private final ComboBox<NetStatus> woStatus;
	private final TextField subject;
	private final TextField refNo;
	private final TextField requestFrom;
	private final TextField letterRegNo;
	private final TextField requestVia;

	private final Binder<InvNetworkServiceProvisionning> binder;
	private NetworkServiceTechnology currentTechnology;
	private static final String REQUIRED = "ucmdb.validation.required";


	public RequestDetailsSection(Binder<InvNetworkServiceProvisionning> binder) {
		this.binder = binder;

		this.technology = buildTechnology();
		this.workorderNumber = buildWorkorderNumber(binder);
		this.requestDate = buildRequestDate(binder);
		this.networkVendor = buildNetworkVendor(binder);
		this.woStatus = buildWoStatus(binder);
		this.subject = buildSubject(binder);
		this.refNo = buildRefNo(binder);
		this.requestFrom = buildRequestFrom(binder);
		this.letterRegNo = buildLetterRegNo(binder);
		this.requestVia = buildRequestVia(binder);
	}

	private TextField buildTechnology() {
		return FieldFactory.createReadOnlyTextField(TECHNOLOGY);
	}

	private NumberField buildWorkorderNumber(Binder<InvNetworkServiceProvisionning> binder) {
		NumberField field = FieldFactory.createReadOnlyNumberField(WO_NUMBER);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getWorkOrderNbD,
				InvNetworkServiceProvisionning::setWorkOrderNbD);
		return field;
	}

	private DateTimePicker buildRequestDate(Binder<InvNetworkServiceProvisionning> binder) {
		DateTimePicker dateTimePicker = FieldFactory.createDateTimePicker(REQUEST_DATE);
		binder.forField(dateTimePicker).asRequired(e -> getTranslationWithParams(REQUIRED, REQUEST_DATE))
        .bind(InvNetworkServiceProvisionning::getRequestDate, InvNetworkServiceProvisionning::setRequestDate);
		return dateTimePicker;
	}

	private TextField buildNetworkVendor(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(NETWORK_VENDOR);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getNetworkVendor,
				InvNetworkServiceProvisionning::setNetworkVendor);
		return field;
	}

	private ComboBox<NetStatus> buildWoStatus(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<NetStatus> comboBox = FieldFactory.createNetStatusComboBox(WO_STATUS);
		List<NetStatus> netStatusList = UcmdbServices.getInstance().getNetStatusService()
				.findByNepStatusAttributeElementType(PointElementType.NETWORK_SERVICE_PROVISIONING);
		comboBox.setItems(netStatusList);
		binder.forField(comboBox).bind(InvNetworkServiceProvisionning::getWOStatus,
				InvNetworkServiceProvisionning::setWOStatus);
		return comboBox;
	}

	private TextField buildSubject(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(SUBJECT);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getSubject,
				InvNetworkServiceProvisionning::setSubject);
		return field;
	}

	private TextField buildRefNo(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(REF_NO);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getRefNo, InvNetworkServiceProvisionning::setRefNo);
		return field;
	}

	private TextField buildRequestFrom(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(REQUEST_FROM);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getRequester,
				InvNetworkServiceProvisionning::setRequester);
		return field;
	}

	private TextField buildLetterRegNo(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(LETTER_REG_NO);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getLetterRegNb,
				InvNetworkServiceProvisionning::setLetterRegNb);
		return field;
	}

	private TextField buildRequestVia(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(REQUEST_VIA);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getRequestVia,
				InvNetworkServiceProvisionning::setRequestVia);
		return field;
	}

	public Component buildLayout() {
		FormLayout formLayout = new FormLayout();
		formLayout.setWidthFull();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.ASIDE));

		formLayout.add(technology, workorderNumber, networkVendor);
		formLayout.add(woStatus, subject, refNo);
		formLayout.add(letterRegNo,requestFrom, requestVia);
		formLayout.add(requestDate);

		VerticalLayout requestDetailsLayout = new VerticalLayout();
		requestDetailsLayout.setSpacing(false);
		requestDetailsLayout.setPadding(false);
		requestDetailsLayout.setWidthFull();
		requestDetailsLayout.add(formLayout);

		Accordion accordion = new Accordion();
		accordion.setWidthFull();
		accordion.add(REQUEST_DETAILS, requestDetailsLayout);

		return accordion;
	}

	public void applyTechnologyConfiguration(NetworkServiceTechnology selectedTechnology) {
		this.currentTechnology = selectedTechnology;

		if (selectedTechnology == null) {
			enableAllFields();
			applyConditionalValidation(false);
			return;
		}

		switch (selectedTechnology) {
		case IP:

			refNo.setEnabled(false);
			letterRegNo.setEnabled(false);
			workorderNumber.setEnabled(false);
			applyConditionalValidation(false);
			break;

		case DWDM:

			workorderNumber.setEnabled(false);
			refNo.setEnabled(true);
			letterRegNo.setEnabled(true);
			applyConditionalValidation(true);
			break;

		case SDH:
		case SDH_HP:
			refNo.setEnabled(true);	
			letterRegNo.setEnabled(true);
			workorderNumber.setEnabled(false);
			applyConditionalValidation(true);
			break;

		default:

			enableAllFields();
			applyConditionalValidation(true);
			break;
		}
	}
	
	private static String getTranslationWithParams(String key, Object... params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	private void applyConditionalValidation(boolean isRequired) {
		binder.removeBinding(refNo);
		binder.removeBinding(letterRegNo);

		if (isRequired) {
			binder.forField(refNo)
	        .asRequired(e -> getTranslationWithParams(REQUIRED, REF_NO))
	        .bind(InvNetworkServiceProvisionning::getRefNo, InvNetworkServiceProvisionning::setRefNo);

			binder.forField(letterRegNo)
	        .asRequired(e -> getTranslationWithParams(REQUIRED, LETTER_REG_NO))
	        .bind(InvNetworkServiceProvisionning::getLetterRegNb,
	                InvNetworkServiceProvisionning::setLetterRegNb);
		} else {
			binder.forField(refNo).bind(InvNetworkServiceProvisionning::getRefNo,
					InvNetworkServiceProvisionning::setRefNo);

			binder.forField(letterRegNo).bind(InvNetworkServiceProvisionning::getLetterRegNb,
					InvNetworkServiceProvisionning::setLetterRegNb);
		}
	}

	private void enableAllFields() {
		refNo.setEnabled(true);
		letterRegNo.setEnabled(true);
		workorderNumber.setEnabled(true);
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public TextField getTechnology() {
		return technology;
	}

	public NumberField getWorkorderNumber() {
		return workorderNumber;
	}

	public DateTimePicker getRequestDate() {
		return requestDate;
	}

	public TextField getNetworkVendor() {
		return networkVendor;
	}

	public ComboBox<NetStatus> getWoStatus() {
		return woStatus;
	}

	public TextField getSubject() {
		return subject;
	}

	public TextField getRefNo() {
		return refNo;
	}

	public TextField getRequestFrom() {
		return requestFrom;
	}

	public TextField getLetterRegNo() {
		return letterRegNo;
	}

	public TextField getRequestVia() {
		return requestVia;
	}
}
