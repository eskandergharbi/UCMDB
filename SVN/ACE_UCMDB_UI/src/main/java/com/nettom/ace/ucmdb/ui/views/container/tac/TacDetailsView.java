package com.nettom.ace.ucmdb.ui.views.container.tac;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvTrackingAreaPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvTrackingAreaPage.class)
public class TacDetailsView extends AbstractTabComponent<InvTrackingArea> {

	private static final long serialVersionUID = 1L;

	public TacDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvTrackingAreaService());

	}

	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvTrackingAreaEditContainer.class, UcmdbActionConst.TRACKING_AREA_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTrackingAreaContainer.class,
				UcmdbActionConst.TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION);
//		createTab(GSM_CELL, isEditElement, GsmCellTwoGLacContainer.class);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}