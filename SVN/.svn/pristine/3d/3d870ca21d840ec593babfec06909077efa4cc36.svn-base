package com.nettom.ace.ucmdb.ui.views.container.hqce;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.staticelement.HqCeRelationPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(HqCeRelationPage.class)
public class HqCeDetailsView extends AbstractTabComponent<InvHqCeRelation> {
	private static final long serialVersionUID = 1L;

	public HqCeDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvHqCeRelationService());

	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab("HQ CE relation", HqCeEditContainer.class, UcmdbActionConst.HQ_CE_RELATION_SHOW_REPORT);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}