package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.service.view.InvMduService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MduLogicalConfigCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.mdu.InvMduEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.mdu.InvMduViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMduLogicalConfigurationPage extends UcmdbAbstractPage<InvMdu, String>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7869326523286930902L;
	private static final String LOGICAL_CONFIGURATION = getTranslation("ucmdb.view.logical-configuration");
	private static final String EDIT_MDU = getTranslation("ucmdb.page.tab.edit.mdu");
	
	public InvMduLogicalConfigurationPage(InvMduService invMduService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMduService, googleMapOverlay);
		reportTab = openTab(LOGICAL_CONFIGURATION, InvMduViewContainer.class, false, null, UcmdbActionConst.MDU_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMdu selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMdu loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMduService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return LOGICAL_CONFIGURATION;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Mdu", EDIT_MDU, InvMduEditContainer.class, InvMduEditContainer.class,
				MduLogicalConfigCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MDU_SHOW_REPORT);
	}

}
