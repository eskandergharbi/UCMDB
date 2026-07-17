package com.nettom.ace.ucmdb.ui.explorer.views;

import com.mobinets.nep.vaadin.custom.ui.filters.operation.querydsl.QuerydslFilters;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvPhysicalConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvPhysicalConfiguration;
import com.nettom.ace.ucmdb.domain.service.view.InvPhysicalConfigurationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.PhysicalConfigurationCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PHYSICAL_CONFIGURATION, layout = InventoryLayout.class)
public class PhysicalConfigurationView extends GenericEntityCrudView<InvPhysicalConfiguration, String> {

	private static final long serialVersionUID = 7116142027618068688L;

	private String exportPermission;

	public PhysicalConfigurationView(InvPhysicalConfigurationService service, PossibleNodeType possibleNodeType,
			String elementObjectId) {
		super(QInvPhysicalConfiguration.invPhysicalConfiguration, service);

		StringPath versionId = QInvPhysicalConfiguration.invPhysicalConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		BooleanExpression p = versionId.eq(selectedVersion.getIdVersion());
		NepObject element = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType,
				elementObjectId, getSelectedVersionId());
		String elementId = "";
		if (element != null)
			elementId = element.getId();

		Predicate predicate = QInvPhysicalConfiguration.invPhysicalConfiguration.nodeId.eq(elementId);
		if (PossibleNodeType.Site.equals(possibleNodeType))
			predicate = QInvPhysicalConfiguration.invPhysicalConfiguration.siteId.eq(elementObjectId);

		setFilter(p.and(predicate));

		exportPermission = UcmdbActionConst.getInventoryPermission(possibleNodeType).get("export");
		exportItem(exportPermission);
	}

	public PhysicalConfigurationView() {
		super(QInvPhysicalConfiguration.invPhysicalConfiguration,
				UcmdbServiceProvider.getInstance().getInvPhysicalConfigurationService());

		StringPath versionId = QInvPhysicalConfiguration.invPhysicalConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		BooleanExpression p = versionId.eq(selectedVersion.getIdVersion());

		setFilter(p);

	}

	public PhysicalConfigurationView(InvPhysicalConfigurationService service, Predicate... predicates) {
		super(QInvPhysicalConfiguration.invPhysicalConfiguration, service);

		StringPath versionId = QInvPhysicalConfiguration.invPhysicalConfiguration.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		for (Predicate predicate : predicates) {
			dataProvider.setFilter(predicate);
		}

		dataProvider.refreshAll();
		setDataProvider(dataProvider);
	}

	@Override
	public QuerydslFilters getFilters() {
		return filters;
	}

	@Override
	public void setFilter(Predicate p) {
		dataProvider.setFilter(p);
		dataProvider.refreshAll();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.INVENTORY_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(PhysicalConfigurationCsvImportContainer.class);
		super.addButtons();
	}
}
