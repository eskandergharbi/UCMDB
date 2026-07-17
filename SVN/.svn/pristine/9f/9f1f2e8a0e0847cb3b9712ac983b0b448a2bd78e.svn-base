package com.nettom.ace.ucmdb.ui.form;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.view.serviceaccount.InvServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceTypeConfigurationService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.Query;

public class InvServiceTypeConfigurationEditForm extends CommonEditForm<InvServiceTypeConfiguration> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_SERVICE_TYPE = getTranslation("ucmdb.view.service.type.edit-buttom");
	private static final String ADD_SERVICE_TYPE = getTranslation("ucmdb.view.service.type.add-buttom");
	private static final String SERVICE_TYPE_NAME = getTranslation("ucmdb.view.service.type.name");
	private static final String SERVICE_CATEGORY = getTranslation("ucmdb.view.edit.invngooss.servicecategory");
	private static final String COPPER_FIBER_TECHNO = getTranslation("ucmdb.view.copper.slash.fiber.techno");
	private static final String SLA_CONFIGURATIONS = getTranslation("ucmdb.view.sla.configurations");
	private static final String IS_REQUIRED = getTranslation("ucmdb.view.vpn.required");

	private HorizontalLayout horizontalName;
	private TextField serviceTypeNameField;
	private MultiComboBox<ServiceType> serviceCategoryCombo;
	private ComboBox<ServiceTechnology> copperFiberTechnoCombo;
	private MultiComboBox<String> slaConfigurationsCombo;
	private H4 textName;

	public InvServiceTypeConfigurationEditForm(InvServiceTypeConfigurationService service) {
		super();

		horizontalName = new HorizontalLayout();
		textName = new H4();
		Hr hrName = new Hr();
		horizontalName.add(textName, hrName);
		horizontalName.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalName.setWidthFull();
		
		TextField id = new TextField("id");
		id.setVisible(false);

		serviceTypeNameField = new TextField(SERVICE_TYPE_NAME);
		serviceTypeNameField.setWidthFull();

		serviceCategoryCombo = new MultiComboBox<ServiceType>(SERVICE_CATEGORY);
		serviceCategoryCombo.setWidthFull();
		serviceCategoryCombo.setItems(ServiceType.getserviceTypes());

		copperFiberTechnoCombo = new ComboBox<ServiceTechnology>(COPPER_FIBER_TECHNO);
		copperFiberTechnoCombo.setWidthFull();
		copperFiberTechnoCombo.setItems(ServiceTechnology.values());

		slaConfigurationsCombo = new MultiComboBox<String>(SLA_CONFIGURATIONS);
		slaConfigurationsCombo.setWidthFull();
		slaConfigurationsCombo.setItems(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchInvSlaConfigurationName().fetch(new Query<>()).collect(Collectors.toSet()));

		binder.forField(id).bind(InvServiceTypeConfiguration::getId, (invServiceTypeConfiguration, value) -> {
			if (!"".equals(value.trim()))
				invServiceTypeConfiguration.setId(value.trim());
		});
		
		binder.forField(serviceTypeNameField).withValidator((value, context) -> {
			try {
				service.validateName(id.getValue(), value);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}
		}).bind(InvServiceTypeConfiguration::getServiceType,
				InvServiceTypeConfiguration::setServiceType);

		binder.forField(serviceCategoryCombo).withValidator((value, context) -> {
			if(value != null && !value.isEmpty())
				return ValidationResult.ok();
			return ValidationResult.error(SERVICE_CATEGORY + " " + IS_REQUIRED);
		}).bind(InvServiceTypeConfiguration::getServiceTypes,
				InvServiceTypeConfiguration::setServiceTypes);

		binder.forField(copperFiberTechnoCombo).withValidator((value, context) -> {
			if(value != null)
				return ValidationResult.ok();
			return ValidationResult.error(COPPER_FIBER_TECHNO + " " + IS_REQUIRED);
		}).bind(InvServiceTypeConfiguration::getServiceTechnology,
				InvServiceTypeConfiguration::setServiceTechnology);

		binder.forField(slaConfigurationsCombo).bind(InvServiceTypeConfiguration::getSlaCategories,
				InvServiceTypeConfiguration::setSlaCategories);
		
		
		this.add(horizontalName, 2);
		this.add(serviceTypeNameField, copperFiberTechnoCombo, slaConfigurationsCombo, serviceCategoryCombo);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvServiceTypeConfiguration item) {
		if(item.getId() != null)
			textName.setText(EDIT_SERVICE_TYPE);
		else
			textName.setText(ADD_SERVICE_TYPE);
	}

	public InvServiceTypeConfiguration getItem(InvServiceTypeConfiguration item, String elementId) {
		if (item != null) {
//			if(item.getClassOfService() == null)
				item.setClassOfService(item.getServiceTypes().stream().map(ServiceType::name).collect(Collectors.joining(",")));
			
//			if(item.getSlaCategories() == null)
				item.setSlaConfigurationCategries(item.getSlaCategories().stream().collect(Collectors.joining(",")));
				item.setProvisionedDate(LocalDateTime.now());
		}
		return item;
	}
}
