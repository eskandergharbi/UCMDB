package com.nettom.ace.ucmdb.ui.form;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceAccountService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class InvServiceAccountEditForm  extends CommonEditForm<InvServiceAccount>{
	
	private static final String SERVICE_ACCOUNT_NO = getTranslation("ucmdb.view.edit.invserviceaccount.serviceaccno");
	private static final String EXTERNAL_ID = getTranslation("ucmdb.view.edit.invserviceaccount.externalid");
	private static final String CUSTOMER_NAME = getTranslation("ucmdb.view.edit.invserviceaccount.customername");
	private static final String SERVICE_TYPE = getTranslation("ucmdb.view.edit.invserviceaccount.servicetype");
	private static final String SLA_CONFIGURATION = getTranslation("ucmdb.view.edit.invserviceaccount.slaconfig");
	private static final String STATUS = getTranslation("ucmdb.view.edit.invserviceaccount.status");
	private static final String BANDWIDTH = getTranslation("ucmdb.view.edit.invserviceaccount.bandwidth");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.invserviceaccount.description");

	
	private TextField serviceAccountNo;
	private TextField externalId;
	private ComboBox<LightCustomer> customerName;
	private ComboBox<ServiceTypeConfiguration> serviceType;
	private ComboBox<InvSlaConfiguration> slaConfiguration;
	private ComboBox<ActivationStatus> status;
	private TextField bandwidth;
	private TextArea description;
	
	public InvServiceAccountEditForm(InvServiceAccountService service) {
		super();
		HorizontalLayout headerLayout = new HorizontalLayout();
		headerLayout.setAlignItems(Alignment.CENTER);
		headerLayout.setWidthFull();

		
		serviceAccountNo = new TextField(SERVICE_ACCOUNT_NO);
		externalId = new TextField(EXTERNAL_ID);
		customerName = new ComboBox<LightCustomer>(CUSTOMER_NAME);
		serviceType = new ComboBox<ServiceTypeConfiguration>(SERVICE_TYPE);
		slaConfiguration = new ComboBox<InvSlaConfiguration>(SLA_CONFIGURATION);
		status = new ComboBox<ActivationStatus>(STATUS);
		bandwidth = new TextField(BANDWIDTH);
		description = new TextArea(DESCRIPTION);
		
		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));
		add(serviceAccountNo,externalId,customerName,serviceType,slaConfiguration,status,bandwidth,description);
		add(description,2);
		
		binder.forField(serviceAccountNo).bind(InvServiceAccount::getAccountNumber, InvServiceAccount::setAccountNumber);
		binder.forField(externalId).bind(InvServiceAccount::getExternalId, InvServiceAccount::setExternalId);
		
		customerName.setItemLabelGenerator(new ItemLabelGenerator<LightCustomer>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(LightCustomer item) {
				return (item != null && item.getCustomerName() != null) ? item.getCustomerName() : "";
			}
		});
		customerName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchLightCustomer());

		binder.forField(customerName)
		      .bind(InvServiceAccount::getInvCustomer, InvServiceAccount::setInvCustomer);

		binder.forField(customerName)
		      .bind(
		          InvServiceAccount::getInvCustomer,
		          (bean, value) -> {
		              bean.setInvCustomer(value);
		              bean.setCustomerId(value != null ? value.getId() : null);
		          }
		      );

		customerName.addValueChangeListener(e -> {
		    InvServiceAccount bean = binder.getBean();
		    if (bean != null) {
		        bean.setCustomerId(e.getValue() != null ? e.getValue().getId() : null);
		    }
		});


		serviceType.setItemLabelGenerator(new ItemLabelGenerator<ServiceTypeConfiguration>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(ServiceTypeConfiguration item) {
				return (item != null && item.getServiceType() != null) ? item.getServiceType() : "";
			}
		});
		serviceType.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchServiceTypeConfiguration());

		
		binder.forField(serviceType).asRequired().bind(InvServiceAccount::getInvServiceType,InvServiceAccount::setInvServiceType);
		
		if (serviceType != null) {
		    serviceType.addValueChangeListener(event -> {
		        if (event.getValue() != null) {
		            List<String> slaIds = event.getValue().getSlaIdAsList();
		            slaConfiguration.setDataProvider(getSlaConfigurations(slaIds, true));
		        } else {
		            slaConfiguration.setDataProvider(getSlaConfigurations(Collections.emptyList(), false));
		        }
		    });
		} else {
		    throw new NullPointerException("Service Type cannot be null");
		}
		slaConfiguration.setItemLabelGenerator(new ItemLabelGenerator<InvSlaConfiguration>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSlaConfiguration item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		
		binder.forField(slaConfiguration).bind(InvServiceAccount::getSlaConfiguration, InvServiceAccount::setSlaConfiguration);

		status.setItems(ActivationStatus.values());
		binder.forField(status).bind(InvServiceAccount::getActivationStatus,
				InvServiceAccount::setActivationStatus);

		binder.forField(bandwidth).bind(InvServiceAccount::getBandwidth, InvServiceAccount::setBandwidth);

		binder.forField(description).bind(InvServiceAccount::getDescription, InvServiceAccount::setDescription);

	}
	
	
	protected DataProvider<InvSlaConfiguration, String> getSlaConfigurations(List<String> serviceId, boolean applyServiceIdFilter ) {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSlaConfiguration(serviceId,applyServiceIdFilter);
	}
	
	public Binder<InvServiceAccount> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvServiceAccount> binder) {
		this.binder = binder;
	}

	public ComboBox<ActivationStatus> getNetStatus() {
		return status;
	}
	
}
