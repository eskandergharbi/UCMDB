package com.nettom.ace.ucmdb.ui.views.container.repeater;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.InvRepeaterPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InvRepeaterPage.class)
public class RepeaterDetailsView extends AbstractTabComponent<InvRepeater> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5013807205337751043L;

	public RepeaterDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvRepeaterService());

	}

	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, RepeaterEditContainer.class, UcmdbActionConst.REPEATER_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationRepeaterContainer.class,
				UcmdbActionConst.REPEATER_CUSTOMIZABLE_CONFIGURATION);

		tabs.setWidthFull();
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}

}
