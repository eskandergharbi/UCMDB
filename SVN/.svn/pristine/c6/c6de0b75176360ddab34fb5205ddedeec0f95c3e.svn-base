package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataV6;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPDataV6;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataV6Service;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.IpDataV6IpSettingsEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_DATA_V6, layout = InventoryLayout.class)
public class IPDataV6View extends GenericEntityCrudView<InvIPDataV6, String> {

	private static final long serialVersionUID = -6670730034152886525L;
	private static final String ADD_NEW_ITEM = getTranslation("ucmdb.view.router.edit.ipv6.data.add");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.router.edit.ipv6.data.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.router.edit.ipv6.data.add.title");
	private static final String DELETE_TITLE = getTranslation("ucmdb.view.router.edit.ipv6.data.delete");
	private static final String IP_DATA_V6 = getTranslation("ucmdb.view.router.edit.ipv6.data");
//	private String nodeId;
	private Button newBtn;
	private InvIPDataV6Service service;
	private IpDataV6IpSettingsEditForm editForm;
	
	public IPDataV6View(InvIPDataV6Service service) {
		super(QInvIPDataV6.invIPDataV6, service);
//		this.nodeId = nodeId;
		this.service = service;
		StringPath versionId = QInvIPDataV6.invIPDataV6.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, IP_DATA_V6));
		setI18n(crudI18n);
		addCrudEditColumn();
		exportItem(UcmdbActionConst.EXPORT_IP_DATA_V6);
	}

	public IPDataV6View(InvIPDataV6Service service, String nodeId) {
		super(QInvIPDataV6.invIPDataV6, service);
//		this.nodeId = nodeId;
		this.service = service;
		StringPath versionId = QInvIPDataV6.invIPDataV6.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, IP_DATA_V6));
		setI18n(crudI18n);
		addCrudEditColumn();
		setEditor(createCrudEditor(nodeId));
		exportItem(UcmdbActionConst.EXPORT_IP_DATA_V6);
	}
	
	private CrudEditor<InvIPDataV6> createCrudEditor(String nodeId) {
		editForm = new IpDataV6IpSettingsEditForm(nodeId);
		BinderCrudEditor<InvIPDataV6> invBCE = new BinderCrudEditor<InvIPDataV6>(editForm.getBinder(), editForm) {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvIPDataV6 item, boolean validate) {
				super.setItem(item, validate);
				editForm.setFields(item);
			}
		};

		return invBCE;
	}

	@Override
	protected void setupGrid() {
		if(!getGrid().getColumns().isEmpty())
			return;
		
		super.setupGrid();

		addColumn(InvIPDataV6::getGateway, "gateway", "Gateway", QInvIPDataV6.invIPDataV6.gateway);
		addColumn(InvIPDataV6::getObjectId, "objectId", "Object ID", QInvIPDataV6.invIPDataV6.objectId);
		addColumn(InvIPDataV6::getName, "name", "Name", QInvIPDataV6.invIPDataV6.name);
		addColumn(InvIPDataV6::getNodeType, "nodeType", "Node Type", QInvIPDataV6.invIPDataV6.nodeType);
		addColumn(InvIPDataV6::getTypeCategory, "typeCategory", "Type Category", QInvIPDataV6.invIPDataV6.typeCategory);
		addColumn(InvIPDataV6::getInterfaceName, "interfaceName", "Interface Name",
				QInvIPDataV6.invIPDataV6.interfaceName);
		addColumn(InvIPDataV6::getResultSubInterfaceIndex, "resultSubInterfaceIndex", "SubInterface Index",
				QInvIPDataV6.invIPDataV6.resultSubInterfaceIndex);
		addColumn(InvIPDataV6::getVpnName, "vpnName", "VRF", QInvIPDataV6.invIPDataV6.vpnName);
		addNumberColumn(InvIPDataV6::getVlanId, "vlanId", "S-VLAN", QInvIPDataV6.invIPDataV6.vlanId);
		addColumn(InvIPDataV6::getDescription, "description", "Description", QInvIPDataV6.invIPDataV6.description);
		addColumn(InvIPDataV6::getIpStatus, "ipStatus", "IP Status", QInvIPDataV6.invIPDataV6.ipStatus);
		addColumn(InvIPDataV6::getRange, "range", "IP Range", QInvIPDataV6.invIPDataV6.range);
		addColumn(InvIPDataV6::getDumpsDescription, "IPAMDESCRIPTION", "IPAM Description",
				QInvIPDataV6.invIPDataV6.dumpsDescription);
		addColumn(InvIPDataV6::getRequester, "requester", "Requester", QInvIPDataV6.invIPDataV6.requester);
		addColumn(InvIPDataV6::getAssignedBy, "assignedBy", "Assigned By", QInvIPDataV6.invIPDataV6.assignedBy);
		addColumn(InvIPDataV6::getZoneName, "zoneName", "Zone", QInvIPDataV6.invIPDataV6.zoneName);
		addLocaleDateColumn(InvIPDataV6::getIpDate, "ipDate", "Date", UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvIPDataV6.invIPDataV6.ipDate);
		addColumn(InvIPDataV6::getSiteName, "siteName", "Site", QInvIPDataV6.invIPDataV6.siteName);
	}
	
	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(element -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			IronIcon trashIcon = new IronIcon("vaadin", "trash");
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", DELETE_ITEM);

			IronIcon icon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(icon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_TITLE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IP_DATA_V6_PER_INTERFACE))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteInvIpDataV6(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_IP_DATA_V6_PER_INTERFACE))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}
	
	private void deleteInvIpDataV6(InvIPDataV6 ipdata) {
		try {
			service.delete(ipdata);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		}
		catch(Exception e) {
			getLogger().warn("Error while deleting ip data", e);
			String msg = "";
			if(e.getMessage() != null) {
				msg = e.getMessage();
			}
			NotificationManager.autoCloseableErrorNotification("Error " + msg, 3000);
		}
	}

	@Override
	protected void addButtons() {
		newBtn = addNewItemButton();
		newBtn.setText(ADD_NEW_ITEM);
		newBtn.setId("new_ip_data_v6");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_DATA_V6_PER_INTERFACE))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupCrudSaveListener() {
		getCrud().addSaveListener(event -> {
			editForm.save(event.getItem());
			getDataProvider().refreshAll();
		});
	}

	@Override
	protected void setupCrudDeleteListener() {
		getCrud().addDeleteListener(event -> deleteInvIpDataV6(event.getItem()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_DATA_V6_SHOW_REPORT);
	}
}
