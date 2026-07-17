package com.nettom.ace.ucmdb.ui.page.staticelement;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveElementService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.PassiveNodeCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.PassiveNodeEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.PassiveNodeViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

/**
 *
 * @author Manita
 *
 */
@ParentLayout(InventoryLayout.class)
public class PassiveNodePage extends UcmdbAbstractPage<InvPassiveElement, String> {

	private static final long serialVersionUID = 1L;

	public PassiveNodePage(InvPassiveElementService entityService, GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), PassiveNodeViewContainer.class, false, null,
				UcmdbActionConst.PASSIVE_NODE_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.PASSIVE_NODE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Passive Node", "Edit", PassiveNodeEditContainer.class, PassiveNodeEditContainer.class,
				PassiveNodeCsvImportContainer.class,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PASSIVE_NODE_SHOW_REPORT);
	}
}
