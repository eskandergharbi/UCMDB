package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMsc;
import com.nettom.ace.ucmdb.domain.service.view.InvMscService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MscCsvImportContainer;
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

public class MscView extends NetworkElementEntityCrudView<InvMsc, String> {

	private static final long serialVersionUID = 1727870683953367303L;

	private InvMscService invMscService;

	public static final String NEW_MSC = getTranslation("ucmdb.page.tab.new.msc");

	public MscView(InvMscService service) {
		super(QInvMsc.invMsc, service, PossibleNodeType.MSC,UcmdbServices.getInstance().getMscLayerService());
		this.invMscService = service;

		StringPath versionId = QInvMsc.invMsc.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_MSC);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/msc/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_MSC);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addLocaleDateColumn(InvMsc::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvMsc.invMsc.insertdate);
		addLocaleDateColumn(InvMsc::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvMsc.invMsc.changedate);
	}

	private void delete(InvMsc invMsc) {
		try {
			this.invMscService.delete(invMsc);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_MSC);
		newBtn.setId("ADD_MSC");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_MSC))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_MSC_GENERAL, param);
		});

		addImportCsvButton(MscCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MSC_SHOW_REPORT);
	}
}
