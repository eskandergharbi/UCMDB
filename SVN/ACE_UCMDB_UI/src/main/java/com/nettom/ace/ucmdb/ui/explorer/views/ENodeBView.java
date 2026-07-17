package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvENodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvENodeBService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ENodeBCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class ENodeBView extends NetworkElementEntityCrudView<InvENodeB, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_ENODEB = getTranslation("ucmdb.view.enodeb.add-buttom");
	private InvENodeBService invENodeBService;

	public ENodeBView(InvENodeBService service) {
		super(QInvENodeB.invENodeB, service, PossibleNodeType.eNodeB,UcmdbServices.getInstance().geteNodeBLayerService());
		this.invENodeBService = service;

		StringPath versionId = QInvENodeB.invENodeB.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate filter = filters.addFilter(QInvENodeB.invENodeB.dtype,QInvENodeB.invENodeB.dtype.ne("Role4G"));
		dataProvider.setFilter(filter);
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_ENODEB);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_ENODEB);
		newBtn.setId("ADD_NODEB");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ENODEB))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_ENODEB_GENERAL, param);
		});
		
		addImportCsvButton(ENodeBCsvImportContainer.class);
		addToolbarButton(newBtn);
		//setToolbar();
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/enodeb/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_ENODEB);
		}, (element) -> {
			delete(element);
		}, true);
		super.setupGrid();
//		addButtons();

		addLocaleDateColumn(InvENodeB::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvENodeB.invENodeB.insertdate);
		addLocaleDateColumn(InvENodeB::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvENodeB.invENodeB.changedate);
		addLocaleDateColumn(InvENodeB::getProvisionedDate, "provisionedDate", UcmdbConstant.PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvENodeB.invENodeB.provisionedDate);
	}

	private void delete(InvENodeB invENodeB) {
		try {
			this.invENodeBService.delete((InvENodeB) invENodeB);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ENODEB_SHOW_REPORT);
	}
}
