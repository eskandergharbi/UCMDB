package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvCircuitTraffic;
import com.nettom.ace.ucmdb.domain.service.view.InvCircuitTrafficService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;

public class CircuitTrafficView extends GenericEntityCrudView<InvCircuitTraffic, String> {

	private static final long serialVersionUID = -7923368451874684558L;

	public CircuitTrafficView(InvCircuitTrafficService invCircuitTrafficService) {
		super(QInvCircuitTraffic.invCircuitTraffic, invCircuitTrafficService, PossibleNodeType.CircuitTraffic);

		StringPath versionId = QInvCircuitTraffic.invCircuitTraffic.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(QInvCircuitTraffic.invCircuitTraffic.protectedId.isNull().and(p));
		dataProvider.refreshAll();

		exportItem(UcmdbActionConst.EXPORT_CIRCUIT_TRAFFIC);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/circuit-traffic/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_CIRCUIT_TRAFFIC);
		}, (element) -> {

		});
		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CIRCUIT_TRAFFIC_SHOW_REPORT);
	}
}
