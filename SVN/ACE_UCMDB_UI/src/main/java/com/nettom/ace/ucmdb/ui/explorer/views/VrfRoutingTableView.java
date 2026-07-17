package com.nettom.ace.ucmdb.ui.explorer.views;

import com.hazelcast.util.function.BiConsumer;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvVrfRoutingTable;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvVrfRoutingTable;
import com.nettom.ace.ucmdb.domain.service.view.InvVrfRoutingTableService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.routing.InvVrfRoutingTableEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VRF_ROUTING_TABLE, layout = InventoryLayout.class)
public class VrfRoutingTableView extends GenericEntityCrudView<InvVrfRoutingTable, String> {

	private static final long serialVersionUID = 4797714575841414540L;

	private static final String ADD_RECORD = getTranslation("ucmdb.view.router.edit.valid-routing-table.add-record");
	private static final String DELETE_ITEM = getTranslation(
			"ucmdb.view.router.delete.valid-routing-table.delete-routing");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String DELETE_CONFIRM = getTranslation("ucmdb.view.delete-item-confirm");
	private static final String DELETE_CANCEL = getTranslation("ucmdb.view.delete-item-cancel");
	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String DELETE_ELEMENT = getTranslation("ucmdb.ucmdb.delete-vrf-routing-table");
	private static final String EDIT_VRF_ROUTING = getTranslation("ucmdb.ucmdb.edit-vrf-routing-table");
	private static final String NEW_VRF = getTranslation("ucmdb.ucmdb.new-vrf-routing-table");

	private InvVrfRoutingTableService invVrfRoutingTableService;
	private static InvNode invNode;

	public VrfRoutingTableView(InvVrfRoutingTableService invVrfRoutingTableService, InvNode node) {
		super(QInvVrfRoutingTable.invVrfRoutingTable, invVrfRoutingTableService);
		this.invVrfRoutingTableService = invVrfRoutingTableService;
		this.invNode = node;

		StringPath versionId = QInvVrfRoutingTable.invVrfRoutingTable.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvVrfRoutingTable.invVrfRoutingTable.nodeId.eq(node.getId()).and(p);
		setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_VRF_ROUTING);
		crudI18n.setDeleteItem(DELETE_ELEMENT);
		crudI18n.setNewItem(NEW_VRF);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "router data"));
		setI18n(crudI18n);
		Button newB = new Button(ADD_RECORD);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		if (!isAccessGranted(newB))
			newB.setEnabled(false);
		addNewItemButton(newB);
		setEditor(createVrfRoutingTableEditor(invVrfRoutingTableService));
		addCrudEditColumn();
	}

	public VrfRoutingTableView(InvVrfRoutingTableService invVrfRoutingTableService, String nodeId) {
		super(QInvVrfRoutingTable.invVrfRoutingTable, invVrfRoutingTableService);
		this.invVrfRoutingTableService = invVrfRoutingTableService;
		StringPath versionId = QInvVrfRoutingTable.invVrfRoutingTable.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvVrfRoutingTable.invVrfRoutingTable.nodeId.eq(nodeId).and(p);
		setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		// crudI18n.setEditItem(EDIT_ROUTING);
		// crudI18n.setEditLabel(EDIT_ROUTING);
		crudI18n.setDeleteItem(DELETE_ELEMENT);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "router data"));
		setI18n(crudI18n);

		Button newB = new Button(ADD_RECORD);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		if (!isAccessGranted(newB))
			newB.setEnabled(false);
		addNewItemButton(newB);
		setEditor(createVrfRoutingTableEditor(invVrfRoutingTableService));
		addCrudEditColumn();
	}

	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(item -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			// actionLayout.setSpacing(false);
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
			editButton.getElement().setAttribute("title", EDIT_ITEM);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = createConfirmDialog(item,
						(e, id) -> deleteInvVrfRoutingTable((InvVrfRoutingTable) e));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> {

				edit(item, Crud.EditMode.EXISTING_ITEM);
			});

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteInvVrfRoutingTable(InvVrfRoutingTable invVrfRoutingTable) {
		try {
			this.invVrfRoutingTableService.delete(invVrfRoutingTable);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	private Dialog createConfirmDialog(InvVrfRoutingTable invVrfRoutingTable,
			BiConsumer<InvVrfRoutingTable, String> action) {
		Dialog confirmDialog = new Dialog();

		Text headline = new Text(DELETE_MESSAGE);

		Button confirmButton = new Button(DELETE_CONFIRM);
		confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);

		confirmDialog.add(headline);

		confirmButton.addClickListener(event -> {
			action.accept(invVrfRoutingTable, invVrfRoutingTable.getId());
			confirmDialog.close();
		});

		Button cancelButton = new Button(DELETE_CANCEL, event -> confirmDialog.close());
		cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		HorizontalLayout buttonsLayout = new HorizontalLayout();
		buttonsLayout.setWidthFull();

		FlexLayout horizontalLayout = new FlexLayout();
		horizontalLayout.setWidthFull();
		horizontalLayout.setJustifyContentMode(JustifyContentMode.BETWEEN);

		horizontalLayout.add(cancelButton, confirmButton);

		confirmDialog.add(buttonsLayout, horizontalLayout);

		return confirmDialog;
	}

	private BinderCrudEditor<InvVrfRoutingTable> createVrfRoutingTableEditor(
			InvVrfRoutingTableService invVrfRoutingTableService) {

		InvVrfRoutingTableEditForm invVrfRoutingTableEditForm = new InvVrfRoutingTableEditForm(
				invVrfRoutingTableService, invNode);
		return new BinderCrudEditor<InvVrfRoutingTable>(invVrfRoutingTableEditForm.getBinder(),
				invVrfRoutingTableEditForm) {

			private static final long serialVersionUID = -417734703436166396L;

			@Override
			public InvVrfRoutingTable getItem() {

				return super.getItem();
			}

			@Override
			public void setItem(InvVrfRoutingTable item) {
				if (item.getId() == null) {
					item.setNodeId(invNode.getId());
					item.setNodeType(invNode.getNodeType());
					item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
				}
				super.setItem(item);
			}
		};
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_VRF_RECORDS_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_VRF);
		addToolbarButton(newBtn);
		super.addButtons();
	}
}
