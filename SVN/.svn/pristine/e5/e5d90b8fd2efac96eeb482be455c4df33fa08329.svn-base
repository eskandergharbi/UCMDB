package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.service.view.InvMduService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MduCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mdu.InvMduEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mdu.InvMduViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMduPage extends UcmdbAbstractPage<InvMdu, String> {

	private static final long serialVersionUID = -6923858027853392682L;

	private static final String MDU = getTranslation("ucmdb.view.mdu.report");
	private static final String EDIT_MDU = getTranslation("ucmdb.page.tab.edit.mdu");

	public InvMduPage(InvMduService invMduService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMduService, googleMapOverlay);
		reportTab = openTab(MDU, InvMduViewContainer.class, false, null, UcmdbActionConst.MDU_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMdu selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMdu loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMduService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MDU;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Mdu", EDIT_MDU, InvMduEditContainer.class, InvMduEditContainer.class,
				MduCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MDU_SHOW_REPORT);
	}
}
