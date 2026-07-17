package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCapacityPlanningInfo;
import com.nettom.ace.ucmdb.domain.service.view.InvCapacityPlanningInfoService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.capacityplanninginfo.CapacityPlanningInfoViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class CapacityPlanningInfoPage extends UcmdbAbstractPage<InvCapacityPlanningInfo, String> {

	private static final long serialVersionUID = 1L;

	private static final String CAPACITY_PLANNING_INFO = getTranslation("ucmdb.view.capacity.planning.info");

	public CapacityPlanningInfoPage(InvCapacityPlanningInfoService invCapacityPlanningInfoService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invCapacityPlanningInfoService, googleMapOverlay);
		reportTab = openTab(CAPACITY_PLANNING_INFO, CapacityPlanningInfoViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return CAPACITY_PLANNING_INFO;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CAPACITY_PLANNING_INFO_SHOW_REPORT);
	}
}