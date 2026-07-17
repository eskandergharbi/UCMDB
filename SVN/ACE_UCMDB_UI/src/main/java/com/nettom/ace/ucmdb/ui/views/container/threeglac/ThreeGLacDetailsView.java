package com.nettom.ace.ucmdb.ui.views.container.threeglac;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ThreeGLocationAreaPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.threegsac.InvThreeGSacViewContainer;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(ThreeGLocationAreaPage.class)
public class ThreeGLacDetailsView extends AbstractTabComponent<InvLocationArea> {

	private static final long serialVersionUID = 1L;

	public ThreeGLacDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvLocationAreaService());

	}

	protected void createTabs() {
		super.createTabs();
		createTab(ELEMENT, InvThreeGLacEditContainer.class, UcmdbActionConst.THREEG_LAC_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationThreeGLacContainer.class, UcmdbActionConst.THREEG_LAC_CUSTOMIZABLE_CONFIGURATION);
		createTab(THREE_G_CELL, isEditElement, ThreeGCellLocationAreaContainer.class, UcmdbActionConst.THREEG_LAC_THREEG_CELL);
		createTab(SAC, isEditElement, InvThreeGSacViewContainer.class, UcmdbActionConst.THREEG_LAC_SAC);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}