package com.nettom.ace.ucmdb.ui.form;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQCustomerVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvCustomerService;
import com.nettom.ace.ucmdb.domain.service.view.InvQinQMplsVlanService;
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

public class InvQinQMplsVlanEditFrom extends CommonEditForm<InvQinQMplsVlan> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String SERVICE_VLAN = getTranslation("ucmdb.view.edit.invQinQMplsVlan.servicevlan");
	private static final String CUSTOMERNAME = getTranslation("ucmdb.view.edit.invQinQMplsVlan.customername");
	private static final String INNERVLAN = getTranslation("ucmdb.view.edit.invQinQMplsVlan.innervlan");
	private static final String SERVICEACCNO = getTranslation("ucmdb.view.edit.invQinQMplsVlan.serviceaccno");
	private static final String EXCHANGE = getTranslation("ucmdb.view.edit.invQinQMplsVlan.exchange");
	private static final String BANDWIDTH = getTranslation("ucmdb.view.edit.invQinQMplsVlan.bandwidth");
	private static final String ACTIVATIONSTATUS = getTranslation("ucmdb.view.edit.invQinQMplsVlan.activationstatus");
	private static final String PROVISIONINGSTATUS = getTranslation("ucmdb.view.edit.invQinQMplsVlan.nepstatus");
	private static final String CONNECTIONTYPE = getTranslation("ucmdb.view.edit.invQinQMplsVlan.connectiontype");
	private static final String VLANCREATEDDATE = getTranslation("ucmdb.view.edit.invQinQMplsVlan.vlancreateddate");
	private static final String SITENAME = getTranslation("ucmdb.view.edit.invQinQMplsVlan.sitename")	;
	private static final String SITECOMMNENT = getTranslation("ucmdb.view.edit.invQinQMplsVlan.sitecomment");
	private static final String REMARK = getTranslation("ucmdb.view.edit.invQinQMplsVlan.remark");

	private ComboBox<QinQCustomerVlan> serviceVlan;
	private IntegerField innerVlan;
	private TextField customerName; 
	private ComboBox<InvServiceAccount> serviceAccountNo;
	private TextField exchange;
	private ComboBox<InvServiceBandwidth> serviceBandWidth;
	private ComboBox<ActivationStatus> vlanStatus;
	private ComboBox<NetStatus> provisioningStatus;
	private TextField connectionType;
	private DatePicker vlanCreatedDate;
	private ComboBox<InvSite> siteName;
	private TextField siteComment;
	private TextArea remark;
	
	@Autowired
	private InvCustomerService invCustomerService;

	public InvQinQMplsVlanEditFrom(InvQinQMplsVlanService service, String customerVlanStatusPattern) {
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

		serviceVlan = new ComboBox<QinQCustomerVlan>(SERVICE_VLAN);
		innerVlan = new IntegerField(INNERVLAN);
		customerName = new TextField(CUSTOMERNAME); 
		customerName.setEnabled(false);
		serviceAccountNo = new ComboBox<InvServiceAccount>(SERVICEACCNO);
		exchange = new TextField(EXCHANGE);
		serviceBandWidth = new ComboBox<InvServiceBandwidth>(BANDWIDTH);
		vlanStatus = new ComboBox<ActivationStatus>(ACTIVATIONSTATUS);
		provisioningStatus = new ComboBox<NetStatus>(PROVISIONINGSTATUS);
		connectionType = new TextField(CONNECTIONTYPE);
		vlanCreatedDate = new DatePicker(VLANCREATEDDATE);
		siteName = createSiteField();
		siteComment = new TextField(SITECOMMNENT);
		remark = new TextArea(REMARK);
		remark.setWidthFull();

		headerLayout.add(image, title);
		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1), new FormLayout.ResponsiveStep("600px", 2));
		add(serviceVlan, customerName,innerVlan, serviceAccountNo, exchange, serviceBandWidth, vlanStatus,
				provisioningStatus, connectionType, vlanCreatedDate,siteName,siteComment);
		add(remark, 2);

		serviceVlan.setItemLabelGenerator(new ItemLabelGenerator<QinQCustomerVlan>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(QinQCustomerVlan item) {
				return (item != null && item.getServiceVlan() != null) ? item.getServiceVlan().toString() : "";
			}
		});
		serviceVlan.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchQinQCustomerVlan());
		binder.forField(serviceVlan).asRequired().bind(InvQinQMplsVlan::getServiceVlanVW,InvQinQMplsVlan::setServiceVlanVW);

		binder.forField(innerVlan).asRequired().bind(InvQinQMplsVlan::getInnerVlan, InvQinQMplsVlan::setInnerVlan);

		binder.forField(customerName).asRequired().bind(InvQinQMplsVlan::getCustomerName, InvQinQMplsVlan::setCustomerName);

		binder.forField(serviceAccountNo).bind(InvQinQMplsVlan::getServiceAccountNb, InvQinQMplsVlan::setServiceAccountNb);

		binder.forField(exchange).bind(InvQinQMplsVlan::getExchange, InvQinQMplsVlan::setExchange);

		serviceBandWidth.setWidthFull();
		serviceBandWidth.setItemLabelGenerator(new ItemLabelGenerator<InvServiceBandwidth>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvServiceBandwidth item) {
				return item != null && item.getBwName() != null ? item.getBwName() : "";
			}
		});
		serviceBandWidth.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetInvServiceBandwidth());

		binder.forField(serviceBandWidth).asRequired().bind(InvQinQMplsVlan::getInvServiceBandwidth,
				InvQinQMplsVlan::setInvServiceBandwidth);

		vlanStatus.setItems(ActivationStatus.values());
		binder.forField(vlanStatus).bind(InvQinQMplsVlan::getActivationStatus,
				InvQinQMplsVlan::setActivationStatus);

		List<NetStatus> netStatus = UcmdbServices.getInstance().getNetStatusService().findByNepStatusAttributeElementType(PointElementType.QinQMplsVlan);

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
		binder.forField(provisioningStatus).bind(InvQinQMplsVlan::getInvNetStatus,
				InvQinQMplsVlan::setInvNetStatus);

		binder.forField(connectionType).bind(InvQinQMplsVlan::getConnectionType,
				InvQinQMplsVlan::setConnectionType);

		binder.forField(vlanCreatedDate).withConverter(new LocalDateToLocalDateTimeConverter())
				.bind(InvQinQMplsVlan::getVlanCreatedDate, InvQinQMplsVlan::setVlanCreatedDate);

		binder.forField(siteName).bind(InvQinQMplsVlan::getSiteVW,InvQinQMplsVlan::setSiteVW);
		
		binder.forField(siteComment).bind(InvQinQMplsVlan::getSiteComment,InvQinQMplsVlan::setSiteComment);
		
		binder.forField(remark).bind(InvQinQMplsVlan::getRemark, InvQinQMplsVlan::setRemark);

	}

	public Binder<InvQinQMplsVlan> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvQinQMplsVlan> binder) {
		this.binder = binder;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public ComboBox<ActivationStatus> getVlanStatus() {
		return vlanStatus;
	}
	
	private ComboBox<InvSite> createSiteField() {
		ComboBox<InvSite> siteField = new ComboBox<>();
		siteField.setLabel(SITENAME);
		siteField.setWidthFull();
		siteField.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		siteField.setDataProvider(getSiteNames());
		return siteField;
	}

	
	protected DataProvider<InvSite, String> getSiteNames() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId());
	}
}

