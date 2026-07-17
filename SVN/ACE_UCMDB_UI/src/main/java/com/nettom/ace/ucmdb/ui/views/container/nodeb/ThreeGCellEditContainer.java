package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.ThreeGCellEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.CellContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODEB_THREEG_CELL_EDIT, layout = ThreeGCellDetailsView.class)
public class ThreeGCellEditContainer extends CellContentContainer<InvThreeGCell> {

	private static final long serialVersionUID = 1L;

	GMapOverlay googleMapOverlay;

	public ThreeGCellEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ThreeGCellEditComponent(googleMapOverlay, elementObjectId, cellName));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_NODE_B_3G_CELL);
	}
}
