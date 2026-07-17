package com.nettom.ace.ucmdb.ui.page.ne;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.view.InvRouterService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RouterCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterViewContainer;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.QueryParameters;

@ParentLayout(InventoryLayout.class)
public class InvRouterPage extends UcmdbAbstractPage<InvRouter, String> {

	private static final long serialVersionUID = 8205582687076608741L;

	private static final String ROUTER = getTranslation("ucmdb.page.tab.router");
	private static final String EDIT_ROUTER = getTranslation("ucmdb.page.tab.edit");
	protected RouterTypeCategory routeTypeCategory;

	public InvRouterPage(InvRouterService invRouterService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invRouterService, googleMapOverlay);

	}

	@Override
	protected InvRouter loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRouterService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		if (routeTypeCategory == null) {
			return ROUTER;
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return getTranslation("ucmdb.page.tab.firewall");
			case NAS:
				return getTranslation("ucmdb.page.tab.nas");
			case LOAD_BALANCER:
				return getTranslation("ucmdb.page.tab.load-balancer");
			case BRAS_BNG:
				return getTranslation("ucmdb.page.tab.bras-bng");
			case PS_SWITCH:
				return getTranslation("ucmdb.page.tab.ps-switch");
			case IMS:
				return getTranslation("ucmdb.page.tab.ims");
			case ROUTER:
			default:
				return ROUTER;
		}
	
}
	 
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		
 		Optional<String> routeTypeCategoryOpt = queryParameters
				.getOrDefault(AppConst.TYPE_CATEGORY, Collections.emptyList())
				.stream()
				.findFirst();
		
		if (routeTypeCategoryOpt.isPresent()) {
			String categoryStr = UcmdbUIUtils.urlDecode(routeTypeCategoryOpt.get());
			this.routeTypeCategory = RouterTypeCategory.fromString(categoryStr);
		}
		
 		if (reportTab != null) {
			String newTitle = getReportTabTitle();
 			com.vaadin.flow.router.RouterLink reportLink = mapTabToLink.get(tabs.indexOf(reportTab));
			if (reportLink != null) {
				reportLink.setText(newTitle);
 				Optional<QueryParameters> currentParams = reportLink.getQueryParameters();
				java.util.Map<String, java.util.List<String>> params = new java.util.HashMap<>();
				if (currentParams.isPresent()) {
					params.putAll(currentParams.get().getParameters());
				}
				if (routeTypeCategory != null) {
					params.put(AppConst.TYPE_CATEGORY, 
							java.util.Arrays.asList(UcmdbUIUtils.urlEncode(routeTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
				}
				reportLink.setQueryParameters(new QueryParameters(params));
			}
		}
		
		String newElementTitle = getNewElementTitle();
		String editElementTitle = getEditElementTitle();
		if (reportTab != null)
		tabs.remove(reportTab);
		Map<String, java.util.List<String>> params = new HashMap<>();
		if (routeTypeCategory != null) {
			params.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(routeTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
		}
		reportTab=openTab(getReportTabTitle(), InvRouterViewContainer.class, false, null, UcmdbActionConst.ROUTER_SHOW_REPORT,params);
		buidTabBeforeEnter(newElementTitle, editElementTitle, InvRouterEditContainer.class, InvRouterEditContainer.class, RouterCsvImportContainer.class
				, event);
	}

	private String getNewElementTitle() {
		if (routeTypeCategory == null) {
			return "New Router";
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return getTranslation("ucmdb.view.firewall.new");
			case NAS:
				return getTranslation("ucmdb.view.nas.new");
			case LOAD_BALANCER:
				return getTranslation("ucmdb.view.load-balancer.new");
			case BRAS_BNG:
				return getTranslation("ucmdb.view.bras-bng.new");
			case PS_SWITCH:
				return getTranslation("ucmdb.view.ps-switch.new");
			case ROUTER:
			default:
				return "New Router";
		}
	}
	private String getEditElementTitle() {
		if (routeTypeCategory == null) {
			return EDIT_ROUTER;
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return getTranslation("ucmdb.page.tab.edit.firewall");
			case NAS:
				return getTranslation("ucmdb.page.tab.edit.nas");
			case LOAD_BALANCER:
				return getTranslation("ucmdb.page.tab.edit.load-balancer");
			case BRAS_BNG:
				return getTranslation("ucmdb.page.tab.edit.bras-bng");
			case PS_SWITCH:
				return getTranslation("ucmdb.page.tab.edit.ps-switch");
			case ROUTER:
			default:
				return EDIT_ROUTER;
		}
	}
	
	public RouterTypeCategory getRouteTypeCategory() {
		return routeTypeCategory;
	}
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_SHOW_REPORT);
	}
	@Override
	protected Tab openTab(String title, Class<? extends com.vaadin.flow.component.Component> viewClass, boolean closableTab, String elementId, boolean enabled) {
		Tab tab = super.openTab(title, viewClass, closableTab, elementId, enabled);
 		if (routeTypeCategory != null && tab != null) {
			com.vaadin.flow.router.RouterLink link = mapTabToLink.get(tabs.indexOf(tab));
			if (link != null) {
				Optional<QueryParameters> currentParams = link.getQueryParameters();
				java.util.Map<String, java.util.List<String>> params = new java.util.HashMap<>();
				if (currentParams != null) {
					params.putAll(currentParams.get().getParameters());
				}
				params.put(AppConst.TYPE_CATEGORY, java.util.Arrays.asList(UcmdbUIUtils.urlEncode(routeTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
				link.setQueryParameters(new com.vaadin.flow.router.QueryParameters(params));
			}
		}
		return tab;
	}


}
