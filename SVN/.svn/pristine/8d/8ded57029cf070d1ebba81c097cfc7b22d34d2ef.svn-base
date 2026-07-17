package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.EthernetTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.EthernetTrunkCsvImportContainer;
import com.nettom.ace.ucmdb.ui.page.VirtualInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ethernettrunk.EthernetTrunkViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VirtualInterfacePage.class)
public class EthernetTrunkPage extends UcmdbAbstractPage<LogicalInterface, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public EthernetTrunkPage(LogicalInterfaceService logicalInterfaceService, GMapOverlay googleMapOverlay) {
		super(logicalInterfaceService, googleMapOverlay);
		reportTab = openTab("Ethernet Trunk", EthernetTrunkViewContainer.class, false, null, UcmdbActionConst.ETHERNET_TRUNK_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(LogicalInterface selectedElement) {
		return null;
	}

	@Override
	protected EthernetTrunkInterface loadSelectedElement(String editedelementId) {
		return (EthernetTrunkInterface) UcmdbServices.getInstance().getLogicalInterfaceService().findByIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "EthernetTrunks";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Ethernet Trunk", "Edit  ", null, null, EthernetTrunkCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ETHERNET_TRUNK_SHOW_REPORT);
	}


}
