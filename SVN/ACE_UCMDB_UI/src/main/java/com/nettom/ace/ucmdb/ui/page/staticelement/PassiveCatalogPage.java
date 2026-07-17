package com.nettom.ace.ucmdb.ui.page.staticelement;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveElementService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.PassiveCatalogCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.InvPassiveCatalogViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.PassiveCatalogEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

/**
 * 
 * @author Manita
 *
 */

@ParentLayout(InventoryLayout.class)
public class PassiveCatalogPage extends UcmdbAbstractPage<InvPassiveElement, String> {

	private static final long serialVersionUID = 1L;

	public PassiveCatalogPage(InvPassiveElementService entityService) {
		super(entityService);
		reportTab = openTab(getReportTabTitle(), InvPassiveCatalogViewContainer.class, false, null,
				UcmdbActionConst.PASSIVE_CATALOG_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvPassiveElement selectedElement) {
		return selectedElement.getName();
	}

	@Override
	protected InvPassiveElement loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvPassiveElementService().findCatalogByName(editedelementId);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.PASSIVE_CATALOG;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Passive Catalog", "Edit", PassiveCatalogEditContainer.class,
				PassiveCatalogEditContainer.class,PassiveCatalogCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PASSIVE_CATALOG_SHOW_REPORT);
	}
}
