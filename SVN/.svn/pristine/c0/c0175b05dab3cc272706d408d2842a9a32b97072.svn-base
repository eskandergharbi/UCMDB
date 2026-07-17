package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCCInformation;
import com.nettom.ace.ucmdb.domain.service.view.InvCCInformationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CCInformationCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ccinformation.InvCCInformationViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvCCInformationPage extends UcmdbAbstractPage<InvCCInformation, String> {

	private static final long serialVersionUID = -1670113605432470875L;

	private static final String CC_INFORMATION = getTranslation("ucmdb.view.cc-information.report");

	public InvCCInformationPage(InvCCInformationService invCCInformationService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invCCInformationService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvCCInformationViewContainer.class, false, null,
				UcmdbActionConst.CC_INFORMATION_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvCCInformation selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvCCInformation loadSelectedElement(String objectId) {
		return UcmdbServices.getInstance().getInvCCInformationService().findByObjectIdAndVersionId(objectId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return CC_INFORMATION;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + CC_INFORMATION, "EDIT " + CC_INFORMATION, null, null,
				CCInformationCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CC_INFORMATION_SHOW_REPORT);
	}
}