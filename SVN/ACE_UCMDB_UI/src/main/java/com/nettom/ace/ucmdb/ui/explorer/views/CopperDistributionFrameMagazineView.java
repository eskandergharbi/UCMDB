package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameMagazineService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CopperDistributionFrameMagazineCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_MAGAZINE, layout = InventoryLayout.class)
public class CopperDistributionFrameMagazineView
		extends GenericEntityCrudView<InvCopperDistributionFrameMagazine, String> {

	private static final long serialVersionUID = 7075094556473180555L;

	public CopperDistributionFrameMagazineView(InvCopperDistributionFrameMagazineService service) {
		super(QInvCopperDistributionFrameMagazine.invCopperDistributionFrameMagazine, service);

		StringPath versionId = QInvCopperDistributionFrameMagazine.invCopperDistributionFrameMagazine.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE);
	}

	@Override
	protected void addButtons() {
		addImportCsvButton(CopperDistributionFrameMagazineCsvImportContainer.class);
		super.addButtons();
	}

	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT);
	}
}
