package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPData;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IPDataCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvIPv4EditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.icon.IronIcon;

public class InvIPDataAddressView extends GenericEntityCrudView<InvIPData, String> {

	private static final long serialVersionUID = -6210264854867637400L;

	public InvIPDataAddressView(InvIPDataService service) {
		super(QInvIPData.invIPData, service);

		StringPath versionId = QInvIPData.invIPData.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem("IPv4 Addressing Management");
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);
			return editButton;
		});

		Button newB = new Button("Add IP");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		/*if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_DATA_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(newB).setEnabled(false);
		else*/
			addNewItemButton(newB);
		setEditor(createipdataeditor(service));
		exportItem(UcmdbActionConst.EXPORT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT);
		
	}

	@Override
	protected void addButtons() {
		addImportCsvButton(IPDataCsvImportContainer.class);
		super.addButtons();
	}
	public static BinderCrudEditor<InvIPData> createipdataeditor(InvIPDataService service) {
		InvIPv4EditForm ipdatav4form = new InvIPv4EditForm(service);
		return new BinderCrudEditor<InvIPData>(ipdatav4form.getBinder(), ipdatav4form);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		addColumn(InvIPData::getMask, "mask", "Mask", QInvIPData.invIPData.mask);
		addColumn(InvIPData::getIpStatus, "ipStatus", "Status", QInvIPData.invIPData.ipStatus);
		addColumn(InvIPData::getDescription, "description", "Description", QInvIPData.invIPData.description);
		 addColumn(InvIPData::getNetworkIP, "networkIP", "Network IP",
		 QInvIPData.invIPData.networkIP);
		 addColumn(InvIPData::getBroadcastIP, "broadcastIP",
		 "BroadcastIP",QInvIPData.invIPData.broadcastIP);
		addColumn(InvIPData::getRequester, "requester", "Requester", QInvIPData.invIPData.requester);
		addColumn(InvIPData::getAssignedBy, "assignedBy", "Assigned By", QInvIPData.invIPData.assignedBy);
		addColumn(InvIPData::getZoneName, "zoneName", "Zone", QInvIPData.invIPData.zoneName);
		addLocaleDateColumn(InvIPData::getIpDate, "ipDate", "Date", UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvIPData.invIPData.ipDate);
		addColumn(InvIPData::getSiteName, "siteName", "Site", QInvIPData.invIPData.siteName);
		addColumn(InvIPData::getObjectId, "ObjectId", "Node", QInvIPData.invIPData.objectId);
		addColumn(InvIPData::getName, "name", "Node Name", QInvIPData.invIPData.name);
		// addColumn(InvIPData::getVlan, "vlan", "Vlan", QInvIPData.invIPData.vlan);
		
		Button newB = new Button("Add IP");
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		/*if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_DATA_ON_IP_ADDRESS_MANAGEMENT))
			addNewItemButton(newB).setEnabled(false);
		else*/
			addNewItemButton(newB);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_DATA_SHOW_REPORT);
	}
}
