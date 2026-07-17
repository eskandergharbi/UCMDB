package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.service.view.InvBscService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.bsc.BscEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.bsc.InvBscViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvBscPage extends UcmdbAbstractPage<InvBsc, String> {

	private static final long serialVersionUID = 1L;
	
	private static final String EDIT_BSC = getTranslation("ucmdb.page.tab.edit.bsc");
	private static final String NEW_BSC = getTranslation("ucmdb.page.tab.add.bsc");

	public InvBscPage(InvBscService invEntityService, GMapOverlay googleMapOverlay) {
		super(invEntityService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvBscViewContainer.class, false, null, UcmdbActionConst.BSC_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return "BSCs";
	}

	@Override
	protected InvBsc loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvBscService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getObjectId(InvBsc selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);  
        buidTabBeforeEnter(NEW_BSC,EDIT_BSC, BscEditContainer.class, BscEditContainer.class, event);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BSC_SHOW_REPORT);
	}
}
