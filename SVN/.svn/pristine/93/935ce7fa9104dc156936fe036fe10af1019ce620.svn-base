package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.domain.service.view.InvRepeaterService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.repeater.InvRepeaterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.repeater.RepeaterEditContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvRepeaterPage extends UcmdbAbstractPage<InvRepeater, String> {

	private static final long serialVersionUID = 5762097163952631071L;

	private static final String REPEATERS = getTranslation("ucmdb.page.tab.repeaters");
	private static final String EDIT_REPEATER = getTranslation("ucmdb.page.tab.edit.repeater");
	private static final String NEW_REPEATER = getTranslation("ucmdb.page.tab.new.repeater");

	public InvRepeaterPage(InvRepeaterService service,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(service, googleMapOverlay);
		reportTab = openTab(REPEATERS, InvRepeaterViewContainer.class, false, null,
				UcmdbActionConst.REPEATER_SHOW_REPORT);
	}

	@Override
	protected InvRepeater loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvRepeaterService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return REPEATERS;
	}

	@Override
	protected String getObjectId(InvRepeater selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(NEW_REPEATER, EDIT_REPEATER, RepeaterEditContainer.class, RepeaterEditContainer.class,
				event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.REPEATER_SHOW_REPORT);
	}
}
