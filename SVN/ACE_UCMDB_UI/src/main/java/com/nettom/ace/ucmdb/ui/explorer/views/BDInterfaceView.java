package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.BDInterfaceCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class BDInterfaceView extends GenericEntityCrudView<InvLogicalInterface, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_BRIDGE_DOMAIN_INTERFACE = getTranslation(
			"ucmdb.view.network.new.bridge.domain.interface");

	public BDInterfaceView() {
		super(QInvLogicalInterface.invLogicalInterface,
				UcmdbServiceProvider.getInstance().getInvLogicalInterfaceService());

		StringPath versionId = QInvLogicalInterface.invLogicalInterface.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion())
				.and(QInvLogicalInterface.invLogicalInterface.dType.eq(UcmdbConstant.BRIDGE_DOMAIN_INTERFACE)));
		dataProvider.setFilter(p);

		exportItem("EXPORT_BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE");
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_BRIDGE_DOMAIN_INTERFACE);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_BRIDGE_DOMAIN_INTERFACE_GENERAL, param);
		});
//		addToolbarButton(newBtn);
		addImportCsvButton(BDInterfaceCsvImportContainer.class);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
//		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("static_element/bridgedomaininterface/" + element.getSubscribreNumber() + "/general");
//		}, (element) -> deleteInvLogicalInterface(element), true);
		super.setupGrid();

		addColumn(InvLogicalInterface::getNodeObjectId, "OBJECT_ID_KEY", "Object Id",
				QInvLogicalInterface.invLogicalInterface.nodeObjectId);
		addColumn(InvLogicalInterface::getNodeName, "NAME_KEY", "Name",
				QInvLogicalInterface.invLogicalInterface.nodeName);
		addColumn(InvLogicalInterface::getNodeType, "NODE_TYPE_KEY", "Node Type",
				QInvLogicalInterface.invLogicalInterface.nodeType);
		addColumn(InvLogicalInterface::getInterfaceName, "INTERFACE_KEY", "Interface",
				QInvLogicalInterface.invLogicalInterface.interfaceName);
		addColumn(InvLogicalInterface::getIpAddress, "IP_ADDRESS_KEY", "Ip Address",
				QInvLogicalInterface.invLogicalInterface.ipAddress);
		addColumn(InvLogicalInterface::getMask, "MASK_KEY", "Subnet Mask",
				QInvLogicalInterface.invLogicalInterface.mask);
		addColumn(InvLogicalInterface::getIpAddressV6, "IP_V6_ADDRESS_KEY", "IPV6 Address",
				QInvLogicalInterface.invLogicalInterface.ipAddressV6);
		addNumberColumn(InvLogicalInterface::getPrefix, "PREFIX_KEY", "Prefix",
				QInvLogicalInterface.invLogicalInterface.prefix);
		addColumn(InvLogicalInterface::getIpAddressV6, "LINK_LOCAL_ADDRESS_KEY", "Link Local Address",
				QInvLogicalInterface.invLogicalInterface.linkLocalAddress);
		addColumn(InvLogicalInterface::getAdminStatus, "ADMIN_STATE_KEY", "Admin State",
				QInvLogicalInterface.invLogicalInterface.adminStatus);
		addColumn(InvLogicalInterface::getNodeState, "NODE_STATE_KEY", "Line State",
				QInvLogicalInterface.invLogicalInterface.nodeState);
		addColumn(InvLogicalInterface::getVrf, "VRF_KEY", "VRF", QInvLogicalInterface.invLogicalInterface.vrf);
		addColumn(InvLogicalInterface::getDescription, "DESCRIPTION_KEY", "Description",
				QInvLogicalInterface.invLogicalInterface.description);
		addColumn(InvLogicalInterface::getPhysicalAddress, "MAC_KEY", "MAC",
				QInvLogicalInterface.invLogicalInterface.physicalAddress);
		addColumn(InvLogicalInterface::getVlanId, "VLAN_ID_KEY", "S-VLAN",
				QInvLogicalInterface.invLogicalInterface.vlanId);
		addColumn(InvLogicalInterface::getCvlanId, "CVLAN_ID_KEY", "C-VLAN",
				QInvLogicalInterface.invLogicalInterface.cvlanId);
		addColumn(InvLogicalInterface::getVlanSetTrunk, "VLAN_SET_TRUNK_KEY", "Vlan Trunk",
				QInvLogicalInterface.invLogicalInterface.vlanSetTrunk);
		addColumn(InvLogicalInterface::getPortCaption, "NODE_INTERFACE_KEY", "Node Interface",
				QInvLogicalInterface.invLogicalInterface.portCaption);
		addColumn(InvLogicalInterface::getPortChannelMode, "PORT_CHANNEL_MODE_KEY", "Channel Mode",
				QInvLogicalInterface.invLogicalInterface.portChannelMode);
	}

	private void deleteInvLogicalInterface(InvLogicalInterface invLogicalInterface) {
		try {
//			UcmdbServices.getInstance().getSubscriberService().deleteNetworkServiceInfo(invLogicalInterface);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_REPORT);
	}
}