package com.nettom.ace.ucmdb.ui.views.container.site;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.history.SiteAssetHistoryContainer;
import com.nettom.ace.ucmdb.ui.page.SitePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(SitePage.class)
public class SiteDetailsView extends AbstractTabComponent<InvSite> {

	private static final long serialVersionUID = 1L;

	private static final String SITE_COMPONENT = getTranslation("ucmdb.view.site.component");
	private static final String MISCELLANEOUS = getTranslation("ucmdb.view.miscellaneous");
	private static final String TRANSMISSION_LINK = getTranslation("ucmdb.view.siteEditComponent.transmission.link");

	private static final String SITE_ASSET_HISTORY = getTranslation("ucmdb.view.edit.site.history");

	public SiteDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvSiteService());

	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, SiteEditContainer.class, UcmdbActionConst.SITE_ELEMENT);
		createTab(MISCELLANEOUS, isEditElement, SiteMiscellaneousDetailsEditContainer.class,
				UcmdbActionConst.SITE_MISCELLANEOUS);
		createTab(TRANSMISSION_LINK, isEditElement, InvTransmissionLinkSiteViewContainer.class,
				UcmdbActionConst.SITE_CONNECTED_TRANSMISSION_LINK);
		createTab(SITE_COMPONENT, isEditElement, SiteComponentViewContainer.class, UcmdbActionConst.SITE_COMPONENT);
		createTab(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewSiteContainer.class,
				UcmdbActionConst.SITE_INVENTORY);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationSiteContainer.class,
				UcmdbActionConst.SITE_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, SiteManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_SITE);
		createTab(SITE_FAILURE_IMPACT_ANALYSIS, isEditElement, SiteFailureImpactAnalysisContainer.class,
				UcmdbActionConst.FAILURE_IMPACT_ANALYSIS_ON_SITE);
		createTab(SITE_ASSET_HISTORY, isEditElement, SiteAssetHistoryContainer.class,
				UcmdbActionConst.SITE_ASSET_HISTORY);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
