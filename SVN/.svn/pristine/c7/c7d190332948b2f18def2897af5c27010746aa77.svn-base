package com.nettom.ace.ucmdb.ui.form;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvIPRangeService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.charts.model.Label;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class InvIPRangeEditForm extends CommonEditForm<InvIPRange> {

	private static final String FROM = getTranslation("ucmdb.view.edit.iprange.from");
	private static final String TO = getTranslation("ucmdb.view.edit.iprange.to");
	private static final String NETWORK_IP = getTranslation("ucmdb.view.edit.iprange.networkip");
	private static final String MASK = getTranslation("ucmdb.view.edit.iprange.mask");
	private static final String CIDR = getTranslation("ucmdb.view.edit.iprange.cidr");
	private static final String AUTOSUBNET = getTranslation("ucmdb.view.edit.iprange.autosubnet");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.iprange.description");
	private static final String STATUS = getTranslation("ucmdb.view.edit.iprange.status");
	private static final String REQUESTER = getTranslation("ucmdb.view.edit.iprange.requester");
	private static final String ASSIGNEDBY = getTranslation("ucmdb.view.edit.iprange.assignedby");
	private static final String ZONE = getTranslation("ucmdb.view.edit.iprange.zone");
	private static final String SITE = getTranslation("ucmdb.view.edit.iprange.site");
	private static final String DATE = getTranslation("ucmdb.view.edit.iprange.date");
	private static final String ROLE = getTranslation("ucmdb.view.edit.iprange.role");
	private static final String IPRANGE = getTranslation("ucmdb.view.edit.iprange.iprange");
	private static final String NETWORKIP = getTranslation("ucmdb.view.edit.iprange.networkip");
	private static final String TOIPVALIDATION = getTranslation("ucmdb.exception.IPRange.UIField.validation");
	private static final String INVALIDIP = getTranslation("ucmdb.exception.IPRange.InvalidIP");
	private static final String INVALIDMASK = getTranslation("ucmdb.exception.IPRange.InvalidMask");
	private static final String EMPTYFROM = getTranslation("ucmdb.exception.IPRange.EmptyFromIP");
	private static final String EMPTYTO = getTranslation("ucmdb.exception.IPRange.EmptyToIP");
	private static final String EMPTYMASK = getTranslation("ucmdb.exception.IPRange.EmptyMask");

	public IpAddressField from;
	public IpAddressField to;
	public IpAddressField networkIP;
	public IpAddressField mask;
	public IntegerField cidr;
	public Checkbox autoSubnet;
	public TextField description;
	public ComboBox<IPStatus> status;
	public TextField requester;
	public TextField assignedBy;
	public ComboBox<InvZone> zone;
	public ComboBox<InvSite> site;
	public DatePicker date;
	public ComboBox<String> role;
	public Label ipInfoLabel;
	public RadioButtonGroup<String> optionGroup;
	private boolean validateIPRange = true;

	public InvIPRangeEditForm(InvIPRangeService service) {
		super();

		from = new IpAddressField(FROM);
		from.setShowPrefix(false);
		to = new IpAddressField(TO);
		to.setShowPrefix(false);
		networkIP = new IpAddressField(NETWORK_IP);
		networkIP.setShowPrefix(false);
		mask = new IpAddressField(MASK);
		mask.setShowPrefix(false);
		cidr = new IntegerField(CIDR);
		autoSubnet = new Checkbox(AUTOSUBNET);
		description = new TextField(DESCRIPTION);
		status = new ComboBox<>(STATUS);
		requester = new TextField(REQUESTER);
		assignedBy = new TextField(ASSIGNEDBY);
		assignedBy.setReadOnly(true);
		zone = new ComboBox<>(ZONE);
		site = new ComboBox<>(SITE);
		date = new DatePicker(DATE);
		role = new ComboBox<>(ROLE);
		ipInfoLabel = new Label();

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

		add(layoutTitle, 2);
		add(globalLayout, 2);

		optionGroup = new RadioButtonGroup<>();
		optionGroup.setItems(IPRANGE, NETWORKIP);
		optionGroup.setValue("IP Range");

		optionGroup.addValueChangeListener(event -> {
		    if ("IP Range".equals(event.getValue())) {
		        from.setEnabled(true);
		        to.setEnabled(true);
		        from.setValue("");
		        to.setValue("");
		        networkIP.setEnabled(false);
		        networkIP.setValue("0.0.0.0");
		        validateIPRange = true; 
		    } else {
		        from.setEnabled(false);
		        to.setEnabled(false);
		        from.setValue("0.0.0.0");
		        to.setValue("0.0.0.0");
		        networkIP.setEnabled(true);
		        networkIP.setValue("");
		        validateIPRange = false; 
		    }
		    binder.validate();
		});

		cidr.setMin(1);
		cidr.setMax(32);

		HorizontalLayout checkBoxLayout = new HorizontalLayout(autoSubnet);
		checkBoxLayout.setSpacing(true);

		networkIP.setEnabled(false);
		networkIP.setValue("0.0.0.0");

		HorizontalLayout rangeLayout = new HorizontalLayout();
		rangeLayout.setWidthFull();
		rangeLayout.setSpacing(true);

		site = createSiteField();
		zone = createZoneField();

		add(optionGroup);
		add(from, to);
		add(networkIP);
		add(mask, cidr, checkBoxLayout);
		add(requester, assignedBy);
		add(zone, site);
		add(date, role);

		List<IPStatus> filteredStatuses = Arrays.stream(IPStatus.values())
				.filter(ipStatus -> ipStatus != IPStatus.UsedByNetwork).collect(Collectors.toList());
		status.setItems(filteredStatuses);

		Button showPopupButton = new Button("");
		showPopupButton.setVisible(false);
		add(showPopupButton, 2);

		 binder.forField(from)
         .bind(InvIPRange::getFromIp, (InvIPRange invIPRange, String value) -> {
             if (!"".equals(value.trim())) invIPRange.setFromIp(value.trim());
         });

		 binder.forField(to)
//		    .withValidator(toip -> {
//		        if (!validateIPRange) return true; 
//		        String fromIp = from.getValue();
//		        if (fromIp.isEmpty()) {
//		            return true;
//		        }
//		        return compareIpAddresses(fromIp, toip) < 0;
//		    }, TOIPVALIDATION)
		    .bind(InvIPRange::getToIp, (InvIPRange invIPRange, String value) -> {
		        if (!"".equals(value.trim())) invIPRange.setToIp(value.trim());
		    });

     binder.addStatusChangeListener(event -> {
         if (binder.isValid()) {
             String fromIp = from.getValue();
             String toIp = to.getValue();
             String maskString = mask.getValue();
             boolean isAutoSubnetting = autoSubnet.getValue();

             try {
                 validateRangeIPs(fromIp, toIp, maskString, isAutoSubnetting);
                 from.setErrorMessage(null);
                 to.setErrorMessage(null);
                 mask.setErrorMessage(null);
             } catch (UcmdbException e) {
                 if (fromIp == null || fromIp.isEmpty()) {
                     from.setErrorMessage(EMPTYFROM);
                 }
                 if (toIp == null || toIp.isEmpty()) {
                     to.setErrorMessage(EMPTYTO);
                 }
                 if (maskString == null || maskString.isEmpty()) {
                     mask.setErrorMessage(EMPTYMASK);
                 }
             }
         }
     });


		binder.forField(mask)
//				.withValidator(maskValue -> IPAddressValidationUtils.validateMask(maskValue), INVALIDMASK)
				.bind(InvIPRange::getMask, (InvIPRange invIPRange, String value) -> {
					if (!"".equals(value.trim())) {
						invIPRange.setMask(value.trim());
					}
				});

		binder.forField(description).bind(InvIPRange::getDescription, (InvIPRange inIPRange, String value) -> {
			if (!"".equals(value.trim()))
				inIPRange.setDescription(value.trim());
		});

		binder.forField(status).bind(InvIPRange::getRangeStatus, (InvIPRange inIPRange, IPStatus value) -> {
			if (value != null)
				inIPRange.setRangeStatus(value);
		});

		binder.forField(requester).bind(InvIPRange::getRequester, (InvIPRange inIPRange, String value) -> {
			if (!"".equals(value.trim()))
				inIPRange.setRequester(value.trim());
		});

		binder.forField(assignedBy).bind(InvIPRange::getAssignedBy, (InvIPRange inIPRange, String value) -> {
			if (!"".equals(value.trim()))
				inIPRange.setAssignedBy(value.trim());
		});

		binder.forField(site).bind(InvIPRange::getInvSite, (InvIPRange inIPRange, InvSite value) -> {
			if (value != null) {
				if (!"".equals(value.toString().trim())) {
					inIPRange.setInvSite(value);
				}
			}
		});

		binder.forField(zone).bind(InvIPRange::getInvZone, (InvIPRange inIPRange, InvZone value) -> {
			if (value != null) {
				if (!"".equals(value.toString().trim())) {
					inIPRange.setInvZone(value);
				}
			}
		});

		binder.forField(date)
				.withConverter(localDate -> localDate != null ? localDate.atStartOfDay() : null,
						localDateTime -> localDateTime != null ? localDateTime.toLocalDate() : null)
				.bind(InvIPRange::getIpRangeDate, InvIPRange::setIpRangeDate);

		binder.forField(role).bind(InvIPRange::getRole, (InvIPRange inIPRange, String value) -> {
			if (value != null)
				inIPRange.setRole(value);
		});

		autoSubnet.addValueChangeListener(event -> {
			if (event.getValue()) {
				handleAutoSubnet(mask, cidr, ipInfoLabel);
			} else {
				ipInfoLabel.setText("");
			}
		});
	}

	private void handleAutoSubnet(IpAddressField maskTxtIP, IntegerField cidrTxt, Label nbOfIpsLabel) {
		if (maskTxtIP.getValue() != null && !maskTxtIP.getValue().isEmpty()
				&& !maskTxtIP.getValue().equals("0.0.0.0")) {
			Long nbIps = IPSubnetUtils.getNbIpsByMask(maskTxtIP.getValue());
			if (nbIps != null && nbIps != 1L) {
				Long validIps = nbIps - 2;
				nbOfIpsLabel.setText(UcmdbI18NProvider.getTranslation(nbIps + " IPs (" + validIps + " valid)"));
			} else if (nbIps != null && nbIps == 1L) {
				nbOfIpsLabel.setText(nbIps + " IP");
			}
			return;
		}
		if (cidrTxt.getValue() != null && !cidrTxt.getValue().equals(0)) {
			Long nbIps = IPSubnetUtils.getNbIpsByCidr(cidrTxt.getValue().toString());
			if (nbIps != null && nbIps != 1L) {
				Long validIps = nbIps - 2;
				nbOfIpsLabel.setText(UcmdbI18NProvider.getTranslation(nbIps + " IPs (" + validIps + " valid)"));
			} else if (nbIps != null && nbIps == 1L) {
				nbOfIpsLabel.setText(UcmdbI18NProvider.getTranslation(nbIps + " IP"));
			}
		}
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

	public Binder<InvIPRange> getBinder() {
		return binder;
	}

	public void setBinder(Binder<InvIPRange> binder) {
		this.binder = binder;
	}
	
	private void validateRangeIPs(String fromIpString, String toIpString, String maskString, boolean isAutoSubnetting) throws UcmdbException {
        try {
            InetAddress fromIpAD = InetAddress.getByName(fromIpString);
            InetAddress toIpAD = InetAddress.getByName(toIpString);
            InetAddress maskAD = InetAddress.getByName(maskString);
            
            long fromIp = ipToLong(fromIpAD);
            long toIp = ipToLong(toIpAD);

            if (fromIp > toIp && !"255.255.255.254".equals(maskString)) {
            	Notification notification = new Notification(
           			 UcmdbI18NProvider.getTranslation("ucmdb.exception.IPRange.wrongRangeFromGreaterTo"),3000,
            	 Notification.Position.MIDDLE
                 );
    	 notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
         notification.open(); 
            
            }

            if (!isAutoSubnetting) {
                if (toIp - fromIp == 1) {
                	 Notification notification = new Notification(
                			 UcmdbI18NProvider.getTranslation("ucmdb.exception.IPRange.wrongRamgeOnlyOneAddress"),3000,
                	 Notification.Position.MIDDLE
                             );
                	 notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
                     notification.open(); 
                }

                long mask = ipToLong(maskAD);
                if (mask >= fromIp && mask <= toIp) {
                }
            }
        } catch (UnknownHostException e) {
            throw new RuntimeException(UcmdbI18NProvider.getTranslation("ucmdb.exception.IPRange.InvalidIP"));
        }
    }

    private long ipToLong(InetAddress ip) {
        byte[] octets = ip.getAddress();
        long result = 0;
        for (byte octet : octets) {
            result <<= 8;
            result |= octet & 0xff;
        }
        return result;
    }
    
    private int compareIpAddresses(String ip1, String ip2) {
        String[] parts1 = ip1.split("\\.");
        String[] parts2 = ip2.split("\\.");
        
        for (int i = 0; i < 4; i++) {
            int segment1 = Integer.parseInt(parts1[i]);
            int segment2 = Integer.parseInt(parts2[i]);
            if (segment1 != segment2) {
                return Integer.compare(segment1, segment2);
            }
        }
        return 0;
    }

}
