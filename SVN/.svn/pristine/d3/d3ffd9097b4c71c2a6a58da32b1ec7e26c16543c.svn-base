package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.service.view.InvEthernetSwitchService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.EthernetSwitchCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ethernetswitch.InvEthernetSwitchEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.ethernetswitch.InvEthernetSwitchViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvEthernetSwitchPage extends UcmdbAbstractPage<InvEthernetSwitch, String> {

	private static final long serialVersionUID = -8415765176209729013L;

	private static final String ETHERNET_SWITCH = getTranslation("ucmdb.page.tab.ethernet.switch");
	private static final String EDIT_ETHERNET_SWITCH = getTranslation("ucmdb.page.tab.edit.ethernet.switch");

	public InvEthernetSwitchPage(InvEthernetSwitchService invEthernetSwitchService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invEthernetSwitchService, googleMapOverlay);
		reportTab = openTab(ETHERNET_SWITCH, InvEthernetSwitchViewContainer.class, false, null,
				UcmdbActionConst.ETHERNET_SWITCH_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvEthernetSwitch selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvEthernetSwitch loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvEthernetSwitchService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ETHERNET_SWITCH;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Ethernet Switch", EDIT_ETHERNET_SWITCH, InvEthernetSwitchEditContainer.class,
				InvEthernetSwitchEditContainer.class, EthernetSwitchCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ETHERNET_SWITCH_SHOW_REPORT);
	}
}
