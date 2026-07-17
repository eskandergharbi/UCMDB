package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.view.InvRouterService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RouterLogicalConfigCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvRouterLogicalConfigurationPage extends UcmdbAbstractPage<InvRouter, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6374629992665126073L;
	
	private static final String LOGICAL_CONFIGURATION = getTranslation("ucmdb.view.logical-configuration");
	private static final String EDIT_ROUTER = getTranslation("ucmdb.page.tab.edit");

	public InvRouterLogicalConfigurationPage(InvRouterService invRouterService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invRouterService, googleMapOverlay);
		openTab(getReportTabTitle(), InvRouterViewContainer.class, false, null, UcmdbActionConst.ROUTER_SHOW_REPORT);
	}

	@Override
	protected InvRouter loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRouterService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return LOGICAL_CONFIGURATION;
	}

	@Override
	protected String getObjectId(InvRouter selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Router", EDIT_ROUTER, InvRouterEditContainer.class, InvRouterEditContainer.class,
				RouterLogicalConfigCsvImportContainer.class
				, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_SHOW_REPORT);
	}

}
