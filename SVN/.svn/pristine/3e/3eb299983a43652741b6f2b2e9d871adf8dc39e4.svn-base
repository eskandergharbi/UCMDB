package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.domain.service.view.InvTrauService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.TrauCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.trau.InvTrauEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.trau.InvTrauViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvTrauPage extends UcmdbAbstractPage<InvTrau, String> {

	private static final long serialVersionUID = -8025031360865521198L;

	private static final String TRAU = getTranslation("ucmdb.view.trau.report");
	private static final String EDIT_TRAU = getTranslation("ucmdb.page.tab.edit.trau");

	public InvTrauPage(InvTrauService invTrauService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invTrauService, googleMapOverlay);
		reportTab = openTab(TRAU, InvTrauViewContainer.class, false, null, UcmdbActionConst.TRAU_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvTrau selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvTrau loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvTrauService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return TRAU;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Trau", EDIT_TRAU, InvTrauEditContainer.class, InvTrauEditContainer.class,TrauCsvImportContainer.class,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRAU_SHOW_REPORT);
	}
}
