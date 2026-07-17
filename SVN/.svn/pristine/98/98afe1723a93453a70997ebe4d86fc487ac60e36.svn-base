package com.nettom.ace.ucmdb.ui.form;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.DataProvider;

public class InvIPv4EditForm extends CommonEditForm<InvIPData> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected static final String IPV4 = "IPv4";
	private static final String IPADDRESS = getTranslation("ucmdb.view.edit.ipv4.ipaddress");
	private static final String MASK = getTranslation("ucmdb.view.edit.ipv4.mask");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.ipv4.description");
	private static final String STATUS = getTranslation("ucmdb.view.edit.ipv4.status");
	private static final String REQUESTER = getTranslation("ucmdb.view.edit.ipv4.rquester");
	private static final String ASSIGNEDBY = getTranslation("ucmdb.view.edit.ipv4.assignedby");
	private static final String ZONE = getTranslation("ucmdb.view.edit.ipv4.zone");
	private static final String SITE = getTranslation("ucmdb.view.edit.ipv4.site");
	private static final String DATE = getTranslation("ucmdb.view.edit.ipv4.date");
	private static final String ROLE = getTranslation("ucmdb.view.edit.ipv4.role");
	private static final String TITLE = getTranslation("ucmdb.view.edit.ipv4.title");
	
	public InvIPv4EditForm(String elementId, GMapOverlay googleMapOverlay) {
		super();
	}

	HorizontalLayout layoutTitle;
	IpAddressField ipAddress;
	IpAddressField mask;
	TextField description;
	ComboBox<IPStatus> status;
	TextField requester;
	TextField assignedBy;
	ComboBox<InvZone> zone;
	ComboBox<InvSite> site;
	DatePicker date;
	ComboBox<String> role;

	public InvIPv4EditForm(InvIPDataService service) {
		super();

		ipAddress = new IpAddressField(IPADDRESS);
		ipAddress.setShowPrefix(false);
		mask = new IpAddressField(MASK);
		mask.setShowPrefix(false);
		description = new TextField(DESCRIPTION);
		status = new ComboBox<>(STATUS);
		requester = new TextField(REQUESTER);
		assignedBy = new TextField(ASSIGNEDBY);
		assignedBy.setReadOnly(true);
		zone = new ComboBox<>(ZONE);
		site = new ComboBox<>(SITE);
		date = new DatePicker(DATE);
		role = new ComboBox<>(ROLE);

		layoutTitle = new HorizontalLayout();
		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.setSpacing(true);
		layoutTitle.setPadding(true);
		layoutTitle.setWidthFull();

		Image image = new Image("images/costumer.png", "InvIPData-logo");
		image.setHeight("40px");
		image.setWidth("40px");

		//H4 title = new H4(TITLE);
		//title.getStyle().set("margin", "0 15px");
		//title.getStyle().set("font-size", "24px");
		//title.getStyle().set("font-weight", "bold");

		//layoutTitle.add(image, title);
		VerticalLayout globalLayout = new VerticalLayout();
		globalLayout.setSpacing(false);
		globalLayout.setPadding(false);
		globalLayout.setWidthFull();

		Hr hr = new Hr();
		hr.getStyle().set("border", "1px solid #ccc");
		hr.getStyle().set("width", "100%");

		globalLayout.add(hr);

		 List<IPStatus> filteredStatuses = Arrays.stream(IPStatus.values())
	                .filter(ipStatus -> ipStatus != IPStatus.UsedByNetwork)
	                .collect(Collectors.toList());
	        status.setItems(filteredStatuses);

		site = createSiteField();
		zone = createZoneField();
		add(layoutTitle, 2);
		add(globalLayout, 2);

		add(ipAddress, status);
		add(mask, description);
		add(requester, assignedBy);
		add(zone, site);
		add(date, role);
		

		binder.forField(ipAddress)
		.bind(InvIPData::getIpAddress, (InvIPData invIPData, String value) -> {
			if (!"".equals(value.trim()))
				invIPData.setIpAddress(value.trim());
	});

		binder.forField(mask)
//	    .withValidator(maskValue -> IPAddressValidationUtils.validateMask(maskValue), "Invalid Mask")
	    .bind(InvIPData::getMask, (InvIPData invIPData, String value) -> {
	        if (!"".equals(value.trim())) {
	            invIPData.setMask(value.trim());
	        }
	    });

		binder.forField(description).bind(InvIPData::getDescription, (InvIPData invIPData, String value) -> {
			if (!"".equals(value.trim()))
				invIPData.setDescription(value.trim());
		});

		binder.forField(status).bind(InvIPData::getIpStatus, (InvIPData invIPData, IPStatus value) -> {
			if (value != null) {
				invIPData.setIpStatus(value);
			}
		});

		binder.forField(requester).bind(InvIPData::getRequester, (InvIPData invIPData, String value) -> {
			if (!"".equals(value.trim()))
				invIPData.setRequester(value.trim());
		});

		binder.forField(assignedBy).bind(InvIPData::getAssignedBy, (InvIPData invIPData, String value) -> {
			if (!"".equals(value.trim()))
				invIPData.setAssignedBy(value.trim());
		});

		binder.forField(date)
				.withConverter(localDate -> localDate != null ? localDate.atStartOfDay() : null,
						localDateTime -> localDateTime != null ? localDateTime.toLocalDate() : null)
				.bind(InvIPData::getIpDate, InvIPData::setIpDate);

		binder.forField(site).bind(InvIPData::getInvSite, (InvIPData invIPData, InvSite value) -> {
			if (value != null && !"None".equals(value.toString().trim()))
				invIPData.setInvSite(value);
			else
				invIPData.setInvSite(null);
		});

		binder.forField(zone).bind(InvIPData::getInvZone, (InvIPData invIPData, InvZone value) -> {
			if (value != null && !"None".equals(value.toString().trim()))
				invIPData.setInvZone(value);
			else
				invIPData.setInvZone(null);
		});

		status.addValueChangeListener(event -> {
			IPStatus value = event.getValue();
			String usedByNetworkValue = IPStatus.UsedByNetwork.toString().replaceAll(" ", "");

			if (value != null && usedByNetworkValue.equals(value.toString().replaceAll(" ", ""))
					|| IPStatus.UsedByNetwork.toString().equals(value)) {
				status.setReadOnly(true);
				site.setReadOnly(true);
			} else {
				status.setReadOnly(false);
				site.setReadOnly(false);
			}
		});
		role.setAllowCustomValue(true);
	}

	private ComboBox<InvSite> createSiteField() {
		ComboBox<InvSite> siteField = new ComboBox<>();
		siteField.setLabel(SITE);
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

	private ComboBox<InvZone> createZoneField() {
		ComboBox<InvZone> zoneField = new ComboBox<>();
		zoneField.setLabel(ZONE);
		zoneField.setWidthFull();
		zoneField.setItemLabelGenerator(new ItemLabelGenerator<InvZone>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvZone item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		zoneField.setDataProvider(getZoneNames());
		return zoneField;
	}

	protected DataProvider<InvZone, String> getZoneNames() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvZone();
	}
}
