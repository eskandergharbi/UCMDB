package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeBService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.NodeBCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.InvNodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.NodeBEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvNodeBPage extends UcmdbAbstractPage<InvNodeB, String> {

	private static final long serialVersionUID = 1L;

	public InvNodeBPage(InvNodeBService invEntityService, GMapOverlay googleMapOverlay) {
		super(invEntityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvNodeBViewContainer.class, false, null,
				UcmdbActionConst.NODEB_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return "NodeBs";
	}

	@Override
	protected InvNodeB loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvNodeBService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getObjectId(InvNodeB selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New NodeB", "Edit ", NodeBEditContainer.class, NodeBEditContainer.class,NodeBCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NODEB_SHOW_REPORT);
	}
}
