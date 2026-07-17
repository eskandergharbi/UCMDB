package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingRatioVw;
import com.nettom.ace.ucmdb.domain.model.network.QMultiplexingRatioVw;
import com.nettom.ace.ucmdb.domain.service.view.MultiplexingRatioVwService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MultiplexingRatioCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.muxRatio.MultiplexingRatioViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class MultiplexingRatioPage extends UcmdbAbstractPage<MultiplexingRatioVw, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public MultiplexingRatioPage(MultiplexingRatioVwService multiplexingRatioVwService , GMapOverlay googleMapOverlay) {
		super(multiplexingRatioVwService, googleMapOverlay);
		reportTab = openTab(" Mux Ratio",MultiplexingRatioViewContainer.class, false, null, UcmdbActionConst.MULTIPLEXING_RATIO_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(MultiplexingRatioVw selectedElement) {
		return null;
	}

	@Override
	protected MultiplexingRatioVw loadSelectedElement(String editedelementId) {
		return   UcmdbServices.getInstance().getMultiplexingRatioVwService()
				.findAnyMatching(QMultiplexingRatioVw.multiplexingRatioVw.objectId.eq(editedelementId)
						.and(QMultiplexingRatioVw.multiplexingRatioVw.versionId.eq( getSelectedVersionId()))).stream().findFirst().orElse(null)
				 ;
	}

	@Override
	protected String getReportTabTitle() {
		return "Mux Ratios";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Mux Ratio", "Edit  ", null, null,MultiplexingRatioCsvImportContainer.class,event);
		 }

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MULTIPLEXING_RATIO_SHOW_REPORT);
	}
	

}

