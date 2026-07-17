package com.nettom.ace.ucmdb.ui.views.customer;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.common.YesNoOption;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerGroup;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.CustomerCategory;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class CustomerEditComponent extends AbstractAceElementEditComponent<InvCustomer>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3310368521239893653L;
	private static String EMAIL_PATTERN = "^([a-zA-Z0-9_\\.\\-+])+@[a-zA-Z0-9-.]+\\.[a-zA-Z0-9-]{2,}$";
	private static String PHONE_PATTERN = "\\+?\\d+";


	public static final String CUSTOMER_ID = getTranslation("ucmdb.form.customer.id");
	private static final String CUSTOMER_NAME = getTranslation("ucmdb.form.customer.name");
	private static final String CUSTOMER_GROUP = getTranslation("ucmdb.form.customer.group");
	private static final String CUSTOMER_CATEGORY = getTranslation("ucmdb.form.customer.category");
	private static final String CUSTOMER_INCLUDING_REPORT = getTranslation("ucmdb.form.customer.including-report");
	private static final String STATUS = getTranslation("ucmdb.form.customer.status");
	private static final String SLA_CUSTOMER = getTranslation("ucmdb.form.customer.sla");
	private static final String CUSTOMER_FIRST_NAME = getTranslation("ucmdb.form.customer.first-name");
	private static final String CUSTOMER_LAST_NAME = getTranslation("ucmdb.form.customer.last-name");
	private static final String DESCRIPTION = getTranslation("ucmdb.form.customer.description");
	private static final String EMAIL = getTranslation("ucmdb.form.customer.email");
	private static final String PHONES = getTranslation("ucmdb.form.customer.phones");
	private static final String REPORTING_VALUE = getTranslation("ucmdb.form.customer.reporting-value");
	private static final String SLA_VALUE = getTranslation("ucmdb.form.customer.sla-value");
	private static final String CUSTOMER_NAME_VALUE = getTranslation("ucmdb.form.customer.name-value");

	
	
	private TextField customerIdTxt,customerNameTxt,customerFirstNameTxt,customerLastNameTxt;
	private ComboBox<CustomerGroup> customerGroupCb;
	private ComboBox<CustomerCategory> customerCategoryCb;
	private ComboBox<YesNoOption> customerSLACb;
	private ComboBox<YesNoOption> customerReportCb;
	private ComboBox<ActivationStatus> statusCbx;
	private boolean statusPermission;
	private MultiItemsComponent phonesListComponent;
	private MultiItemsComponent emailsListComponent;
	private TextArea descriptionTextArea;
	
	
	public CustomerEditComponent(String elementObjectId,boolean statusPermission) {
		super(UcmdbServices.getInstance().getInvCustomerService(), elementObjectId,InvCustomer.class);
		this.statusPermission = statusPermission;
	}

	public CustomerEditComponent(String elementObjectId) {
		super(UcmdbServices.getInstance().getInvCustomerService(), elementObjectId,InvCustomer.class);
	}
	
	@Override
	protected Component getElementPropertiesLayout() {
		invElementBinder = new Binder<>(InvCustomer.class);
		invElementBinder.setBean(editedElement);
		super.getElementPropertiesLayout();
		
		customerIdTxt = new TextField();
		customerIdTxt.setWidthFull();
		customerIdTxt.setEnabled(false);
		
		customerNameTxt = new TextField();
		customerNameTxt.setWidthFull();
		
		customerFirstNameTxt = new TextField();
		customerFirstNameTxt.setWidthFull();
		
		customerLastNameTxt = new TextField();
		customerLastNameTxt.setWidthFull();
		
		customerGroupCb = new ComboBox<CustomerGroup>();
		customerGroupCb.setWidthFull();
		customerGroupCb.setItems(CustomerGroup.values());
		
		customerCategoryCb = new ComboBox<CustomerCategory>();
		customerCategoryCb.setWidthFull();
		customerCategoryCb.setItems(CustomerCategory.values());
		
		customerSLACb = new ComboBox<YesNoOption>();
		customerSLACb.setWidthFull();
		customerSLACb.setItems(YesNoOption.values());
		
		customerReportCb = new ComboBox<YesNoOption>();
		customerReportCb.setWidthFull();
		customerReportCb.setItems(YesNoOption.values());
		
		
		statusCbx = new ComboBox<ActivationStatus>();
		statusCbx.setWidthFull();
		statusCbx.setItems(ActivationStatus.values());
		statusCbx.setValue(ActivationStatus.ACTIVE);
		//statusCbx.setEnabled(statusPermission);
		
		descriptionTextArea = new TextArea();
		descriptionTextArea.setWidthFull();
		
		phonesListComponent = new MultiItemsComponent(PHONE_PATTERN);
	    phonesListComponent.setWidthFull();
	    //phoneField = new TextField();
	    phonesListComponent.setValue(this.editedElement.getPhonesList());
	    emailsListComponent = new MultiItemsComponent(EMAIL_PATTERN);
	    
		elementPropertiesformLayout.addFormItem(customerIdTxt, CUSTOMER_ID);
		elementPropertiesformLayout.addFormItem(customerNameTxt, CUSTOMER_NAME);
		elementPropertiesformLayout.addFormItem(customerGroupCb, CUSTOMER_GROUP);
		elementPropertiesformLayout.addFormItem(customerReportCb, CUSTOMER_INCLUDING_REPORT);
		elementPropertiesformLayout.addFormItem(customerCategoryCb, CUSTOMER_CATEGORY);
		elementPropertiesformLayout.addFormItem(customerFirstNameTxt, CUSTOMER_FIRST_NAME);
		elementPropertiesformLayout.addFormItem(customerLastNameTxt, CUSTOMER_LAST_NAME);
		elementPropertiesformLayout.addFormItem(customerSLACb, SLA_CUSTOMER);
		elementPropertiesformLayout.addFormItem(statusCbx, STATUS);
		elementPropertiesformLayout.addFormItem(descriptionTextArea, DESCRIPTION);
		//elementPropertiesformLayout.addFormItem(emailsScroll, EMAIL);
		elementPropertiesformLayout.addFormItem(emailsListComponent, EMAIL);
		elementPropertiesformLayout.addFormItem(phonesListComponent, PHONES);
		
		if (invElementBinder != null) {
			invElementBinder.forField(customerIdTxt).bind(InvCustomer::getCustomerId, InvCustomer::setCustomerId);
			invElementBinder.forField(customerNameTxt).asRequired(CUSTOMER_NAME_VALUE).withValidator((value, context) -> {
				try {
					UcmdbServices.getInstance().getCustomerService().validateNameAndCustomerId(customerIdTxt.getValue(),value);
					return ValidationResult.ok();
				}catch (Exception msg) {
					return ValidationResult.error(msg.getMessage());
				}
			}).bind(InvCustomer::getCustomerName, InvCustomer::setCustomerName);
			
			invElementBinder.forField(customerGroupCb).bind(InvCustomer::getCustomerGroup, InvCustomer::setCustomerGroup);
			invElementBinder.forField(customerCategoryCb).bind(InvCustomer::getCustomerCategory, InvCustomer::setCustomerCategory);
			invElementBinder.forField(statusCbx).bind(InvCustomer::getActivationStatus, InvCustomer::setActivationStatus);
			invElementBinder.forField(customerFirstNameTxt).bind(InvCustomer::getFisrtName,InvCustomer::setFisrtName);
			invElementBinder.forField(customerLastNameTxt).bind(InvCustomer::getLastName,InvCustomer::setLastName);
			invElementBinder.forField(descriptionTextArea).bind(InvCustomer::getDescription,InvCustomer::setDescription);
			//invElementBinder.forField(phoneField).bind(InvCustomer::getPhones,InvCustomer::setPhones);
			
			invElementBinder.forField(customerReportCb).asRequired(REPORTING_VALUE)
		    .withConverter(
		        yesNoOption -> yesNoOption != null ? yesNoOption.toBooleanValue() : null,
		        booleanValue -> YesNoOption.fromBooleanValue(booleanValue)
		    )
		    .bind(InvCustomer::getReportsIncluded, InvCustomer::setReportsIncluded);

			invElementBinder.forField(emailsListComponent)
		    .withValidator((value, context) -> {
		                try {
		                	String email = emailsListComponent.getInputField().getValue();
		                    UcmdbServices.getInstance().getCustomerService().isValidEmail(email);
		                    return ValidationResult.ok();
		                } catch (Exception msg) {
		                    return ValidationResult.error(msg.getMessage());
		                }
		    })
		    .bind(InvCustomer::getEmailList, InvCustomer::setEmailList);

			invElementBinder.forField(phonesListComponent).withValidator((value, context) -> {
				try {
                	String phone = phonesListComponent.getInputField().getValue();
                    UcmdbServices.getInstance().getCustomerService().isValidPhone(phone);
                    return ValidationResult.ok();
                } catch (Exception msg) {
                    return ValidationResult.error(msg.getMessage());
                }
			})
			.bind(InvCustomer::getPhonesList,InvCustomer::setPhonesList);
			invElementBinder.forField(customerSLACb).asRequired(SLA_VALUE)
			.withConverter(
			        yesNoOption -> yesNoOption != null ? yesNoOption.toBooleanValue() : null,
			        booleanValue -> YesNoOption.fromBooleanValue(booleanValue)
			    )
			.bind(InvCustomer::getHasSla,InvCustomer::setHasSla);
		} else {
			throw new IllegalStateException("invElementBinder is not initialized");
		}
		elementDetailsLayout
		.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
		elementDetailsLayout.addClassName("verticalLayout-resize");
		return elementDetailsLayout;
	}
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Customer;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		this.editedElement.setPhonesList(this.phonesListComponent.getValue());
		this.editedElement.setEmailList(this.emailsListComponent.getValue());
		System.out.println("editedElement: "+this.editedElement.getPhonesList());
		UcmdbServices.getInstance().getCustomerService().saveCustomer(this.editedElement);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("static_element/customer/" + this.editedElement.getCustomerId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getCustomerId(), AppRouteConstant.STATIC_ELEMENT_CUSTOMER);
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvCustomer loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvCustomerService().findByObjectId(elementObjectId);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvCustomer();
		}

		invElementBinder = new Binder<InvCustomer>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public Binder<InvCustomer> getBinder() {
		return invElementBinder;
	}
}
