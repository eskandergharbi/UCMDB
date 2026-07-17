package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.service.view.InvRanBsNodeService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RanBsCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.RanBsNodeView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ranbs.RanBsVNodeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ranbs.RanBsNodeEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvRanBsNodePage extends UcmdbAbstractPage<InvRanBsNode, String> {

	private static final long serialVersionUID = -4219764833563276930L;

	private static final String RANBSS = getTranslation("ucmdb.page.tab.ranbs");
	private static final String EDIT_RANBS = getTranslation("ucmdb.page.tab.edit.ranbs");

	public InvRanBsNodePage(InvRanBsNodeService invRanbsService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invRanbsService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), RanBsVNodeViewContainer.class, false, null,
				UcmdbActionConst.RAN_BS_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return RANBSS;
	}

	@Override
	protected InvRanBsNode loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getObjectId(InvRanBsNode selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(RanBsNodeView.NEW_RANBS, EDIT_RANBS, RanBsNodeEditContainer.class,
				RanBsNodeEditContainer.class,RanBsCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RAN_BS_SHOW_REPORT);
	}
}
