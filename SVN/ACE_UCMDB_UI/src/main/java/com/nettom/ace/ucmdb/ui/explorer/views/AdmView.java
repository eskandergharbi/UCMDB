package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdm;
import com.nettom.ace.ucmdb.domain.service.view.InvAdmService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.AdmCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class AdmView extends NetworkElementEntityCrudView<InvAdm, String> {

	private static final long serialVersionUID = -5590193638400480953L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");

	public static final String NEW_ADM = getTranslation("ucmdb.view.adm.add-buttom");

	public AdmView(InvAdmService service) {
		super(QInvAdm.invAdm, service, PossibleNodeType.ADM,UcmdbServices.getInstance().getAdmLayerService());

		addVersionFilter(QInvAdm.invAdm.versionId);
		exportItem(UcmdbActionConst.EXPORT_ADM);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_ADM);
		newBtn.setId(NEW_ADM);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ADM))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			
			NavigationParam navigationParam = new NavigationParam();
			navigationParam.setActionId(UcmdbActionConst.CREATE_ADM);
			navigationParam.setLocation(AppRouteConstant.INV_ADM_GENERAL);
			navigationParam.setQueryParameters(param);
			
			UcmdbUIUtils.navigateParam(navigationParam);
		});
		
		addImportCsvButton(AdmCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_ADM);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvAdm::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvAdm.invAdm.insertdate);
		addLocaleDateColumn(InvAdm::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvAdm.invAdm.changedate);
		addLocaleDateColumn(InvAdm::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvAdm.invAdm.provisionedDate);
	}

	private void delete(InvNode node) {
		try {
			UcmdbServices.getInstance().getAdmService().deleteAdm((InvAdm) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting adm", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ADM_SHOW_REPORT);
	}
}
