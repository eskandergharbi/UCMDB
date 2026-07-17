package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.view.InvRouterService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterL3VpnEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.router.RouterDetailView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(RouterDetailView.class)
public class InvL3VpnPage extends UcmdbAbstractPage<InvRouter, String> {

	private static final long serialVersionUID = 8205582687076608741L;

	private static final String ROUTER = getTranslation("ucmdb.page.tab.router");
	private static final String EDIT_ROUTER = getTranslation("ucmdb.page.tab.edit");

	public InvL3VpnPage(InvRouterService invRouterService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invRouterService, googleMapOverlay);
		openTab(getReportTabTitle(), InvRouterL3VpnEditContainer.class, false, null, UcmdbActionConst.ROUTER_SHOW_REPORT);
	}

	@Override
	protected InvRouter loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRouterService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ROUTER;
	}

	@Override
	protected String getObjectId(InvRouter selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
//		buidTabBeforeEnter("New Router", EDIT_ROUTER, InvRouterEditContainer.class, InvRouterEditContainer.class, RouterCsvImportContainer.class
//				, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_SHOW_REPORT);
	}
}