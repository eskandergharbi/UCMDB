package com.nettom.ace.ucmdb.ui.form;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataV6Service;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.IPv6AddressField;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class InvIPv6EditForm extends CommonEditForm<InvIPDataV6> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected static final String IPV6 = "IPV6";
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

	Binder<InvIPDataV6> binder = new Binder<>();
	HorizontalLayout layoutTitle;

	IPv6AddressField ipAddress;
	IntegerField mask;
	TextField description;
	ComboBox<IPStatus> status;
	TextField requester;
	TextField assignedBy;
	ComboBox<InvZone> zone;
	ComboBox<InvSite> site;
	DatePicker date;
	ComboBox<String> role;

	public InvIPv6EditForm(InvIPDataV6Service service) {
		super();

		ipAddress = new IPv6AddressField(IPADDRESS);
		mask = new IntegerField(MASK);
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

		binder.forField(ipAddress).bind(InvIPDataV6::getIpAddress, (InvIPDataV6 invIPDataV6, String value) -> {
			if (!"".equals(value.trim()))
				invIPDataV6.setIpAddress(value.trim());
		});

		binder.forField(mask).bind(InvIPDataV6::getPrefix, (InvIPDataV6 invIPDataV6, Integer value) -> {
			if (!"".equals(value))
				invIPDataV6.setPrefix(value);
		});

		binder.forField(description).bind(InvIPDataV6::getDescription, (InvIPDataV6 invIPDataV6, String value) -> {
			if (!"".equals(value.trim()))
				invIPDataV6.setDescription(value.trim());
		});

		binder.forField(status).bind(InvIPDataV6::getIpStatus, (InvIPDataV6 invIPDataV6, IPStatus value) -> {
			if (value != null)
				invIPDataV6.setIpStatus(value);
		});

		binder.forField(requester).bind(InvIPDataV6::getRequester, (InvIPDataV6 invIPDataV6, String value) -> {
			if (!"".equals(value.trim()))
				invIPDataV6.setRequester(value.trim());
		});

		binder.forField(assignedBy).bind(InvIPDataV6::getAssignedBy, (InvIPDataV6 invIPDataV6, String value) -> {
			if (!"".equals(value.trim()))
				invIPDataV6.setAssignedBy(value.trim());
		});

		binder.forField(site).bind(InvIPDataV6::getInvSite, (InvIPDataV6 invIPData, InvSite value) -> {
			if (value != null && !"None".equals(value.toString().trim()))
				invIPData.setInvSite(value);
			else
				invIPData.setInvSite(null);
		});

		binder.forField(zone).bind(InvIPDataV6::getInvZone, (InvIPDataV6 invIPData, InvZone value) -> {
			if (value != null && !"None".equals(value.toString().trim()))
				invIPData.setInvZone(value);
			else
				invIPData.setInvZone(null);
		});


		binder.forField(date)
				.withConverter(localDate -> localDate != null ? localDate.atStartOfDay() : null,
						localDateTime -> localDateTime != null ? localDateTime.toLocalDate() : null)
				.bind(InvIPDataV6::getIpDate, InvIPDataV6::setIpDate);

		binder.forField(role).bind(InvIPDataV6::getRole, (InvIPDataV6 invIPDataV6, String value) -> {
			if (value != null)
				invIPDataV6.setRole(value);
		});
	}

	private ComboBox<InvSite> createSiteField() {
		ComboBox<InvSite> siteField = new ComboBox<>();
		siteField.setLabel("Site");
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
		zoneField.setLabel("Zone");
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

	public Binder<InvIPDataV6> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvIPDataV6> binder) {
		this.binder = binder;
	}
}
