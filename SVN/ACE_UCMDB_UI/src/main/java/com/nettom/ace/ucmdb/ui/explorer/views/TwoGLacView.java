package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBts;
import com.nettom.ace.ucmdb.domain.service.view.InvLocationAreaService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class TwoGLacView extends GenericEntityCrudView<InvLocationArea, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_TWOG_LAC = getTranslation("ucmdb.view.TwoGLac.add-buttom");

	private InvLocationAreaService service;

	public TwoGLacView(InvLocationAreaService service) {
		super(QInvLocationArea.invLocationArea, service, PossibleNodeType.GSM_LAC);
		this.service = service;
		StringPath versionId = QInvLocationArea.invLocationArea.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate addRealBtsFilter = QInvLocationArea.invLocationArea.DType.eq(InvLocationAreaService.GSM_LOCATION_AREA).and(p);
 		dataProvider.setFilter(addRealBtsFilter);

		exportItem(UcmdbActionConst.EXPORT_TWOG_LAC);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_TWOG_LAC);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_TWOG_LAC))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_TWOGLAC_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/twoglac/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_TWOGLAC);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();

		addColumn(InvLocationArea::getObjectId, "ID", "2G Lac ID", QInvLocationArea.invLocationArea.objectId);
		addColumn(InvLocationArea::getName, "NAME", "2G Lac Name", QInvLocationArea.invLocationArea.name);
		addColumn(InvLocationArea::getInsertBy, "INSERTED_BY", "Inserted By",
				QInvLocationArea.invLocationArea.insertBy);
		addColumn(InvLocationArea::getChangedby, "CHNAGED_BY", "Changed By",
				QInvLocationArea.invLocationArea.changedby);
		addLocaleDateColumn(InvLocationArea::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvLocationArea.invLocationArea.insertdate);
		addLocaleDateColumn(InvLocationArea::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvLocationArea.invLocationArea.changedate);
	}

	private void delete(InvLocationArea invLocationArea) {
		try {
			this.service.deleteGsmLocationArea(invLocationArea.getId(), invLocationArea.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_LAC_SHOW_REPORT);
	}
}
