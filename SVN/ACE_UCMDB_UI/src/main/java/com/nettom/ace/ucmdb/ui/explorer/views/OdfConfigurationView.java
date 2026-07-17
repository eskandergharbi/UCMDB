package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOdfConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOdfConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvOdfConfigurationService;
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

@Route(value = AppRouteConstant.EXPORT_ODF_CONFIGURATION, layout = InventoryLayout.class)
public class OdfConfigurationView extends GenericEntityCrudView<InvOdfConfiguration, String> {

	private static final long serialVersionUID = 1656368944860516638L;

	public OdfConfigurationView(InvOdfConfigurationService service) {
		super(QInvOdfConfiguration.invOdfConfiguration, service);

		StringPath versionId = QInvOdfConfiguration.invOdfConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_ODF_CONFIGURATION);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ODF_CONFIGURATION_SHOW_REPORT);
	}
}
