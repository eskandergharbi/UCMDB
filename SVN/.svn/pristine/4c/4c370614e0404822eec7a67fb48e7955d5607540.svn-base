package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.service.view.InvHlrService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.HlrView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.hlr.InvHlrEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.hlr.InvHlrViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvHlrPage extends UcmdbAbstractPage<InvHlr, String> {

	private static final long serialVersionUID = -3414996373874965628L;

	private static final String HLR = getTranslation("ucmdb.view.hlr.report");
	private static final String EDIT_HLR = getTranslation("ucmdb.page.tab.edit.hlr");

	public InvHlrPage(InvHlrService invHlrService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invHlrService, googleMapOverlay);
		reportTab = openTab(HLR, InvHlrViewContainer.class, false, null, UcmdbActionConst.HLR_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvHlr selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvHlr loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvHlrService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return HLR;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(HlrView.NEW_HLR, EDIT_HLR, InvHlrEditContainer.class, InvHlrEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HLR_SHOW_REPORT);
	}
}
