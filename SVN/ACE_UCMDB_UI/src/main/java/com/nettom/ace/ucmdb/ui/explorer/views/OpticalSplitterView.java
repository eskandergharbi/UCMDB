package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.service.view.InvOpticalSplitterService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OpticalSplitterCsvImportContainer;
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

public class OpticalSplitterView extends NetworkElementEntityCrudView<InvOpticalSplitter, String> {

	private static final long serialVersionUID = -8218239794436572150L;

	private static final String NEW_OS = getTranslation("ucmdb.view.opticalsplitter.add-buttom");

	public OpticalSplitterView(InvOpticalSplitterService service) {
		super(QInvOpticalSplitter.invOpticalSplitter, service, PossibleNodeType.Optical_Splitter,UcmdbServices.getInstance().getOpticalSplitterLayerService());

		StringPath versionId = QInvOpticalSplitter.invOpticalSplitter.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_OPTICAL_SPLITTER);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_OS);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_OPTICAL_SPLITTER))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_OPTICAL_SPLITTER_PAGE_GENERAL, param);
		});

		addImportCsvButton(OpticalSplitterCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/optical-splitter-page/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_OPTICAL_SPLITTER_PAGE);
		}, (element) -> {
			deleteElement(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvOpticalSplitter::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvOpticalSplitter.invOpticalSplitter.insertdate);
		addLocaleDateColumn(InvOpticalSplitter::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvOpticalSplitter.invOpticalSplitter.changedate);
		addLocaleDateColumn(InvOpticalSplitter::getProvisionedDate, "provisionedDate",
				UcmdbConstant.PROVISIONED_DATE, UcmdbConstant.MM_DD_YYYY_HH_MM_SS,
				QInvOpticalSplitter.invOpticalSplitter.provisionedDate);
	}

	private void deleteElement(InvNode node) {
		try {
			UcmdbServices.getInstance().getInvOpticalSplitterService().delete((InvOpticalSplitter) node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting adm", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OPTICAL_SPLITTER_SHOW_REPORT);
	}
}
