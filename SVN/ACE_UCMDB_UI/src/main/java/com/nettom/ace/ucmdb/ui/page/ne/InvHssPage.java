package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.service.view.InvHssService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.HssView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.hss.InvHssEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.hss.InvHssViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvHssPage extends UcmdbAbstractPage<InvHss, String> {

	private static final long serialVersionUID = 4316441229916211131L;

	private static final String HSS = getTranslation("ucmdb.view.hss.report");
	private static final String EDIT_HSS = getTranslation("ucmdb.page.tab.edit.hss");

	public InvHssPage(InvHssService invHssService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invHssService, googleMapOverlay);
		reportTab = openTab(HSS, InvHssViewContainer.class, false, null, UcmdbActionConst.HSS_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvHss selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvHss loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvHssService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return HSS;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(HssView.NEW_HSS, EDIT_HSS, InvHssEditContainer.class, InvHssEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HSS_SHOW_REPORT);
	}
}
