package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.service.HsrpRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.HsrpCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.hsrp.HsrpViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class HsrpPage extends UcmdbAbstractPage<HsrpRecord, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public HsrpPage(HsrpRecordService hsrpService, GMapOverlay googleMapOverlay) {
		super(hsrpService, googleMapOverlay);
		reportTab = openTab("Hsrp", HsrpViewContainer.class, false, null, UcmdbActionConst.HSRP_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(HsrpRecord selectedElement) {
		return selectedElement.getId();
	}

	@Override
	protected HsrpRecord loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getHsrpRecordService().findByVersionIdAndNepInterfaceId(getSelectedVersionId(),
				editedelementId).get(0);
	}

	@Override
	protected String getReportTabTitle() {
		return "HsrpRecords";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Hsrp Record", "Edit  ", null, null, HsrpCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HSRP_SHOW_REPORT);
	}
}