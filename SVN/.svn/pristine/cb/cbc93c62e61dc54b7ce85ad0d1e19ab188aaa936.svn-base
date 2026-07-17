package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.service.view.InvLocationAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.twoglac.InvTwoGLacEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.twoglac.InvTwoGLacViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class TwoGLocationAreaPage extends UcmdbAbstractPage<InvLocationArea, String> {

	private static final String TWOG_LAC = getTranslation("ucmdb.page.tab.twog-lac");
	private static final String EDIT_TWOG_LAC = getTranslation("ucmdb.page.tab.edit.twog-lac");

	private static final long serialVersionUID = 5802786860434142854L;

	public TwoGLocationAreaPage(InvLocationAreaService invLocationAreaService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invLocationAreaService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvTwoGLacViewContainer.class, false, null,
				UcmdbActionConst.TWOG_LAC_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvLocationArea selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected String getReportTabTitle() {
		return TWOG_LAC;
	}

	@Override
	protected InvLocationArea loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvLocationAreaService().findTwoGByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New 2G Lac", EDIT_TWOG_LAC, InvTwoGLacEditContainer.class, InvTwoGLacEditContainer.class,
				event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_LAC_SHOW_REPORT);
	}
}
