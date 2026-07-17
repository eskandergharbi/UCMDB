package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QRoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IpRoutingTableCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTING_TABLE_PROTOCOL, layout = InventoryLayout.class)
public class IpRoutingProtocolRecordView extends GenericEntityCrudView<RoutingTableRecord, String> {

	private static final long serialVersionUID = 5465931442129940935L;

	private final String CREATE_BTN = getTranslation("ucmdb.view.new.ip.routing.table.record");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.edit.ip.routing.table.record");
	private static final String DELETE_TITLE = getTranslation("ucmdb.view.delete.ip.routing.table.record");
	private static final String IP_ROUTING_TABLE_RECORD = "IP Routing Table Record";

	private String routerId;
	private RoutingTableRecordService service;

	public IpRoutingProtocolRecordView(RoutingTableRecordService service, String nodeId) {
		super(QRoutingTableRecord.routingTableRecord, service);

		this.routerId = nodeId;
		this.service = service;

		StringPath versionId = QRoutingTableRecord.routingTableRecord.versionid;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
//		BooleanExpression filter = QRoutingTableRecord.routingTableRecord.nodeId.eq(nodeId).and(p);

		setFilter(p);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
//		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, IP_ROUTING_TABLE_RECORD));
		setI18n(crudI18n);

		addCrudEditColumn();
		exportItem(UcmdbActionConst.EXPORT_IP_ROUTING_TABLE_RECORD);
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

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_TITLE);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_IP_ROUTING_TABLE_RECORD))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteRoutingTableRecord(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_IP_ROUTING_TABLE_RECORD))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(CREATE_BTN);
		newBtn.setId("new_ip_routing_table_record");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_IP_ROUTING_TABLE_RECORD))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addImportCsvButton(IpRoutingTableCsvImportContainer.class);
		addToolbarButton(newBtn);

		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_ROUTING_TABLE_RECORD_SHOW_REPORT);
	}

	// handle delete
	public void deleteRoutingTableRecord(RoutingTableRecord item) {
		try {
			if (item != null && item.getId() != null) {
				service.deleteById(item.getId());
				NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
				getDataProvider().refreshAll();
			} else {
				throw new IllegalArgumentException("NULL value");
			}
		} catch (Exception e) {
			getLogger().warn(e.getMessage(), e);
			;
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

//	@Override
//	protected void setupCrudSaveListener() {
//		getCrud().addSaveListener(event -> {
//			invNeighbordRecordEditForm.saveNeighborRecord(event.getItem());
//			getDataProvider().refreshAll();
//		});
//	}
//
//	@Override
//	protected void setupCrudDeleteListener() {
//		getCrud().addDeleteListener(event -> {
//			deleteNeighborRecord(event.getItem());
//		});
//	}

}