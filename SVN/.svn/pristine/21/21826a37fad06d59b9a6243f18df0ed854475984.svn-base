package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDxx;
import com.nettom.ace.ucmdb.domain.service.view.InvDxxService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.DxxCsvImportContainer;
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

public class DxxView extends NetworkElementEntityCrudView<InvDxx, String> {

	private static final long serialVersionUID = -1675344181452604126L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");

	public static final String NEW_DXX = getTranslation("ucmdb.view.dxx.add-buttom");

	public DxxView(InvDxxService service) {
		super(QInvDxx.invDxx, service, PossibleNodeType.DXX,UcmdbServices.getInstance().getDxxLayerService());

		StringPath versionId = QInvDxx.invDxx.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_DXX);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/dxx-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_DXX_PAGE);
		}, (element) -> {
			delete(element);
		}, true);
		super.setupGrid();

		addLocaleDateColumn(InvDxx::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDxx.invDxx.insertdate);
		addLocaleDateColumn(InvDxx::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDxx.invDxx.changedate);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_DXX);
		newBtn.setId(NEW_DXX);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_DXX))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_DXX_PAGE_GENERAL, param);
		});
		
		addImportCsvButton(DxxCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvDxx node) {
		try {
			UcmdbServices.getInstance().getDxxService().deleteDxx(node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting dxx", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DXX_SHOW_REPORT);
	}
}
