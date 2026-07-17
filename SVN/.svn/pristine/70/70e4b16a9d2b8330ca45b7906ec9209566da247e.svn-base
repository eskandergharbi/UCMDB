package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.service.view.InvXDSLBoxService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.XdslBoxCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.xdslbox.InvXDSLBoxEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslbox.InvXDSLBoxViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvXdslBoxPage extends UcmdbAbstractPage<InvXDSLBox, String> {

	private static final long serialVersionUID = 4970957966451851014L;

	private static final String XDSL_BOX = getTranslation("ucmdb.view.xdsl-box.report");
	private static final String EDIT_XDSL_BOX = getTranslation("ucmdb.page.tab.edit");

	public InvXdslBoxPage(InvXDSLBoxService invXDSLBoxService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invXDSLBoxService, googleMapOverlay);
		reportTab = openTab(XDSL_BOX, InvXDSLBoxViewContainer.class, false, null,
				UcmdbActionConst.XDSL_BOX_SHOW_REPORT);
		
	}

	@Override
	protected String getReportTabTitle() {
		return XDSL_BOX;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Xdsl Box", EDIT_XDSL_BOX, InvXDSLBoxEditContainer.class, InvXDSLBoxEditContainer.class,
				XdslBoxCsvImportContainer.class,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.XDSL_BOX_SHOW_REPORT);
	}
}
