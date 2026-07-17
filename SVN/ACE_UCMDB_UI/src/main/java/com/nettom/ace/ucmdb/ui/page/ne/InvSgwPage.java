package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.service.view.InvSgwService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SgwCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.SgwView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.sgw.InvSgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.sgw.SgwEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSgwPage extends UcmdbAbstractPage<InvSgw, String> {

	private static final long serialVersionUID = 2016228197723342258L;

	private static final String SGW = getTranslation("ucmdb.view.sgw.report");
	private static final String EDIT_SGW = getTranslation("ucmdb.page.tab.edit.sgw");

	public InvSgwPage(InvSgwService invSgwService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSgwService, googleMapOverlay);
		reportTab = openTab(SGW, InvSgwViewContainer.class, false, null, UcmdbActionConst.SGW_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvSgw selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvSgw loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSgwService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return SGW;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(SgwView.NEW_SGW, EDIT_SGW, SgwEditContainer.class, SgwEditContainer.class,SgwCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SGW_SHOW_REPORT);
	}
}
