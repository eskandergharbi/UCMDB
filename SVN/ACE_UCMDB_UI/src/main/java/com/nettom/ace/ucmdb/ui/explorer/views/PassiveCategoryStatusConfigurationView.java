package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveElementStatus;
import com.nettom.ace.ucmdb.domain.service.PassiveElementStatusService;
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
import com.vaadin.flow.router.QueryParameters;

public class PassiveCategoryStatusConfigurationView extends GenericEntityCrudView<PassiveElementStatus, String> {

	private static final long serialVersionUID = 5700018888822827841L;

	private static final String STATUS_CONFIGURATION = getTranslation(
			"ucmdb.view.passive-category.status.configuration.report");

	private PossibleNodeType nodeType;

	public PassiveCategoryStatusConfigurationView(PassiveElementStatusService service, PossibleNodeType nodeType) {
		super(QPassiveElementStatus.passiveElementStatus, service);
		this.nodeType = nodeType;
//		dataProvider.setFilter(QInvPassiveCategory.invPassiveCategory.vertexCategory.eq(CategoryType.CATALOG));
		dataProvider.refreshAll();
		exportItem(UcmdbActionConst.getPreferencesPermission(nodeType).get("export"));
	}

	@Override
	protected void setupGrid() {
		addActionsPreferencesColumn((element) -> {
//			UI.getCurrent()
//					.navigate("settings/passive_category/status-configuration/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.SETTINGS_PASSIVE_STATUS_CONFIGURATION);
		}, (element) -> {
			delete(element);
		}, nodeType);

		super.setupGrid();
	}

	protected void addButtons() {
		Button newBtn = new Button("New " + STATUS_CONFIGURATION);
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
			UcmdbUIUtils.navigate(AppRouteConstant.SETTINGS_PASSIVE_STATUS_CONFIGURATION_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(PassiveElementStatus passiveElement) {
		try {
			UcmdbServices.getInstance().getPassiveElementStatusService().deleteElementStatus(passiveElement.getId(),
					getSelectedVersionId());

			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting bts", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}
}