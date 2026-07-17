package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCableDetails;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFOCableDetails;
import com.nettom.ace.ucmdb.domain.service.view.InvFOCableDetailsService;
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

@Route(value = AppRouteConstant.FO_CABLE_DETAILS, layout = InventoryLayout.class)
public class FOCableDetailsView extends GenericEntityCrudView<InvFOCableDetails, String> {

	private static final long serialVersionUID = -4327713125196175663L;

	public FOCableDetailsView(InvFOCableDetailsService service) {
		super(QInvFOCableDetails.invFOCableDetails, service);

		StringPath versionId = QInvFOCableDetails.invFOCableDetails.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FO_CABLE_SHOW_REPORT);
	}
}
