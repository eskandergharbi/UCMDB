package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrackingArea;
import com.nettom.ace.ucmdb.domain.service.view.InvTrackingAreaService;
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

public class TacView extends GenericEntityCrudView<InvTrackingArea, String> {

	private static final long serialVersionUID = 3473904138357048006L;

	private static final String NEW_TRACKING_AREA = getTranslation("ucmdb.view.tracking.area.add-buttom");

	private InvTrackingAreaService service;

	public TacView(InvTrackingAreaService service) {
		super(QInvTrackingArea.invTrackingArea, service, PossibleNodeType.TAC);
		this.service = service;

		StringPath versionId = QInvTrackingArea.invTrackingArea.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_TRACKING_AREA);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_TRACKING_AREA);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_TRACKING_AREA))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_TRACKING_INFO_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/tracking-info/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_TRACKING_INFO);
		}, (element) -> {
			deleteTrackingArea(element);
		});

		super.setupGrid();

		addColumn(InvTrackingArea::getObjectId, "ID", "Tracking Area ID", QInvTrackingArea.invTrackingArea.objectId);
		addColumn(InvTrackingArea::getName, "NAME", "Tracking Area Name", QInvTrackingArea.invTrackingArea.name);
		addColumn(InvTrackingArea::getInsertBy, "INSERTED_BY", "Inserted By",
				QInvTrackingArea.invTrackingArea.insertBy);
		addColumn(InvTrackingArea::getChangedby, "CHNAGED_BY", "Changed By",
				QInvTrackingArea.invTrackingArea.changedby);
		addLocaleDateColumn(InvTrackingArea::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvTrackingArea.invTrackingArea.insertdate);
		addLocaleDateColumn(InvTrackingArea::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvTrackingArea.invTrackingArea.changedate);
	}

	private void deleteTrackingArea(InvTrackingArea node) {
		try {
			service.deleteTrackingArea(node.getId(), node.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRACKING_AREA_SHOW_REPORT);
	}
}