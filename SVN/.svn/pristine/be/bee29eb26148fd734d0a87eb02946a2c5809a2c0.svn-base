package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.ipManagement.BandwidthUnit;
import com.nettom.ace.ucmdb.domain.model.ipManagement.IpType;
import com.nettom.ace.ucmdb.domain.model.ipManagement.ServiceCategory;
import com.nettom.ace.ucmdb.domain.model.ipManagement.SubnetStatus;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNgooss;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvNgoossService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.validator.RegexpValidator;

public class InvNgoossEditForm extends CommonEditForm<InvNgooss> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String RIPEPREFIX = getTranslation("ucmdb.view.edit.invngooss.ripeprefix");
	private static final String OMANTELPREFIX = getTranslation("ucmdb.view.edit.invngooss.omantelprefix");
	private static final String SUBNETASSIGNMENT = getTranslation("ucmdb.view.edit.invngooss.subnetassignment");
	private static final String DETAILSUBNET = getTranslation("ucmdb.view.edit.invngooss.detailsubnet");
	private static final String SUBNETSTATUS = getTranslation("ucmdb.view.edit.invngooss.subnetstatus");
	private static final String SERVICECATEGORY = getTranslation("ucmdb.view.edit.invngooss.servicecategory");
	private static final String DEVICE = getTranslation("ucmdb.view.edit.invngooss.device");
	private static final String IPTYPE = getTranslation("ucmdb.view.edit.invngooss.iptype");
	private static final String NODEDETAILS = getTranslation("ucmdb.view.edit.invngooss.nodedetails");
	private static final String STATICADSLNUMBER = getTranslation("ucmdb.view.edit.invngooss.staticadslnumber");
	private static final String SITENAME = getTranslation("ucmdb.view.edit.invngooss.sitename");
	private static final String CUSTOMERACCOUNTNB = getTranslation("ucmdb.view.edit.invngooss.customeraccountnb");
	private static final String CUSTOMERNAME = getTranslation("ucmdb.view.edit.invngooss.customername");
	private static final String BANDWIDTH = getTranslation("ucmdb.view.edit.invngooss.bandwidth");
	private static final String BANDWIDTHUNIT = getTranslation("ucmdb.view.edit.invngooss.bandwidthunit");
	private static final String CUSTOMEREMAIL = getTranslation("ucmdb.view.edit.invngooss.customeremail");
	private static final String MSANNAME = getTranslation("ucmdb.view.edit.invngooss.msanname");
	private static final String MSANMANAGEMENTIP = getTranslation("ucmdb.view.edit.invngooss.msanmanagementip");
	private static final String MSANPORT = getTranslation("ucmdb.view.edit.invngooss.msanport");
	private static final String SERVICEVLAN = getTranslation("ucmdb.view.edit.invngooss.servicevlan");
	private static final String INNERVLAN = getTranslation("ucmdb.view.edit.invngooss.innervlan");
	private static final String INTERFACE = getTranslation("ucmdb.view.edit.invngooss.interface");
	private static final String UPDATE = getTranslation("ucmdb.view.edit.invngooss.update");
	private static final String ASSIGNEDBY = getTranslation("ucmdb.view.edit.invngooss.assignedby");
	private static final String REMARK1 = getTranslation("ucmdb.view.edit.invngooss.remark1");
	private static final String REMARK2 = getTranslation("ucmdb.view.edit.invngooss.remark2");

	private final IpAddressField ripePrefix;
	private final IpAddressField omantelPrefix;
	private final IpAddressField subnetAssignment;
	private final IpAddressField detailSubnet;
	private final ComboBox<SubnetStatus> subnetStatus;
	private final ComboBox<ServiceCategory> serviceCategory;
	private final TextField device;
	private final ComboBox<IpType> ipType;
	private final IpAddressField nodeDetails;
	private IntegerField staticAdslNb;
	private ComboBox<InvSite> siteName;
	private ComboBox<InvServiceAccount> customerAccountNb;
	private final TextField customerName;
	private final IntegerField bandwidth;
	private ComboBox<BandwidthUnit> bandwidthUnit;
	private final TextField customerEmail;
	private final TextField msanName;
	private final IpAddressField msanManagementIp;
	private final TextField msanPort;
	private final IntegerField serviceVlan;
	private final IntegerField innerVlan;;
	private final TextField interfaceField;
	private final DatePicker update;
	private final TextField assignedBy;
	private final TextField remark1;
	private final TextField remark2;

	public InvNgoossEditForm(InvNgoossService service) {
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

		ripePrefix = new IpAddressField(RIPEPREFIX);
		omantelPrefix = new IpAddressField(OMANTELPREFIX);
		subnetAssignment = new IpAddressField(SUBNETASSIGNMENT);
		detailSubnet = new IpAddressField(DETAILSUBNET);
		subnetStatus = new ComboBox<SubnetStatus>(SUBNETSTATUS);
		serviceCategory = new ComboBox<ServiceCategory>(SERVICECATEGORY);
		device = new TextField(DEVICE);
		ipType = new ComboBox<IpType>(IPTYPE);
		nodeDetails = new IpAddressField(NODEDETAILS);
		nodeDetails.setShowPrefix(false);
		staticAdslNb = new IntegerField(STATICADSLNUMBER);
		siteName = new ComboBox<InvSite>(SITENAME);
		customerAccountNb = new ComboBox<InvServiceAccount>(CUSTOMERACCOUNTNB);
		customerName = new TextField(CUSTOMERNAME);
		bandwidth = new IntegerField(BANDWIDTH);
		bandwidthUnit = new ComboBox<BandwidthUnit>(BANDWIDTHUNIT);
		customerEmail = new TextField(CUSTOMEREMAIL);
		msanName = new TextField(MSANNAME);
		msanManagementIp = new IpAddressField(MSANMANAGEMENTIP);
		msanManagementIp.setShowPrefix(false);
		msanPort = new TextField(MSANPORT);
		serviceVlan = new IntegerField(SERVICEVLAN);
		innerVlan = new IntegerField(INNERVLAN);
		interfaceField = new TextField(INTERFACE);
		update = new DatePicker(UPDATE);
		assignedBy = new TextField(ASSIGNEDBY);
		remark1 = new TextField(REMARK1);
		remark2 = new TextField(REMARK2);

		customerAccountNb = createServiceAccountField();
		siteName = createSiteNameField();

		customerName.setReadOnly(true);
		add(ripePrefix, omantelPrefix);
		add(subnetAssignment, detailSubnet);
		add(subnetStatus);
		add(serviceCategory, device);
		add(ipType, nodeDetails);
		add(staticAdslNb, siteName); //
		add(customerAccountNb, customerName);
		add(bandwidth,bandwidthUnit,customerEmail);//
		add(msanName, msanManagementIp);
		add(msanPort, serviceVlan);
		add(innerVlan, interfaceField);
		add(update, assignedBy);
		add(remark1, remark2);

		binder.forField(ripePrefix)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvNgooss::getRipePrefix, (InvNgooss invNgooss, String value) -> {
					if (!"".equals(value.trim()))
						invNgooss.setRipePrefix(value.trim());
				});

		binder.forField(omantelPrefix)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvNgooss::getOmanTelPrefix, (InvNgooss invNgooss, String value) -> {
					if (!"".equals(value.trim()))
						invNgooss.setOmanTelPrefix(value.trim());
				});

		binder.forField(subnetAssignment)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvNgooss::getSubnetsAssignment, (InvNgooss invNgooss, String value) -> {
					if (!"".equals(value.trim()))
						invNgooss.setSubnetsAssignment(value.trim());
				});

		binder.forField(detailSubnet)
				.withValidator(new RegexpValidator("Invalid IP address with prefix format", ipWithPrefixRegex))
				.bind(InvNgooss::getDetailSubnets, (InvNgooss invNgooss, String value) -> {
					if (!"".equals(value.trim()))
						invNgooss.setDetailSubnets(value.trim());
				});

		subnetStatus.setItems(SubnetStatus.values());
		binder.forField(subnetStatus)
				.withConverter(subnetStatus -> subnetStatus != null ? subnetStatus.name() : null,
						string -> string != null ? SubnetStatus.valueOf(string) : null, "Invalid subnet status")
				.bind(InvNgooss::getSubNetStatus, InvNgooss::setSubNetStatus);

		serviceCategory.setItems(ServiceCategory.values());
		binder.forField(serviceCategory).bind(InvNgooss::getServicecategory, InvNgooss::setServicecategory);
		
		bandwidthUnit.setItems(BandwidthUnit.values());
		binder.forField(bandwidthUnit).bind(InvNgooss::getBandwidthUnit, InvNgooss::setBandwidthUnit);

		binder.forField(device).bind(InvNgooss::getDevice, InvNgooss::setDevice);

		ipType.setItems(IpType.values());
		binder.forField(ipType).bind(InvNgooss::getIptype, InvNgooss::setIptype);

		binder.forField(nodeDetails)
				.bind(InvNgooss::getNodedetails, (InvNgooss invNgooss, String value) -> {
					if (!"".equals(value.trim()))
						invNgooss.setNodedetails(value.trim());
				});
		
		binder.forField(staticAdslNb).bind(InvNgooss::getAdslNumber,InvNgooss::setAdslNumber);

		binder.forField(customerAccountNb).bind(InvNgooss::getInvServiceAccount, InvNgooss::setInvServiceAccount);
		customerAccountNb.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				customerName.setValue(listener.getValue().getCustomerName());
			}
		});

		binder.forField(siteName).bind(InvNgooss::getInvSite, (InvNgooss invIPData, InvSite value) -> {
			if (value != null && !"None".equals(value.toString().trim()))
				invIPData.setInvSite(value);
			else
				invIPData.setInvSite(null);
		});

		binder.forField(customerName).bind(InvNgooss::getCustomername, (InvNgooss invIll, String value) -> {
			if (!"".equals(value.trim()))
				invIll.setCustomername(value.trim());
		});

		binder.forField(bandwidth).bind(InvNgooss::getBandwidth, InvNgooss::setBandwidth);

		binder.forField(customerEmail)
				.withValidator(
						email -> email != null && email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"),
						"Invalid email address")
				.bind(InvNgooss::getCustomeremail, (InvNgooss invIll, String value) -> {
					if (!"".equals(value.trim())) {
						invIll.setCustomeremail(value.trim());
					}
				});

		binder.forField(msanName).bind(InvNgooss::getMsanname, InvNgooss::setMsanname);
		binder.forField(msanManagementIp)
				.bind(InvNgooss::getMsanmanagip, (InvNgooss invNgooss, String value) -> {
					if (!"".equals(value.trim()))
						invNgooss.setMsanmanagip(value.trim());
				});
		binder.forField(msanPort).bind(InvNgooss::getMsanport, InvNgooss::setMsanport);
		binder.forField(serviceVlan).bind(InvNgooss::getServicevlan, InvNgooss::setServicevlan);
		binder.forField(innerVlan).bind(InvNgooss::getInnervlan, InvNgooss::setInnervlan);
		binder.forField(interfaceField).bind(InvNgooss::getInterfacee, InvNgooss::setInterfacee);
		binder.forField(assignedBy).bind(InvNgooss::getAssignedby, InvNgooss::setAssignedby);
		binder.forField(remark1).bind(InvNgooss::getRemark1, InvNgooss::setRemark1);
		binder.forField(remark2).bind(InvNgooss::getRemark2, InvNgooss::setRemark2);
		binder.forField(update).withConverter(new LocalDateToLocalDateTimeConverter()).bind(InvNgooss::getUpdate,
				InvNgooss::setUpdate);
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

	private ComboBox<InvSite> createSiteNameField() {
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
