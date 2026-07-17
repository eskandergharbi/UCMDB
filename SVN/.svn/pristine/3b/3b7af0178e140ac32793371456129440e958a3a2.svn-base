package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPData;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IPDataCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IPDataV6CsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.IpDataIpSettingsEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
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

@Route(value = AppRouteConstant.IP_DATA, layout = InventoryLayout.class)
public class IPDataView extends GenericEntityCrudView<InvIPData, String> {

	private static final long serialVersionUID = -6210264854867637400L;
	private static final String ADD_NEW_ITEM = getTranslation("ucmdb.view.router.edit.ip.data.add");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.router.edit.ip.data.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.router.edit.ip.data.add.title");
	private static final String DELETE_TITLE = getTranslation("ucmdb.view.router.edit.ip.data.delete");
	private static final String IP_DATA = getTranslation("ucmdb.view.router.edit.ip.data");
//	private String nodeId;
	private IpDataIpSettingsEditForm editForm;
	private Button newBtn;
	private InvIPDataService service;
	
	public IPDataView() {
		super(QInvIPData.invIPData, UcmdbServiceProvider.getInstance().getInvIPDataService());
		StringPath versionId = QInvIPData.invIPData.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_IP_DATA);
	}
	
	public IPDataView(InvIPDataService service) {
		super(QInvIPData.invIPData, service);

		StringPath versionId = QInvIPData.invIPData.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_IP_DATA);
	}

	public IPDataView(InvIPDataService service, String nodeId) {
		super(QInvIPData.invIPData, service);
		this.service = service;
//		this.nodeId = nodeId;
		StringPath versionId = QInvIPData.invIPData.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, IP_DATA));
		setI18n(crudI18n);
		addCrudEditColumn();
		setEditor(createCrudEditor(nodeId));
		exportItem(UcmdbActionConst.EXPORT_IP_DATA);
	}

	private CrudEditor<InvIPData> createCrudEditor(String nodeId) {
		editForm = new IpDataIpSettingsEditForm(nodeId);
		BinderCrudEditor<InvIPData> invBCE = new BinderCrudEditor<InvIPData>(editForm.getBinder(), editForm) {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvIPData item, boolean validate) {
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

		addColumn(InvIPData::getMask, "mask", "SubNet Mask", QInvIPData.invIPData.mask);
		addColumn(InvIPData::getGateway, "gateway", "Gateway", QInvIPData.invIPData.gateway);
		addColumn(InvIPData::getObjectId, "objectId", "Object ID", QInvIPData.invIPData.objectId);
		addColumn(InvIPData::getName, "name", "Name", QInvIPData.invIPData.name);
		addColumn(InvIPData::getNodeType, "nodeType", "Node Type", QInvIPData.invIPData.nodeType);
		addColumn(InvIPData::getTypeCategory, "typeCategory", "Type Category", QInvIPData.invIPData.typeCategory);
		addColumn(InvIPData::getInterfaceName, "interfaceName", "Interface Name", QInvIPData.invIPData.interfaceName);
		addColumn(InvIPData::getResultSubInterfaceIndex, "resultSubInterfaceIndex", "SubInterface Index",
				QInvIPData.invIPData.resultSubInterfaceIndex);
		addColumn(InvIPData::getVpnName, "vpnName", "VRF", QInvIPData.invIPData.vpnName);
		addColumn(InvIPData::getVlanId, "vlanId", "S-VLAN", QInvIPData.invIPData.vlanId);
		addColumn(InvIPData::getDumpsDescription, "description", "Description", QInvIPData.invIPData.dumpsDescription);
		addColumn(InvIPData::getIpStatus, "ipStatus", "IP Status", QInvIPData.invIPData.ipStatus);
		addColumn(InvIPData::getRange, "range", "IP Range", QInvIPData.invIPData.range);
		addColumn(InvIPData::getDescription, "IPAM description", "IPAM Description", QInvIPData.invIPData.description);
		addColumn(InvIPData::getRequester, "requester", "Requester", QInvIPData.invIPData.requester);
		addColumn(InvIPData::getAssignedBy, "assignedBy", "Assigned By", QInvIPData.invIPData.assignedBy);
		addColumn(InvIPData::getZoneName, "zoneName", "Zone", QInvIPData.invIPData.zoneName);
		addLocaleDateColumn(InvIPData::getIpDate, "ipDate", "Date", UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvIPData.invIPData.ipDate);
		addColumn(InvIPData::getSiteName, "siteName", "Site", QInvIPData.invIPData.siteName);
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IP_DATA_PER_INTERFACE))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteInvIpData(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_IP_DATA_PER_INTERFACE))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteInvIpData(InvIPData ipdata) {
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
		newBtn.setId("new_ip_data");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_DATA_PER_INTERFACE))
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
		getCrud().addDeleteListener(event -> deleteInvIpData(event.getItem()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_DATA_SHOW_REPORT);
	}
}
