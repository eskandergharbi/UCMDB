package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.GlobalMpGroupInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.GlobalMpGroupCsvImportContainer;
import com.nettom.ace.ucmdb.ui.page.VirtualInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.globalmpgroup.GlobalMpGroupViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VirtualInterfacePage.class)
public class GlobalMpGroupPage  extends UcmdbAbstractPage<LogicalInterface, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public GlobalMpGroupPage(LogicalInterfaceService logicalInterfaceService, GMapOverlay googleMapOverlay) {
		super(logicalInterfaceService, googleMapOverlay);
		reportTab = openTab("Global Mp Group", GlobalMpGroupViewContainer.class, false, null, UcmdbActionConst.GLOBAL_MPGROUP_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(LogicalInterface selectedElement) {
		return null;
	}

	@Override
	protected GlobalMpGroupInterface loadSelectedElement(String editedelementId) {
		return (GlobalMpGroupInterface) UcmdbServices.getInstance().getLogicalInterfaceService().findByIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "Global MpGroups";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Global  MpGroup", "Edit  ", null, null, GlobalMpGroupCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GLOBAL_MPGROUP_SHOW_REPORT);
	}


}


