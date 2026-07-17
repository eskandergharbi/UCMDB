package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.service.view.InvMgwService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MgwCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.MgwView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mgw.InvMgwEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mgw.InvMgwViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMgwPage extends UcmdbAbstractPage<InvMgw, String> {

	private static final long serialVersionUID = -2585019160546998392L;

	private static final String MGW = getTranslation("ucmdb.view.mgw.report");
	private static final String EDIT_MGW = getTranslation("ucmdb.page.tab.edit.mgw");

	public InvMgwPage(InvMgwService invMgwService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMgwService, googleMapOverlay);
		reportTab = openTab(MGW, InvMgwViewContainer.class, false, null, UcmdbActionConst.MGW_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMgw selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMgw loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMgwService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MGW;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(MgwView.NEW_MGW, EDIT_MGW, InvMgwEditContainer.class, InvMgwEditContainer.class,MgwCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MGW_SHOW_REPORT);
	}
}
