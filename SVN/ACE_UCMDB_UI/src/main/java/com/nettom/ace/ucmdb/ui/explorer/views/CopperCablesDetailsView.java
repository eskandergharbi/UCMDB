package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCablesDetails;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperCablesDetails;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperCablesDetailsService;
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

@Route(value = AppRouteConstant.COPPER_CABLES_DETAILS, layout = InventoryLayout.class)
public class CopperCablesDetailsView extends GenericEntityCrudView<InvCopperCablesDetails, String> {

	private static final long serialVersionUID = -1744156824529589053L;

	public CopperCablesDetailsView(InvCopperCablesDetailsService service) {
		super(QInvCopperCablesDetails.invCopperCablesDetails, service);

		StringPath versionId = QInvCopperCablesDetails.invCopperCablesDetails.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_CABLE_SHOW_REPORT);
	}
}
