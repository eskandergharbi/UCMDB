package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIll;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNgooss;
import com.nettom.ace.ucmdb.domain.service.view.InvIllService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.validator.RegexpValidator;

public class InvIllEditForm extends CommonEditForm<InvIll> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String OMANTELIP = getTranslation("ucmdb.view.edit.invill.omatelip");
	private static final String CUSTOMERIP = getTranslation("ucmdb.view.edit.invill.customerip");	
	private static final String NETWORKROUTED = getTranslation("ucmdb.view.edit.invill.networkrouted");	
	private static final String ACCOUNTNUMBER = getTranslation("ucmdb.view.edit.invill.accountnumber");
	private static final String CUSTOMERNAME = getTranslation("ucmdb.view.edit.invill.customername");
	private static final String DATEOFSERVICE = getTranslation("ucmdb.view.edit.invill.dateofservice");	
	private static final String FULLNAME = getTranslation("ucmdb.view.edit.invill.fullname");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invill.remark");
	
	private final IpAddressField omanTelIp;
	private final IpAddressField customerIp;
	private final TextField networkRouted;
	private ComboBox<InvServiceAccount> accountNumber;
	private final TextField customerName;
	private final DatePicker dateofService;
	private final TextField fullName;
	private final TextField remark;

	public InvIllEditForm(InvIllService service) {
		super();
		HorizontalLayout headerLayout = new HorizontalLayout();
		headerLayout.setAlignItems(Alignment.CENTER);
		headerLayout.setWidthFull();

		Image image = new Image("images/costumer.png", "InvIll-logo");
		image.setHeight("40px");
		image.setWidth("40px");

		H4 title = new H4("ILL Edit");
		title.getStyle().set("margin", "0 15px");
		title.getStyle().set("font-size", "24px");
		title.getStyle().set("font-weight", "bold");

		omanTelIp = new IpAddressField(OMANTELIP);
		customerIp = new IpAddressField(CUSTOMERIP);
		networkRouted = new TextField(NETWORKROUTED);
		accountNumber = new ComboBox<InvServiceAccount>(ACCOUNTNUMBER);
		customerName = new TextField(CUSTOMERNAME);
		dateofService = new DatePicker(DATEOFSERVICE);
		fullName = new TextField(FULLNAME);
		remark = new TextField(REMARK);

		headerLayout.add(image, title);
		customerName.setReadOnly(true);
		accountNumber = createServiceAccountField();
		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));
		add(omanTelIp, customerIp);
		add(networkRouted,accountNumber);
		add(customerName, dateofService);
		add(fullName, remark);

		binder.forField(omanTelIp)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.withValidator(ip -> ipPattern.matcher(ip).matches(), "Invalid IP address")
				.bind(InvIll::getOmanTelIP, (InvIll invIll, String value) -> {
					if (!"".equals(value.trim()))
						invIll.setOmanTelIP(value.trim());
				});

		binder.forField(customerIp)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.withValidator(ip -> ipPattern.matcher(ip).matches(), "Invalid IP address")
				.bind(InvIll::getCustomerIP, (InvIll invIll, String value) -> {
					if (!"".equals(value.trim()))
						invIll.setCustomerIP(value.trim());
				});

		binder.forField(networkRouted).bind(InvIll::getNetworkRouted, (InvIll invIll, String value) -> {
			if (!"".equals(value.trim()))
				invIll.setNetworkRouted(value.trim());
		});

		binder.forField(accountNumber).bind(InvIll::getInvServiceAccount, InvIll::setInvServiceAccount);
		accountNumber.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				customerName.setValue(listener.getValue().getCustomerName());
			}
		});
		

		accountNumber.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				customerName.setValue(listener.getValue().getCustomerName());
			}
		});

		binder.forField(customerName).bind(InvIll::getCustomerName, (InvIll invIll, String value) -> {
			if (!"".equals(value.trim()))
				invIll.setCustomerName(value.trim());
		});

		binder.forField(dateofService).withConverter(new LocalDateToLocalDateTimeConverter())
				.bind(InvIll::getDateOfService, InvIll::setDateOfService);

		binder.forField(fullName).bind(InvIll::getFullName, (InvIll invIll, String value) -> {
			if (!"".equals(value.trim()))
				invIll.setFullName(value.trim());
		});

		binder.forField(remark).bind(InvIll::getRemark, (InvIll invIll, String value) -> {
			if (!"".equals(value.trim()))
				invIll.setRemark(value.trim());
		});

	}

	private ComboBox<InvServiceAccount> createServiceAccountField() {
		ComboBox<InvServiceAccount> siteField = new ComboBox<>();
		siteField.setLabel("Service Account");
		siteField.setWidthFull();
		siteField.setItemLabelGenerator(new ItemLabelGenerator<InvServiceAccount>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvServiceAccount item) {
				return item != null && item.getAccountNumber() != null ? item.getAccountNumber() : "";
			}
		});
		siteField.setDataProvider(getServiceAccountNames());
		return siteField;
	}

	protected DataProvider<InvServiceAccount, String> getServiceAccountNames() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvServiceAccount(null, false);
	}
}
