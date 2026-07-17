package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.service.view.InvAdmService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.AdmCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.AdmView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.adm.InvAdmEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.adm.InvAdmViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvAdmPage extends UcmdbAbstractPage<InvAdm, String> {

	private static final long serialVersionUID = -3979704491588503241L;

	private static final String ADMS = getTranslation("ucmdb.page.tab.adms");
	private static final String EDIT_ADM = getTranslation("ucmdb.page.tab.edit.adm");

	public InvAdmPage(InvAdmService invAdmService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invAdmService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvAdmViewContainer.class, false, null,
				UcmdbActionConst.ADM_SHOW_REPORT);
	}

	@Override
	protected InvAdm loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvAdmService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ADMS;
	}

	@Override
	protected String getObjectId(InvAdm selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(AdmView.NEW_ADM, EDIT_ADM, InvAdmEditContainer.class, InvAdmEditContainer.class, AdmCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ADM_SHOW_REPORT);
	}
}
