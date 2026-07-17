package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.service.view.InvSRanControllerService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RanRanControllerCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.SRanControllerView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.rancontroller.InvRanControllerViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rancontroller.RanControllerEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSRanControllerPage extends UcmdbAbstractPage<InvSRanController, String> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_SRAN_CONTROLLER = getTranslation("ucmdb.page.tab.edit.srancontroller");
	private static final String SRAN_Controller = "SRan Controller";

	public InvSRanControllerPage(InvSRanControllerService invSRanControllerService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSRanControllerService, googleMapOverlay);
		reportTab = openTab("SRan Controller", InvRanControllerViewContainer.class, false, null,
				UcmdbActionConst.RAN_CONTROLLER_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvSRanController selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvSRanController loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return SRAN_Controller;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(SRanControllerView.NEW_RANCONTROLLER, EDIT_SRAN_CONTROLLER, RanControllerEditContainer.class,
				RanControllerEditContainer.class, RanRanControllerCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RAN_CONTROLLER_SHOW_REPORT);
	}
}