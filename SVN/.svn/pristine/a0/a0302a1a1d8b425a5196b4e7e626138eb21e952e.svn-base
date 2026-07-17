package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMasks;
import com.nettom.ace.ucmdb.domain.service.view.InvMasksService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mask.InvMasksEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mask.InvMasksViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMasksPage extends UcmdbAbstractPage<InvMasks, String> {

	private static final long serialVersionUID = 6668194178916474686L;

	private static final String MASK = getTranslation("ucmdb.view.masks.report");

	public InvMasksPage(InvMasksService invMasksService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMasksService, googleMapOverlay);
		reportTab = openTab(MASK, InvMasksViewContainer.class, false, null, UcmdbActionConst.MASK_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMasks selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMasks loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMasksService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return MASK;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Masks ", "Edit", InvMasksEditContainer.class, InvMasksEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MASK_SHOW_REPORT);
	}
}