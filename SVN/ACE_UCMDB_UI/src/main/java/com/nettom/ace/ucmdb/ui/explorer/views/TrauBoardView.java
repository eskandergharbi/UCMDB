package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrauBoard;
import com.nettom.ace.ucmdb.domain.service.view.InvTrauBoardService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.TrauBoardCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class TrauBoardView extends NetworkElementEntityCrudView<InvTrauBoard, String> {

	private static final long serialVersionUID = -7672565883273836971L;

	private static final String NEW_TRAU_BOARD = getTranslation("ucmdb.view.trau.board.add-buttom");
	private InvTrauBoardService invTrauBoardService;

	public TrauBoardView(InvTrauBoardService service) {
		super(QInvTrauBoard.invTrauBoard, service, PossibleNodeType.Trau_Board);
		this.invTrauBoardService = service;

		StringPath versionId = QInvTrauBoard.invTrauBoard.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_TRAU_BOARD);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_TRAU_BOARD);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_TRAU_BOARD))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_TRAU_BOARD_PAGE_GENERAL, param);
		});

		addImportCsvButton(TrauBoardCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/trau-board/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_TRAU_BOARD);
		}, (element) -> deleteTrauBoard(element), true);

		super.setupGrid();

		addLocaleDateColumn(InvTrauBoard::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvTrauBoard.invTrauBoard.insertdate);
		addLocaleDateColumn(InvTrauBoard::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvTrauBoard.invTrauBoard.changedate);
	}

	private void deleteTrauBoard(InvTrauBoard invTrauBoard) {
		try {
			this.invTrauBoardService.delete((InvTrauBoard) invTrauBoard);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRAU_BOARD_SHOW_REPORT);
	}
}
