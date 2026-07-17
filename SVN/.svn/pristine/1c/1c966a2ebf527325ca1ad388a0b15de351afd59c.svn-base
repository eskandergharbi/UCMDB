package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvISIS;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvISIS;
import com.nettom.ace.ucmdb.domain.service.view.InvISISService;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ISIS_REPORT)
public class ISISView extends GenericEntityCrudView<InvISIS, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6125863221638274443L;
	public ISISView() {
		super(QInvISIS.invISIS,
				UcmdbServiceProvider.getInstance().getInvISISService());
		
	}
	public ISISView(InvISISService invISISService) {
		super(QInvISIS.invISIS, invISISService);
	}
	
	public ISISView(InvISISService invISISService,String nodeId) {
		super(QInvISIS.invISIS, invISISService);
		
		StringPath versionId = QInvISIS.invISIS.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvISIS.invISIS.objectId.eq(nodeId).and(p);
		setFilter(filter);
	}

}
