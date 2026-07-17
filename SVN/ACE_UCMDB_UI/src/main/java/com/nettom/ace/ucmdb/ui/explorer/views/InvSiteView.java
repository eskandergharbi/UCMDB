package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SiteCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SiteWarehouseAssociationCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class InvSiteView extends GenericEntityCrudView<InvSite, String> {

	private static final long serialVersionUID = -8020044362167647880L;

	public static final String NEW_SITE = getTranslation("ucmdb.view.site.new");
	public static final String ELEMENT_ID = "element_id";
	public static final String SITE_WAREHOUSE_ASSOCIATION = getTranslation("ucmdb.view.site.warehouse.association");

	public InvSiteView(InvSiteService service) {
		super(QInvSite.invSite, service, PossibleNodeType.Site,UcmdbServices.getInstance().getSiteLayerService());
		StringPath versionId = QInvSite.invSite.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_SITE);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.SITE_PAGE);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();

		addLocaleDateColumn(InvSite::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
		        UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSite.invSite.insertdate);

		addColumn(InvSite::getInsertBy, "insertBy", UcmdbConstant.INSERTED_BY, QInvSite.invSite.insertBy);

		addLocaleDateColumn(InvSite::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
		        UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSite.invSite.changedate);

		addColumn(InvSite::getChangedby, "changedby", UcmdbConstant.UPDATED_BY, QInvSite.invSite.changedby);

		addLocaleDateColumn(InvSite::getProvisionedDate, "provisionedDate", UcmdbConstant.PROVISIONED_DATE,
		        UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSite.invSite.provisionedDate);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_SITE);
		newBtn.setId("ADD_SITE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_SITE))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.SITE_PAGE + AppConst.GENERAL, param);
		});
		
		addImportCsvComponent_(SiteCsvImportContainer.class, SiteWarehouseAssociationCsvImportContainer.class,
				SITE_WAREHOUSE_ASSOCIATION);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvSite node) {
		try {
			UcmdbServices.getInstance().getSiteService().deleteSite(node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting adm", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_SHOW_REPORT);
	}
}