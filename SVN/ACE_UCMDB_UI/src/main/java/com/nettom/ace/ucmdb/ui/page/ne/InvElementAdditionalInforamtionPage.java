package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.service.view.InvAdditionalInformationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.elementadditionalinformation.InvElementAdditionalInformationViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvElementAdditionalInforamtionPage extends NetworkElementPage<InvAdditionalInformation, String> {

	private static final long serialVersionUID = 1L;

	private static final String ELEMENT_ADDITIONAL_INFORMATION = getTranslation(
			"ucmdb.page.tab.element.additional.information");

	public InvElementAdditionalInforamtionPage(
			InvAdditionalInformationService invAdditionalInformationService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invAdditionalInformationService, googleMapOverlay);
		reportTab = openTab(ELEMENT_ADDITIONAL_INFORMATION,
				InvElementAdditionalInformationViewContainer.class, false,
				canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return ELEMENT_ADDITIONAL_INFORMATION;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ADDITIONAL_INFORMATION_SHOW_REPORT);
	}
}
