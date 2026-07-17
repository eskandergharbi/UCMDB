package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.service.view.InvRncService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RncCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.RncView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.rnc.InvRncViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rnc.RncEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvRncPage extends UcmdbAbstractPage<InvRnc, String> {

	private static final long serialVersionUID = 1L;

	private static final String RNCS = getTranslation("ucmdb.page.tab.rncs");
	private static final String EDIT_RNC = getTranslation("ucmdb.page.tab.edit.rnc");

	public InvRncPage(InvRncService invEntityService, GMapOverlay googleMapOverlay) {
		super(invEntityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvRncViewContainer.class, false, null,
				UcmdbActionConst.RNC_SHOW_REPORT);
	}

	@Override
	protected InvRnc loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRncService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return RNCS;
	}

	@Override
	protected String getObjectId(InvRnc selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(RncView.NEW_RNC, EDIT_RNC, RncEditContainer.class, RncEditContainer.class, RncCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RNC_SHOW_REPORT);
	}
}
