package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSpliceModules;
import com.nettom.ace.ucmdb.domain.service.view.InvSpliceModulesService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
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
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SPLICE_MODULES, layout = UcmdbViewLayout.class)
public class SpliceModulesView extends NetworkElementEntityCrudView<InvSpliceModules, String> {

	private static final long serialVersionUID = -2573601718788292247L;

	private static final String NEW_SPLICE_MODULE = getTranslation("ucmdb.view.splice.modules.add-buttom");

	public SpliceModulesView(InvSpliceModulesService service) {
		super(QInvSpliceModules.invSpliceModules, service, PossibleNodeType.SpliceModule);

		StringPath versionId = QInvSpliceModules.invSpliceModules.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_SPLICE_MODULE);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_SPLICE_MODULE);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_SPLICE_MODULE))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_SPLICE_MODULES_PAGE_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/splice-modules-page/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_SPLICE_MODULES_PAGE);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();
	}

	private void delete(InvSpliceModules node) {
		try {
			UcmdbServices.getInstance().getSpliceModuleService().deleteSpliceModule(node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SPLICE_MODULE_SHOW_REPORT);
	}
}
