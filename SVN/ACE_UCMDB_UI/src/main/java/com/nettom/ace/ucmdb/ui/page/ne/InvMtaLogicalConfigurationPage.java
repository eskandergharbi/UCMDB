package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.service.view.InvMultiTechnologyAccessService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MtaLogicalConfigCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mta.InvMtaEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mta.InvMtaViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMtaLogicalConfigurationPage extends UcmdbAbstractPage<InvMultiTechnologyAccess, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8569021504381277407L;
	
	private static final String LOGICAL_CONFIGURATION = getTranslation("ucmdb.view.logical-configuration");
	private static final String EDIT_MULTI_TECHNOLOGY_ACCESS = getTranslation("ucmdb.page.tab.edit");

	public InvMtaLogicalConfigurationPage(InvMultiTechnologyAccessService invMultiTechnologyAccessService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMultiTechnologyAccessService, googleMapOverlay);
		reportTab = openTab(LOGICAL_CONFIGURATION, InvMtaViewContainer.class, false, null,
				UcmdbActionConst.MTA_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMultiTechnologyAccess selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMultiTechnologyAccess loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMultiTechnologyAccessService()
				.findByObjectIdAndVersionId(editedelementId, getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return LOGICAL_CONFIGURATION;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New MTA", EDIT_MULTI_TECHNOLOGY_ACCESS, InvMtaEditContainer.class,
				InvMtaEditContainer.class, MtaLogicalConfigCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MTA_SHOW_REPORT);
	}

}
