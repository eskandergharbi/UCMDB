package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.service.view.InvPgwService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.PgwView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.pgw.InvPgwEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.pgw.InvPgwViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvPgwPage extends UcmdbAbstractPage<InvPgw, String> {

	private static final long serialVersionUID = 6669495695219765385L;

	private static final String PGW = getTranslation("ucmdb.view.pgw.report");
	private static final String EDIT_PGW = getTranslation("ucmdb.page.tab.edit.pgw");

	public InvPgwPage(InvPgwService invPgwService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invPgwService, googleMapOverlay);
		reportTab = openTab(PGW, InvPgwViewContainer.class, false, null, UcmdbActionConst.PGW_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvPgw selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvPgw loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvPgwService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return PGW;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(PgwView.NEW_PGW, EDIT_PGW, InvPgwEditContainer.class, InvPgwEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PGW_SHOW_REPORT);
	}
}
