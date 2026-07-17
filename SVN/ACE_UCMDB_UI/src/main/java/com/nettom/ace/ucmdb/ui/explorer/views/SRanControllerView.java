package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvSRanController;
import com.nettom.ace.ucmdb.domain.service.view.InvSRanControllerService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RanRanControllerCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class SRanControllerView extends NetworkElementEntityCrudView<InvSRanController, String> {

	private static final long serialVersionUID = -8442085515659504750L;

	public static final String NEW_RANCONTROLLER = getTranslation("ucmdb.page.tab.create.srancontroller.element");

	private InvSRanControllerService invSRanControllerService;

	public SRanControllerView(InvSRanControllerService service) {
		super(QInvSRanController.invSRanController, service, PossibleNodeType.SRanController,UcmdbServices.getInstance().getsRanControllerLayerService());
		this.invSRanControllerService = service;

		StringPath versionId = QInvSRanController.invSRanController.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_RAN_CONTROLLER);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_RANCONTROLLER);
		newBtn.setId("ADD_RANCONTROLLER");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_RAN_CONTROLLER))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_RANCONTROLLER_GENERAL, param);
		});

		addImportCsvButton(RanRanControllerCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/rancontroller/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_RANCONTROLLER);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvSRanController::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSRanController.invSRanController.insertdate);
		addLocaleDateColumn(InvSRanController::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSRanController.invSRanController.changedate);
		addLocaleDateColumn(InvSRanController::getProvisionedDate, "provisionedDate",
				UcmdbConstant.PROVISIONED_DATE, UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvSRanController.invSRanController.provisionedDate);
	}

	private void delete(InvSRanController invSRanController) {
		try {
			this.invSRanControllerService.delete((InvSRanController) invSRanController);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RAN_CONTROLLER_SHOW_REPORT);
	}
}
