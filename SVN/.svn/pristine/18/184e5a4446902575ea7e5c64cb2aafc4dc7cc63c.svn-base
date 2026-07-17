package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.service.view.InvXDSLSplitterService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.XdslBoxCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.XdslSplitterCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.XDSLSplitterView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.xdslbox.InvXDSLBoxEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslsplitter.InvXDSLSplitterEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslsplitter.InvXDSLSplitterViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvXDSLSplitterPage extends UcmdbAbstractPage<InvXDSLSplitter, String> {

	private static final long serialVersionUID = -1730133953600816131L;

	private static final String XDSL_SPLITTER = getTranslation("ucmdb.view.xdsl-splitter.report");
	private static final String EDIT_XDSL_SPLITTER = getTranslation("ucmdb.page.tab.edit.xdsl-splitter");

	public InvXDSLSplitterPage(InvXDSLSplitterService invXDSLSplitterService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invXDSLSplitterService, googleMapOverlay);
		reportTab = openTab(XDSL_SPLITTER, InvXDSLSplitterViewContainer.class, false, null,
				UcmdbActionConst.XDSL_SPLITTER_SHOW_REPORT);
		importCsvTab = createTab("Import Csv", XdslSplitterCsvImportContainer.class, false);
	}

	@Override
	protected String getObjectId(InvXDSLSplitter selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvXDSLSplitter loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvXdslSplitterService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return XDSL_SPLITTER;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Xdsl Splitter", EDIT_XDSL_SPLITTER, InvXDSLSplitterEditContainer.class, InvXDSLSplitterEditContainer.class,
				XdslSplitterCsvImportContainer.class,event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.XDSL_SPLITTER_SHOW_REPORT);
	}
}
