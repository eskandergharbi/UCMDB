package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.service.view.InvXDSLSplitterService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.XdslSplitterCsvImportContainer;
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

public class XDSLSplitterView extends NetworkElementEntityCrudView<InvXDSLSplitter, String> {

	private static final long serialVersionUID = -7598584278939950344L;

	public static final String NEW_XDSLSPLITTER = getTranslation("ucmdb.page.tab.create.xdslsplitter");

	private InvXDSLSplitterService invXDSLSplitterService;

	public XDSLSplitterView(InvXDSLSplitterService service) {
		super(QInvXDSLSplitter.invXDSLSplitter, service, PossibleNodeType.XDSL_SPLITTER,UcmdbServices.getInstance().getXdslSplitterLayerService());
		this.invXDSLSplitterService = service;

		StringPath versionId = QInvXDSLSplitter.invXDSLSplitter.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_XDSL_SPLITTER);
	}
	
	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/xdsl-splitter-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId() , AppRouteConstant.INV_XDSL_SPLITTER_PAGE);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();
	}

	private void delete(InvXDSLSplitter invXDSLSplitter) {
		try {
			this.invXDSLSplitterService.delete((InvXDSLSplitter) invXDSLSplitter);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_XDSLSPLITTER);
		newBtn.setId("ADD_XDSLSPLITTER");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_XDSL_SPLITTER))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_XDSL_SPLITTER_PAGE_GENERAL, param);
		});

		addImportCsvButton(XdslSplitterCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.XDSL_SPLITTER_SHOW_REPORT);
	}
}
