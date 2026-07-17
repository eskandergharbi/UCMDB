package com.nettom.ace.ucmdb.ui.views.container.idu;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvIduPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.RouterLink;

@ParentLayout(InvIduPage.class)
public class IduDetailsView extends AbstractTabComponent<InvIdu> {

    private static final long serialVersionUID = 1L;

    protected IduTypeCategory iduTypeCategory;

    // -- Add this line
    private static final String IDU_ASSET_HISTORY = getTranslation("ucmdb.view.idu.asset.history");

    public IduDetailsView(GMapOverlay googleMapOverlay) {
        super(UcmdbServices.getInstance().getInvIduService());
    }
    
    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        Optional<String> iduTypeCategoryOpt = queryParameters
                .getOrDefault(AppConst.TYPE_CATEGORY, Collections.emptyList())
                .stream()
                .findFirst();
        
        if (iduTypeCategoryOpt.isPresent()) {
            String categoryStr = UcmdbUIUtils.urlDecode(iduTypeCategoryOpt.get());
            this.iduTypeCategory = IduTypeCategory.fromString(categoryStr);
        }
        
        super.beforeEnter(event);
    }

    @Override
    protected void createTabs() {
        super.createTabs();

        String elementTabLabel = getElementTabLabel();

        createTabWithCategory(elementTabLabel, InvIduEditContainer.class, UcmdbActionConst.IDU_ELEMENT);
        createTabWithCategory(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationIduContainer.class,
                UcmdbActionConst.IDU_CUSTOMIZABLE_CONFIGURATION);
        createTabWithCategory(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkIduContainer.class,
                UcmdbActionConst.CONNECTION_ON_IDU);
        createTabWithCategory(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewIduContainer.class,
                UcmdbActionConst.INVENTORY_ON_IDU);
        createTabWithCategory(IP_DATA, isEditElement, IpConfigurationIduContainer.class, UcmdbActionConst.IP_CONFIGURATION_ON_IDU);
        createTabWithCategory(VLAN, isEditElement, VlanIduContainer.class, UcmdbActionConst.VLAN_ON_IDU);
        createTabWithCategory("NE Association", isEditElement, NeAssociationIduContainer.class,
                UcmdbActionConst.IDU_NE_ASSOCIATION);
        createTabWithCategory(DOCUMENT_MANAGEMENT, isEditElement, InvIduManageDocumentContainer.class,
                UcmdbActionConst.IDU_MANAGE_DOCUMENTS);
        createTabWithCategory(IDU_ASSET_HISTORY, isEditElement, IduAssetHistoryContainer.class,
                              UcmdbActionConst.IDU_ASSET_HISTORY);
        createTabWithCategory(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, IduFailureImpactAnalysisContainer.class,
                UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_IDU);
        createTab(SET_IP_SETTINGS, isEditElement, DeviceManagementIduContainer.class);

        this.tabsContainer.removeAll();
        this.tabsContainer.add(tabs);
    }
	
	/**
	 * Create tab with iduTypeCategory in query parameters
	 */
	protected void createTabWithCategory(String title, boolean isEnabled, Class<? extends Component> viewClass, String permission_name) {
		RouterLink link = new RouterLink(title, viewClass);
		link.setRoute(viewClass);
		Map<String, List<String>> params = new java.util.HashMap<String, List<String>>();
		
		if(elementObjectId!=null) {
			params.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)));
		}
		
		if (iduTypeCategory != null) {
			params.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(iduTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
		}
		
		if (title.equalsIgnoreCase(DOCUMENT_MANAGEMENT)) {
			params.put(AppConst.PAGE_NUM, Arrays.asList("0"));
			params.put(AppConst.PAGE_SIZE, Arrays.asList("5"));
			params.put(AppConst.CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode("ALL", AppConst.CATEGORY)));
		}
		
		link.setQueryParameters(new QueryParameters(params));
		 
		Tab tab = new Tab(link);
		tab.setEnabled(isEnabled);
		tabs.add(tab);
		com.vaadin.flow.router.Route routeAnnotation = viewClass.getAnnotation(com.vaadin.flow.router.Route.class);

		String routePath = routeAnnotation != null ? routeAnnotation.value() : null;

		if (routePath != null) {
			String[] segments = routePath.split("/");
			if (segments.length > 0) {
				String lastSegment = segments[segments.length - 1];
				mapUrlToTab.put(lastSegment, tabs.indexOf(tab));
			}
		}
		
		if (!com.nettom.ace.ucmdb.ui.security.SecurityUtils.isAccessGranted(permission_name))
			tab.setEnabled(false);
	}
	
	protected void createTabWithCategory(String title, Class<? extends Component> viewClass, String permission_name) {
		createTabWithCategory(title, true, viewClass, permission_name);
	}
	
	private String getElementTabLabel() {
		if (iduTypeCategory == null) {
			return ELEMENT;
		}
		switch (iduTypeCategory) {
			case MW_IDU:
				return getTranslation("ucmdb.view.mw-idu.element");
			case VSAT_IDU:
				return getTranslation("ucmdb.view.vsat-idu.element");
			case REPEATER:
				return getTranslation("ucmdb.view.repeater.element");
			default:
				return ELEMENT;
		}
	}
}
