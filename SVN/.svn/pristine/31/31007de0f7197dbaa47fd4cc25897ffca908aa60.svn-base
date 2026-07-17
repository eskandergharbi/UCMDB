package com.nettom.ace.ucmdb.ui.views.container.ranbs;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.RanBsNodeView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvRanBsNodePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RANBS_PAGE, layout = InvRanBsNodePage.class)
public class RanBsVNodeViewContainer extends ContentContainer<InvRanBsNode> {

	private static final long serialVersionUID = 513760997503767356L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new RanBsNodeView(UcmdbServices.getInstance().getInvRanBsNodeService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RAN_BS_SHOW_REPORT);
	}
}
