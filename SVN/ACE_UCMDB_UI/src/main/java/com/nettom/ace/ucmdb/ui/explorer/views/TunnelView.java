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
import com.nettom.ace.ucmdb.ui.csvimport.containers.TunnelCsvImportContainer;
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

public class TunnelView extends GenericEntityCrudView<InvLogicalInterface, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_TUNNEL = getTranslation("ucmdb.view.network.new.tunnel");

	public TunnelView() {
		super(QInvLogicalInterface.invLogicalInterface,
				UcmdbServiceProvider.getInstance().getInvLogicalInterfaceService());

		StringPath versionId = QInvLogicalInterface.invLogicalInterface.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion())
				.and(QInvLogicalInterface.invLogicalInterface.dType.eq(UcmdbConstant.TUNNEL)));
		dataProvider.setFilter(p);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_TUNNEL);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_TUNNEL_GENERAL, param);
		});
		addImportCsvButton(TunnelCsvImportContainer.class);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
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
		addColumn(InvLogicalInterface::getVrf, "VRF_KEY", "VRF",
				QInvLogicalInterface.invLogicalInterface.vrf);
		addColumn(InvLogicalInterface::getDescription, "DESCRIPTION_KEY", "Description",
				QInvLogicalInterface.invLogicalInterface.description);
		addColumn(InvLogicalInterface::getPhysicalAddress, "MAC_KEY", "MAC",
				QInvLogicalInterface.invLogicalInterface.physicalAddress);
		addColumn(InvLogicalInterface::getProtocol, "PROTOCOL_KEY", "Protocol",
				QInvLogicalInterface.invLogicalInterface.protocol);
		addColumn(InvLogicalInterface::getDestination, "DESTINATION_KEY", "Destination",
				QInvLogicalInterface.invLogicalInterface.destination);
		addColumn(InvLogicalInterface::getPath, "PATH_KEY", "Path",
				QInvLogicalInterface.invLogicalInterface.path);
		addColumn(InvLogicalInterface::getMetric, "METRIC_KEY", "Metric",
				QInvLogicalInterface.invLogicalInterface.metric);
		addColumn(InvLogicalInterface::getInterfaceId, "INTERFACE_ID_KEY", "IterfaceID",
				QInvLogicalInterface.invLogicalInterface.interfaceId);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TUNNEL_LOGICAL_INTERFACE_REPORT);
	}
}