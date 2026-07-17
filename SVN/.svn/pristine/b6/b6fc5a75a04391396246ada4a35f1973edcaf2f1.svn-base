package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.service.view.InvDxxService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.DxxCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.dxx.InvDxxEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.dxx.InvDxxViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvDxxPage extends UcmdbAbstractPage<InvDxx, String> {

	private static final long serialVersionUID = -6420500187699882123L;

	private static final String DXX = getTranslation("ucmdb.view.dxx.report");
	private static final String EDIT_DXX = getTranslation("ucmdb.page.tab.edit.dxx");

	public InvDxxPage(InvDxxService invDxxService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invDxxService, googleMapOverlay);
		reportTab = openTab(DXX, InvDxxViewContainer.class, false, null, UcmdbActionConst.DXX_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvDxx selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvDxx loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvDxxService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return DXX;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Dxx", EDIT_DXX, InvDxxEditContainer.class, InvDxxEditContainer.class, DxxCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DXX_SHOW_REPORT);
	}
}
