package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.domain.service.view.InvIpclkService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ipclocks.InvIpclkEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.ipclocks.InvIpclkViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvIpclkPage extends UcmdbAbstractPage<InvIpclk, String> {

	private static final long serialVersionUID = -5837979380654128645L;

	private static final String IP_CLK = getTranslation("ucmdb.view.ip-clocks.report");
	private static final String EDIT_IP_CLK = getTranslation("ucmdb.page.tab.edit.ip-clocks");

	public InvIpclkPage(InvIpclkService invIpclkService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invIpclkService, googleMapOverlay);
		reportTab = openTab(IP_CLK, InvIpclkViewContainer.class, false, null, UcmdbActionConst.IPCLK_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvIpclk selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvIpclk loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvIpclkService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return IP_CLK;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New IP Clk", EDIT_IP_CLK, InvIpclkEditContainer.class, InvIpclkEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IPCLK_SHOW_REPORT);
	}
}
