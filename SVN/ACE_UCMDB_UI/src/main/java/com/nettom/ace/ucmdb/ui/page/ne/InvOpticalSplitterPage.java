package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.service.view.InvOpticalSplitterService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OpticalSplitterCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.opticalsplitter.InvOpticalSplitterEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.opticalsplitter.InvOpticalSplitterViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvOpticalSplitterPage extends UcmdbAbstractPage<InvOpticalSplitter, String> {

	private static final long serialVersionUID = 4476492660144021161L;

	private static final String OPTICAL_SPLITTER = getTranslation("ucmdb.view.optical-splitter.report");
	private static final String EDIT_OPTICAL_SPLITTER = getTranslation("ucmdb.page.tab.edit.optical-splitter");

	public InvOpticalSplitterPage(InvOpticalSplitterService invOpticalSplitterService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invOpticalSplitterService, googleMapOverlay);
		
		reportTab = openTab(OPTICAL_SPLITTER, InvOpticalSplitterViewContainer.class, false, null,
				UcmdbActionConst.OPTICAL_SPLITTER_SHOW_REPORT);
//		importCsvTab = createTab("Import Csv", InvOpticalSplitterViewContainer.class, false);
	}

	@Override
	protected String getObjectId(InvOpticalSplitter selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvOpticalSplitter loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvOpticalSplitterService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return OPTICAL_SPLITTER;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Optical Splitter", EDIT_OPTICAL_SPLITTER, InvOpticalSplitterEditContainer.class,
				InvOpticalSplitterEditContainer.class, OpticalSplitterCsvImportContainer.class ,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OPTICAL_SPLITTER_SHOW_REPORT);
	}
}
