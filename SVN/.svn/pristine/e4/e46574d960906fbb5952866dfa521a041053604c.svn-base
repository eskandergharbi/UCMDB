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
import com.nettom.ace.ucmdb.ui.views.container.threeglac.InvThreeGLacEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.threeglac.InvThreeGLacViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class ThreeGLocationAreaPage extends UcmdbAbstractPage<InvLocationArea, String> {

	private static final String THREEG_LAC = getTranslation("ucmdb.page.tab.threeg-lac-name");
	private static final String EDIT_THREEG_LAC = getTranslation("ucmdb.page.tab.threeg-lac-id");

	private static final long serialVersionUID = 861024365595813219L;

	public ThreeGLocationAreaPage(InvLocationAreaService invLocationAreaService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invLocationAreaService, googleMapOverlay);
		reportTab = openTab("3G Lac", InvThreeGLacViewContainer.class, false, null,
				UcmdbActionConst.THREEG_LAC_SHOW_REPORT);
	}

	@Override
	protected String getReportTabTitle() {
		return THREEG_LAC;
	}

	@Override
	protected String getObjectId(InvLocationArea selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvLocationArea loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvLocationAreaService().findThreeGByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New 3G Lac", EDIT_THREEG_LAC, InvThreeGLacEditContainer.class,
				InvThreeGLacEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_LAC_SHOW_REPORT);
	}
}
