package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.service.view.InvMultiTechnologyAccessService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MtaCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MtaLogicalConfigCsvImportContainer;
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

public class MultiTechnologyAccessView extends NetworkElementEntityCrudView<InvMultiTechnologyAccess, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_MTA = getTranslation("ucmdb.view.mta.add-buttom");

	public MultiTechnologyAccessView(InvMultiTechnologyAccessService service) {
		super(QInvMultiTechnologyAccess.invMultiTechnologyAccess, service, PossibleNodeType.MultiTechnologyAccess,
				UcmdbServices.getInstance().getMtaLayerService());
		StringPath versionId = QInvMultiTechnologyAccess.invMultiTechnologyAccess.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_MTA);
	}
	
	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_MTA);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_MTA))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_MTA_GENERAL, param);
		});

		addImportCsvComponent(MtaCsvImportContainer.class,MtaLogicalConfigCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/multi-technology-access-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_MTA);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvMultiTechnologyAccess::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvMultiTechnologyAccess.invMultiTechnologyAccess.insertdate);
		addLocaleDateColumn(InvMultiTechnologyAccess::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvMultiTechnologyAccess.invMultiTechnologyAccess.changedate);
	}

	private void delete(InvMultiTechnologyAccess element) {
		try {
			UcmdbServices.getInstance().getMultiTechnologyAccessService().deleteMta((InvMultiTechnologyAccess) element,
					getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting mta", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MTA_SHOW_REPORT);
	}
}
