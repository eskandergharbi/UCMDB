package com.nettom.ace.ucmdb.ui.form.networkserviceprovisioning;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.LabelGenerators;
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
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class ServiceDetailsSection {

	private static final String SERVICE_DETAILS = getTranslation("ucmdb.view.network.service.service-details");
	private static final String SERVICE_NAME = getTranslation("ucmdb.view.network.service.service-name");
	private static final String SERVICE_TYPE = getTranslation("ucmdb.view.network.service.service-type");
	private static final String BANDWIDTH = getTranslation("ucmdb.view.network.service.bandwidth");
	private static final String BAC_TO_BACK_CONNECTION = getTranslation(
			"ucmdb.view.network.service.back-to-back-connection");
	private static final String CUSTOMER_NAME = getTranslation("ucmdb.view.network.service.customer-name");
	private static final String SERVICE_ACCOUNT_NO = getTranslation("ucmdb.view.network.service.service-account-no");
	private static final String NMS_STATUS = getTranslation("ucmdb.view.network.service.nms-status");
	private static final String NMS_REMARK = getTranslation("ucmdb.view.network.service.nms-remark");
	private static final String EXTERNAL_CIRCUIT_ID = getTranslation("ucmdb.view.network.service.external-circuit-id");
	private static final String EXTERNAL_BEARER_ID = getTranslation("ucmdb.view.network.service.external-bearer-id");
	private static final String SITE_NAME = getTranslation("ucmdb.view.network.service.site-name");
	private static final String SITE_COMMENT = getTranslation("ucmdb.view.network.service.site-comment");
	private static final String WO_CREATION_DATE = getTranslation("ucmdb.view.network.service.wo-creation-date");
	private static final String REMARK = getTranslation("ucmdb.view.network.service.remark");
	private static final String REQUIRED = "ucmdb.validation.required";


	private final TextField serviceName;
	private final ComboBox<CircuitType> serviceTypeCbx;
	private final ComboBox<ServiceBandwidth> bandwidthCbx;

	private final ComboBox<LightNetworkServiceInfo> backToBackCbx;
	private final ComboBox<LightCustomer> customerCbx;
	private final ComboBox<LightServiceAccount> serviceAccountNoCbx;
	private final TextField nmsStatus;
	private final TextField nmsRemark;
	private final DateTimePicker woCreationDate;
	private final TextArea remarkTxtArea;

	private final TextField externalCircuitId;
	private final TextField externalBearerId;
	private final ComboBox<Site> siteNameCbx;
	private final TextArea siteCmntTxtArea;

	private final String selectedVersionId;
	private final String serviceId;
	private static final Logger logger = LoggerFactory.getLogger(ServiceDetailsSection.class);

	public ServiceDetailsSection(Binder<InvNetworkServiceProvisionning> binder, String selectedVersionId,
			String serviceId) {
		this.selectedVersionId = selectedVersionId;
		this.serviceId = serviceId;

		this.serviceName = buildServiceName(binder);
		this.serviceTypeCbx = buildServiceTypeCbx(binder);
		this.bandwidthCbx = buildBandwidthCbx(binder);
		this.customerCbx = buildCustomerCbx(binder);
		this.serviceAccountNoCbx = buildServiceAccountNoCbx(binder);
		this.backToBackCbx = buildBackToBackCbx(binder);
		this.siteNameCbx = buildSiteNameCbx(binder);
		this.nmsStatus = buildNmsStatus(binder);
		this.nmsRemark = buildNmsRemark(binder);
		this.woCreationDate = buildWoCreationDate(binder);
		this.externalCircuitId = buildExternalCircuitId(binder);
		this.externalBearerId = buildExternalBearerId(binder);
		this.remarkTxtArea = buildRemarkTxtArea(binder);
		this.siteCmntTxtArea = buildSiteCmntTxtArea(binder);
	}

	private TextField buildServiceName(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(SERVICE_NAME);
		binder.forField(field).asRequired(e -> getTranslationWithParams(REQUIRED, SERVICE_NAME))
        .bind(InvNetworkServiceProvisionning::getServiceName, InvNetworkServiceProvisionning::setServiceName);
		return field;
	}

	private ComboBox<CircuitType> buildServiceTypeCbx(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<CircuitType> comboBox = FieldFactory.createCircuitTypeComboBox(SERVICE_TYPE);
		comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchCircuitTypes());
		binder.forField(comboBox).asRequired(e -> getTranslationWithParams(REQUIRED, SERVICE_TYPE))
        .bind(InvNetworkServiceProvisionning::getCircuitType, InvNetworkServiceProvisionning::setCircuitType);
		return comboBox;
	}

	private ComboBox<ServiceBandwidth> buildBandwidthCbx(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<ServiceBandwidth> comboBox = FieldFactory.createServiceBandwidthComboBox(BANDWIDTH);
		comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchServiceBandwidths());
		binder.forField(comboBox).asRequired(e -> getTranslationWithParams(REQUIRED, BANDWIDTH)).bind(
		        InvNetworkServiceProvisionning::getServiceBandwidth,
		        InvNetworkServiceProvisionning::setServiceBandwidth);
		return comboBox;
	}

	private ComboBox<LightCustomer> buildCustomerCbx(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<LightCustomer> comboBox = FieldFactory.createComboBox(CUSTOMER_NAME);
		comboBox.setItemLabelGenerator(LabelGenerators.customerLabelGenerator());
		comboBox.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchCustomers(ActivationStatus.ACTIVE));
		binder.forField(comboBox).bind(InvNetworkServiceProvisionning::getCustomers,
				InvNetworkServiceProvisionning::setCustomers);
		return comboBox;
	}

	private ComboBox<LightServiceAccount> buildServiceAccountNoCbx(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<LightServiceAccount> comboBox = FieldFactory.createServiceAccountComboBox(SERVICE_ACCOUNT_NO);

		if (customerCbx.getValue() != null && customerCbx.getValue().getId() != null) {
			comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchLightServiceAccounts(customerCbx.getValue().getId()));
		}

		customerCbx.addValueChangeListener(listener -> {
			if (listener != null && listener.getValue() != null && listener.getValue().getId() != null) {
				comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchLightServiceAccounts(listener.getValue().getId()));
			} else {
				comboBox.clear();
				comboBox.setItems();
			}
		});

		binder.forField(comboBox).bind(InvNetworkServiceProvisionning::getLightServiceAccount,
				InvNetworkServiceProvisionning::setLightServiceAccount);
		return comboBox;
	}

	private ComboBox<LightNetworkServiceInfo> buildBackToBackCbx(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<LightNetworkServiceInfo> comboBox = FieldFactory
				.createNetworkServiceInfoComboBox(BAC_TO_BACK_CONNECTION);
		
		List<String> excludedIds = new ArrayList<>();

        if (serviceId != null && !serviceId.trim().isEmpty()) {
            excludedIds.add(serviceId);
        }


		if (serviceTypeCbx.getValue() != null) {

			comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightNetworkServiceInfos(
					selectedVersionId, serviceTypeCbx.getValue().getId(), excludedIds));
		}
		serviceTypeCbx.addValueChangeListener(listener -> {
			if (listener != null && listener.getValue() != null) {
				comboBox.setDataProvider(
						UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightNetworkServiceInfos(
								selectedVersionId, listener.getValue().getId(), excludedIds));
			}

		});

		binder.forField(comboBox).bind(InvNetworkServiceProvisionning::getLightNetworkServiceInfo,
				InvNetworkServiceProvisionning::setLightNetworkServiceInfo);
		return comboBox;
	}
	
	private static String getTranslationWithParams(String key, Object... params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	private ComboBox<Site> buildSiteNameCbx(Binder<InvNetworkServiceProvisionning> binder) {
		ComboBox<Site> comboBox = FieldFactory.createSiteComboBox(SITE_NAME);
		comboBox.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchSites(selectedVersionId));
		binder.forField(comboBox).bind(InvNetworkServiceProvisionning::getSite,
				InvNetworkServiceProvisionning::setSite);
		return comboBox;
	}

	private TextField buildNmsStatus(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(NMS_STATUS);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getNmsStatus,
				InvNetworkServiceProvisionning::setNmsStatus);
		return field;
	}

	private TextField buildNmsRemark(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(NMS_REMARK);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getNmsRemark,
				InvNetworkServiceProvisionning::setNmsRemark);
		return field;
	}

	private DateTimePicker buildWoCreationDate(Binder<InvNetworkServiceProvisionning> binder) {
		DateTimePicker dateTimePicker = FieldFactory.createDateTimePicker(WO_CREATION_DATE);
		dateTimePicker.setValue(LocalDateTime.now());
		binder.forField(dateTimePicker).bind(InvNetworkServiceProvisionning::getWoCreationDate,
				InvNetworkServiceProvisionning::setWoCreationDate);
		return dateTimePicker;
	}

	private TextField buildExternalCircuitId(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(EXTERNAL_CIRCUIT_ID);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getExternalCircuitId,
				InvNetworkServiceProvisionning::setExternalCircuitId);
		return field;
	}

	private TextField buildExternalBearerId(Binder<InvNetworkServiceProvisionning> binder) {
		TextField field = FieldFactory.createTextField(EXTERNAL_BEARER_ID);
		binder.forField(field).bind(InvNetworkServiceProvisionning::getExternalBearerId,
				InvNetworkServiceProvisionning::setExternalBearerId);
		return field;
	}

	private TextArea buildRemarkTxtArea(Binder<InvNetworkServiceProvisionning> binder) {
		TextArea textArea = new TextArea(REMARK);
		textArea.setSizeFull();
		binder.forField(textArea).bind(InvNetworkServiceProvisionning::getRemark,
				InvNetworkServiceProvisionning::setRemark);
		return textArea;
	}

	private TextArea buildSiteCmntTxtArea(Binder<InvNetworkServiceProvisionning> binder) {
		TextArea textArea = new TextArea(SITE_COMMENT);
		textArea.setSizeFull();
		binder.forField(textArea).bind(InvNetworkServiceProvisionning::getSiteComment,
				InvNetworkServiceProvisionning::setSiteComment);
		return textArea;
	}

	public Component buildLayout(NetworkServiceTechnology technologyValue) {
		FormLayout formLayout = new FormLayout();
		formLayout.setWidthFull();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.ASIDE));

		formLayout.add(serviceName, serviceTypeCbx, bandwidthCbx);
		formLayout.add(backToBackCbx, customerCbx, serviceAccountNoCbx);
		formLayout.add(nmsStatus, nmsRemark, remarkTxtArea);
		formLayout.add(externalCircuitId, externalBearerId, woCreationDate);
		formLayout.add(siteNameCbx, siteCmntTxtArea);

		VerticalLayout serviceDetailsLayout = new VerticalLayout();
		serviceDetailsLayout.setSpacing(false);
		serviceDetailsLayout.setPadding(false);
		serviceDetailsLayout.setWidthFull();
		serviceDetailsLayout.add(formLayout);

		Accordion accordion = new Accordion();
		accordion.setWidthFull();
		accordion.add(SERVICE_DETAILS, serviceDetailsLayout);
		accordion.close();

		if (technologyValue != null) {
			applyTechnologyConfiguration(technologyValue);
		}

		return accordion;
	}

	public void applyTechnologyConfiguration(NetworkServiceTechnology technology) {
		if (technology == null) {
			enableAllFields();
			return;
		}

		switch (technology) {
		case SDH:
		case SDH_HP:
			externalCircuitId.setEnabled(true);
			externalBearerId.setEnabled(true);
			siteNameCbx.setEnabled(false);
			siteCmntTxtArea.setEnabled(false);
			break;

		default:
			siteNameCbx.setEnabled(true);
			siteCmntTxtArea.setEnabled(true);
			externalCircuitId.setEnabled(false);
			externalBearerId.setEnabled(false);
			break;
		}
	}

	private void enableAllFields() {
		externalCircuitId.setEnabled(true);
		externalBearerId.setEnabled(true);
		siteNameCbx.setEnabled(true);
		siteCmntTxtArea.setEnabled(true);
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public TextField getServiceName() {
		return serviceName;
	}

	public ComboBox<CircuitType> getServiceTypeCbx() {
		return serviceTypeCbx;
	}

	public ComboBox<ServiceBandwidth> getBandwidthCbx() {
		return bandwidthCbx;
	}

	public ComboBox<LightNetworkServiceInfo> getBackToBackCbx() {
		return backToBackCbx;
	}

	public ComboBox<LightCustomer> getCustomerCbx() {
		return customerCbx;
	}

	public ComboBox<LightServiceAccount> getServiceAccountNoCbx() {
		return serviceAccountNoCbx;
	}

	public TextField getNmsStatus() {
		return nmsStatus;
	}

	public TextField getNmsRemark() {
		return nmsRemark;
	}

	public TextField getExternalCircuitId() {
		return externalCircuitId;
	}

	public TextField getExternalBearerId() {
		return externalBearerId;
	}

	public ComboBox<Site> getSiteNameCbx() {
		return siteNameCbx;
	}

	public TextArea getSiteCmntTxtArea() {
		return siteCmntTxtArea;
	}

	public DateTimePicker getWoCreationDate() {
		return woCreationDate;
	}

	public TextArea getRemarkTxtArea() {
		return remarkTxtArea;
	}
}
