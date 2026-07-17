package com.nettom.ace.ucmdb.ui.explorer.gis;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.layout.GMapExplorerView;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.layout.GMapMainLayout;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.gis.layers.SiteLayerService;
import com.vaadin.flow.router.Route;

/**
 * 
 * @author majouz
 *
 */
@Route(value = AppConst.PAGE_GIS_VIEW, layout = GisViewLayout.class)
public class GisViewHomeView extends GMapMainLayout {

	private static final long serialVersionUID = 1L;

	
	
	public GisViewHomeView(@Qualifier("GMAP_EXPLORE") GMapOverlay gmap) {
		super();
		setDetailComponent(new GMapExplorerView(gmap));
		
		gmap.addAttachListener(e -> {
			gmap.selectLayers(SiteLayerService.SITE_LAYERID);
			gmap.fitToLayerBounds(SiteLayerService.SITE_LAYERID);
		});
	}

	
	
}
