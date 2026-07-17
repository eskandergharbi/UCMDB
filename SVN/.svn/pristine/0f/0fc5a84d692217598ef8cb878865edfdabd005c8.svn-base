package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOnt;
import com.nettom.ace.ucmdb.domain.service.view.InvOntService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OntCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OntLogicalConfigCsvImportContainer;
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

public class OntView extends NetworkElementEntityCrudView<InvOnt, String> {

	private static final long serialVersionUID = -7652860242681158610L;

	private static final String NEW_ONT = getTranslation("ucmdb.view.ont.add-buttom");

	public OntView(InvOntService service) {
		super(QInvOnt.invOnt, service, PossibleNodeType.ONT,UcmdbServices.getInstance().getOntLayerService());
		StringPath versionId = QInvOnt.invOnt.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_ONT);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_ONT);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ONT))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_ONT_PAGE_GENERAL, param);
		});
		addImportCsvComponent(OntCsvImportContainer.class,OntLogicalConfigCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}
	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/ont-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_ONT_PAGE);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();
	}

	private void delete(InvOnt node) {
		try {
			UcmdbServices.getInstance().getOntService().deleteOnt((InvOnt) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ONT_SHOW_REPORT);
	}
}
