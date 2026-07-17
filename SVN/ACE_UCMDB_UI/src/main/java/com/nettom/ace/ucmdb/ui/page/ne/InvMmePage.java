package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.service.view.InvMmeService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.BtsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.MmeView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mme.InvMmeEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mme.InvMmeViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMmePage extends UcmdbAbstractPage<InvMme, String> {

	private static final long serialVersionUID = -7540119641891656374L;

	private static final String MME = getTranslation("ucmdb.view.mme.report");
	private static final String EDIT_MME = getTranslation("ucmdb.page.tab.edit.mme");

	public InvMmePage(InvMmeService invMmeService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMmeService, googleMapOverlay);
		reportTab = openTab(MME, InvMmeViewContainer.class, false, null, UcmdbActionConst.MME_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMme selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMme loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMmeService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MME;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(MmeView.NEW_MME, EDIT_MME, InvMmeEditContainer.class, InvMmeEditContainer.class,BtsCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MME_SHOW_REPORT);
	}
}
