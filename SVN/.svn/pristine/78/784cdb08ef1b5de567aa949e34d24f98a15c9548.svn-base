package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.service.view.InvAtmSwitchService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.AtmSwitchCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.AtmSwitchView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.atmswitches.InvAtmSwitchEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.atmswitches.InvAtmSwitchViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvAtmSwitchPage extends UcmdbAbstractPage<InvAtmSwitch, String> {

	private static final long serialVersionUID = 3700693495297197040L;

	private static final String ATM_SWITCH = getTranslation("ucmdb.view.atm-switch.report");
	private static final String EDIT_ATM_SWITCH = getTranslation("ucmdb.page.tab.edit.atm-switch");

	public InvAtmSwitchPage(InvAtmSwitchService invAtmSwitchService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invAtmSwitchService, googleMapOverlay);
		reportTab = openTab(ATM_SWITCH, InvAtmSwitchViewContainer.class, false, null,
				UcmdbActionConst.ATM_SWITCH_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvAtmSwitch selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvAtmSwitch loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvAtmSwitchService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ATM_SWITCH;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(AtmSwitchView.NEW_ATM_SWITCH, EDIT_ATM_SWITCH, InvAtmSwitchEditContainer.class,
				InvAtmSwitchEditContainer.class, AtmSwitchCsvImportContainer.class ,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ATM_SWITCH_SHOW_REPORT);
	}
}
