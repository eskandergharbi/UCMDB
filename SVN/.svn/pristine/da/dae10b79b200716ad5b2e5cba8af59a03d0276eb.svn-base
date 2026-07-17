package com.nettom.ace.ucmdb.ui.views.container.twograc;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.TwoGRoutingAreaPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(TwoGRoutingAreaPage.class)
public class TwoGRacDetailsView extends AbstractTabComponent<InvRoutingArea> {

	private static final long serialVersionUID = 1L;

	public TwoGRacDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvRoutingAreaService());

	}

	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, InvTwoGRacEditContainer.class, UcmdbActionConst.TWOG_RAC_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTwoGRacContainer.class,
				UcmdbActionConst.TWOG_RAC_CUSTOMIZABLE_CONFIGURATION);
		createTab(GSM_CELL, isEditElement, GsmCellTwoGRacContainer.class, UcmdbActionConst.TWOG_RAC_GSM_CELL);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}
