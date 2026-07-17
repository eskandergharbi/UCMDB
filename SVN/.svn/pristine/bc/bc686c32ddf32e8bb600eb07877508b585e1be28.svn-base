package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLteCell;
import com.nettom.ace.ucmdb.domain.service.network.InvLteCellService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.FourGCellForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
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
import com.vaadin.flow.router.QueryParameters;

public class FourGCellView extends GenericEntityCrudView<InvLteCell, String> {

	private static final long serialVersionUID = 4623637691531062541L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String FourG_CELL = getTranslation("ucmdb.view.fourgcell.number");

	private String eNodeBId;
	private String elementId;
	private InvLteCellService service;

	private String url;
//	private String delete_permission;
//	private String edit_permission;
//	private String create_permission;

	public FourGCellView(InvLteCellService service, String eNodeBObjectId) {
		super(QInvLteCell.invLteCell, service, PossibleNodeType.LTE_CELL);
		this.service = service;
		
		url = UcmdbServices.getInstance().getVersionService().getElementPrefixUrl(PossibleNodeType.eNodeB);
		
		if (eNodeBObjectId != null) {
			eNodeBId = UcmdbServices.getInstance().getInvENodeBService()
					.findFourGCellByObjectIdAndVersionId(eNodeBObjectId, getSelectedVersionId()).getId();
			elementId = eNodeBObjectId;
		}

		Predicate p = null;
		StringPath nodeBIdGsm = QInvLteCell.invLteCell.enodeb;

		if (eNodeBId != null)
			p = filters.addFilter(nodeBIdGsm, nodeBIdGsm.eq(eNodeBId));

		dataProvider.setFilter(p);

		dataProvider.refreshAll();

//		addNewItemButton();
//		addCrudEditColumn();
//		setEditor(createInvFourGCellEditor(service));
		
//		delete_permission = UcmdbActionConst.getItemPermission(PossibleNodeType.LTE_CELL).get("delete");
//		edit_permission = UcmdbActionConst.getItemPermission(PossibleNodeType.LTE_CELL).get("update");
//		create_permission = UcmdbActionConst.getItemPermission(PossibleNodeType.LTE_CELL).get("create");
		exportItem(UcmdbActionConst.getItemPermission(PossibleNodeType.LTE_CELL).get("export"));
	}

	public BinderCrudEditor<InvLteCell> createInvFourGCellEditor(InvLteCellService service) {

		FourGCellForm fourGCellForm = new FourGCellForm(service);

		BinderCrudEditor<InvLteCell> bce = new BinderCrudEditor<InvLteCell>(fourGCellForm.getBinder(), fourGCellForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvLteCell item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				String objectId = "";
				if (elementId != null)
					objectId = UcmdbServiceProvider.getInstance().getInvENodeBService()
							.findByObjectIdAndVersionId(elementId, getSelectedVersionId()).getSiteObjectId();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);

				item.setVersionId(getSelectedVersionId());
				item.setEnodeb(eNodeBId);
				item.setCellTechnology(CellTechnology.LTE);

				fourGCellForm.setItem(item, elementId, objectId);
				super.setItem(item, validate);
			};

			@Override
			public InvLteCell getItem() {
				InvLteCell invLteCell = super.getItem();
				return fourGCellForm.getItem(invLteCell, elementId);
			}
		};
		return bce;
	}

	@Override
	protected void setupGrid() {
		addActionsColumn(e -> {
//			UcmdbUIUtils.navigate(url + elementId + "/cells/" + e.getName() + "/general");
			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CELL_NAME, Arrays.asList(UcmdbUIUtils.urlEncode(e.getName(), AppConst.CELL_NAME)));
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementId, AppConst.ELEMENT_ID)));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(url + AppRouteConstant.CELLS_GENERAL, param);
			
		}, (e) -> deleteThreeGCell(e));
		super.setupGrid();
		addColumn(InvLteCell::getObjectId, "OBJECT_ID_KEY", "Object ID", QInvLteCell.invLteCell.objectId);
		addColumn(InvLteCell::getName, "CELL_NAME_KEY", "Cell Name", QInvLteCell.invLteCell.name);
		addColumn(InvLteCell::getCellTechnology, "CELL_TECHNOLOGY_KEY", "Cell Technology",
				QInvLteCell.invLteCell.cellTechnology);
		addColumn(InvLteCell::getInsertBy, "INSERTED_BY", "Inserted By", QInvLteCell.invLteCell.insertBy);
		addColumn(InvLteCell::getChangedby, "CHNAGED_BY", "Changed By", QInvLteCell.invLteCell.changedby);
		addLocaleDateColumn(InvLteCell::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvLteCell.invLteCell.insertdate);
		addLocaleDateColumn(InvLteCell::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvLteCell.invLteCell.changedate);
	}

	public void addEditColumn(Consumer<InvLteCell> editAction) {
		this.getGrid().addComponentColumn(element -> {
			HorizontalLayout actions = new HorizontalLayout();

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);
			editButton.addClickListener(e -> {
				editAction.accept(element);
			});

			actions.add(editButton);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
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
			
//			if (!SecurityUtils.isAccessGranted(delete_permission))
//				deleteButton.setEnabled(false);
//			else
//				deleteButton.setEnabled(true);

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);
//			editButton.addClickListener(listener -> {
//				try {
//					this.service.saveServiceArea(element, getSelectedVersionId());
//				} catch (UcmdbException e1) {
//					e1.printStackTrace();
//				}
//			});
			
//			if (!SecurityUtils.isAccessGranted(edit_permission))
//	        	editButton.setEnabled(false);
//			else
//				editButton.setEnabled(true);

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteThreeGCell(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteThreeGCell(InvLteCell invLteCell) {
		try {
			this.service.delete4GCell(invLteCell, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button("New 4G Cell");
		newBtn.setId("ADD_LTE_CELL");

		if(!SecurityUtils.isAccessGranted(UcmdbActionConst.getItemPermission(PossibleNodeType.LTE_CELL).get("create")))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);
			
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementId, AppConst.ELEMENT_ID)));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(url + AppRouteConstant.CELLS_GENERAL, param);
		});
		addToolbarButton(newBtn);
		super.addButtons();
	}
}