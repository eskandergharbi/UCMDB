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
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.router.QueryParameters;

public class PassiveCategoryCatalogView extends GenericEntityCrudView<InvPassiveCategory, String> {

	private static final long serialVersionUID = 5700018888822827841L;

	private static final String NEW_CATALOG = getTranslation("ucmdb.view.passivecategory.catalog.add-buttom");

	private PossibleNodeType nodeType;

	public PassiveCategoryCatalogView(InvPassiveCategoryService service, PossibleNodeType nodeType) {
		super(QInvPassiveCategory.invPassiveCategory, service);
		this.nodeType = nodeType;
		dataProvider.setFilter(QInvPassiveCategory.invPassiveCategory.vertexCategory.eq(CategoryType.CATALOG));
		dataProvider.refreshAll();

		exportItem(UcmdbActionConst.getPreferencesPermission(nodeType).get("export"));
	}

	@Override
	protected void setupGrid() {
		addActionsPreferencesColumn((element) -> {
//			UcmdbUIUtils.navigate("settings/passive_category/catalog/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.SETTINGS_PASSIVE_CATALOG);
		}, (element) -> {
			delete(element);
		}, nodeType);

		super.setupGrid();

		addColumn(InvPassiveCategory::getName, "name", "Category Name",
				QInvPassiveCategory.invPassiveCategory.name);
		addColumn(InvPassiveCategory::getDescription, "description", "Description",
				QInvPassiveCategory.invPassiveCategory.description);

		List<Grid.Column<InvPassiveCategory>> columns = getGrid().getColumns();
		if (columns.size() >= 2) {

			Grid.Column<InvPassiveCategory> nameCol = columns.get(columns.size() - 2);
			nameCol.setAutoWidth(false);
			nameCol.setFlexGrow(1);

			Grid.Column<InvPassiveCategory> descCol = columns.get(columns.size() - 1);
			descCol.setAutoWidth(false);
			descCol.setFlexGrow(1);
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

	protected void addButtons() {
		Button newBtn = new Button(NEW_CATALOG);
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
			UcmdbUIUtils.navigate(AppRouteConstant.SETTINGS_PASSIVE_CATALOG_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

}
