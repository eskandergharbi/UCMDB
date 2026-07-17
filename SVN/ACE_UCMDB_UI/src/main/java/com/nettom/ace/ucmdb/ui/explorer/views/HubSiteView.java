package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHubSite;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHubSite;
import com.nettom.ace.ucmdb.domain.service.view.InvHubSiteService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.HUB_SITE, layout = InventoryLayout.class)
public class HubSiteView extends GenericEntityCrudView<InvHubSite, String>{

	private static final long serialVersionUID = 8911906577561361455L;

	protected static final String INSERT_DATE=getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE=getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String ON_AIR_DATE=getTranslation("ucmdb.view.nodeb.on-air.date.report");
	protected static final String PROVISIONED_DATE=getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	
	public HubSiteView(InvHubSiteService service) {
		super(QInvHubSite.invHubSite, service);
		
		StringPath versionId = QInvHubSite.invHubSite.versionId;
		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

	}
	
	@Override
	protected void setupGrid() {
		super.setupGrid();
		
		addLocaleDateColumn(InvHubSite::getInsertdate,"insertdate", INSERT_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvHubSite.invHubSite.insertdate);
		addLocaleDateColumn(InvHubSite::getChangedate,"changedate", CHANGE_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvHubSite.invHubSite.changedate);
		addLocaleDateColumn(InvHubSite::getProvisionedDate,"provisionedDate", PROVISIONED_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvHubSite.invHubSite.provisionedDate);
		addLocaleDateColumn(InvHubSite::getOnAirDate,"onAirDate", ON_AIR_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvHubSite.invHubSite.onAirDate);
	}


}
