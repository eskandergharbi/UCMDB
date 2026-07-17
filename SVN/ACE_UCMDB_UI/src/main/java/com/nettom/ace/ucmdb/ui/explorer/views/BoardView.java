package com.nettom.ace.ucmdb.ui.explorer.views;

import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvBoard;
import com.nettom.ace.ucmdb.domain.service.view.InvBoardService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.BoardCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BOARD, layout = InventoryLayout.class)
public class BoardView extends GenericEntityCrudView<InvBoard, String> {

	private static final long serialVersionUID = -3023531922147916260L;

	public BoardView(InvBoardService service) {
		super(QInvBoard.invBoard, service);

		StringPath versionId = QInvBoard.invBoard.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_BOARD);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(BoardCsvImportContainer.class);
		super.addButtons();
	}

	public QuerydslFilters getFilters() {
		return filters;
	}

	public void setFilter(Predicate p) {
		dataProvider.setFilter(p);
		dataProvider.refreshAll();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BOARD_SHOW_REPORT);
	}
}
