package com.nettom.ace.ucmdb.ui.views.container.focable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(FoCablePage.class)
public class FoCableDetailsView extends AbstractTabComponent<InvFOCable>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3967516182388865571L;
	private static final String FO_CABLE_ASSET_HISTORY = getTranslation("ucmdb.view.fo.cable.asset.history");
	
	public FoCableDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvFoCableService());
	}
	
	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, FoCableEditContainer.class);
		createTab(FO_CABLE_ASSET_HISTORY, isEditElement, FoCableAssetHistoryContainer.class,
				UcmdbActionConst.FO_CABLE_ASSET_HISTORY);
		
		tabs.setWidthFull();
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
	

}
