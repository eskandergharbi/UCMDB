package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDistributionFrameConnectivity;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDistributionFrameConnectivity;
import com.nettom.ace.ucmdb.domain.service.view.InvDistributionFrameConnectivityService;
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

@Route(value = AppRouteConstant.DISTRIBUTION_FRAME_CONNECTIVITY, layout = InventoryLayout.class)
public class DistributionFrameConnectivityView extends GenericEntityCrudView<InvDistributionFrameConnectivity, String> {

	private static final long serialVersionUID = 1765312716102077346L;

	public DistributionFrameConnectivityView(InvDistributionFrameConnectivityService service) {
		super(QInvDistributionFrameConnectivity.invDistributionFrameConnectivity, service);

		StringPath versionId = QInvDistributionFrameConnectivity.invDistributionFrameConnectivity.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_DISTRIBUTION_FRAME_CONNECTIVITY);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DISTRIBUTION_FRAME_CONNECTIVITY_SHOW_REPORT);
	}
}
