package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.UnexpectedRollbackException;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvPassiveCategory;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveCategoryService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CategoryCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.router.QueryParameters;

public class PassiveCategoryNodeView extends GenericEntityCrudView<InvPassiveCategory, String> {

	private static final long serialVersionUID = -6172312149138783602L;

	private static final String NEW_NODE = getTranslation("ucmdb.view.passivecategory.node.add-buttom");

	private PossibleNodeType nodeType;

	public PassiveCategoryNodeView(InvPassiveCategoryService service, PossibleNodeType nodeType) {
		super(QInvPassiveCategory.invPassiveCategory, service);
		this.nodeType = nodeType;
		dataProvider.setFilter(QInvPassiveCategory.invPassiveCategory.vertexCategory.eq(CategoryType.NODE));
		dataProvider.refreshAll();

		exportItem(UcmdbActionConst.getPreferencesPermission(nodeType).get("export"));
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_NODE);
		newBtn.setId("ADD_NODE");

		if (nodeType != null) {
			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.getPreferencesPermission(nodeType).get("create")))
				newBtn.setEnabled(false);
			else
				newBtn.setEnabled(true);
		}

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.SETTINGS_PASSIVE_NODE_GENERAL, param);
		});

		addToolbarButton(newBtn);
		addImportCsvButton(CategoryCsvImportContainer.class);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsPreferencesColumn((element) -> {

//			UcmdbUIUtils.navigate("settings/passive_category/node/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.SETTINGS_PASSIVE_NODE);
		}, (element) -> {
			delete(element);
		}, nodeType);
		super.setupGrid();

		addColumn(InvPassiveCategory::getName, "CATEGORY_NAME", "Category Name",
				QInvPassiveCategory.invPassiveCategory.name);
		addColumn(InvPassiveCategory::getDescription, "DESCRIPTION", "Description",
				QInvPassiveCategory.invPassiveCategory.description);
		addColumn(InvPassiveCategory::getCatalogName, "CATALOG_NAME", "Catalog",
				QInvPassiveCategory.invPassiveCategory.catalogName);
		addColumn(InvPassiveCategory::getPeStatusName, "PE_STATUS_NAME", "Default Status",
				QInvPassiveCategory.invPassiveCategory.peStatusName);

		List<Grid.Column<InvPassiveCategory>> columns = getGrid().getColumns();

		if (columns.size() >= 4) {

			Grid.Column<InvPassiveCategory> nameCol = columns.get(columns.size() - 4);
			nameCol.setAutoWidth(false);
			nameCol.setFlexGrow(1);

			Grid.Column<InvPassiveCategory> descCol = columns.get(columns.size() - 3);
			descCol.setAutoWidth(false);
			descCol.setFlexGrow(1);

			Grid.Column<InvPassiveCategory> catalogName = columns.get(columns.size() - 2);
			catalogName.setAutoWidth(false);
			catalogName.setFlexGrow(1);

			Grid.Column<InvPassiveCategory> peStatusName = columns.get(columns.size() - 2);
			peStatusName.setAutoWidth(false);
			peStatusName.setFlexGrow(1);
		}

	}

	private void delete(InvPassiveCategory invPassiveCategory) {
		try {
			UcmdbServices.getInstance().getCategoryService().deleteCategory((InvPassiveCategory) invPassiveCategory);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (UnexpectedRollbackException ure) {
			getLogger().error("Transaction failed (rollback-only)", ure);
			NotificationManager.autoCloseableErrorNotification("Rollback error", 3000, ure);
		} catch (Exception e) {
			getLogger().error("Error while deleting category", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

}
