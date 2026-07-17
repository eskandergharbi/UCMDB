package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.site.InvSiteViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.site.SiteEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class SitePage extends UcmdbAbstractPage<InvSite, String> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_SITE = getTranslation("ucmdb.invSitePage.editSite");
	public static final String NEW_SITE = getTranslation("ucmdb.view.site.new");

	public SitePage(InvSiteService invSiteService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSiteService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvSiteViewContainer.class, false, null,
				UcmdbActionConst.SITE_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.SITES;
	}

	@Override
	protected InvSite loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSiteService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getObjectId(InvSite selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_SITE, EDIT_SITE, SiteEditContainer.class, SiteEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_SHOW_REPORT);
	}
}
