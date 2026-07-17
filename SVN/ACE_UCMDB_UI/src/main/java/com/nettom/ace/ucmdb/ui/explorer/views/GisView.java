package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.InvGis;
import com.nettom.ace.ucmdb.domain.model.view.QInvGis;
import com.nettom.ace.ucmdb.domain.service.view.InvGisService;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.GIS, layout = InventoryLayout.class)
public class GisView extends GenericEntityCrudView<InvGis, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7995933632930736898L;

	public GisView(InvGisService service) {
		super(QInvGis.invGis, service);
		
		StringPath versionId = QInvGis.invGis.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
 		dataProvider.setFilter(p);
		
	}

}
