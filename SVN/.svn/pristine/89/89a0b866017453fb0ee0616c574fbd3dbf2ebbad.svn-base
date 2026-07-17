package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIPRange;
import com.nettom.ace.ucmdb.domain.service.view.InvIPRangeService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IPRangeCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvIPRangeEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.icon.IronIcon;

public class InvIPRangeAddressView extends GenericEntityCrudView<InvIPRange, String> {

	private static final long serialVersionUID = 814315296825017122L;

	private static final String IPRANGE = getTranslation("ucmdb.view.edit.iprange.iprange");
	private static final String STATUS = getTranslation("ucmdb.view.edit.iprange.status");
	private static final String REQUESTER = getTranslation("ucmdb.view.edit.iprange.requester");
	private static final String ASSIGNEDBY = getTranslation("ucmdb.view.edit.iprange.assignedby");
	private static final String ZONE = getTranslation("ucmdb.view.edit.iprange.zone");
	private static final String SITE = getTranslation("ucmdb.view.edit.iprange.site");
	private static final String DATE = getTranslation("ucmdb.view.edit.iprange.date");
	private static final String MASK = getTranslation("ucmdb.view.edit.iprange.mask");
	private static final String DESCRIPTION = getTranslation("ucmdb.view.edit.iprange.description");
	private static final String NETWORKIP = getTranslation("ucmdb.view.edit.iprange.networkip");
	private static final String BROADCASTIP = getTranslation("ucmdb.view.edit.iprange.broadcastip");
	private static final String NODE = getTranslation("ucmdb.view.edit.iprange.node");
	private static final String NODENAME = getTranslation("ucmdb.view.edit.iprange.nodename");
	private static final String VLAN = getTranslation("ucmdb.view.edit.iprange.vlan");

	public InvIPRangeAddressView(InvIPRangeService invIPRangeService) {
		super(QInvIPRange.invIPRange, invIPRangeService);

		StringPath versionId = QInvIPRange.invIPRange.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem("IP Range");
		crudI18n.setEditLabel("Edit IP");
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "ip data"));
		setI18n(crudI18n);
//		addCrudEditColumn();

		getGrid().addComponentColumn(item -> {
			Button editButton = new Button(new IronIcon("vaadin", "edit"), e -> {
				edit(item, EditMode.EXISTING_ITEM);
			});

			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button saveButton = new Button("Add Range");
		setupNewButtonListener(saveButton);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(saveButton).setEnabled(false);
		else
			addNewItemButton(saveButton);

		setEditor(createiprangeeditor(invIPRangeService));
		saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
//		add(saveButton);
		exportItem(UcmdbActionConst.EXPORT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT);
	}

	public static BinderCrudEditor<InvIPRange> createiprangeeditor(InvIPRangeService service) {
		InvIPRangeEditForm ipRangeForm = new InvIPRangeEditForm(service);
		return new BinderCrudEditor<InvIPRange>(ipRangeForm.getBinder(), ipRangeForm) {

			@Override
			public void setItem(InvIPRange item, boolean validate) {
				item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
				super.setItem(item, validate);
			}

			@Override
			public boolean validate() {
				boolean isValid = true;

				String mask = ipRangeForm.mask.getValue();
				Integer cidr = ipRangeForm.cidr.getValue();
				String fromIP, toIP, networkIp;

				if ((mask == null || mask.isEmpty() || "0.0.0.0".equals(mask)) && (cidr == null || cidr == 0)) {
					ipRangeForm.mask.setInvalid(true);
					ipRangeForm.mask.setErrorMessage(
							UcmdbI18NProvider.getTranslation("window.IPAddressManagementFrame.shouldFillMaskOrCidr"));
					isValid = false;
				} else if (mask != null && !mask.isEmpty() && !"0.0.0.0".equals(mask) && cidr != null && cidr > 0) {
					ipRangeForm.mask.setInvalid(true);
					ipRangeForm.mask.setErrorMessage(
							UcmdbI18NProvider.getTranslation("window.IPAddressManagementFrame.chooseMaskOrCIDR"));
					isValid = false;
				} else {
					ipRangeForm.mask.setInvalid(false);
					ipRangeForm.mask.setErrorMessage(null);
				}

				// constant

				if (!ipRangeForm.optionGroup.equals(IPRANGE)) {

					fromIP = ipRangeForm.from.getValue();
					toIP = ipRangeForm.to.getValue();

					if (fromIP == null || fromIP.isEmpty() || "0.0.0.0".equals(fromIP) || toIP == null || toIP.isEmpty()
							|| "0.0.0.0".equals(toIP)) {
						ipRangeForm.from.setInvalid(true);
						ipRangeForm.to.setInvalid(true);
						ipRangeForm.from.setErrorMessage(UcmdbI18NProvider
								.getTranslation("window.IPAddressManagementFrame.shouldFillFromAndTo"));
						isValid = false;
					}

					if (cidr != null && cidr > 0) {
						IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(fromIP + "/" + cidr);
						if (cidr.equals(32)) {
							mask = "255.255.255.255";
						} else {
							mask = ipSubnetUtils.getInfo().getNetmask();
						}
						ipRangeForm.mask.setValue(mask);
					}
				} else {
					networkIp = ipRangeForm.networkIP.getValue();

					if (networkIp == null || networkIp.isEmpty() || "0.0.0.0".equals(networkIp)) {
						ipRangeForm.networkIP.setInvalid(true);
						ipRangeForm.networkIP.setErrorMessage(UcmdbI18NProvider
								.getTranslation("window.IPAddressManagementFrame.shouldFillNetworkIP"));
						isValid = false;
					}

					if (mask != null && !mask.isEmpty() && !"0.0.0.0".equals(mask)) {
						IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(networkIp, mask);
						fromIP = ipSubnetUtils.getInfo().getLowAddress();
						toIP = ipSubnetUtils.getInfo().getHighAddress();
					} else if (cidr != null && cidr > 0) {
						IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(networkIp + "/" + cidr);
						fromIP = ipSubnetUtils.getInfo().getLowAddress();
						toIP = ipSubnetUtils.getInfo().getHighAddress();
						if (cidr.equals(32)) {
							mask = "255.255.255.255";
						} else {
							mask = ipSubnetUtils.getInfo().getNetmask();
						}
						ipRangeForm.mask.setValue(mask);
					}

					if (IPSubnetUtils.getCidrByMask(mask) < 22)
						ipRangeForm.cidr.setInvalid(true);
					ipRangeForm.cidr.setErrorMessage(UcmdbI18NProvider
							.getTranslation("Auto-Subnetting is not supported if CIDR is less than 22"));
					if (cidr != null && cidr.equals(31))
						ipRangeForm.cidr.setInvalid(true);
					ipRangeForm.cidr.setErrorMessage(
							UcmdbI18NProvider.getTranslation("/31 is not supported for auto-subnetting"));
					if (mask != null && mask.equals("255.255.255.254"))
						ipRangeForm.cidr.setInvalid(true);
					ipRangeForm.mask.setErrorMessage(
							UcmdbI18NProvider.getTranslation("/255.255.255.254 is not supported for auto-subnetting"));

				}

				boolean otherValidations = super.validate();

				return isValid && otherValidations;
			}
		};
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addColumn(InvIPRange::getIpRange, "ipRange", IPRANGE, QInvIPRange.invIPRange.ipRange);
		addColumn(InvIPRange::getMask, "mask", MASK, QInvIPRange.invIPRange.mask);
		addColumn(InvIPRange::getRangeStatus, "rangeStatus", STATUS, QInvIPRange.invIPRange.rangeStatus);
		addColumn(InvIPRange::getDescription, "description", DESCRIPTION, QInvIPRange.invIPRange.description);
		// addColumn(InvIPRange::getNetworkIP, "networkIP", NETWORKIP,
		// QInvIPData.invIPData.networkIP);
		// addColumn(InvIPRange::getBroadcastIP, "broadcastIP", BROADCASTIP,
		// QInvIPData.invIPData.broadcastIP);
		addColumn(InvIPRange::getRequester, "requester", REQUESTER, QInvIPRange.invIPRange.requester);
		addColumn(InvIPRange::getAssignedBy, "assignedBy", ASSIGNEDBY, QInvIPRange.invIPRange.assignedBy);
		addColumn(InvIPRange::getZoneName, "zoneName", ZONE, QInvIPRange.invIPRange.zoneName);
		addLocaleDateColumn(InvIPRange::getIpRangeDate, "ipRangeDate", DATE, UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvIPRange.invIPRange.ipRangeDate);
		addColumn(InvIPRange::getSiteName, "siteName", SITE, QInvIPRange.invIPRange.siteName);
		addColumn(InvIPRange::getNodeObjectId, "nodeObjectId", NODE, QInvIPRange.invIPRange.nodeObjectId);
		addColumn(InvIPRange::getNodeName, "nodeName", NODENAME, QInvIPRange.invIPRange.nodeName);
		// addColumn(InvIPRange::getVlan, "vlan", VLAN, QInvIPData.invIPData.vlan);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_RANGE_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(IPRangeCsvImportContainer.class);
		super.addButtons();
	}
}
