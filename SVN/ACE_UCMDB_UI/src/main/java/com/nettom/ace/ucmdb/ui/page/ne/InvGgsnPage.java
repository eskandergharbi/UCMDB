package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.service.view.InvGgsnService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.GgsnCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.GgsnView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ggsn.InvGgsnEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.ggsn.InvGgsnViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvGgsnPage extends UcmdbAbstractPage<InvGgsn, String> {

	private static final long serialVersionUID = -210533984114474917L;

	private static final String GGSN = getTranslation("ucmdb.page.tab.ggsn");
	private static final String EDIT_GGSN = getTranslation("ucmdb.page.tab.edit.ggsn");

	public InvGgsnPage(InvGgsnService invGgsnService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invGgsnService, googleMapOverlay);
		reportTab = openTab(GGSN, InvGgsnViewContainer.class, false, null, UcmdbActionConst.GGSN_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvGgsn selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvGgsn loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvGgsnService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return GGSN;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(GgsnView.NEW_GGSN, EDIT_GGSN, InvGgsnEditContainer.class, InvGgsnEditContainer.class,GgsnCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.GGSN_SHOW_REPORT);
	}
}
