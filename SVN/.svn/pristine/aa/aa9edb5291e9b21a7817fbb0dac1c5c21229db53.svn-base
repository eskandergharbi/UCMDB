package com.nettom.ace.ucmdb.ui.views.container.enodeb;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.FourGCellEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.CellContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ENODEB_FourG_CELL_EDIT, layout = FourGCellDetailsView.class)
public class FourGCellEditContainer extends CellContentContainer<InvLteCell> {

	private static final long serialVersionUID = 1L;

	GMapOverlay googleMapOverlay;
	
	public FourGCellEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay=googleMapOverlay ; 
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FourGCellEditComponent(googleMapOverlay,elementObjectId, cellName));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_ENODE_B_4G_CELL);
	}
}
