package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPDataV6;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataV6Service;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IPDataV6CsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvIPv6EditForm;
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

public class InvIPDatav6AddressView extends GenericEntityCrudView<InvIPDataV6, String> {

	private static final long serialVersionUID = -6210264854867637400L;

	Version selectedVersion;

	public InvIPDatav6AddressView(InvIPDataV6Service service) {
		super(QInvIPDataV6.invIPDataV6, service);

		StringPath versionId = QInvIPDataV6.invIPDataV6.versionId;
		selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem("IPv6 Addressing Management");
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add IP");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		/*if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(newB).setEnabled(false);
		else*/
			addNewItemButton(newB);

		setEditor(createipdataV6editor(service));
		exportItem(UcmdbActionConst.EXPORT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT);
	}

	public static BinderCrudEditor<InvIPDataV6> createipdataV6editor(InvIPDataV6Service service) {
		InvIPv6EditForm ipdatav6form = new InvIPv6EditForm(service);

		return new BinderCrudEditor<InvIPDataV6>(ipdatav6form.getBinder(), ipdatav6form) {

			@Override
			public void setItem(InvIPDataV6 item, boolean validate) {
				item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
				super.setItem(item, validate);
			}
		};
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addColumn(InvIPDataV6::getLocallink, "localLink", "Local Link", QInvIPDataV6.invIPDataV6.locallink);
		addColumn(InvIPDataV6::getIpStatus, "ipStatus", "Status", QInvIPDataV6.invIPDataV6.ipStatus);
		addColumn(InvIPDataV6::getDescription, "description", "Description", QInvIPDataV6.invIPDataV6.description);
		// addColumn(InvIPDataV6::getNetworkIP, "networkIP", "Network IP",
		// QInvIPData.invIPData.networkIP);
		addColumn(InvIPDataV6::getRequester, "requester", "Requester", QInvIPDataV6.invIPDataV6.requester);
		addColumn(InvIPDataV6::getAssignedBy, "assignedBy", "Assigned By", QInvIPDataV6.invIPDataV6.assignedBy);
		addColumn(InvIPDataV6::getZoneName, "zoneName", "Zone", QInvIPDataV6.invIPDataV6.zoneName);
		addLocaleDateColumn(InvIPDataV6::getIpDate, "ipDate", "Date", UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvIPDataV6.invIPDataV6.ipDate);
		addColumn(InvIPDataV6::getSiteName, "siteName", "Site", QInvIPDataV6.invIPDataV6.siteName);
		addColumn(InvIPDataV6::getObjectId, "ObjectId", "Node", QInvIPDataV6.invIPDataV6.objectId);
		addColumn(InvIPDataV6::getName, "name", "Node Name", QInvIPDataV6.invIPDataV6.name);
		// addColumn(InvIPDataV6::getVlan, "vlan", "Vlan", QInvIPData.invIPData.vlan);
		
		Button newB = new Button("Add IP V6");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		/*if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT))
		addNewItemButton(newB).setEnabled(false);
	else*/
		addNewItemButton(newB);
	}

	@Override
	protected void addButtons() {
		super.addButtons();
		addImportCsvButton(IPDataV6CsvImportContainer.class);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_DATA_V6_SHOW_REPORT);
	}
}
