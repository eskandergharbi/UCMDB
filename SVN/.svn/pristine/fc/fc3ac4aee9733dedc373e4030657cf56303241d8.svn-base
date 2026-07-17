package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvVlan;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvVlan;
import com.nettom.ace.ucmdb.domain.service.view.InvVlanService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.csvimport.containers.VlanCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VLAN, layout = InventoryLayout.class)
public class VlanView extends GenericEntityCrudView<InvVlan, String> {

	private static final long serialVersionUID = 3151735972308585783L;

	private String exportPermission;

	public VlanView() {
		super(QInvVlan.invVlan, UcmdbServices.getInstance().getInvVlanService());
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(QInvVlan.invVlan.versionId,
				QInvVlan.invVlan.versionId.eq(selectedVersion.getIdVersion()));
		setFilter(p);
		addButtons();
	}

	public VlanView(InvVlanService service, PossibleNodeType possibleNodeType, String elementObjectId) {
		super(QInvVlan.invVlan, service);
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(QInvVlan.invVlan.versionId,
				QInvVlan.invVlan.versionId.eq(selectedVersion.getIdVersion()));
		setFilter(p);
		NepObject element = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType,
				elementObjectId, getSelectedVersionId());
		if (element != null) {
			Predicate q = filters.addFilter(QInvVlan.invVlan.nodeId, QInvVlan.invVlan.nodeId.eq(element.getId()));
			setFilter(q);
		}

		exportPermission = UcmdbActionConst.getVLANPermission(possibleNodeType).get("export");
		exportItem(exportPermission);
		addButtons();
	}

	public VlanView(InvVlanService service) {
		super(QInvVlan.invVlan, service);
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(QInvVlan.invVlan.versionId,
				QInvVlan.invVlan.versionId.eq(selectedVersion.getIdVersion()));
		setFilter(p);
		addButtons();
	}

	protected void addButtons() {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(VlanCsvImportContainer.class));
		addToolbarButton(importCsv);
	}

}
