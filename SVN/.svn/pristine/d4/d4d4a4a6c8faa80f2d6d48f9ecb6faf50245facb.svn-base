package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGNodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvGNodeBService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.GNodeBCsvImportContainer;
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

public class GNodeBView extends NetworkElementEntityCrudView<InvGNodeB, String> {

	private static final long serialVersionUID = -7063969820649335034L;

	private static final String NEW_GNODEB = getTranslation("ucmdb.view.gnodeb.add-buttom");

	public GNodeBView(InvGNodeBService invGNodeBService) {
		super(QInvGNodeB.invGNodeB, invGNodeBService, PossibleNodeType.gNodeB,UcmdbServices.getInstance().getgNodeBLayerService());

		StringPath versionId = QInvGNodeB.invGNodeB.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate addRealGNodebFilter = filters.addFilter(QInvGNodeB.invGNodeB.dtype,QInvGNodeB.invGNodeB.dtype.eq("GNodeB"));
		dataProvider.setFilter(addRealGNodebFilter);
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_GNODEB);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_GNODEB);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_GNODEB))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_GNODEB_GENERAL, param);
		});
		addImportCsvButton(GNodeBCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/gnodeb/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_GNODEB);
		}, (element) -> {
			Dialog confirmDialog = DialogUtils.createConfirmDialog(element, (node, id) -> {
				delete((InvGNodeB) node);
			});
			confirmDialog.open();
		}, true);
		super.setupGrid();

	}

	private void delete(InvNode element) {
		try {
			UcmdbServices.getInstance().getInvGNodeBService().delete((InvGNodeB) element, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting gnodeb", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GNODEB_SHOW_REPORT);
	}
}
