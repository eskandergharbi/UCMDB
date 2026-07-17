package com.nettom.ace.ucmdb.ui.views.container.threegrac;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ThreeGRoutingAreaPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.threegura.InvThreeGUraViewContainer;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(ThreeGRoutingAreaPage.class)
public class ThreeGRacDetailsView extends AbstractTabComponent<InvRoutingArea> {

	private static final long serialVersionUID = 1L;

	public ThreeGRacDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvRoutingAreaService());

	}

	protected void createTabs() {
		super.createTabs();
		createTab(ELEMENT, InvThreeGRacEditContainer.class, UcmdbActionConst.THREEG_RAC_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationThreeGRacContainer.class, UcmdbActionConst.THREEG_RAC_CUSTOMIZABLE_CONFIGURATION);
		createTab(THREE_G_CELL, isEditElement, ThreeGCellRacContainer.class, UcmdbActionConst.THREEG_RAC_THREEG_CELL);
		createTab(URA, isEditElement, InvThreeGUraViewContainer.class, UcmdbActionConst.THREEG_RAC_URA);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}
