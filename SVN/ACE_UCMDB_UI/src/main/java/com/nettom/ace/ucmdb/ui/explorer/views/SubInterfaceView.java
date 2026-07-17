package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvSubInterface;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvSubInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvSubInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.SubInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SUB_INTERFACE, layout = InventoryLayout.class)
public class SubInterfaceView extends GenericEntityCrudView<InvSubInterface, String> {

	private static final long serialVersionUID = 6612558014655112219L;

	public SubInterfaceView(InvSubInterfaceService service) {
		super(QInvSubInterface.invSubInterface, service);
		
		StringPath versionId = QInvSubInterface.invSubInterface.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
 		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_BTS);
		
		exportItem(UcmdbActionConst.EXPORT_SUB_INTERFACE);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SUB_INTERFACE_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(SubInterfaceCsvImportContainer.class);
		super.addButtons();
	}
}
