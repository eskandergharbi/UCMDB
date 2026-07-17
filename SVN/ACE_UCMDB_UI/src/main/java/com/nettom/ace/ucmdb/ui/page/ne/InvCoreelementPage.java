package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.service.view.InvCoreElementService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CoreElementCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.CoreElementView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.coreelement.InvCoreElementEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.coreelement.InvCoreElementViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvCoreelementPage extends UcmdbAbstractPage<InvCoreElement, String> {

	private static final long serialVersionUID = 393774355912325593L;

	private static final String CORE_ELEMENT = getTranslation("ucmdb.page.tab.core.element");
	private static final String EDIT_CORE_ELEMENT = getTranslation("ucmdb.page.tab.edit.core.element");

	public InvCoreelementPage(InvCoreElementService invCoreElementService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invCoreElementService, googleMapOverlay);
		reportTab = openTab(CORE_ELEMENT, InvCoreElementViewContainer.class, false, null,
				UcmdbActionConst.CORE_ELEMENT_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvCoreElement selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvCoreElement loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvCoreElementService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return CORE_ELEMENT;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(CoreElementView.NEW_CORE_ELEMENT, EDIT_CORE_ELEMENT, InvCoreElementEditContainer.class,
				InvCoreElementEditContainer.class, CoreElementCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CORE_ELEMENT_SHOW_REPORT);
	}
}
