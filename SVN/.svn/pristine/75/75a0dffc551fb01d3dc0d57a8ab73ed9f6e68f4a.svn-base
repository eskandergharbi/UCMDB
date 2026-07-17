package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.domain.service.view.InvRoutingAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.threegrac.InvThreeGRacEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.threegrac.InvThreeGRacViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class ThreeGRoutingAreaPage extends UcmdbAbstractPage<InvRoutingArea, String> {

	private static final long serialVersionUID = -926177859895996705L;

	private static final String THREEG_RAC = getTranslation("ucmdb.page.tab.threeg-rac");
	private static final String EDIT_THREEG_RAC = getTranslation("ucmdb.page.tab.edit.threeg-rac");

	public ThreeGRoutingAreaPage(InvRoutingAreaService invRoutingAreaService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invRoutingAreaService, googleMapOverlay);
		reportTab = openTab(THREEG_RAC, InvThreeGRacViewContainer.class, false, null,
				UcmdbActionConst.THREEG_RAC_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvRoutingArea selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected String getReportTabTitle() {
		return THREEG_RAC;
	}

	@Override
	protected InvRoutingArea loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRoutingAreaService().findThreeGByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New 3G Rac", EDIT_THREEG_RAC, InvThreeGRacEditContainer.class,
				InvThreeGRacEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_RAC_SHOW_REPORT);
	}
}
