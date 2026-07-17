package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvENodeBService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ENodeBCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.enodeb.InvENodeBEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.enodeb.InvENodeBViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvENodeBPage extends UcmdbAbstractPage<InvENodeB, String> {

	private static final long serialVersionUID = 1L;

	public InvENodeBPage(InvENodeBService invENodeBService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invENodeBService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvENodeBViewContainer.class, false, null,
				UcmdbActionConst.ENODEB_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return "eNodeBs";
	}

	@Override
	protected InvENodeB loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvENodeBService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getObjectId(InvENodeB selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New eNodeB", "Edit ", InvENodeBEditContainer.class, InvENodeBEditContainer.class,ENodeBCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ENODEB_SHOW_REPORT);
	}
}