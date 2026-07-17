package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvVrf;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvVrf;
import com.nettom.ace.ucmdb.domain.service.view.InvVrfService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VRF, layout = InventoryLayout.class)
public class InvVrfView extends GenericEntityCrudView<InvVrf, String> {

	private static final long serialVersionUID = 3093128773781249166L;

	public InvVrfView(InvVrfService InvVrfService) {
		super(QInvVrf.invVrf, InvVrfService);

		StringPath versionId = QInvVrf.invVrf.versionId;
		Predicate p = filters.addFilter(versionId, versionId.eq(getSelectedVersionId()));
		dataProvider.setFilter(p);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_VRF_RECORDS_SHOW_REPORT);
	}
}
