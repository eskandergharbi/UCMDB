package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvGNodeBService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.GNodeBCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.gnodeb.InvGNodeBEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.gnodeb.InvGNodeBViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvGNodeBPage extends UcmdbAbstractPage<InvGNodeB, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public InvGNodeBPage(InvGNodeBService invGNodeBService, GMapOverlay googleMapOverlay) {
		super(invGNodeBService, googleMapOverlay);
		reportTab = openTab("GNodeB", InvGNodeBViewContainer.class, false, null, UcmdbActionConst.GNODEB_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvGNodeB selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvGNodeB loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvGNodeBService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "GNodeBs";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New GNodeb", "Edit  ", InvGNodeBEditContainer.class, InvGNodeBEditContainer.class, GNodeBCsvImportContainer.class,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GNODEB_SHOW_REPORT);
	}
}
