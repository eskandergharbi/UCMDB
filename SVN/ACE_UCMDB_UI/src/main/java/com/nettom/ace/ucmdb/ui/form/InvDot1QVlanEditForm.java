package com.nettom.ace.ucmdb.ui.form;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDot1QVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.VlanServiceType;
import com.nettom.ace.ucmdb.domain.service.view.InvDot1QVlanService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class InvDot1QVlanEditForm  extends CommonEditForm<InvDot1QVlan> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ComboBox<VlanServiceType> serviceType;
	private ComboBox<InvCustomer> customer;
	private ComboBox<InvServiceAccount> serviceAccount;
	private IntegerField customerVlan;
	private DatePicker vlanCreatedDate ;
	private ComboBox<ActivationStatus> vlanStatus;
	private TextField exchange;
	private TextField connectionType;
	private ComboBox<NetStatus> provisioningStatus;
	private TextArea remark;
	private ComboBox<InvServiceBandwidth> serviceBandWidth;
	private InvDot1QVlan dot1qValn=null;
	private static final String SERVICE_TYPE = getTranslation("ucmdb.view.edit.invDot1QVlan.serviceType");
	private static final String SERVICE_ACCOUNT_NO = getTranslation("ucmdb.view.edit.invDot1QVlan.serviceAccountNo");
	private static final String CUSTOMER_NAME = getTranslation("ucmdb.view.edit.invDot1QVlan.customer.name");
	private static final String CUSTOMER_VLAN = getTranslation("ucmdb.view.edit.invDot1QVlan.customerVlan");
	private static final String VLAN_STATUS = getTranslation("ucmdb.view.edit.invDot1QVlan.vlanstatus");
	private static final String BAND_WIDTH = getTranslation("ucmdb.view.edit.invDot1QVlan.bandwidth");
	private static final String CONNECTION_TYPE= getTranslation("ucmdb.view.edit.invDot1QVlan.connectiontype");
	private static final String PROVISIONING_STATUS= getTranslation("ucmdb.view.edit.invDot1QVlan.provisioningstatus");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invDot1QVlan.remark");
	private static final String EXCHANGE= getTranslation("ucmdb.view.edit.invDot1QVlan.exchange");
	private static final String CUSTOMER_VLAN_ALREADY_EXIST= getTranslation("ucmdb.view.edit.invDot1QVlan.customerVlan.duplicate");
	private static final String  SERVICE_ACCOUNT_VALUE_IN_USE = getTranslation("ucmdb.view.edit.invDot1QVlan.value.serviceaccount.inuse.customervlan");
	private static final String  CONFIGURATION_VALUE_REQUIRED= getTranslation("ucmdb.view.edit.invDot1QVlan.configurationValueRequired");
	private String customerVlanStatusPattern;
	private Set<Integer> existingDot1QCustomerVlans;
	private TextField id;
	private Map<String, List<Integer>> existingServiceAccountCustomerVlans;
	public InvDot1QVlanEditForm(InvDot1QVlanService service,String customerVlanStatusPattern) {
		super();
		this.customerVlanStatusPattern=customerVlanStatusPattern;
		existingDot1QCustomerVlans = UcmdbServices.getInstance().getInvDot1QVlanService().existingDot1QCustomerVlans();
		existingServiceAccountCustomerVlans= UcmdbServices.getInstance().getInvDot1QVlanService().getServiceAccountCustomerVlansByServiceAccountId();
		layoutTitle = new HorizontalLayout();
		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.setSpacing(true);
		layoutTitle.setPadding(true);
		layoutTitle.setWidthFull();
		Image image = new Image("images/costumer.png", "InvIPData-logo");
		image.setHeight("40px");
		image.setWidth("40px");
		
		 id = new TextField("id");
		id.setVisible(false);
	binder.forField(id).bind(invDot1QVlan ->{
		if(invDot1QVlan.getId()!=null)
		dot1qValn =UcmdbServices.getInstance().getInvDot1QVlanService().loadById(invDot1QVlan.getId());
		
		return invDot1QVlan.getId();
	}, (invDot1QVlan, value) -> {
			if (!"".equals(value.trim()))
				invDot1QVlan.setId(value.trim());

		});
		serviceType = new ComboBox<VlanServiceType>(SERVICE_TYPE);
		serviceType.setItems(VlanServiceType.values());
		binder.forField(serviceType).bind(InvDot1QVlan::getServiceType,InvDot1QVlan::setServiceType);
		 customer = new ComboBox<>(CUSTOMER_NAME);
		customer.setWidthFull();
		customer.setItemLabelGenerator(new ItemLabelGenerator<InvCustomer>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvCustomer item) {
				return (item != null && item.getCustomerName() != null )? item.getCustomerName() : "";
			}
		});
		customer.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvCustomer());
		
		binder.forField(customer).asRequired().bind(InvDot1QVlan::getInvCustomer, InvDot1QVlan::setInvCustomer);
		serviceAccount = new ComboBox<>(SERVICE_ACCOUNT_NO);
		serviceAccount.setWidthFull();
		serviceAccount.setItemLabelGenerator(new ItemLabelGenerator<InvServiceAccount>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvServiceAccount item) {
				return (item != null && item.getAccountNumber() != null )? item.getAccountNumber() : "";
			}
		});
		serviceAccount.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvServiceAccount(null,false));
		customer.addValueChangeListener(listener -> {
			if(listener.getValue()!=null) {
				serviceAccount.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvServiceAccount(listener.getValue().getCustomerId(),true));
			}else {
			serviceAccount.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvServiceAccount(null,false));
			}
		});
		binder.forField(serviceAccount).bind(InvDot1QVlan::getInvServiceAccount,InvDot1QVlan::setInvServiceAccount);
		customerVlan = new IntegerField(CUSTOMER_VLAN);
		binder.forField(customerVlan).asRequired().bind(InvDot1QVlan::getCustomerVlan,InvDot1QVlan::setCustomerVlan);
		
		vlanCreatedDate = new DatePicker(UcmdbConstant.VLAN_CREATED_DATE);
		binder.forField(vlanCreatedDate).withConverter(new LocalDateToLocalDateTimeConverter())
		.bind(InvDot1QVlan::getVlanCreatedDate,InvDot1QVlan::setVlanCreatedDate);
		vlanStatus = new ComboBox<>(VLAN_STATUS);
		vlanStatus.setWidthFull();
		vlanStatus.setItems(ActivationStatus.values());
		binder.forField(vlanStatus).bind(InvDot1QVlan::getActivationStatus,InvDot1QVlan::setActivationStatus);
		exchange= new TextField(EXCHANGE);
		binder.forField(exchange).bind(InvDot1QVlan::getExchange,InvDot1QVlan::setExchange);
		
		connectionType= new TextField(CONNECTION_TYPE);
		binder.forField(connectionType).bind(InvDot1QVlan::getConnectionType,InvDot1QVlan::setConnectionType);
		provisioningStatus = new ComboBox<NetStatus>(PROVISIONING_STATUS);
		provisioningStatus.setWidthFull();
		List<NetStatus> netStatus = UcmdbServices.getInstance().getNetStatusService().findByNepStatusAttributeElementType(PointElementType.Dot1QVlan);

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
		
		binder.forField(provisioningStatus).bind(InvDot1QVlan::getInvNetStatus,InvDot1QVlan::setInvNetStatus);
		remark = new TextArea(REMARK);
		binder.forField(remark).bind(InvDot1QVlan::getRemark,InvDot1QVlan::setRemark);
		binder.forField(serviceType).bind(InvDot1QVlan::getServiceType,InvDot1QVlan::setServiceType);
		serviceBandWidth = new ComboBox<InvServiceBandwidth>(BAND_WIDTH);
		serviceBandWidth.setWidthFull();
		serviceBandWidth.setItemLabelGenerator(new ItemLabelGenerator<InvServiceBandwidth>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvServiceBandwidth item) {
				return item != null && item.getBwName() != null ? item.getBwName() : "";
			}
		});
		serviceBandWidth.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetInvServiceBandwidth());
		
		binder.forField(serviceBandWidth).asRequired().bind(InvDot1QVlan::getInvServiceBandwidth, InvDot1QVlan::setInvServiceBandwidth);
		
	
		add(id,serviceType,customer,serviceAccount,customerVlan,vlanCreatedDate,vlanStatus,serviceBandWidth,connectionType,provisioningStatus,exchange);
		add(remark,2);

	}
	public Binder<InvDot1QVlan> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvDot1QVlan> binder) {
		this.binder = binder;
	}
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	public ComboBox<VlanServiceType> getServiceType() {
		return serviceType;
	}
	public ComboBox<ActivationStatus> getVlanStatus() {
		return vlanStatus;
	}
	public DatePicker getVlanCreatedDate() {
		return vlanCreatedDate;
	}
	public boolean validateCustomerVlan(){
		Map<VlanServiceType,Pair<Integer, Integer>> vlanServicesTypesRanges = VlanServiceType.getVlanServiceTypesRanges(customerVlanStatusPattern);
		try {
			VlanServiceType.validateVlanServiceTypeRange(vlanServicesTypesRanges, serviceType.getValue(), customerVlan.getValue());
		} catch (UcmdbException e) {
			Dialog validateDialog = new Dialog();
			
			
			Span confirmMessage = new Span(CONFIGURATION_VALUE_REQUIRED);

			
			Button confirm = new Button(UcmdbConstant.OK, event -> {

				validateDialog.close();
			});

			confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

			HorizontalLayout layout = new HorizontalLayout( confirm);
			layout.setJustifyContentMode(JustifyContentMode.END);

			validateDialog.add(confirmMessage, new Paragraph(e.getMessage()), layout);
			validateDialog.open();
			
		 
			
			return false;
		}

		if(id.getValue() == null || id.getValue().trim().equals("")){
			if(existingDot1QCustomerVlans.contains(customerVlan.getValue())){
				customerVlan.setInvalid(true);
				customerVlan.setErrorMessage(CUSTOMER_VLAN_ALREADY_EXIST);
				return false;
			}
		}else{
			Integer existCustomerVlan = dot1qValn.getCustomerVlan();
			if(!customerVlan.getValue().equals(existCustomerVlan)&& existingDot1QCustomerVlans.contains(customerVlan.getValue())){
				customerVlan.setInvalid(true);
				customer.setErrorMessage(CUSTOMER_VLAN_ALREADY_EXIST);
				return false;
			}
		}
		customerVlan.setInvalid(false);
		return true;
	}

	public void validateServiceAccountUsage(){

		if(existingServiceAccountCustomerVlans==null ||existingServiceAccountCustomerVlans.isEmpty())
			return ;

		if(serviceAccount.getValue() == null)
			return ;
		
		Integer customerVln =customerVlan.getValue();
		List<Integer> existingCustomerVlans=existingServiceAccountCustomerVlans.get(serviceAccount.getValue().getId());
		
		
		if(dot1qValn!=null && dot1qValn.getServiceAccountId() != null && dot1qValn.
				getServiceAccountId().equals(serviceAccount.getValue().getId()) 
				&& dot1qValn.getCustomerVlan().equals(customerVln)){
			return ;
		}

		if(existingCustomerVlans!=null && !existingCustomerVlans.contains(customerVln)){
			
			Dialog validateDialog = new Dialog();
			
			
			Span confirmMessage = new Span(SERVICE_ACCOUNT_VALUE_IN_USE);

			Button cancel = new Button(UcmdbConstant.CANCEL, event -> {
				serviceAccount.setInvalid(true);
				validateDialog.close();
			});

			Button confirm = new Button(UcmdbConstant.CONFIRM, event -> {
				serviceAccount.setInvalid(false);
			
				validateDialog.close();
			});

			confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

			HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
			layout.setJustifyContentMode(JustifyContentMode.END);

			validateDialog.add(confirmMessage, new Paragraph(), layout);
			validateDialog.open();
			
		 
		
	}}
	public void resetField() {
		customerVlan.setInvalid(false);
		serviceAccount.setInvalid(false);
	}
}
