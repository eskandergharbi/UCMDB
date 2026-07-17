package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrLinkE1Status;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrLinkE1Status;
import com.nettom.ace.ucmdb.domain.service.view.InvTrLinkE1StatusService;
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

@Route(value = AppRouteConstant.E1STATUS, layout = InventoryLayout.class)
public class TrLinkE1StatusView extends GenericEntityCrudView<InvTrLinkE1Status, String> {

	private static final long serialVersionUID = -8020044362167647880L;

	public TrLinkE1StatusView(InvTrLinkE1StatusService service) {
		super(QInvTrLinkE1Status.invTrLinkE1Status, service);
		StringPath versionId = QInvTrLinkE1Status.invTrLinkE1Status.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.E1_STATUS_SHOW_REPORT);
	}
}