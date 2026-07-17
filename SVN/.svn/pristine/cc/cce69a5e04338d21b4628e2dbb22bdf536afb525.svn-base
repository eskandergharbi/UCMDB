package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRnc;
import com.nettom.ace.ucmdb.domain.service.view.InvRncService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RncCsvImportContainer;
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

public class RncView extends NetworkElementEntityCrudView<InvRnc, String> {

	private static final long serialVersionUID = 3817574617246747072L;

	public static final String NEW_RNC = getTranslation("ucmdb.page.tab.create.new-rnc");

	private InvRncService invRncService;

	public RncView(InvRncService service) {
		super(QInvRnc.invRnc, service, PossibleNodeType.RNC,UcmdbServices.getInstance().getRncLayerService());
		this.invRncService = service;

		StringPath versionId = QInvRnc.invRnc.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate addRealRncFilter = filters.addFilter(QInvRnc.invRnc.dType,QInvRnc.invRnc.dType.eq("Rnc"));
		setFilter(addRealRncFilter);
		setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_RNC);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_RNC);
		newBtn.setId("ADD_RNC");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_RNC))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_RNC_GENERAL, param);
		});

		addImportCsvButton(RncCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/rnc/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_RNC);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvRnc::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRnc.invRnc.insertdate);
		addLocaleDateColumn(InvRnc::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRnc.invRnc.changedate);
		addLocaleDateColumn(InvRnc::getProvisionedDate, "provisionedDate", UcmdbConstant.PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRnc.invRnc.provisionedDate);
	}

	private void delete(InvRnc invRnc) {
		try {
			this.invRncService.delete((InvRnc) invRnc);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RNC_SHOW_REPORT);
	}
}
