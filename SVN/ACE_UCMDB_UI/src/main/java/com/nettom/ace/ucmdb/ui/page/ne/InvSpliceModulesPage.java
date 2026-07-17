package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.domain.service.view.InvSpliceModulesService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.splicemodules.InvSpliceModulesEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.splicemodules.InvSpliceModulesViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvSpliceModulesPage extends UcmdbAbstractPage<InvSpliceModules, String> {

	private static final long serialVersionUID = 6668194178916474686L;

	private static final String SPLICE_MODULES = getTranslation("ucmdb.view.splice.modules.report");

	public InvSpliceModulesPage(InvSpliceModulesService invSpliceModulesService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invSpliceModulesService, googleMapOverlay);
		reportTab = openTab(SPLICE_MODULES, InvSpliceModulesViewContainer.class, false, null,
				UcmdbActionConst.SPLICE_MODULE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvSpliceModules selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvSpliceModules loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvSpliceModulesService().findByNameAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return SPLICE_MODULES;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Splice Modules ", "Edit", InvSpliceModulesEditContainer.class,
				InvSpliceModulesEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SPLICE_MODULE_SHOW_REPORT);
	}
}