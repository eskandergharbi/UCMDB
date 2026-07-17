package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGgsn;
import com.nettom.ace.ucmdb.domain.service.view.InvGgsnService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.GgsnCsvImportContainer;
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

public class GgsnView extends NetworkElementEntityCrudView<InvGgsn, String> {

	private static final long serialVersionUID = -6926510466244731535L;

	public static final String NEW_GGSN = getTranslation("ucmdb.view.ggsn.add-buttom");
	private InvGgsnService invGgsnService;

	public GgsnView(InvGgsnService service) {
		super(QInvGgsn.invGgsn, service, PossibleNodeType.GGSN,UcmdbServices.getInstance().getGgsnLayerService());
		this.invGgsnService = service;

		StringPath versionId = QInvGgsn.invGgsn.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_GGSN);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/ggsn/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_GGSN);
		}, (element) -> {
			Dialog confirmDialog = DialogUtils.createConfirmDialog(element, (invSgsn, id) -> {
				deleteInvGgsn((InvGgsn) invSgsn);
			});
			confirmDialog.open();
		}, true);
		super.setupGrid();

		addLocaleDateColumn(InvGgsn::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvGgsn.invGgsn.insertdate);
		addLocaleDateColumn(InvGgsn::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvGgsn.invGgsn.changedate);
	}

	private void deleteInvGgsn(InvGgsn invSgsn) {
		try {
			this.invGgsnService.delete(invSgsn);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_GGSN);
		newBtn.setId("ADD_GGSN");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_GGSN))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_GGSN_GENERAL, param);
		});
		addImportCsvButton(GgsnCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GGSN_SHOW_REPORT);
	}
}
