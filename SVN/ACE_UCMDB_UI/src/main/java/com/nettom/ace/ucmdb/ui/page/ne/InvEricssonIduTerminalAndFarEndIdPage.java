package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.service.view.InvIduService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.EricssonIduTerminalAndFarEndIdCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvEricssonIduTerminalAndFarEndIdPage extends UcmdbAbstractPage<InvIdu, String> {

	private static final long serialVersionUID = -6374629992665126073L;

	private static final String ERICSSON_TERMINAL = getTranslation("ucmdb.view.ericsson.terminal.far.end.id");
	private static final String EDIT_IDU = getTranslation("ucmdb.page.tab.edit.idu");

	public InvEricssonIduTerminalAndFarEndIdPage(InvIduService InvIduService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(InvIduService, googleMapOverlay);
		openTab(getReportTabTitle(), InvIduViewContainer.class, false, null, UcmdbActionConst.IDU_SHOW_REPORT);
	}

	@Override
	protected InvIdu loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvIduService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return ERICSSON_TERMINAL;
	}

	@Override
	protected String getObjectId(InvIdu selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Router", EDIT_IDU, InvIduEditContainer.class, InvIduEditContainer.class,
				EricssonIduTerminalAndFarEndIdCsvImportContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IDU_SHOW_REPORT);
	}
}