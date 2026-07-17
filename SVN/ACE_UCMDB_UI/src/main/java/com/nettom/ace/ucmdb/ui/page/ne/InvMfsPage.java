package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.domain.service.view.InvMfsService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MfsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mfs.InvMfsEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mfs.InvMfsViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMfsPage extends UcmdbAbstractPage<InvMfs, String> {

	private static final long serialVersionUID = 6668194178916474686L;

	private static final String MFS = getTranslation("ucmdb.view.mfs.report");

	public InvMfsPage(InvMfsService invMfsService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMfsService, googleMapOverlay);
		reportTab = openTab(MFS, InvMfsViewContainer.class, false, null, UcmdbActionConst.MFS_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMfs selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMfs loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMfsService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MFS;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Mfs ", "Edit Mfs : ", InvMfsEditContainer.class, InvMfsEditContainer.class,MfsCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MFS_SHOW_REPORT);
	}
}
