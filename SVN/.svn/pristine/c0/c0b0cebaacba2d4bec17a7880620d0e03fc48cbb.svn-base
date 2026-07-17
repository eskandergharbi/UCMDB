package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.MpGroupInterface;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MpGroupCsvImportContainer;
import com.nettom.ace.ucmdb.ui.page.VirtualInterfacePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mpgroup.MpGroupViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(VirtualInterfacePage.class)
public class MpGroupPage extends UcmdbAbstractPage<LogicalInterface, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public MpGroupPage(LogicalInterfaceService logicalInterfaceService, GMapOverlay googleMapOverlay) {
		super(logicalInterfaceService, googleMapOverlay);
		reportTab = openTab("Mp Group", MpGroupViewContainer.class, false, null, UcmdbActionConst.MPGROUP_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(LogicalInterface selectedElement) {
		return null;
	}

	@Override
	protected MpGroupInterface loadSelectedElement(String editedelementId) {
		return (MpGroupInterface) UcmdbServices.getInstance().getLogicalInterfaceService().findByIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return "MpGroups";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New MpGroup", "Edit  ", null, null, MpGroupCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MPGROUP_SHOW_REPORT);
	}


}


