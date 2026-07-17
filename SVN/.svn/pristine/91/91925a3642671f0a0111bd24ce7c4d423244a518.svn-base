package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.TransmissionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.transmissionlink.InvTrLinkContainer;
import com.nettom.ace.ucmdb.ui.views.container.transmissionlink.TransmissionLinkEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvTransmissionLinkPage extends UcmdbAbstractPage<InvTransmissionLink, String> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_TRLINK = getTranslation("ucmdb.invTrLinkPage.editTrLink");

	public InvTransmissionLinkPage(InvTransmissionLinkService invTransmissionLinkService, GMapOverlay googleMapOverlay) {
		super(invTransmissionLinkService, googleMapOverlay);
		reportTab = openTab(UcmdbConstant.TRANSMISSION_LINKS, InvTrLinkContainer.class, false, canActivate());
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.TRANSMISSION_LINKS;
	}

	@Override
	protected InvTransmissionLink loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvTransmissionLinkService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getObjectId(InvTransmissionLink selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Transmission Link", EDIT_TRLINK, TransmissionLinkEditContainer.class,
				TransmissionLinkEditContainer.class,TransmissionCsvImportContainer.class,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRANSMISSION_LINK_SHOW_REPORT);
	}
}
