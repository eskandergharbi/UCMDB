package com.nettom.ace.ucmdb.ui.page.ne;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.service.view.InvIduService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IduCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduViewContainer;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.QueryParameters;

/**
 *
 * @author Manita
 *
 */

@ParentLayout(InventoryLayout.class)
public class InvIduPage extends UcmdbAbstractPage<InvIdu, String> {

	private static final long serialVersionUID = 1L;
	protected IduTypeCategory iduTypeCategory;

	public InvIduPage(InvIduService inviduService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(inviduService, googleMapOverlay);
		reportTab = openTab("IDUs", InvIduViewContainer.class, false, null, UcmdbActionConst.IDU_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		if (iduTypeCategory == null) {
			return "IDUs";
		}
		switch (iduTypeCategory) {
			case MW_IDU:
				return getTranslation("ucmdb.page.tab.mw-idu");
			case VSAT_IDU:
				return getTranslation("ucmdb.page.tab.vsat-idu");
			case REPEATER:
				return getTranslation("ucmdb.page.tab.repeater");
			default:
				return "IDUs";
		}
	}


	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		
		// Read iduTypeCategory from query parameters
		Optional<String> iduTypeCategoryOpt = queryParameters
				.getOrDefault(AppConst.TYPE_CATEGORY, Collections.emptyList())
				.stream()
				.findFirst();
		
		if (iduTypeCategoryOpt.isPresent()) {
			String categoryStr = UcmdbUIUtils.urlDecode(iduTypeCategoryOpt.get());
			this.iduTypeCategory = IduTypeCategory.fromString(categoryStr);
		}
		
		// Update report tab title and query parameters based on iduTypeCategory
		if (reportTab != null) {
			String newTitle = getReportTabTitle();
			// Update the RouterLink text in the report tab
			com.vaadin.flow.router.RouterLink reportLink = mapTabToLink.get(tabs.indexOf(reportTab));
			if (reportLink != null) {
				reportLink.setText(newTitle);
				// Update query parameters to include iduTypeCategory
				Optional<QueryParameters> currentParams = reportLink.getQueryParameters();
				java.util.Map<String, java.util.List<String>> params = new java.util.HashMap<>();
				if (currentParams.isPresent()) {
					params.putAll(currentParams.get().getParameters());
				}
				if (iduTypeCategory != null) {
					params.put(AppConst.TYPE_CATEGORY, 
							java.util.Arrays.asList(UcmdbUIUtils.urlEncode(iduTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
				}
				reportLink.setQueryParameters(new QueryParameters(params));
			}
		}
		
		String newElementTitle = getNewElementTitle();
		String editElementTitle = getEditElementTitle();
		if (reportTab != null)
			tabs.remove(reportTab);
		Map<String, java.util.List<String>> params = new HashMap<>();
		if (iduTypeCategory != null) {
			params.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(iduTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
		}
		reportTab = openTab(getReportTabTitle(), InvIduViewContainer.class, false, null, UcmdbActionConst.IDU_SHOW_REPORT, params);
		buidTabBeforeEnter(newElementTitle, editElementTitle, InvIduEditContainer.class, InvIduEditContainer.class,
				IduCsvImportContainer.class, event);
	}
	


	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IDU_SHOW_REPORT);
	}
	private String getNewElementTitle() {
		if (iduTypeCategory == null) {
			return "New Idu";
		}
		switch (iduTypeCategory) {
			case MW_IDU:
				return getTranslation("ucmdb.view.mw-idu.new");
			case VSAT_IDU:
				return getTranslation("ucmdb.view.vsat-idu.new");
			case REPEATER:
				return getTranslation("ucmdb.view.repeater.new");
			default:
				return "New Idu";
		}
	}
	
	private String getEditElementTitle() {
		if (iduTypeCategory == null) {
			return "Edit ";
		}
		switch (iduTypeCategory) {
			case MW_IDU:
				return getTranslation("ucmdb.page.tab.edit.mw-idu");
			case VSAT_IDU:
				return getTranslation("ucmdb.page.tab.edit.vsat-idu");
			case REPEATER:
				return getTranslation("ucmdb.page.tab.edit.repeater");
			default:
				return "Edit ";
		}
	}
	
	public IduTypeCategory getIduTypeCategory() {
		return iduTypeCategory;
	}
	@Override
	protected Tab openTab(String title, Class<? extends com.vaadin.flow.component.Component> viewClass, boolean closableTab, String elementId, boolean enabled) {
		Tab tab = super.openTab(title, viewClass, closableTab, elementId, enabled);
		// Add iduTypeCategory to query parameters if present
		if (iduTypeCategory != null && tab != null) {
			com.vaadin.flow.router.RouterLink link = mapTabToLink.get(tabs.indexOf(tab));
			if (link != null) {
				Optional<QueryParameters> currentParams = link.getQueryParameters();
				java.util.Map<String, java.util.List<String>> params = new java.util.HashMap<>();
				if (currentParams.isPresent()) {
					params.putAll(currentParams.get().getParameters());
				}
				params.put(AppConst.TYPE_CATEGORY, java.util.Arrays.asList(UcmdbUIUtils.urlEncode(iduTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
				link.setQueryParameters(new com.vaadin.flow.router.QueryParameters(params));
			}
		}
		return tab;
	}
}
