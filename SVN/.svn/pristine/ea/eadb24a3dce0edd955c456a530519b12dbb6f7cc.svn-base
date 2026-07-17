package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.view.network.InvAdsl;
import com.nettom.ace.ucmdb.domain.service.view.InvAdslService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.validator.RegexpValidator;

public class InvAdslEditForm extends CommonEditForm<InvAdsl> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String CUSTOMERTELNO = getTranslation("ucmdb.view.edit.invadsl.customertelno");
	private static final String STATICIP = getTranslation("ucmdb.view.edit.invadsl.staticip");
	private static final String BRAS = getTranslation("ucmdb.view.edit.invadsl.bras");
	private static final String BRASSUBINTERFACE = getTranslation("ucmdb.view.edit.invadsl.brassubinterface");
	private static final String MSANNAME = getTranslation("ucmdb.view.edit.invadsl.msanname");
	private static final String MSANMANAGEMENTIP = getTranslation("ucmdb.view.edit.invadsl.msanmanagementip");
	private static final String MSANPORT = getTranslation("ucmdb.view.edit.invadsl.msanport");
	private static final String SERVICEVLAN = getTranslation("ucmdb.view.edit.invadsl.servicevlan");
	private static final String INNERVLAN = getTranslation("ucmdb.view.edit.invadsl.innervlan");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invadsl.remark");

	private final NumberField customerTelNo;
	private final IpAddressField staticIP;
	private final TextField bras;
	private final TextField brasSubInterface;
	private final TextField msanName;
	private final IpAddressField msanManagementIP;
	private final TextField msanPort;
	private final NumberField serviceVlan;
	private final NumberField innerVlan;
	private final TextField remark;

	public InvAdslEditForm(InvAdslService service) {
		super();
		HorizontalLayout headerLayout = new HorizontalLayout();
		headerLayout.setAlignItems(Alignment.CENTER);
		headerLayout.setWidthFull();

		Image image = new Image("images/costumer.png", "InvAdsl-logo");
		image.setHeight("40px");
		image.setWidth("40px");

		H4 title = new H4("ADSL Edit");
		title.getStyle().set("margin", "0 15px");
		title.getStyle().set("font-size", "24px");
		title.getStyle().set("font-weight", "bold");

		customerTelNo = new NumberField(CUSTOMERTELNO);
		staticIP = new IpAddressField(STATICIP);
		bras = new TextField(BRAS);
		brasSubInterface = new TextField(BRASSUBINTERFACE);
		msanName = new TextField(MSANNAME);
		msanManagementIP = new IpAddressField(MSANMANAGEMENTIP);
		msanManagementIP.setShowPrefix(false);
		msanPort = new TextField(MSANPORT);
		serviceVlan = new NumberField(SERVICEVLAN);
		innerVlan = new NumberField(INNERVLAN);
		remark = new TextField(REMARK);

		headerLayout.add(image, title);
		add(customerTelNo, staticIP);
		add(bras, brasSubInterface);
		add(msanName, msanManagementIP);
		add(msanPort, serviceVlan);
		add(innerVlan, remark);

		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));

		binder.forField(customerTelNo).withConverter(doubleValue -> {
			if (doubleValue == null || doubleValue % 1 != 0) {
				return null;
			}
			return doubleValue.intValue();
		}, intValue -> intValue != null ? intValue.doubleValue() : null, "Please enter a valid number")
				.withValidator(value -> value != null, "This field cannot be empty")
				.bind(InvAdsl::getCustomerTelephoneNo, InvAdsl::setCustomerTelephoneNo);

		binder.forField(staticIP)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvAdsl::getStaticIP, (InvAdsl invAdsl, String value) -> {
					if (!"".equals(value.trim()))
						invAdsl.setStaticIP(value.trim());
				});

		binder.forField(bras).bind(InvAdsl::getBras, (InvAdsl invAdsl, String value) -> {
			if (!"".equals(value.trim()))
				invAdsl.setBras(value.trim());
		});

		binder.forField(brasSubInterface).bind(InvAdsl::getBrasSubInterface, (InvAdsl invAdsl, String value) -> {
			if (!"".equals(value.trim()))
				invAdsl.setBrasSubInterface(value.trim());
		});

		binder.forField(msanName).bind(InvAdsl::getMsanName, (InvAdsl invAdsl, String value) -> {
			if (!"".equals(value.trim()))
				invAdsl.setMsanName(value.trim());
		});

		binder.forField(msanManagementIP)
				.bind(InvAdsl::getMsanManagementIp, (InvAdsl invAdsl, String value) -> {
					if (value != null && !"".equals(value.trim())) {
						invAdsl.setMsanManagementIp(value.trim());
					} else {
						invAdsl.setMsanManagementIp(null);
					}
				});

		binder.forField(msanPort).bind(InvAdsl::getMsanPort, (InvAdsl invAdsl, String value) -> {
			if (!"".equals(value.trim()))
				invAdsl.setMsanPort(value.trim());
		});

		binder.forField(serviceVlan).withConverter(doubleValue -> {
			if (doubleValue == null || doubleValue % 1 != 0) {
				return null;
			}
			return doubleValue.intValue();
		}, intValue -> intValue != null ? intValue.doubleValue() : null, "Please enter a valid number")
				.bind(InvAdsl::getServiceVlan, InvAdsl::setServiceVlan);

		binder.forField(innerVlan).withConverter(doubleValue -> {
			if (doubleValue == null || doubleValue % 1 != 0) {
				return null;
			}
			return doubleValue.intValue();
		}, intValue -> intValue != null ? intValue.doubleValue() : null, "Please enter a valid number")
				.bind(InvAdsl::getInnerVlan, InvAdsl::setInnerVlan);

		binder.forField(remark).bind(InvAdsl::getRemark, (InvAdsl invAdsl, String value) -> {
			if (!"".equals(value.trim()))
				invAdsl.setRemark(value.trim());
		});

	}
}
