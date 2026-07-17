package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterL2VpnEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.router.RouterDetailView;
import com.nettom.ace.ucmdb.ui.views.container.router.RouterVpnEditContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(RouterDetailView.class)
public class InvL2VpnPage extends CellAbstractPage<Vpn, String> {

	private static final long serialVersionUID = 8205582687076608741L;

	public InvL2VpnPage() {
		super(UcmdbServiceProvider.getInstance().getVpnService());
//		openTab(AppRouteConstant.ROUTER_L2_VPN, InvRouterL2VpnEditContainer.class, false, UcmdbActionConst.ROUTER_SHOW_REPORT);
	}

//	@Override
//	protected InvRouter loadSelectedElement(String editedelementId) {
//		return UcmdbServices.getInstance().getInvRouterService().findByObjectIdAndVersionId(editedelementId,
//				getSelectedVersionId());
//	}

	@Override
	protected String getReportTabTitle() {
		return "L2";
	}

//	@Override
//	protected String getObjectId(InvRouter selectedElement) {
//		return selectedElement.getObjectId();
//	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if(reportTab==null)
			reportTab=openTab(getReportTabTitle(), RouterVpnEditContainer.class,false,elementObjectId);
		buidTabBeforeEnter("New Vpn", "Edit Vpn", InvRouterL2VpnEditContainer.class, InvRouterL2VpnEditContainer.class, event);
//		buidTabBeforeEnter("New Router", EDIT_ROUTER, InvRouterEditContainer.class, InvRouterEditContainer.class, RouterCsvImportContainer.class
//				, event);
	}

//	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_SHOW_REPORT);
	}
}