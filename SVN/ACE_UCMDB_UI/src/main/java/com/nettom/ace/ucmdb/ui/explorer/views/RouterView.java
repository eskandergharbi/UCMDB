package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvRouter;
import com.nettom.ace.ucmdb.domain.service.view.InvRouterService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ProbeCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RouterCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RouterLogicalConfigCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.NetworkElementEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTER, layout = UcmdbViewLayout.class)
public class RouterView extends NetworkElementEntityCrudView<InvRouter, String> {

	private static final long serialVersionUID = 1L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String NEW_ROUTER = getTranslation("ucmdb.view.router.add-buttom");
	private static final String PROBE = getTranslation("ucmdb.view.probe");

	private InvRouterService invRouterService;
	private RouterTypeCategory routeTypeCategory;

	public RouterView(InvRouterService service,RouterTypeCategory routeTypeCategory) {
		super(QInvRouter.invRouter, service, PossibleNodeType.Router,
				UcmdbServices.getInstance().getRouterLayerService());
		this.invRouterService = service;
		this.routeTypeCategory = routeTypeCategory;
		StringPath versionId = QInvRouter.invRouter.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		if (routeTypeCategory != null) {
			StringPath typeCategoryPath = QInvRouter.invRouter.typeCategory;
			BooleanExpression categoryPredicate = typeCategoryPath.eq(routeTypeCategory.name());
			p = categoryPredicate.and(p);
		}

		setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_ROUTER);
	}

	@Override
	protected void addButtons() {
		String buttonLabel = getButtonLabel();
		Button newBtn = new Button(buttonLabel);
		newBtn.setId("ADD_ROUTER");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ROUTER))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			// Add routeTypeCategory to query parameters if present
			if (routeTypeCategory != null) {
				parameters.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(routeTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
			}
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_ROUTER_GENERAL, param);

		});
		String csvLabel = getCsvImportLabel();

		MenuBar menu =  (MenuBar)  addImportCsvComponent(RouterCsvImportContainer.class, RouterLogicalConfigCsvImportContainer.class,
				ProbeCsvImportContainer.class, LOGICAL_CONFIGURATION_IMPORT, PROBE);
		
 		if (routeTypeCategory != null && menu != null && menu.getItems().size() > 0) {
			MenuItem importMenuItem = menu.getItems().get(0);
			if (importMenuItem.getSubMenu() != null && importMenuItem.getSubMenu().getItems().size() > 0) {
				MenuItem csvItem = importMenuItem.getSubMenu().getItems().get(0);
				if (csvItem != null) {
					csvItem.setText(csvLabel);
				}
			}
		}
		
		addToolbarButton(newBtn);
		super.addButtons();

	}
	private String getButtonLabel() {
		if (routeTypeCategory == null) {
			return NEW_ROUTER;
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return getTranslation("ucmdb.view.firewall.add-button");
			case NAS:
				return getTranslation("ucmdb.view.nas.add-button");
			case LOAD_BALANCER:
				return getTranslation("ucmdb.view.load-balancer.add-button");
			case BRAS_BNG:
				return getTranslation("ucmdb.view.bras-bng.add-button");
			case PS_SWITCH:
				return getTranslation("ucmdb.view.ps-switch.add-button");
			case ROUTER:
			default:
				return NEW_ROUTER;
		}
	}
	
	private String getCsvImportLabel() {
		if (routeTypeCategory == null) {
			return "Router";
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return "Firewall";
			case NAS:
				return "NAS";
			case LOAD_BALANCER:
				return "Load Balancer";
			case BRAS_BNG:
				return "BRAS/BNG";
			case PS_SWITCH:
				return "PS Switch";
			case ROUTER:
			default:
				return "Router";
		}
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/router/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_ROUTER);
		}, (element) -> {
			delete(element);
		}, true);

		super.setupGrid();

		addColumn(InvRouter::getTypeCategory, "TYPE_CATEGORY", "Type Category", QInvRouter.invRouter);
		addLocaleDateColumn(InvRouter::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRouter.invRouter.insertdate);
		addLocaleDateColumn(InvRouter::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRouter.invRouter.changedate);
	}

	private void delete(InvRouter invRouter) {
		try {
			this.invRouterService.delete(invRouter);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_SHOW_REPORT);
	}
}