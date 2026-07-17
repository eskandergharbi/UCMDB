package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQServiceOuterVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvQinQP2PIllVlanService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;

public class InvQinQP2PIllVlanEditForm extends CommonEditForm<InvQinQP2PIllVlan> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String SERVICE_VLAN = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.servicevlan");
	private static final String INNERVLAN = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.innervlan");
	private static final String CUSTOMERNAME = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.customername");
	private static final String SERVICEACCNO = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.serviceaccno");
	private static final String EXCHANGE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.exchange");
	private static final String BANDWIDTH = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.bandwidth");
	private static final String ACTIVATIONSTATUS = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.activationstatus");
	private static final String PROVISIONINGSTATUS = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.provisioningstatus");
	private static final String CONNECTIONTYPE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.connectiontype");
	private static final String VLANCREATEDDATE = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.vlancreateddate");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invQinQP2PIllVlan.remark");

	private ComboBox<QinQServiceOuterVlan> serviceVlan;
	private IntegerField innerVlan;
	private ComboBox<InvCustomer> customerName;
	private ComboBox<InvServiceAccount> serviceAccountNo;
	private TextField exchange;
	private ComboBox<InvServiceBandwidth> serviceBandWidth;
	private ComboBox<ActivationStatus> vlanStatus;
	private ComboBox<NetStatus> provisioningStatus;
	private TextField connectionType;
	private DatePicker vlanCreatedDate;
	private TextArea remark;

	public InvQinQP2PIllVlanEditForm(InvQinQP2PIllVlanService service, String customerVlanStatusPattern) {
		super();
		HorizontalLayout headerLayout = new HorizontalLayout();
		headerLayout.setAlignItems(Alignment.CENTER);
		headerLayout.setWidthFull();

		Image image = new Image("images/costumer.png", "InvDhcpIp-logo");
		image.setHeight("40px");
		image.setWidth("40px");

		H4 title = new H4("Select Service Outer Vlan");
		title.getStyle().set("margin", "0 15px");
		title.getStyle().set("font-size", "24px");
		title.getStyle().set("font-weight", "bold");

		serviceVlan = createServiceVlanField();
		innerVlan = new IntegerField(INNERVLAN);
		customerName = new ComboBox<InvCustomer>(CUSTOMERNAME);
		serviceAccountNo = new ComboBox<InvServiceAccount>(SERVICEACCNO);
		exchange = new TextField(EXCHANGE);
		serviceBandWidth = new ComboBox<InvServiceBandwidth>(BANDWIDTH);
		vlanStatus = new ComboBox<ActivationStatus>(ACTIVATIONSTATUS);
		provisioningStatus = new ComboBox<NetStatus>(PROVISIONINGSTATUS);
		connectionType = new TextField(CONNECTIONTYPE);
		vlanCreatedDate = new DatePicker(VLANCREATEDDATE);
		remark = new TextArea(REMARK);
		remark.setWidthFull();

		headerLayout.add(image, title);
		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));
		add(serviceVlan, innerVlan, customerName, serviceAccountNo, exchange, serviceBandWidth, vlanStatus,
				provisioningStatus, connectionType, vlanCreatedDate);
		add(remark, 2);

		binder.forField(serviceVlan).asRequired().bind(InvQinQP2PIllVlan::getServiceVlanVW, InvQinQP2PIllVlan::setServiceVlanVW);
		binder.forField(innerVlan)
	    .asRequired("Inner VLAN is required")
	    .withValidator(innerVlanValue -> {
	        QinQServiceOuterVlan selectedServiceVlan = serviceVlan.getValue();
	        if (selectedServiceVlan == null || innerVlanValue == null) {
	            return false;
	        }
	        return validateServiceVlan(selectedServiceVlan, innerVlanValue);
	    }, "The Inner VLAN already exists for the selected Service VLAN")
	    .bind(InvQinQP2PIllVlan::getInnerVlan, InvQinQP2PIllVlan::setInnerVlan);

		customerName.setItemLabelGenerator(new ItemLabelGenerator<InvCustomer>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvCustomer item) {
				return (item != null && item.getCustomerName() != null) ? item.getCustomerName() : "";
			}
		});
		customerName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvCustomer());

		customerName.addValueChangeListener(event -> {
		    InvCustomer selectedCustomer = event.getValue();
		    if (selectedCustomer != null) {
		    	
		    	serviceAccountNo.setItemLabelGenerator(new ItemLabelGenerator<InvServiceAccount>() {
					/**
					 * 
					 */
					private static final long serialVersionUID = 1L;

					@Override
					public String apply(InvServiceAccount item) {
						return (item != null && item.getAccountNumber() != null) ? item.getAccountNumber() : "";
					}
				});
		        serviceAccountNo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchServiceAccountsByCustomer(selectedCustomer));
		    } else {
		        serviceAccountNo.clear();
		        serviceAccountNo.setItems(Collections.emptyList());
		    }
		});


		
		binder.forField(customerName).asRequired().bind(InvQinQP2PIllVlan::getInvCustomer, InvQinQP2PIllVlan::setInvCustomer);

		binder.forField(serviceAccountNo).bind(InvQinQP2PIllVlan::getServiceAccountNb, InvQinQP2PIllVlan::setServiceAccountNb);

		binder.forField(exchange).bind(InvQinQP2PIllVlan::getExchange, InvQinQP2PIllVlan::setExchange);

		serviceBandWidth.setWidthFull();
		serviceBandWidth.setItemLabelGenerator(new ItemLabelGenerator<InvServiceBandwidth>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvServiceBandwidth item) {
				return item != null && item.getBwName() != null ? item.getBwName() : "";
			}
		});
		serviceBandWidth.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetInvServiceBandwidth());

		binder.forField(serviceBandWidth).asRequired().bind(InvQinQP2PIllVlan::getInvServiceBandwidth, InvQinQP2PIllVlan::setInvServiceBandwidth);

		vlanStatus.setItems(ActivationStatus.values());
		binder.forField(vlanStatus).asRequired().bind(InvQinQP2PIllVlan::getActivationStatus,
				InvQinQP2PIllVlan::setActivationStatus);

		List<NetStatus> netStatus = UcmdbServices.getInstance().getNetStatusService().findByNepStatusAttributeElementType(PointElementType.QINQ_P2P_ILL_VLAN);

		provisioningStatus.setItems(netStatus);

		provisioningStatus.setItemLabelGenerator(new ItemLabelGenerator<NetStatus>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(NetStatus item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		binder.forField(provisioningStatus).bind(InvQinQP2PIllVlan::getInvNetStatus,
				InvQinQP2PIllVlan::setInvNetStatus);

		binder.forField(connectionType).bind(InvQinQP2PIllVlan::getConnectionType,
				InvQinQP2PIllVlan::setConnectionType);

		binder.forField(vlanCreatedDate).asRequired().withConverter(new LocalDateToLocalDateTimeConverter())
				.bind(InvQinQP2PIllVlan::getVlanCreatedDate, InvQinQP2PIllVlan::setVlanCreatedDate);

		binder.forField(remark).bind(InvQinQP2PIllVlan::getRemark, InvQinQP2PIllVlan::setRemark);

	}

	public Binder<InvQinQP2PIllVlan> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvQinQP2PIllVlan> binder) {
		this.binder = binder;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public ComboBox<ActivationStatus> getVlanStatus() {
		return vlanStatus;
	}
	
	
	private ComboBox<QinQServiceOuterVlan> createServiceVlanField() {
		ComboBox<QinQServiceOuterVlan> serviceVlanField = new ComboBox<>();
		serviceVlanField.setLabel(SERVICE_VLAN);
		serviceVlanField.setWidthFull();
		serviceVlanField.setItemLabelGenerator(new ItemLabelGenerator<QinQServiceOuterVlan>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(QinQServiceOuterVlan item) {
				return (item != null && item.getServiceType()+"("+item.getOuterVlan()+")" != null )? item.getServiceType()+"("+item.getOuterVlan()+")" : "";
			}
		});
		serviceVlanField.setDataProvider(getServiceVlanNames());
		return serviceVlanField;
	}

	protected DataProvider<QinQServiceOuterVlan, String> getServiceVlanNames() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchQinQServiceOuterVlan();
	}
	
	public boolean validateServiceVlan(QinQServiceOuterVlan selectedServiceVlan, Integer selectedInnerVlan) {
	    if (selectedServiceVlan == null || selectedInnerVlan == null) {
	        return false;
	    }

	    DataProvider<InvQinQP2PIllVlan, String> dataProvider = UcmdbServices.getInstance()
	            .getUcmdbDataProvider()
	            .fetchQinQP2PIllVlanByServiceVlan(selectedServiceVlan.toString());

	    List<InvQinQP2PIllVlan> existingVlans = new ArrayList<>();
	    dataProvider.fetch(new Query<>()).forEach(existingVlans::add);

	    boolean isDuplicate = existingVlans.stream()
	            .anyMatch(vlan -> vlan.getInnerVlan().equals(selectedInnerVlan));

	    return !isDuplicate; 
	}

	
	public void resetField() {
		serviceAccountNo.setInvalid(false);
	}
}
