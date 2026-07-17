package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMatrixResourceUsage;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMatrixResourceUsage;
import com.nettom.ace.ucmdb.domain.service.view.InvMatrixResourceUsageService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MATRIX_RESOURCE_USAGE, layout = InventoryLayout.class)
public class MatrixResourceUsageView extends GenericEntityCrudView<InvMatrixResourceUsage, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1438571337525606557L;

	public MatrixResourceUsageView(InvMatrixResourceUsageService service) {
		super(QInvMatrixResourceUsage.invMatrixResourceUsage, service);
		
		StringPath versionId = QInvMatrixResourceUsage.invMatrixResourceUsage.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
 		dataProvider.setFilter(p);
		
 		exportItem(UcmdbActionConst.EXPORT_MATRIX_RESSOURCE_USAGE);
	}

}
