package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRoutingArea;
import com.nettom.ace.ucmdb.domain.service.view.InvRoutingAreaService;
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

/**
 * 
 * @author Manita
 *
 */

public class TwoGRacView extends GenericEntityCrudView<InvRoutingArea, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_TWOG_RAC = getTranslation("ucmdb.view.TwoGRac.add-buttom");

	private InvRoutingAreaService service;

	public TwoGRacView(InvRoutingAreaService service) {
		super(QInvRoutingArea.invRoutingArea, service, PossibleNodeType.UMTS_LAC);
		this.service = service;
		StringPath versionId = QInvRoutingArea.invRoutingArea.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Predicate addRealBtsFilter = QInvRoutingArea.invRoutingArea.DType.eq("GsmRoutingArea").and(p);
		dataProvider.setFilter(addRealBtsFilter);
	 		
		exportItem(UcmdbActionConst.EXPORT_TWOG_RAC);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_TWOG_RAC);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_TWOG_RAC))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {
			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_TWOGRAC_GENERAL, param);
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/twograc/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_TWOGRAC);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();

		addColumn(InvRoutingArea::getObjectId, "ID", "2G Rac ID", QInvRoutingArea.invRoutingArea.objectId);
		addColumn(InvRoutingArea::getName, "NAME", "2G Rac Name", QInvRoutingArea.invRoutingArea.name);
		addColumn(InvRoutingArea::getInsertBy, "INSERTED_BY", "Inserted By", QInvRoutingArea.invRoutingArea.insertBy);
		addColumn(InvRoutingArea::getChangedby, "CHNAGED_BY", "Changed By", QInvRoutingArea.invRoutingArea.changedby);
		addLocaleDateColumn(InvRoutingArea::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRoutingArea.invRoutingArea.insertdate);
		addLocaleDateColumn(InvRoutingArea::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRoutingArea.invRoutingArea.changedate);
	}

	private void delete(InvRoutingArea invRoutingArea) {
		try {
			this.service.deleteGsmRoutingArea(invRoutingArea.getId(), invRoutingArea.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_RAC_SHOW_REPORT);
	}
}
