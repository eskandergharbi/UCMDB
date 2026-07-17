package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSiteComponent;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSiteComponent;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteComponentService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SiteComponentCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;

public class SiteComponentView extends GenericEntityCrudView<InvSiteComponent, String> {

	private static final long serialVersionUID = -8180751899095216464L;

	protected static final String DELETED_DATE = getTranslation("ucmdb.view.nodeb.deleted.date.report");
	protected static final String ON_AIR_DATE = getTranslation("ucmdb.view.nodeb.on-air.date.report");
	protected static final String SITE_ID = getTranslation("ucmdb.siteComponentView.siteId");
	protected static final String SITE_NAME = getTranslation("ucmdb.siteComponentView.site.name");

	private Boolean fullRepport;

	public SiteComponentView(InvSiteComponentService service, boolean fullRepport, String siteObjectId) {
		super(QInvSiteComponent.invSiteComponent, service);
		this.fullRepport = fullRepport;
		StringPath versionId = QInvSiteComponent.invSiteComponent.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteObjectId,
				getSelectedVersionId());
		BooleanExpression siteFiter = QInvSiteComponent.invSiteComponent.siteId.eq(site.getId());
		dataProvider.setFilter(siteFiter.and(p));
		dataProvider.refreshAll();

		setDataProvider(dataProvider);
	}

	@Override
	protected void addButtons() {
		addImportCsvButton(SiteComponentCsvImportContainer.class);
		super.addButtons();
	}
	public SiteComponentView(InvSiteComponentService service, boolean fullRepport) {
		super(QInvSiteComponent.invSiteComponent, service);
		this.fullRepport = fullRepport;
		StringPath versionId = QInvSiteComponent.invSiteComponent.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
	}

	public SiteComponentView(InvSiteComponentService service) {
		this(service, true);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_COMPONENT_REPORT);
	}
}
