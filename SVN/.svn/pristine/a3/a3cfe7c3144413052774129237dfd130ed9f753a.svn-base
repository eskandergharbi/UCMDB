package com.nettom.ace.ucmdb.ui.page.ne;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.service.RsvpService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.RsvpCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.rsvp.RsvpViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class RsvpPage extends UcmdbAbstractPage<Rsvp, String> {

	private static final long serialVersionUID = 4477589001068605921L;

	public RsvpPage(RsvpService rsvpService, GMapOverlay googleMapOverlay) {
		super(rsvpService, googleMapOverlay);
		reportTab = openTab("Rsvp", RsvpViewContainer.class, false, null, UcmdbActionConst.RSVP_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(Rsvp selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected Rsvp loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getRsvpService().findByVersionIdAndObjectId(getSelectedVersionId(),
				editedelementId);
	}

	@Override
	protected String getReportTabTitle() {
		return "Rsvps";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Rsvp", "Edit  ", null, null, RsvpCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RSVP_SHOW_REPORT);
	}
}