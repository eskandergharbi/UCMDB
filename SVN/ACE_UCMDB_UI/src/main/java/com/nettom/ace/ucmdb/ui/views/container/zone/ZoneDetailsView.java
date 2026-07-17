package com.nettom.ace.ucmdb.ui.views.container.zone;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ZonePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(ZonePage.class)
public class ZoneDetailsView extends AbstractTabComponent<InvZone> {

	private static final long serialVersionUID = 1L;

	public ZoneDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvZoneService());
		
	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvZoneEditContainer.class, UcmdbActionConst.ZONE_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION,isEditElement,InvAdditionalInformationZoneContainer.class, UcmdbActionConst.ZONE_CUSTOMIZABLE_CONFIGURATION);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
		
	}
 
}
