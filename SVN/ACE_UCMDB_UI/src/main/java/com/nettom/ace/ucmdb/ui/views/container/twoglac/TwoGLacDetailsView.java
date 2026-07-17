package com.nettom.ace.ucmdb.ui.views.container.twoglac;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.TwoGLocationAreaPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(TwoGLocationAreaPage.class)
public class TwoGLacDetailsView extends AbstractTabComponent<InvLocationArea> {

	private static final long serialVersionUID = 1L;

	public TwoGLacDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvLocationAreaService());

	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvTwoGLacEditContainer.class, UcmdbActionConst.TWOG_LAC_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTwoGLacContainer.class, UcmdbActionConst.CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION);
		createTab(GSM_CELL, isEditElement, GsmCellTwoGLacContainer.class, UcmdbActionConst.TWOG_LAC_GSM_CELL);
 
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}