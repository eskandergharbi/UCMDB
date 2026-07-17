package com.nettom.ace.ucmdb.ui.autoImporter;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImporterReport;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QAutoImporterReport;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.service.autoImporter.AutoImporterReportService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.AUTO_IMPORTER_REPORTS, layout = InventoryLayout.class)
public class AutoImporterReportView extends GenericEntityCrudView<AutoImporterReport, String> {

	private static final long serialVersionUID = 1L;

	public AutoImporterReportView(AutoImporterReportService service) {
		super(QAutoImporterReport.autoImporterReport, service, PossibleNodeType.Tunnel);
		StringPath versionId = QAutoImporterReport.autoImporterReport.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		dataProvider.refreshAll();
		setDataProvider(dataProvider);
	}

	@Override
	protected void setupGrid() {
		addEditColumn(e -> {
			String url = "inv/" + AppRouteConstant.AUTO_IMPORTER_REPORT_PAGE + "/";

			UcmdbUIUtils.navigate(url + e.getId());
		});

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.AUTO_IMPORTER_REPORTS);
	}
}
