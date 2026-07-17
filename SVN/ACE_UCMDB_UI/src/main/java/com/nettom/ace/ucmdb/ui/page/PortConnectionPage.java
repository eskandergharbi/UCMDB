package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.PortConnection;
import com.nettom.ace.ucmdb.domain.service.physicalconfiguration.PortConnectionService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.PortConnectionCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.views.container.portconnection.PortConnectionViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class PortConnectionPage extends UcmdbAbstractPage<PortConnection, String> {

	private static final long serialVersionUID = 6670234979015333668L;

	private static final String PORT_CONNECTION = getTranslation("ucmdb.view.port.connection");

	public PortConnectionPage(PortConnectionService portConnectionService) {
		super(portConnectionService, null);

		reportTab = openTab(PORT_CONNECTION, PortConnectionViewContainer.class, false, null, UcmdbActionConst.PORT_CONNECTION);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + PORT_CONNECTION, "EDIT " + PORT_CONNECTION, null, null,
				PortConnectionCsvImportContainer.class, event);
	}

//	@Override
//	protected boolean canActivate() {
//		return SecurityUtils.isAccessGranted(UcmdbActionConst.NAMING_RULES_SHOW_REPORT);
//	}
}