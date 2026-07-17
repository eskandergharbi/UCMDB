package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPowerBudgeting;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvPowerBudgeting;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class InvPowerBudgetingView extends GenericEntityCrudView<InvPowerBudgeting, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_POWER_BUDGETING = getTranslation("ucmdb.view.new.power.budgeting");

	public InvPowerBudgetingView() {
		super(QInvPowerBudgeting.invPowerBudgeting, UcmdbServiceProvider.getInstance().getInvPowerBudgetingService());

		StringPath versionId = QInvPowerBudgeting.invPowerBudgeting.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_POWER_BUDGETING);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_POWER_BUDGETING_GENERAL, param);
		});
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addColumn(InvPowerBudgeting::getObjectId, "OBJECT_ID_KEY", "Object Id",
				QInvPowerBudgeting.invPowerBudgeting.objectId);
		addColumn(InvPowerBudgeting::getName, "NAME_KEY", "Name", QInvPowerBudgeting.invPowerBudgeting.name);
		addColumn(InvPowerBudgeting::getNodeType, "NODE_TYPE_KEY", "Node Type",
				QInvPowerBudgeting.invPowerBudgeting.nodeType);
		addNumberColumn(InvPowerBudgeting::getTotalPower, "TOTAL_POWER_KEY", "Total Power",
				QInvPowerBudgeting.invPowerBudgeting.totalPower);
		addNumberColumn(InvPowerBudgeting::getPowerConsumption, "POWER_CONSUMPTION_KEY", "Used power",
				QInvPowerBudgeting.invPowerBudgeting.powerConsumption);
		addNumberColumn(InvPowerBudgeting::getRemainingPower, "REMAINING_POWER_KEY", "Remaining power",
				QInvPowerBudgeting.invPowerBudgeting.totalPower);
		addNumberColumn(InvPowerBudgeting::getPowerThreshold, "POWER_THRESHOLD_KEY", "Power Threshold percentage",
				QInvPowerBudgeting.invPowerBudgeting.powerThreshold);
		addNumberColumn(InvPowerBudgeting::getPercentageUsed, "PERCENTAGE_OF_USE_POWER_KEY", "Percentage Of Used Power",
				QInvPowerBudgeting.invPowerBudgeting.totalPower);
	}

	private void deleteInvLogicalInterface(InvPowerBudgeting invPowerBudgeting) {
		try {
//			UcmdbServices.getInstance().getSubscriberService().deleteNetworkServiceInfo(invPowerBudgeting);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.POWER_BUDGETING_SHOW_REPORT);
	}
}