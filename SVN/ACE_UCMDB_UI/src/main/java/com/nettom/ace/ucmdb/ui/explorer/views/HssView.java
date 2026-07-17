package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHss;
import com.nettom.ace.ucmdb.domain.service.view.InvHssService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.HssCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.router.QueryParameters;

public class HssView extends NetworkElementEntityCrudView<InvHss, String> {

	private static final long serialVersionUID = -1843581085221148021L;

	public static final String NEW_HSS = getTranslation("ucmdb.page.tab.new.hss");
	private InvHssService invHssService;

	public HssView(InvHssService service) {
		super(QInvHss.invHss, service, PossibleNodeType.HSS,UcmdbServices.getInstance().getHssLayerService());
		this.invHssService = service;

		StringPath versionId = QInvHss.invHss.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_HSS);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/hss-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_HSS_PAGE);
		}, (element) -> {
			Dialog confirmDialog = DialogUtils.createConfirmDialog(element, (invHss, id) -> {
				deleteInvHss((InvHss) invHss);
			});
			confirmDialog.open();
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvHss::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvHss.invHss.insertdate);
		addLocaleDateColumn(InvHss::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvHss.invHss.changedate);
	}

	private void deleteInvHss(InvHss invHss) {
		try {
			this.invHssService.delete(invHss);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_HSS);
		newBtn.setId("ADD_SGW");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_HSS))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_HSS_PAGE_GENERAL, param);
		});
		addImportCsvButton(HssCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HSS_SHOW_REPORT);
	}
}
