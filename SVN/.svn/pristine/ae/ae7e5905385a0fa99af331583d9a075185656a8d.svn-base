package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvTributariesConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvTributariesConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvTributariesConfigurationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.TributariesConfigurationCsvImportContainer;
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

@Route(value = AppRouteConstant.TRIBUTARIES_CONFIGURATION, layout = InventoryLayout.class)
public class TributariesConfigurationView extends GenericEntityCrudView<InvTributariesConfiguration, String> {

	private static final long serialVersionUID = -4392198335588813536L;

	public TributariesConfigurationView(InvTributariesConfigurationService service) {
		super(QInvTributariesConfiguration.invTributariesConfiguration, service);

		StringPath versionId = QInvTributariesConfiguration.invTributariesConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_TRIBUTARIES_CONFIGURATION);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(TributariesConfigurationCsvImportContainer.class);
		super.addButtons();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRIBUTARIES_CONFIGURATION_SHOW_REPORT);
	}
}
