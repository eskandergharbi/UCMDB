package com.nettom.ace.ucmdb.ui.page.ne;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.domain.service.view.InvSmartExtensionService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SmartExtensionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.smartextension.InvSmartExtensionEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.smartextension.InvSmartExtensionViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSmartExtensionPage extends UcmdbAbstractPage<InvSmartExtension, String> {

	private static final long serialVersionUID = -604294895800277140L;

	private static final String SMART_EXTENSION = getTranslation("ucmdb.view.smart-extension.report");
	private static final String EDIT_SMART_EXTENSION = getTranslation("ucmdb.page.tab.edit.smart-extension");

	public InvSmartExtensionPage(InvSmartExtensionService invSmartExtensionService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSmartExtensionService, googleMapOverlay);
		reportTab = openTab(SMART_EXTENSION, InvSmartExtensionViewContainer.class, false, null,
				UcmdbActionConst.SMART_EXTENSION_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvSmartExtension selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvSmartExtension loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSmartExtensionService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return SMART_EXTENSION;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		Map<String, List<String>> queryParameters = event.getLocation().getQueryParameters().getParameters() ;

		Optional<String> elementIdOpt = queryParameters
                    .getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                    .stream()
                    .findFirst();
//		if (elementIdOpt.isPresent()) {
//			if (editTab == null || !mapTabToLink.containsKey(tabs.indexOf(editTab)))
//				editTab = openTab(EDIT_SMART_EXTENSION + " :" + elementId.get(), InvSmartExtensionEditContainer.class,
//						true, elementId.get());
//
//		} else {
//			List<String> createParam = event.getLocation().getQueryParameters().getParameters().get("create");
//			if (createParam != null && createParam.size() > 0 && Boolean.parseBoolean(createParam.get(0))) {
//				if (Boolean.parseBoolean(createParam.get(0)) == true) {
//					editTab = openTab("New Smart Extension", InvSmartExtensionEditContainer.class, true, null);
//				}
//			}
//		}
		
		buidTabBeforeEnter("New Smart Extension", EDIT_SMART_EXTENSION, InvSmartExtensionEditContainer.class,  InvSmartExtensionEditContainer.class
				,SmartExtensionCsvImportContainer.class ,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SMART_EXTENSION_SHOW_REPORT);
	}
}
