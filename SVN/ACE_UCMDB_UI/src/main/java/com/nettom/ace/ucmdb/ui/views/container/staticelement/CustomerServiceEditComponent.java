package com.nettom.ace.ucmdb.ui.views.container.staticelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.subscriber.InvSubscriber;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class CustomerServiceEditComponent extends AbstractAceElementEditComponent<InvSubscriber> {

	private static final long serialVersionUID = -3310368521239893653L;

//	private static String EMAIL_PATTERN = "^([a-zA-Z0-9_\\.\\-+])+@[a-zA-Z0-9-.]+\\.[a-zA-Z0-9-]{2,}$";
//	private static String PHONE_PATTERN = "\\+?\\d+";

	public static final String SUBSCRIBER_NUMBER = getTranslation("ucmdb.view.subscriber.number");
	public static final String SUBSCRIBER_TYPE = getTranslation("ucmdb.view.subscriber.type");
	public static final String FULL_NAME = getTranslation("ucmdb.view.edit.invill.fullname");
	public static final String CONTRACT_NUMBER = getTranslation("ucmdb.view.contract.number");
	public static final String ADDRESS = getTranslation("ucmdb.view.address");
	public static final String STATUS = getTranslation("ucmdb.form.repeater.status");
	public static final String CONNECTION_DATE = getTranslation("ucmdb.view.connection.date");
	public static final String ACTIVATION_DATE = getTranslation("ucmdb.view.activation.date");
	public static final String DISCONTINUE_DATE = getTranslation("ucmdb.view.discontinue.date");
	public static final String CUSTOMER_CATEGORY = getTranslation("ucmdb.form.customer.category");
	public static final String CUSTOMER_GROUP = getTranslation("ucmdb.form.customer.group");
	public static final String CUSTOMER_ID = getTranslation("ucmdb.form.customer.id");
	public static final String ACCOUNT_NO = getTranslation("ucmdb.view.account.no");
	public static final String FIRST_CONTACT_NUMBER = getTranslation("ucmdb.view.first.contact.number");
	public static final String SECOND_CONTACT_NUMBER = getTranslation("ucmdb.view.second.contact.number");
	public static final String EXCHANGE_1 = getTranslation("ucmdb.view.exchange.one");
	public static final String EXCHANGE_2 = getTranslation("ucmdb.view.exchange.two");

	private TextField subscriberNumberField;
	private ComboBox<String> subscriberTypeCombo;
	private TextField fullNameField;
	private TextField contactNumberField;
	private TextField addressField;
	private ComboBox<String> statusCombo;
	private ComboBox<String> connectionDateCombo;
	private ComboBox<String> activationDateCombo;
	private ComboBox<String> discontinueDateCombo;
	private TextField customerCategoryField;
	private TextField customerIdField;
	private TextField customerGroupField;
	private TextField accountNoField;
	private TextField firstContactNumberField;
	private TextField secondContactNumberField;

//	public CustomerServiceEditComponent(String elementObjectId,boolean statusPermission) {
//		super(UcmdbServices.getInstance().getInvSubscriberService(), elementObjectId, null, null,InvSubscriber.class);
//		this.statusPermission = statusPermission;
//	}

	public CustomerServiceEditComponent(String elementObjectId) {
		super(UcmdbServices.getInstance().getInvSubscriberService(), elementObjectId, InvSubscriber.class);
	}

	@Override
	protected Component getElementPropertiesLayout() {
		invElementBinder = new Binder<>(InvSubscriber.class);
		invElementBinder.setBean(editedElement);
		super.getElementPropertiesLayout();

		subscriberNumberField = new TextField(SUBSCRIBER_NUMBER);
		subscriberNumberField.setWidthFull();

		subscriberTypeCombo = new ComboBox<>(SUBSCRIBER_TYPE);
		subscriberTypeCombo.setWidthFull();

		fullNameField = new TextField(FULL_NAME);
		fullNameField.setWidthFull();

		contactNumberField = new TextField(CONTRACT_NUMBER);
		contactNumberField.setWidthFull();

		addressField = new TextField(ADDRESS);
		addressField.setWidthFull();

		statusCombo = new ComboBox<>(STATUS);
		statusCombo.setWidthFull();

		connectionDateCombo = new ComboBox<>(CONNECTION_DATE);
		connectionDateCombo.setWidthFull();

		activationDateCombo = new ComboBox<>(ACTIVATION_DATE);
		activationDateCombo.setWidthFull();

		discontinueDateCombo = new ComboBox<>(DISCONTINUE_DATE);
		discontinueDateCombo.setWidthFull();

		customerCategoryField = new TextField(CUSTOMER_CATEGORY);
		customerCategoryField.setWidthFull();

		customerIdField = new TextField(CUSTOMER_ID);
		customerIdField.setWidthFull();

		customerGroupField = new TextField(CUSTOMER_GROUP);
		customerGroupField.setWidthFull();

		accountNoField = new TextField(ACCOUNT_NO);
		accountNoField.setWidthFull();

		firstContactNumberField = new TextField(FIRST_CONTACT_NUMBER);
		firstContactNumberField.setWidthFull();

		secondContactNumberField = new TextField(SECOND_CONTACT_NUMBER);
		secondContactNumberField.setWidthFull();

		elementPropertiesformLayout.add(subscriberNumberField, subscriberTypeCombo, fullNameField, contactNumberField,
				addressField, statusCombo, connectionDateCombo, activationDateCombo, discontinueDateCombo,
				customerCategoryField, customerIdField, customerGroupField, accountNoField, firstContactNumberField,
				secondContactNumberField);

		invElementBinder.forField(fullNameField).bind(InvSubscriber::getFullName, InvSubscriber::setFullName);
		invElementBinder.forField(subscriberNumberField).bind(InvSubscriber::getSubscribreNumber, InvSubscriber::setSubscribreNumber);
		invElementBinder.forField(addressField).bind(InvSubscriber::getAddress, InvSubscriber::setAddress);
		invElementBinder.forField(customerCategoryField).bind(InvSubscriber::getCustomerCategory, InvSubscriber::setCustomerCategory);
		invElementBinder.forField(customerIdField).bind(InvSubscriber::getCustomerId, InvSubscriber::setCustomerId);
		invElementBinder.forField(customerGroupField).bind(InvSubscriber::getCustomerGroup, InvSubscriber::setCustomerGroup);
		invElementBinder.forField(firstContactNumberField).bind(InvSubscriber::getFirstContactNumber, InvSubscriber::setFirstContactNumber);
		invElementBinder.forField(secondContactNumberField).bind(InvSubscriber::getSecondContactNumber, InvSubscriber::setSecondContactNumber);
		invElementBinder.forField(subscriberTypeCombo).bind(InvSubscriber::getSubscriberType, InvSubscriber::setSubscriberType);
		
		
//		elementDetailsLayout
//				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
//		elementDetailsLayout.addClassName("verticalLayout-resize");
		
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Customer;
	}

	@Override
	protected void saveAction() throws UcmdbException {
//		this.editedElement.setPhonesList(this.phonesListComponent.getValue());
//		this.editedElement.setEmailList(this.emailsListComponent.getValue());
//		System.out.println("editedElement: "+this.editedElement.getPhonesList());
//		UcmdbServices.getInstance().getCustomerService().saveCustomer(this.editedElement);
//		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("static_element/customer/" + this.editedElement.getCustomerId() + "/general");
		// do not use the line above, use the one below
//		UcmdbUIUtils.navigateToEditForm(this.editedElement.getCustomerId(), AppRouteConstant.STATIC_ELEMENT_CUSTOMER_GENERAL);
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvSubscriber loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvSubscriberService().findBySubscribreNumber(elementObjectId);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvSubscriber();
		}

		invElementBinder = new Binder<InvSubscriber>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public Binder<InvSubscriber> getBinder() {
		return invElementBinder;
	}
}
