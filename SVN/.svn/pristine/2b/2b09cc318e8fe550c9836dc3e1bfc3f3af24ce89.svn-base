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

public class AddNetworkElementToSiteView extends ContextMenu {

	private static final long serialVersionUID = 1L;

	private String ADD_NETWORK_ELEMENT = getTranslation("ucmdb.view.add.network.element");
	private String BTS = getTranslation("ucmdb.view.bts.report");
	private String NODEB = getTranslation("ucmdb.view.nodeb.report");
	private String ENODEB = getTranslation("ucmdb.view.enodeb.report");
	private String MSS = getTranslation("ucmdb.view.mss.report");
	private String BSC = getTranslation("ucmdb.view.bsc.report");
	private String MGW = getTranslation("ucmdb.view.mgw.report");
	private String TRAU = getTranslation("ucmdb.view.trau.report");
	private String MFS = getTranslation("ucmdb.view.mfs.report");
	private String MSC = getTranslation("ucmdb.view.msc.report");
	private String SRAN_BS = getTranslation("ucmdb.view.sran.bs");
	private String SGSN = getTranslation("ucmdb.view.sgsn.report");
	private String GGSN = getTranslation("ucmdb.view.ggsn.report");
	private String RNC = getTranslation("ucmdb.view.rnc.report");
//	private String DDF = getTranslation("ucmdb.view.ddf.report");
	private String DXX = getTranslation("ucmdb.view.dxx");
	private String MME = getTranslation("ucmdb.view.mme.report");
	private String SGW = getTranslation("ucmdb.view.sgw.report");
	private String SRAN_CONTROLLER = getTranslation("ucmdb.view.sran.controller");
	private String CORE_ELEMENT = getTranslation("ucmdb.view.core-element.report");
	private String IPCLK = getTranslation("ucmdb.view.ip-clocks.report");
	private String HSS = getTranslation("ucmdb.view.hss.report");
	private String HLR = getTranslation("ucmdb.view.hss.report");
	private String PGW = getTranslation("ucmdb.view.pgw.report");

	public AddNetworkElementToSiteView() {

	}

	public void addTo(ContextMenu menu, Site site) {
		MenuItem item = menu.addItem(ADD_NETWORK_ELEMENT, e -> {
			// main click logic
		});

		SubMenu subMenu = item.getSubMenu();

		String objectId = site.getObjectId();

		subMenu.addItem(BTS,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_BTS_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(NODEB,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_NODEB_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(IPCLK,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_IP_CLOCKS_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(CORE_ELEMENT, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_CORE_ELEMENT_GENERAL,
				showRouteOfQueryParam(objectId)));
		subMenu.addItem(MFS,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MFS_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(MGW, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MASKS_PAGE_GENERAL,
				showRouteOfQueryParam(objectId)));
		subMenu.addItem(MSC,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_ROUTER_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(TRAU,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_TRAU_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(GGSN,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_GGSN_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(ENODEB,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_ENODEB_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(SGSN,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_SGSN_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(SGW,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_SGW_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(BSC,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_BSC_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		/*subMenu.addItem(DDF
							  , e -> UcmdbUIUtils.navigate(AppRouteConstant.INN_,
							  showRouteOfQueryParam(objectId))
							 );*/
		subMenu.addItem(RNC,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_RNC_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(SRAN_CONTROLLER, e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_RANCONTROLLER_GENERAL,
				showRouteOfQueryParam(objectId)));
		subMenu.addItem(DXX,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_DXX_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(MME,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MME_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(HSS,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_HSS_PAGE_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(HLR,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_HLR_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(PGW,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_PGW_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(SRAN_BS,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_RANBS_GENERAL, showRouteOfQueryParam(objectId)));
		subMenu.addItem(MSS,
				e -> UcmdbUIUtils.navigate(AppRouteConstant.INV_MSS_GENERAL, showRouteOfQueryParam(objectId)));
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