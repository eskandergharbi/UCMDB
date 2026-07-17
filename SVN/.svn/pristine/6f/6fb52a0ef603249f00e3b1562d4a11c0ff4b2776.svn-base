package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.router.QueryParameters;

public class AddTransmissionElementToSiteView extends ContextMenu {

	private static final long serialVersionUID = 1L;

	private String ADD_TRANSMISSION_ELEMENT = getTranslation("ucmdb.view.add.transmission.element");
	private String ADM = getTranslation("ucmdb.view.adm.report");
	private String WDM = getTranslation("ucmdb.view.wdm.report");
	private String MDU = getTranslation("ucmdb.view.mdu.report");
	private String DDF = getTranslation("ucmdb.view.ddf.report");
	private String ONT = getTranslation("ucmdb.view.ont.report");
	private String ATM_SWITCH = getTranslation("ucmdb.view.atm-switch.report");
	private String ETHERNET_SWITCH = getTranslation("ucmdb.view.ethernet-switches.report");
	private String SMART_EXTENSTION = getTranslation("ucmdb.view.smart-extension.report");
	private String ROUTER = getTranslation("ucmdb.view.router.report");
	private String OPTICAL_SPLITTER = getTranslation("ucmdb.view.optical-splitter.report");
	private String MULTI_TECHNOLOGY_ACCESS = getTranslation("ucmdb.page.tab.multi.technology.access");
	private String XDSL_BOX = getTranslation("ucmdb.view.xdsl-splitter.report");
	private String XDSL_SPLITTER = getTranslation("ucmdb.view.xdsl-box.report");
	private String MW_IDU = getTranslation("ucmdb.view.mw.idu");
	private String VSAT_IDU = getTranslation("ucmdb.view.vsat.idu");
	private String TRANSMISSION_LINK = getTranslation("ucmdb.view.transmission.link");
	private String INTERNAL_LINK = getTranslation("ucmdb.view.internal.link");
	private String IT_MISC_TRAFFIC = getTranslation("ucmdb.view.it-misc-traffic.report");
	private String COPPER_DISTRIBUTION_FRAME = getTranslation("ucmdb.view.copper-distribution-frame.report");
	private String FIBER_DISTRIBUTION_FRAME = getTranslation("ucmdb.view.fiber-distribution-frame.report");

	public AddTransmissionElementToSiteView() {

	}

	public void addTo(ContextMenu menu, Site site) {
		MenuItem item = menu.addItem(ADD_TRANSMISSION_ELEMENT, e -> {
			// main click logic
		});

		SubMenu subMenu = item.getSubMenu();

		String objectId = site.getObjectId();

		subMenu.addItem(ADM,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_ADM_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(WDM,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_WDM_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(COPPER_DISTRIBUTION_FRAME, e -> UI.getCurrent()
				.navigate(AppRouteConstant.INV_COPPER_DISTRIBUTION_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(IT_MISC_TRAFFIC, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MISC_TRAFFIC_GENERAL,
				showRouteOfQueryParam(objectId)));
		subMenu.addItem(SMART_EXTENSTION, e -> UI.getCurrent()
				.navigate(AppRouteConstant.INV_SMART_EXTENSION_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(FIBER_DISTRIBUTION_FRAME, e -> UI.getCurrent()
				.navigate(AppRouteConstant.INV_FIBER_DISTRIBUTION_FRAME_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(ATM_SWITCH,
				e -> UcmdbUIUtils.navigate("inv/atm-switch/general", showRouteOfQueryParam(objectId)));
		subMenu.addItem(ROUTER,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_ROUTER_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(ETHERNET_SWITCH, e -> UI.getCurrent()
				.navigate(AppRouteConstant.INV_ETHERNET_SWITCH_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(MULTI_TECHNOLOGY_ACCESS,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MTA_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(MDU,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MDU_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(OPTICAL_SPLITTER, e -> UI.getCurrent()
				.navigate(AppRouteConstant.INV_OPTICAL_SPLITTER_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(TRANSMISSION_LINK/*, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_TRANSMISSION_LINK_GENERAL,
				showRouteOfQueryParam(objectId))*/);
		subMenu.addItem(ONT,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_ONT_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(XDSL_SPLITTER, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_XDSL_SPLITTER_PAGE_GENERAL,
				showRouteOfQueryParam(objectId)));
		subMenu.addItem(XDSL_BOX, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_XDSL_BOX_PAGE_GENERAL,
				showRouteOfQueryParam(objectId)));
		subMenu.addItem(INTERNAL_LINK/*,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_TRANSMISSION_LINK_GENERAL, showRouteOfQueryParam(objectId))*/);
		subMenu.addItem(MW_IDU,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_IDU_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(VSAT_IDU,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_IDU_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
//		subMenu.addItem(DDF,
//				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_WDM_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public QueryParameters showRouteOfQueryParam(String objectId) {
		Map<String, List<String>> parameters = new HashMap();
		parameters.put(AppConst.CREATE, Arrays.asList("true"));
		parameters.put(AppConst.SITEID, Arrays.asList(objectId));
		QueryParameters param = new QueryParameters(parameters);

		return param;
	}
}