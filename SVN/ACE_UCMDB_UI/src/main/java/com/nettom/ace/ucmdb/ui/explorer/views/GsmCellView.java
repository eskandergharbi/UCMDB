package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGsmCell;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.service.view.InvGsmCellService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.GsmCellForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.router.QueryParameters;

public class GsmCellView extends GenericEntityCrudView<InvGsmCell, String> {

	private static final long serialVersionUID = 8258652919287330553L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String GSM_CELL = getTranslation("ucmdb.view.twogcell.number");

	private String lacId;
	private String racId;
	private String btsId;
	private String elementId;
	private InvGsmCellService service;

	private String delete_permission;
	private String edit_permission;
	private String create_permission;
	private String url;

	public GsmCellView(InvGsmCellService service, String lacObjectId, String racObjectId, String btsObjectId,Boolean isReadOnly) {
		super(QInvGsmCell.invGsmCell, service, PossibleNodeType.GSM_CELL,isReadOnly);
		this.isReadOnly = isReadOnly;
		this.service = service;
		url = UcmdbServices.getInstance().getVersionService().getElementPrefixUrl(PossibleNodeType.BTS);

		if (lacObjectId != null) {
			this.lacId = UcmdbServices.getInstance().getInvLocationAreaService()
					.findTwoGByObjectIdAndVersionId(lacObjectId, getSelectedVersionId()).getId();
			elementId = lacObjectId;
		}
		if (racObjectId != null) {
			this.racId = UcmdbServices.getInstance().getInvRoutingAreaService()
					.findTwoGByObjectIdAndVersionId(racObjectId, getSelectedVersionId()).getId();
			elementId = racObjectId;
		}
		if (btsObjectId != null) {
			this.btsId = UcmdbServices.getInstance().getInvBtsService()
					.findGsmByObjectIdAndVersionId(btsObjectId, getSelectedVersionId()).getId();
			elementId = btsObjectId;
		}

		Predicate p = null;
		StringPath lacIdGsm = QInvGsmCell.invGsmCell.lacId;
		StringPath racIdGsm = QInvGsmCell.invGsmCell.racId;
		StringPath btsIdGsm = QInvGsmCell.invGsmCell.btsId;

		if (lacId != null) {
			p = filters.addFilter(lacIdGsm, lacIdGsm.eq(lacId));

			delete_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_LAC).get("delete");
			edit_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_LAC).get("update");
			create_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_LAC).get("create");
			exportItem(UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_LAC).get("export"));
		}
		if (racId != null) {
			p = filters.addFilter(racIdGsm, racIdGsm.eq(racId));

			delete_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_RAC).get("delete");
			edit_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_RAC).get("update");
			create_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_RAC).get("create");
			exportItem(UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_RAC).get("export"));
		}
		if (btsId != null) {
			p = filters.addFilter(btsIdGsm, btsIdGsm.eq(btsId));

//			delete_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_CELL).get("delete");
//			edit_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_CELL).get("update");
//			create_permission = UcmdbActionConst.getTwoGPermission(PossibleNodeType.GSM_CELL).get("create");
			exportItem(UcmdbActionConst.getItemPermission(PossibleNodeType.GSM_CELL).get("export"));
		}

		dataProvider.setFilter(p);
		dataProvider.refreshAll();

		// addCrudEditColumn();
		// setEditor(createInvGsmCellEditor(service));
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button("New 2G Cell");
		newBtn.setId("ADD_GSM_CELL");

		if(!SecurityUtils.isAccessGranted(UcmdbActionConst.getItemPermission(PossibleNodeType.GSM_CELL).get(AppConst.CREATE)))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);
		
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementId, AppConst.ELEMENT_ID)));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(url + AppRouteConstant.CELLS_GENERAL, param);
		});
		if (!isReadOnly()) 
		addToolbarButton(newBtn);
		super.addButtons();
	}

	public BinderCrudEditor<InvGsmCell> createInvGsmCellEditor(InvGsmCellService service) {
		GsmCellForm gsmCellForm = new GsmCellForm(service);

		BinderCrudEditor<InvGsmCell> bce = new BinderCrudEditor<InvGsmCell>(gsmCellForm.getBinder(), gsmCellForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvGsmCell item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				String objectId = "";
				if (elementId != null) {
					InvBts invBts = UcmdbServiceProvider.getInstance().getInvBtsService()
							.findByObjectIdAndVersionId(elementId, getSelectedVersionId());
					if (invBts != null && invBts.getSiteObjectId() != null)
						objectId = invBts.getSiteObjectId();
				}

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setBtsId(btsId);
				item.setCellTechnology(CellTechnology.GSM);
//				item.setElementId(elementId);
				gsmCellForm.setItem(item, elementId, objectId);
				super.setItem(item, validate);
			};

			@Override
			public InvGsmCell getItem() {
				InvGsmCell invGsmCell = super.getItem();
				return gsmCellForm.getItem(invGsmCell, elementId);
			}
		};
		return bce;
	}

	@Override
	protected void setupGrid() {
		if (!isReadOnly()) 
		addActionsColumn(e -> {
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementId, AppConst.ELEMENT_ID)));
			parameters.put(UcmdbConstant.CELL_NAME, Arrays.asList(UcmdbUIUtils.urlEncode(e.getCellName(), UcmdbConstant.CELL_NAME)));    
			QueryParameters param = new QueryParameters(parameters);

			UcmdbUIUtils.navigate(url + AppRouteConstant.CELLS_GENERAL, param);
		}, (e) -> deleteGsmCell(e));
		
		super.setupGrid();
		
		addColumn(InvGsmCell::getObjectId, "OBJECT_ID_KEY", "Object ID", QInvGsmCell.invGsmCell.objectId);
		addColumn(InvGsmCell::getCellName, "CELL_NAME_KEY", "Cell Name", QInvGsmCell.invGsmCell.cellName);
		addColumn(InvGsmCell::getCellTechnology, "CELL_TECHNOLOGY_KEY", "Cell Technology",
				QInvGsmCell.invGsmCell.cellTechnology);
		addColumn(InvGsmCell::getInsertBy, "INSERTED_BY", "Inserted By", QInvGsmCell.invGsmCell.insertBy);
		addColumn(InvGsmCell::getChangedby, "CHNAGED_BY", "Changed By", QInvGsmCell.invGsmCell.changedby);
		addLocaleDateColumn(InvGsmCell::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvGsmCell.invGsmCell.insertdate);
		addLocaleDateColumn(InvGsmCell::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvGsmCell.invGsmCell.changedate);
	}
	
	private void deleteGsmCell(InvGsmCell invGsmCell) {
		try {
			this.service.deleteInvGsmCell(invGsmCell, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected void onSaveSuccess(InvGsmCell entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}
	
	@Override
	public Boolean isReadOnly() {
		return isReadOnly;
	}
}
