package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvThreeGCell;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvThreeGCellService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.ThreeGCellForm;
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

public class ThreeGCellView extends GenericEntityCrudView<InvThreeGCell, String> {

	private static final long serialVersionUID = 4623637691531062541L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String ThreeG_CELL = getTranslation("ucmdb.view.threegcell.number");

	private String lacId;
	private String racId;
	private String nodeBId;
	private String elementId;
	private InvThreeGCellService service;

	private String url;
	private String delete_permission;
	private String edit_permission;
	
 
	public ThreeGCellView(InvThreeGCellService invThreeGCellService, String lacObjectId, String racObjectId,
			String nodeBObjectId,Boolean isReadOnly) {
		super(QInvThreeGCell.invThreeGCell, invThreeGCellService, PossibleNodeType.ThreeGCell,isReadOnly);
 		this.service = invThreeGCellService;

		url = UcmdbServices.getInstance().getVersionService().getElementPrefixUrl(PossibleNodeType.NodeB);

		if (lacObjectId != null) {
			this.lacId = UcmdbServices.getInstance().getInvLocationAreaService()
					.findThreeGByObjectIdAndVersionId(lacObjectId, getSelectedVersionId()).getId();
			elementId = lacObjectId;
		}
		if (racObjectId != null) {
			this.racId = UcmdbServices.getInstance().getInvRoutingAreaService()
					.findThreeGByObjectIdAndVersionId(racObjectId, getSelectedVersionId()).getId();
			elementId = racObjectId;
		}
		if (nodeBObjectId != null) {
			this.nodeBId = UcmdbServices.getInstance().getInvNodeBService()
					.findThreeGCellByObjectIdAndVersionId(nodeBObjectId, getSelectedVersionId()).getId();
			elementId = nodeBObjectId;
		}
		Predicate p = null;
		StringPath lacIdGsm = QInvThreeGCell.invThreeGCell.lacId;
		StringPath racIdGsm = QInvThreeGCell.invThreeGCell.racId;
		StringPath nodeBIdGsm = QInvThreeGCell.invThreeGCell.nodebId;

		if (lacId != null) {
			p = filters.addFilter(lacIdGsm, lacIdGsm.eq(lacId));

			delete_permission = UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_LAC).get("delete");
			edit_permission = UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_LAC).get("update");
			addItem(UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_LAC).get("create"));
			exportItem(UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_LAC).get("export"));
		}
		if (racId != null) {
			p = filters.addFilter(racIdGsm, racIdGsm.eq(racId));

			delete_permission = UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_RAC).get("delete");
			edit_permission = UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_RAC).get("update");
			addItem(UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_RAC).get("create"));
			exportItem(UcmdbActionConst.getThreeGPermission(PossibleNodeType.UMTS_RAC).get("export"));
		}
		if (nodeBId != null) {
			p = filters.addFilter(nodeBIdGsm, nodeBIdGsm.eq(nodeBId));

//			delete_permission = UcmdbActionConst.getThreeGPermission(PossibleNodeType.ThreeGCell).get("delete");
//			edit_permission = UcmdbActionConst.getThreeGPermission(PossibleNodeType.ThreeGCell).get("update");
//			addItem(UcmdbActionConst.getThreeGPermission(PossibleNodeType.ThreeGCell).get("create"));
			exportItem(UcmdbActionConst.getItemPermission(PossibleNodeType.ThreeGCell).get("export"));
		}

		dataProvider.setFilter(p);

		dataProvider.refreshAll();

//		addNewItemButton();
//		addCrudEditColumn();
//		setEditor(createInvThreeGCellEditor(service));
	}

	public BinderCrudEditor<InvThreeGCell> createInvThreeGCellEditor(InvThreeGCellService service) {

		ThreeGCellForm threeGCellForm = new ThreeGCellForm(service);

		BinderCrudEditor<InvThreeGCell> bce = new BinderCrudEditor<InvThreeGCell>(threeGCellForm.getBinder(),
				threeGCellForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvThreeGCell item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				String objectId = "";
				if (elementId != null) {
					InvNodeB invNodeB = UcmdbServiceProvider.getInstance().getInvNodeBService()
							.findByObjectIdAndVersionId(elementId, getSelectedVersionId());

					if (invNodeB != null && invNodeB.getSiteObjectId() != null)
						objectId = invNodeB.getSiteObjectId();
				}

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setNodebId(nodeBId);
				item.setCellTechnology(CellTechnology.UMTS);
//				item.setElementId(elementId);
				threeGCellForm.setItem(item, elementId, objectId);
				super.setItem(item, validate);
			};

			@Override
			public InvThreeGCell getItem() {
				InvThreeGCell invThreeGCell = super.getItem();
				return threeGCellForm.getItem(invThreeGCell, elementId);
			}
		};
		return bce;
	}

	@Override
	protected void setupGrid() {
		if(!isReadOnly())
		addActionsColumn(e -> {
//			UcmdbUIUtils.navigate(url + elementId + "/cells/" + e.getCellName() + "/general");
			navigateToPath(e.getCellName());
		}, (e) -> deleteThreeGCell(e));

		super.setupGrid();
		addColumn(InvThreeGCell::getObjectId, "OBJECT_ID_KEY", "Object ID", QInvThreeGCell.invThreeGCell.objectId);
		addColumn(InvThreeGCell::getCellName, "CELL_NAME_KEY", "Cell Name", QInvThreeGCell.invThreeGCell.cellName);
		addColumn(InvThreeGCell::getCellTechnology, "CELL_TECHNOLOGY_KEY", "Cell Technology",
				QInvThreeGCell.invThreeGCell.cellTechnology);
		addColumn(InvThreeGCell::getInsertBy, "INSERTED_BY", "Inserted By", QInvThreeGCell.invThreeGCell.insertBy);
		addColumn(InvThreeGCell::getChangedby, "CHNAGED_BY", "Changed By", QInvThreeGCell.invThreeGCell.changedby);
		addLocaleDateColumn(InvThreeGCell::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvThreeGCell.invThreeGCell.insertdate);
		addLocaleDateColumn(InvThreeGCell::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvThreeGCell.invThreeGCell.changedate);
	}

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

			if (!SecurityUtils.isAccessGranted(delete_permission))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);

			if (!SecurityUtils.isAccessGranted(edit_permission))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

//			editButton.addClickListener(listener -> {
//				try {
//					this.service.saveServiceArea(element, getSelectedVersionId());
//				} catch (UcmdbException e1) {
//					e1.printStackTrace();
//				}
//			});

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

	private void deleteThreeGCell(InvThreeGCell invThreeGCell) {
		try {
			this.service.delete3GCell(invThreeGCell, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected void onSaveSuccess(InvThreeGCell entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button("New 3G Cell");
		newBtn.setId("ADD_THREEG_CELL");

		if (!SecurityUtils
				.isAccessGranted(UcmdbActionConst.getItemPermission(PossibleNodeType.ThreeGCell).get(AppConst.CREATE)))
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
		if(!isReadOnly())
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void navigateToPath(String cellName) {		
		Map<String, List<String>> parameters = new HashMap<>();
		parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementId, AppConst.ELEMENT_ID)));
		parameters.put(AppConst.CELL_NAME, Arrays.asList(UcmdbUIUtils.urlEncode(cellName, AppConst.CELL_NAME)));       
		QueryParameters param = new QueryParameters(parameters);

		UcmdbUIUtils.navigate(url + AppRouteConstant.CELLS_GENERAL, param);
	}
	@Override
	public Boolean isReadOnly() {
		return isReadOnly ;
	}
}
