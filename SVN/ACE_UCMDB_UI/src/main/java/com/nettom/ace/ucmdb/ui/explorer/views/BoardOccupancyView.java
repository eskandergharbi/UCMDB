package com.nettom.ace.ucmdb.ui.explorer.views;

import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoardOccupancy;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvBoardOccupancy;
import com.nettom.ace.ucmdb.domain.service.view.InvBoardOccupancyService;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BOARD_OCCUPANCY, layout = InventoryLayout.class)
public class BoardOccupancyView extends GenericEntityCrudView<InvBoardOccupancy, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6937724789355740156L;

	public BoardOccupancyView(InvBoardOccupancyService service) {
		super(QInvBoardOccupancy.invBoardOccupancy, service);
		
		StringPath versionId = QInvBoardOccupancy.invBoardOccupancy.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}
	
	public QuerydslFilters getFilters() {
		return filters;
	}

	public void setFilter(Predicate p) {
		dataProvider.setFilter(p);
		dataProvider.refreshAll();
	}

}
