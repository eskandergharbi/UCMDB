package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.service.view.InvOntService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OntCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ont.InvOntEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.ont.InvOntViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvOntPage extends UcmdbAbstractPage<InvOnt, String> {

	private static final long serialVersionUID = -1542307408544767636L;

	private static final String ONT = getTranslation("ucmdb.view.ont.report");
	private static final String EDIT_ONT = getTranslation("ucmdb.page.tab.edit.ont");

	public InvOntPage(InvOntService invOntService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invOntService, googleMapOverlay);
		reportTab = openTab(ONT, InvOntViewContainer.class, false, null, UcmdbActionConst.ONT_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvOnt selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvOnt loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvOntService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ONT;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Ont ", EDIT_ONT, InvOntEditContainer.class, InvOntEditContainer.class,OntCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ONT_SHOW_REPORT);
	}
}
