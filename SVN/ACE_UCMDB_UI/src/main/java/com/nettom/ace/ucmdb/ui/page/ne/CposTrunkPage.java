package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CPOSTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CPOSTrunkCsvImportContainer;
import com.nettom.ace.ucmdb.ui.page.VirtualInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.cpostrunk.CposTrunkViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VirtualInterfacePage.class)
public class CposTrunkPage extends UcmdbAbstractPage<LogicalInterface, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public CposTrunkPage(LogicalInterfaceService logicalInterfaceService, GMapOverlay googleMapOverlay) {
		super(logicalInterfaceService, googleMapOverlay);
		reportTab = openTab("Cpos Trunk", CposTrunkViewContainer.class, false, null, UcmdbActionConst.CPOS_TRUNK_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(LogicalInterface selectedElement) {
		return null;
	}

	@Override
	protected CPOSTrunkInterface loadSelectedElement(String editedelementId) {
		return (CPOSTrunkInterface) UcmdbServices.getInstance().getLogicalInterfaceService().findByIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "Cpos Trunks";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Cpos Trunk", "Edit  ", null, null, CPOSTrunkCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CPOS_TRUNK_SHOW_REPORT);
	}


}



