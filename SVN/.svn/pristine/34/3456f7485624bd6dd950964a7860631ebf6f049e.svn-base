package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.service.view.InvMssService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MssCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.MssView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mss.InvMssEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mss.InvMssViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMssPage extends UcmdbAbstractPage<InvMss, String> {

	private static final long serialVersionUID = 2975116560857177155L;

	private static final String MSS = getTranslation("ucmdb.view.mss.report");
	private static final String EDIT_MSS = getTranslation("ucmdb.page.tab.edit.mss");

	public InvMssPage(InvMssService invMssService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMssService, googleMapOverlay);
		reportTab = openTab(MSS, InvMssViewContainer.class, false, null, UcmdbActionConst.MSS_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMss selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMss loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMssService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MSS;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(MssView.NEW_MSS, EDIT_MSS, InvMssEditContainer.class, InvMssEditContainer.class,MssCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MSS_SHOW_REPORT);
	}
}
