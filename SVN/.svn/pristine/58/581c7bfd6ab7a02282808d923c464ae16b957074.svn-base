package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.service.view.InvSgsnService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SgsnCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.sgsn.InvSgsnEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.sgsn.InvSgsnViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSgsnPage extends UcmdbAbstractPage<InvSgsn, String> {

	private static final long serialVersionUID = 1870204417225560703L;

	private static final String SGSN = getTranslation("ucmdb.page.tab.sgsn");
	private static final String EDIT_SGSN = getTranslation("ucmdb.page.tab.edit.sgsn");
	private static final String NEW_SGSN = getTranslation("ucmdb.page.tab.new.sgsn");

	public InvSgsnPage(InvSgsnService invSgsnService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSgsnService, googleMapOverlay);
		reportTab = openTab(SGSN, InvSgsnViewContainer.class, false, null, UcmdbActionConst.SGSN_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvSgsn selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvSgsn loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSgsnService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return SGSN;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_SGSN, EDIT_SGSN, InvSgsnEditContainer.class, InvSgsnEditContainer.class,
				SgsnCsvImportContainer.class,event);
		
		
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SGSN_SHOW_REPORT);
	}
}
