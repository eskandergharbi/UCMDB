package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.service.view.InvMscService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.MscCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.MscView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.msc.InvMscEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.msc.InvMscViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvMscPage extends UcmdbAbstractPage<InvMsc, String> {

	private static final long serialVersionUID = 3200245138980296345L;
	
	private static final String MSC = getTranslation("ucmdb.view.msc.report");
	private static final String EDIT_MSC = getTranslation("ucmdb.page.tab.edit.msc");

	public InvMscPage(InvMscService invMscService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invMscService, googleMapOverlay);
		reportTab = openTab(MSC, InvMscViewContainer.class, false, null, UcmdbActionConst.MSC_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvMsc selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvMsc loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvMscService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}
 
	@Override
	protected String getReportTabTitle() {
		return MSC;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(MscView.NEW_MSC,EDIT_MSC,InvMscEditContainer.class,InvMscEditContainer.class, MscCsvImportContainer.class,event);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.MSC_SHOW_REPORT);
	}
}
