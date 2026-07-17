package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.service.view.InvEthernetSwitchService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.EthernetSwitchCsvImportContainer;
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

public class EthernetSwitchView extends NetworkElementEntityCrudView<InvEthernetSwitch, String> {

	private static final long serialVersionUID = -8226633783232591168L;

	private static final String NEW_ETHERNRT_SWITCH = getTranslation("ucmdb.view.ethernet.switch.add-buttom");

	public EthernetSwitchView(InvEthernetSwitchService service) {
		super(QInvEthernetSwitch.invEthernetSwitch, service, PossibleNodeType.EthernetSwitch,UcmdbServices.getInstance().getEthernetSwitchLayerService());

		StringPath versionId = QInvEthernetSwitch.invEthernetSwitch.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_ETHERNET_SWITCH);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_ETHERNRT_SWITCH);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ETHERNET_SWITCH))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_ETHERNET_SWITCH_PAGE_GENERAL, param);
		});
		
		addImportCsvButton(EthernetSwitchCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/ethernet-switch-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_ETHERNET_SWITCH_PAGE);
		}, (element) -> deleteEthernetSwitch(element), true);
		super.setupGrid();

		addLocaleDateColumn(InvEthernetSwitch::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvEthernetSwitch.invEthernetSwitch.insertdate);
		addLocaleDateColumn(InvEthernetSwitch::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvEthernetSwitch.invEthernetSwitch.changedate);
		addLocaleDateColumn(InvEthernetSwitch::getProvisionedDate, "provisionedDate",
				UcmdbConstant.PROVISIONED_DATE, UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvEthernetSwitch.invEthernetSwitch.provisionedDate);
	}

	private void deleteEthernetSwitch(InvEthernetSwitch node) {
		try {
			UcmdbServices.getInstance().getEthernetSwitchService().deleteEthernetSwitch((InvEthernetSwitch) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ETHERNET_SWITCH_SHOW_REPORT);
	}
}
