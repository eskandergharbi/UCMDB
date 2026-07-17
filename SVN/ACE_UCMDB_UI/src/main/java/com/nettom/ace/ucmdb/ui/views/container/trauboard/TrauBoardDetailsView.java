package com.nettom.ace.ucmdb.ui.views.container.trauboard;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvTrauBoardPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvTrauBoardPage.class)
public class TrauBoardDetailsView extends AbstractTabComponent<InvTrauBoard> {

	private static final long serialVersionUID = 1L;

	public TrauBoardDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvTrauBoardService());
	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvTrauBoardEditContainer.class/*, UcmdbActionConst.TRAU_BOARD*/);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTrauBoardContainer.class);
		//createTab(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkTrauBoardContainer.class);
		//createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewTrauBoardContainer.class);
		//createTab(IP_DATA, isEditElement, IpConfigurationTrauBoardContainer.class);
		createTab(VLAN, isEditElement, VlanTrauBoardContainer.class);
		
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}

}
