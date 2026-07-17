package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHlr;
import com.nettom.ace.ucmdb.domain.service.view.InvHlrService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.HlrCsvImportContainer;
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

public class HlrView extends NetworkElementEntityCrudView<InvHlr, String> {

	private static final long serialVersionUID = 388421002976488788L;

	public static final String NEW_HLR = getTranslation("ucmdb.page.tab.new.hlr");

	private InvHlrService invHlrService;

	public HlrView(InvHlrService service) {
		super(QInvHlr.invHlr, service, PossibleNodeType.HLR,UcmdbServices.getInstance().getHlrLayerService());
		this.invHlrService = service;
		StringPath versionId = QInvHlr.invHlr.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_HLR);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/hlr/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_HLR);
		}, (element) -> {
			Dialog confirmDialog = DialogUtils.createConfirmDialog(element, (invHlr, id) -> {
				deleteInvHlr((InvHlr) invHlr);
			});
			confirmDialog.open();
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvHlr::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvHlr.invHlr.insertdate);
		addLocaleDateColumn(InvHlr::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvHlr.invHlr.changedate);
	}

	private void deleteInvHlr(InvHlr invHlr) {
		try {
			this.invHlrService.delete(invHlr);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_HLR);
		newBtn.setId("ADD_HLR");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_HLR))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_HLR_GENERAL, param);
		});
		addImportCsvButton(HlrCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HLR_SHOW_REPORT);
	}
}
