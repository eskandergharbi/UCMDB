package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.service.view.InvNeighbordRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.NeighborRecordCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.routing.InvNeighborRecordEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NEIGHBOR, layout = InventoryLayout.class)
public class NeighbordRecordView extends GenericEntityCrudView<InvNeighbordRecord, String> {

	private static final long serialVersionUID = 5465931442129940935L;

	private final String CREATE_BTN = getTranslation("ucmdb.view.neighbor.record.add");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.neighbor.record.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.neighbor.record.new");
	private static final String DELETE_TITLE = getTranslation("ucmdb.view.neighbor.record.delete");
	private static final String NEIGHBOR_RECORD = "Neighbor Record";

	private String routerId;
	private InvNeighborRecordEditForm invNeighbordRecordEditForm;
	private InvNeighbordRecordService service;

	public NeighbordRecordView(InvNeighbordRecordService service, String nodeId) {
		super(QInvNeighbordRecord.invNeighbordRecord, service);
		this.routerId = nodeId;
		this.service = service;
		StringPath versionId = QInvNeighbordRecord.invNeighbordRecord.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvNeighbordRecord.invNeighbordRecord.nodeId.eq(nodeId).and(p);
		setFilter(filter);
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setDeleteItem(DELETE_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, NEIGHBOR_RECORD));
		setI18n(crudI18n);
		addCrudEditColumn();
		setEditor(createNeighbordRecordeditor(service));
		exportItem(UcmdbActionConst.EXPORT_NEIGHBOR_RECORD);
	}
	
	public NeighbordRecordView() {
		super(QInvNeighbordRecord.invNeighbordRecord, UcmdbServiceProvider.getInstance().getInvNeighbordRecordService());
 		this.service = UcmdbServiceProvider.getInstance().getInvNeighbordRecordService();
  		StringPath versionId = QInvNeighbordRecord.invNeighbordRecord.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
 		setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_NEIGHBOR_RECORD);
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

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_NEIGHBOR_RECORD))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteNeighborRecord(element));
				confirmDialog.open();
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_NEIGHBOR_RECORD))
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
		newBtn.setId("new_neighbor_record");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_NEIGHBOR_RECORD))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);
		
		addImportCsvButton(NeighborRecordCsvImportContainer.class);
		
		if(!isReadOnly())
		addToolbarButton(newBtn);
		
		super.addButtons();
	}

	public BinderCrudEditor<InvNeighbordRecord> createNeighbordRecordeditor(InvNeighbordRecordService service) {
		invNeighbordRecordEditForm = new InvNeighborRecordEditForm(service);
		BinderCrudEditor<InvNeighbordRecord> neighborBinderCrudEditor = new BinderCrudEditor<InvNeighbordRecord>(
				invNeighbordRecordEditForm.getBinder(), invNeighbordRecordEditForm) {

			/**
			* 
			*/
			private static final long serialVersionUID = 8235935181598423636L;

			@Override
			public void setItem(InvNeighbordRecord item, boolean validate) {
				item.setVersionId(getSelectedVersionId());
				item.setNodeId(routerId);
				invNeighbordRecordEditForm.setItem(item, routerId);
				super.setItem(item, validate);
			}

			@Override
			public InvNeighbordRecord getItem() {
				InvNeighbordRecord record = super.getItem();
				return invNeighbordRecordEditForm.getItem(record, routerId);
			}
		};
		return neighborBinderCrudEditor;
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_NEIGHBORS_REPORT);
	}

	// handle delete
	public void deleteNeighborRecord(InvNeighbordRecord item) {
		try {
			if (item != null && item.getId() != null) {
				service.delete(item.getId());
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

	@Override
	protected void setupCrudSaveListener() {
		getCrud().addSaveListener(event -> {
			invNeighbordRecordEditForm.saveNeighborRecord(event.getItem());
			getDataProvider().refreshAll();
		});
	}

	@Override
	protected void setupCrudDeleteListener() {
		getCrud().addDeleteListener(event -> {
			deleteNeighborRecord(event.getItem());
		});
	}

}
