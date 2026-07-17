package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VlanInterface;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ImportCsvContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.L2VlanInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.L3VlanInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.VirtualInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.vlan.VIVlanInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VirtualInterfacePage.class)
public class VlanInterfacePage extends UcmdbAbstractPage<LogicalInterface, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public VlanInterfacePage(LogicalInterfaceService logicalInterfaceService, GMapOverlay googleMapOverlay) {
		super(logicalInterfaceService, googleMapOverlay);
		reportTab = openTab(" Vlan Interface",VIVlanInterfaceViewContainer.class, false, null, UcmdbActionConst.VLAN_INTERFACE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(LogicalInterface selectedElement) {
		return null;
	}

	@Override
	protected VlanInterface loadSelectedElement(String editedelementId) {
		return (VlanInterface) UcmdbServices.getInstance().getLogicalInterfaceService().findByIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "Vlan Interfaces";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New  Vlan Interface", "Edit  ", null, L2VlanInterfaceCsvImportContainer.class,L3VlanInterfaceCsvImportContainer.class,event);
		 }

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VLAN_INTERFACE_SHOW_REPORT);
	}
	protected void buidTabBeforeEnter(String newElementTabTitle, String editElementTabTitle, Class newContainer,
			Class editContainer, Class<? extends ImportCsvContainer<?>> importContainer, BeforeEnterEvent event) {

		if (event.getLocation().getSegments().get(event.getLocation().getSegments().size() - 1)
				.equals(AppRouteConstant.L2_CSV_IMPORT) ||
				event.getLocation().getSegments().get(event.getLocation().getSegments().size() - 1)
				.equals(AppRouteConstant.L3_CSV_IMPORT)) {
			if(importCsvTab==null || !mapTabToLink.containsKey(tabs.indexOf(importCsvTab))) {
				importCsvTab = openTab("Import Csv", importContainer, true);
			} 
			tabs.setSelectedTab(importCsvTab);
			 
			 
		} else
			buidTabBeforeEnter(newElementTabTitle, editElementTabTitle, newContainer, editContainer, event);
	}

}

