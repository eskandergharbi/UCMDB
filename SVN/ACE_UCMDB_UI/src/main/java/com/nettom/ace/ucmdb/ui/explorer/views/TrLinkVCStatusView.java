package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrLinkVCStatus;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrLinkVCStatus;
import com.nettom.ace.ucmdb.domain.service.view.InvTrLinkVCStatusService;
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

@Route(value = AppRouteConstant.TR_LINK_VC_STATUS, layout = InventoryLayout.class)
public class TrLinkVCStatusView extends GenericEntityCrudView<InvTrLinkVCStatus, String> {

	private static final long serialVersionUID = -8020044362167647880L;

	public TrLinkVCStatusView(InvTrLinkVCStatusService service) {
		super(QInvTrLinkVCStatus.invTrLinkVCStatus, service);
		StringPath versionId = QInvTrLinkVCStatus.invTrLinkVCStatus.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VC_STATUS_SHOW_REPORT);
	}
}
