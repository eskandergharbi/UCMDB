package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvNodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeBService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.NodeBCsvImportContainer;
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

public class NodeBView extends NetworkElementEntityCrudView<InvNodeB, String> {

	private static final long serialVersionUID = 5263317510598837642L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	private static final String NEW_NODEB = getTranslation("ucmdb.view.nodeb.add-buttom");

	private InvNodeBService invNodeBService;

	public NodeBView(InvNodeBService invNodeBService) {
		super(QInvNodeB.invNodeB, invNodeBService, PossibleNodeType.NodeB,UcmdbServices.getInstance().getNodeBLayerService());
		this.invNodeBService = invNodeBService;

		StringPath versionId = QInvNodeB.invNodeB.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate filter = filters.addFilter(QInvNodeB.invNodeB.dType,QInvNodeB.invNodeB.dType.ne("Role3G"));
		dataProvider.setFilter(filter);
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_NODEB);
	}

	@Override
	protected void addButtons() {
		
		Button newBtn = new Button(NEW_NODEB);
		newBtn.setId("ADD_NODEB");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_NODEB))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_NODEB_GENERAL, param);
		});

		addImportCsvButton(NodeBCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
 			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_NODEB);
		}, (element) -> {
			delete(element);
		}, true);
		super.setupGrid();
		addLocaleDateColumn(InvNodeB::getInsertdate, "insertdate", INSERT_DATE, UcmdbConstant.MM_DD_YYYY_HH_MM_SS,
				QInvNodeB.invNodeB.insertdate);
		addLocaleDateColumn(InvNodeB::getChangedate, "changedate", CHANGE_DATE, UcmdbConstant.MM_DD_YYYY_HH_MM_SS,
				QInvNodeB.invNodeB.changedate);
		addLocaleDateColumn(InvNodeB::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvNodeB.invNodeB.provisionedDate);
	}

	private void delete(InvNode invNodeB) {
		try {
			this.invNodeBService.delete((InvNodeB) invNodeB);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NODEB_SHOW_REPORT);
	}
}
