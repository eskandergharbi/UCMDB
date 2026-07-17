package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxxConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDxxConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvDxxConfigurationService;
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

@Route(value = AppRouteConstant.DXX_CONFIGURATION, layout = InventoryLayout.class)
public class DxxConfigurationView extends GenericEntityCrudView<InvDxxConfiguration, String> {

	private static final long serialVersionUID = -8094249022121046768L;

	public DxxConfigurationView(InvDxxConfigurationService service) {
		super(QInvDxxConfiguration.invDxxConfiguration, service);

		StringPath versionId = QInvDxxConfiguration.invDxxConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_DXX_CONFIGURATION);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DXX_CONFIGURATION_SHOW_REPORT);
	}
}
