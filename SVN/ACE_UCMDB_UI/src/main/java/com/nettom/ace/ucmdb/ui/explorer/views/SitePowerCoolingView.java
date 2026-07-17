package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSitePowerCooling;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSitePowerCooling;
import com.nettom.ace.ucmdb.domain.service.view.InvSitePowerCoolingService;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_POWER_COOLING, layout = InventoryLayout.class)
public class SitePowerCoolingView extends GenericEntityCrudView<InvSitePowerCooling, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3244792128460465487L;

	public SitePowerCoolingView(InvSitePowerCoolingService service) {
		super(QInvSitePowerCooling.invSitePowerCooling, service);
		
		StringPath versionId = QInvSitePowerCooling.invSitePowerCooling.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
 		dataProvider.setFilter(p);
	}

}
