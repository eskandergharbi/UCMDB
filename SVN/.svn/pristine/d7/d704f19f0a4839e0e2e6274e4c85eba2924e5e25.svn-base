package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.ThreeGCellView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.NodeBDetailsView;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

//@ParentLayout(NodeBDetailsView.class)
@Route(value = AppRouteConstant.CELLS, layout = NodeBDetailsView.class)
public class ThreeGCellViewContainer extends ContentContainer<InvThreeGCell> {

	private static final long serialVersionUID = -411385358354526777L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(
				new ThreeGCellView(UcmdbServices.getInstance().getInvThreeGCellService(), null, null, elementObjectId,true));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NODE_B_3G_CELL);
	}
}