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
import com.nettom.ace.ucmdb.ui.views.container.twograc.InvTwoGRacEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.twograc.InvTwoGRacViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class TwoGRoutingAreaPage extends UcmdbAbstractPage<InvRoutingArea, String> {

	private static final long serialVersionUID = -2607431898444319959L;

	private static final String TWOG_RAC = getTranslation("ucmdb.page.tab.twog-rac");
	private static final String EDIT_TWOG_RAC = getTranslation("ucmdb.page.tab.edit.twog-rac");

	public TwoGRoutingAreaPage(InvRoutingAreaService invRoutingAreaService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invRoutingAreaService, googleMapOverlay);
		reportTab = openTab(getReportTabTitle(), InvTwoGRacViewContainer.class, false, null,
				UcmdbActionConst.TWOG_RAC_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvRoutingArea selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected String getReportTabTitle() {
		return TWOG_RAC;
	}

	@Override
	protected InvRoutingArea loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRoutingAreaService().findTwoGByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New 2G Rac", EDIT_TWOG_RAC, InvTwoGRacEditContainer.class, InvTwoGRacEditContainer.class,
				event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TWOG_RAC_SHOW_REPORT);
	}
}
