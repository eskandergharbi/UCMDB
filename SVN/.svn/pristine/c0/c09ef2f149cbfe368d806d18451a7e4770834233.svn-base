package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.GsmCellEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.CellContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BTS_GSM_CELL_EDIT, layout = GsmCellDetailsView.class)
public class GsmCellEditContainer extends CellContentContainer<GsmCell> {

	private static final long serialVersionUID = 1L;
  
	GMapOverlay googleMapOverlay;
	
	public GsmCellEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay=googleMapOverlay ; 
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new GsmCellEditComponent(googleMapOverlay,elementObjectId, cellName));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_BTS_2G_CELL);
	}
}
