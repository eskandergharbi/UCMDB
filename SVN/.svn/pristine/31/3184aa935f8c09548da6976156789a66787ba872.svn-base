package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPowerBudgeting;
import com.nettom.ace.ucmdb.domain.service.InvPowerBudgetingService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvPowerBudgetingPage extends UcmdbAbstractPage<InvPowerBudgeting, String> {

	private static final long serialVersionUID = 1L;

	public InvPowerBudgetingPage(InvPowerBudgetingService invPowerBudgetingService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invPowerBudgetingService, googleMapOverlay);
		reportTab = openTab("Power Budgeting", InvIduViewContainer.class, false, null,
				UcmdbActionConst.POWER_BUDGETING_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvPowerBudgeting selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvPowerBudgeting loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvPowerBudgetingService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "Power Budgeting";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.POWER_BUDGETING_SHOW_REPORT);
	}
}