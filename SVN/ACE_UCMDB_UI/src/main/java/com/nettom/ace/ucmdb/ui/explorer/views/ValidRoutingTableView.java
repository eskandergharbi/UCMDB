package com.nettom.ace.ucmdb.ui.explorer.views;

import com.hazelcast.util.function.BiConsumer;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvValidRoutingTable;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvValidRoutingTable;
import com.nettom.ace.ucmdb.domain.service.view.InvValidRoutingTableService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.routing.InvValidRoutingTableEditForm;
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

public class ValidRoutingTableView extends GenericEntityCrudView<InvValidRoutingTable, String> {

	private static final long serialVersionUID = 4509448693790276029L;

	private static final String ADD_RECORD = getTranslation("ucmdb.view.router.edit.valid-routing-table.add-record");
	private static final String EDIT_ROUTING = getTranslation(
			"ucmdb.view.router.edit.valid-routing-table.edit-routing");
	private static final String DELETE_ITEM = getTranslation(
			"ucmdb.view.router.delete.valid-routing-table.delete-routing");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.valid-routing-table.edit-routing");
	private static final String DELETE_CONFIRM = getTranslation("ucmdb.view.delete-item-confirm");
	private static final String DELETE_CANCEL = getTranslation("ucmdb.view.delete-item-cancel");
	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String DELETE_ELEMENT = getTranslation("ucmdb.ucmdb.delete-valid-routing-table");
	private static final String EDIT_VALID_ROUTING = getTranslation("ucmdb.ucmdb.edit-valid-routing-table");
	private static final String NEW_VALID_ROUTING = getTranslation("ucmdb.ucmdb.new-valid-routing-table");

	private InvValidRoutingTableService invValidRoutingTableService;

	private static InvNode invNode;

	public ValidRoutingTableView(InvValidRoutingTableService invValidRoutingTableService, InvNode node) {
		super(QInvValidRoutingTable.invValidRoutingTable, invValidRoutingTableService);
		this.invNode = node;
		this.invValidRoutingTableService = invValidRoutingTableService;

		StringPath versionId = QInvValidRoutingTable.invValidRoutingTable.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvValidRoutingTable.invValidRoutingTable.nodeId.eq(node.getId()).and(p);
		setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_VALID_ROUTING);
		crudI18n.setDeleteItem(DELETE_ELEMENT);
		crudI18n.setNewItem(NEW_VALID_ROUTING);
		crudI18n.getConfirm().getCancel().setContent(String.format(DISCARD_MESSAGE, "router data"));
		setI18n(crudI18n);
		Button newB = new Button(ADD_RECORD);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		if (!isAccessGranted(newB))
			newB.setEnabled(false);
		addNewItemButton(newB);

		setEditor(createValidRoutingTableEditor(invValidRoutingTableService));
		addCrudEditColumn();
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_VALID_ROUTING);
		addToolbarButton(newBtn);
		super.addButtons();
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
						(e, id) -> deleteInvValidRoutingTable((InvValidRoutingTable) e));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> {

				edit(item, Crud.EditMode.EXISTING_ITEM);
			});

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private Dialog createConfirmDialog(InvValidRoutingTable invValidRoutingTable,
			BiConsumer<InvValidRoutingTable, String> action) {

		Dialog confirmDialog = new Dialog();

		Text headline = new Text(DELETE_MESSAGE);

		Button confirmButton = new Button(DELETE_CONFIRM);
		confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);

		confirmDialog.add(headline);

		confirmButton.addClickListener(event -> {
			action.accept(invValidRoutingTable, invValidRoutingTable.getId());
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

	private void deleteInvValidRoutingTable(InvValidRoutingTable invValidRoutingTable) {
		try {
			this.invValidRoutingTableService.delete(invValidRoutingTable);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	private static BinderCrudEditor<InvValidRoutingTable> createValidRoutingTableEditor(
			InvValidRoutingTableService invValidRoutingTableService) {

		InvValidRoutingTableEditForm invValidRoutingEditForm = new InvValidRoutingTableEditForm(
				invValidRoutingTableService, invNode);
		return new BinderCrudEditor<InvValidRoutingTable>(invValidRoutingEditForm.getBinder(),
				invValidRoutingEditForm) {

			private static final long serialVersionUID = -417734703436166396L;

			@Override
			public InvValidRoutingTable getItem() {
				return super.getItem();
			}

			@Override
			public void setItem(InvValidRoutingTable item) {
				if (item.getId() == null) {
					item.setStatus(DataStatus.PLANNED);
					item.setNodeId(invNode.getId());
					item.setNodeType(invNode.getNodeType());
					item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
					super.setItem(item);
				}
			}
		};

	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MTA_ROUTING_VALID_ROUTING_TABLE_REPORT);
	}
}
