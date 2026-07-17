package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvSubInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvSubInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SubInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.subinterface.InvSubInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSubInterfacePage extends NetworkElementPage<InvSubInterface, String> {

	private static final long serialVersionUID = 1L;

	private static final String SUB_INTERFACE = getTranslation("ucmdb.page.tab.sub.interface");

	public InvSubInterfacePage(InvSubInterfaceService invSubInterfaceService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSubInterfaceService, googleMapOverlay);
		reportTab = openTab(SUB_INTERFACE, InvSubInterfaceViewContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return SUB_INTERFACE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New " + SUB_INTERFACE, "EDIT " + SUB_INTERFACE, null, null,
				SubInterfaceCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
	}
}
