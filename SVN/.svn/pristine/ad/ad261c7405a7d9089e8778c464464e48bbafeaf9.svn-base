package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDdfConnectivity;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDdfConnectivity;
import com.nettom.ace.ucmdb.domain.service.view.InvDdfConnectivityService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.DDF_CONNECTIVITY, layout = InventoryLayout.class)
public class DdfConnectivityView extends GenericEntityCrudView<InvDdfConnectivity, String> {

	private static final long serialVersionUID = 2719996940615997579L;

	public DdfConnectivityView(InvDdfConnectivityService service) {
		super(QInvDdfConnectivity.invDdfConnectivity, service);

		StringPath versionId = QInvDdfConnectivity.invDdfConnectivity.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_DDF_CONNECTIVITY);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DDF_CONNECTIVITY_SHOW_REPORT);
	}
}
