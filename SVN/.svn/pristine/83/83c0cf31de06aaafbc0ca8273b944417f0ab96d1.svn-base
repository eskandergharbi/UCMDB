package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAtmSwitch;
import com.nettom.ace.ucmdb.domain.service.view.InvAtmSwitchService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.AtmSwitchCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class AtmSwitchView extends NetworkElementEntityCrudView<InvAtmSwitch, String> {

	private static final long serialVersionUID = -7680687381401258038L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	public static final String NEW_ATM_SWITCH = getTranslation("ucmdb.view.atmswitch.new");

	private InvAtmSwitchService invAtmSwitchService;

	public AtmSwitchView(InvAtmSwitchService service) {
		super(QInvAtmSwitch.invAtmSwitch, service, PossibleNodeType.ATMSwitch,UcmdbServices.getInstance().getAtmSwitchLayerService());
		this.invAtmSwitchService = service;

		addVersionFilter(QInvAtmSwitch.invAtmSwitch.versionId);
		exportItem(UcmdbActionConst.EXPORT_ATM_SWITCH);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), "inv/atm-switch/");
		}, (element) -> {
			delete(element);
		}, true);
		super.setupGrid();

		addLocaleDateColumn(InvAtmSwitch::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvAtmSwitch.invAtmSwitch.insertdate);
		addLocaleDateColumn(InvAtmSwitch::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvAtmSwitch.invAtmSwitch.changedate);
		addLocaleDateColumn(InvAtmSwitch::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvAtmSwitch.invAtmSwitch.provisionedDate);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_ATM_SWITCH);
		newBtn.setId("ADD_ATM_SWITCH");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ATM_SWITCH))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			
			NavigationParam navigationParam = new NavigationParam();
			navigationParam.setActionId(UcmdbActionConst.CREATE_ATM_SWITCH);
			navigationParam.setLocation(AppRouteConstant.ATM_SWITCH_GENERAL);
			navigationParam.setQueryParameters(param);
			
			UcmdbUIUtils.navigateParam(navigationParam);
		});
		
		addImportCsvButton(AtmSwitchCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvAtmSwitch invAtmSwitch) {
		try {
			this.invAtmSwitchService.delete((InvAtmSwitch) invAtmSwitch);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ATM_SWITCH_SHOW_REPORT);
	}
}
