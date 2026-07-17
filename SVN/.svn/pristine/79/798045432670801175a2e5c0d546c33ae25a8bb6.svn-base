package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCableDetails;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCoaxCableDetails;
import com.nettom.ace.ucmdb.domain.service.view.InvCoaxCableDetailsService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COAX_CABLE_DETAILS, layout = InventoryLayout.class)
public class CoaxCableDetailsView extends GenericEntityCrudView<InvCoaxCableDetails, String> {

	private static final long serialVersionUID = -5869700645020388132L;

	public CoaxCableDetailsView(InvCoaxCableDetailsService service) {
		super(QInvCoaxCableDetails.invCoaxCableDetails, service);

		StringPath versionId = QInvCoaxCableDetails.invCoaxCableDetails.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COAX_CABLE_SHOW_REPORT);
	}
}
