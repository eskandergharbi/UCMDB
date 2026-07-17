package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameCabinetService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CopperDistributionFrameCabinetCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_CABINET, layout = InventoryLayout.class)
public class CopperDistributionFrameCabinetView
		extends GenericEntityCrudView<InvCopperDistributionFrameCabinet, String> {

	private static final long serialVersionUID = 5243116255225199408L;

	public CopperDistributionFrameCabinetView(InvCopperDistributionFrameCabinetService service) {
		super(QInvCopperDistributionFrameCabinet.invCopperDistributionFrameCabinet, service);

		StringPath versionId = QInvCopperDistributionFrameCabinet.invCopperDistributionFrameCabinet.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		
		exportItem(UcmdbActionConst.EXPORT_COPPER_DISTRIBUTION_FRAME_CABINET);	
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(CopperDistributionFrameCabinetCsvImportContainer.class);
		super.addButtons();
	}


	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT);
	}
}
