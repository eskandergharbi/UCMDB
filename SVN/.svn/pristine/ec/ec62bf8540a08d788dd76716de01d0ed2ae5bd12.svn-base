package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOSPF;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOSPF;
import com.nettom.ace.ucmdb.domain.service.view.InvOSPFService;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OSPF, layout = InventoryLayout.class)
public class InvOSPFView extends GenericEntityCrudView<InvOSPF, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3093128773781249166L;

	public InvOSPFView(InvOSPFService invOSPFService) {
		super(QInvOSPF.invOSPF, invOSPFService);
		
		StringPath versionId = QInvOSPF.invOSPF.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

}
