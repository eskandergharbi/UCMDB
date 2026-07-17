package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.RingInterface;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RingInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.page.VirtualInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ring.RingInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VirtualInterfacePage.class)
public class RingInterfacePage  extends UcmdbAbstractPage<LogicalInterface, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public RingInterfacePage(LogicalInterfaceService logicalInterfaceService, GMapOverlay googleMapOverlay) {
		super(logicalInterfaceService, googleMapOverlay);
		reportTab = openTab("Ring Interface", RingInterfaceViewContainer.class, false, null, UcmdbActionConst.RING_INTERFACE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(LogicalInterface selectedElement) {
		return null;
	}

	@Override
	protected RingInterface loadSelectedElement(String editedelementId) {
		return (RingInterface) UcmdbServices.getInstance().getLogicalInterfaceService().findByIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "Ring Interfaces";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Ring Interface", "Edit  ", null, null, RingInterfaceCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RING_INTERFACE_SHOW_REPORT);
	}


}




