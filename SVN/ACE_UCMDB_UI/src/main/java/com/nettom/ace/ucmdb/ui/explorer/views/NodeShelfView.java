package com.nettom.ace.ucmdb.ui.explorer.views;

import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeShelf;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeShelfService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ShelfCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SHELF, layout = InventoryLayout.class)
public class NodeShelfView extends GenericEntityCrudView<InvNodeShelf, String> {

	private static final long serialVersionUID = 728132164794447395L;

	public NodeShelfView(InvNodeShelfService service) {
		super(QInvNodeShelf.invNodeShelf, service);

		StringPath versionId = QInvNodeShelf.invNodeShelf.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_SHELF);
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
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SHELF_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(ShelfCsvImportContainer.class);
		super.addButtons();
	}
}
