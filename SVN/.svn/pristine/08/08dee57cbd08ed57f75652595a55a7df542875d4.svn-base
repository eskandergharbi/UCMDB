package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.service.view.InvWdmService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.WdmCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.wdm.InvWdmEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.wdm.InvWdmViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvWdmPage extends UcmdbAbstractPage<InvWdm, String> {

	private static final long serialVersionUID = -232287601238209699L;

	private static final String WDM = getTranslation("ucmdb.page.tab.wdm");
	private static final String EDIT_WDM = getTranslation("ucmdb.page.tab.edit.wdm");
	private static final String NEW_WDM = getTranslation("ucmdb.view.wdm.add-buttom");

	public InvWdmPage(InvWdmService invWdmService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invWdmService, googleMapOverlay);
		reportTab = openTab(WDM, InvWdmViewContainer.class, false, null, UcmdbActionConst.WDM_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvWdm selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvWdm loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvWdmService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return WDM;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_WDM, EDIT_WDM, InvWdmEditContainer.class, InvWdmEditContainer.class, WdmCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.WDM_SHOW_REPORT);
	}
}
