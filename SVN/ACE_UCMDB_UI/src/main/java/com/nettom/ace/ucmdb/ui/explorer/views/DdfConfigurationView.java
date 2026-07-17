package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDdfConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDdfConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvDDFConfigurationService;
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

@Route(value = AppRouteConstant.DDF_CONFIGURATION, layout = InventoryLayout.class)
public class DdfConfigurationView extends GenericEntityCrudView<InvDdfConfiguration, String> {

	private static final long serialVersionUID = -7985222173388637665L;

	public DdfConfigurationView(InvDDFConfigurationService service) {
		super(QInvDdfConfiguration.invDdfConfiguration, service);

		StringPath versionId = QInvDdfConfiguration.invDdfConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_DDF_CONFIGURATION);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DDF_CONFIGURATION_SHOW_REPORT);
	}
}
