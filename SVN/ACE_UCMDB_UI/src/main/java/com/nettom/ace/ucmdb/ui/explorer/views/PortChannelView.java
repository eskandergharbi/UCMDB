package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.mobinets.nep.vaadin.custom.ui.provider.QuerydslSelectDataProvider.CountSelectCallback;
import com.nettom.ace.ucmdb.domain.model.dto.nodeinterface.PortChannelDto;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPDataV6;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.csvimport.containers.PortChannelCsvImportContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;

public class PortChannelView extends GenericView<PortChannelDto> {
	private static final long serialVersionUID = 7996816549493782209L;

	private QInvLogicalInterface portChannelInterface = QInvLogicalInterface.invLogicalInterface;
	
	
	public PortChannelView() {
		addButtons();
	}

	@Override
	protected void setupGrid() {
		addColumn(PortChannelDto::getObjectId, "Node ObjectId", "Node ObjectId",
				QInvNetworkElement.invNetworkElement.objectId);
		addColumn(PortChannelDto::getNodeName, "Node Name", "Node Name", QInvNetworkElement.invNetworkElement.nodeName);
		addColumn(PortChannelDto::getNodeType, "Node Type", "Node Type", QInvNetworkElement.invNetworkElement.nodeType);
		addColumn(PortChannelDto::getInterfaceName, "getInterfaceName", "getInterfaceName",
				portChannelInterface.interfaceName);
		addColumn(PortChannelDto::getIpAdress, "Ip Address", "Ip Address", QIPData.iPData.ipAddress);
		addColumn(PortChannelDto::getSubnetMask, "Sub net mask", "Sub net mask", QIPData.iPData.mask);
		addColumn(PortChannelDto::getIpV6Adress, "Ip V6 Address", "Ip V6 Address", QIPDataV6.iPDataV6.ipAddress);
		addColumn(PortChannelDto::getInterfaceIndex, "Interface Index", "getInterfaceIndex",
				portChannelInterface.interfaceIndex);
		addColumn(PortChannelDto::getDeviceManagement, "Device Management", "DeviceManagement",
				portChannelInterface.isDeviceManagement);
		super.setupGrid();
	}

	@Override
	public List<Expression<?>> getExpression() {
		return Arrays.asList();
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(getSelectedVersionId())
				.and(portChannelInterface.dType.eq(UcmdbConstant.PORT_CHANNEL_INTERFACE));
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		return (int) UcmdbServiceProvider.getInstance().getNodeInterfaceService().getJPAQueryFactory()
				.from(portChannelInterface
				).innerJoin(QInvNetworkElement.invNetworkElement)
				.on(portChannelInterface.nodeId.eq(QInvNetworkElement.invNetworkElement.id))
				.where(predicate).fetchCount();
	}

	@Override
	public List<PortChannelDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(getSelectedVersionId())
				.and(portChannelInterface.dType.eq(UcmdbConstant.PORT_CHANNEL_INTERFACE));
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		QIPDataV6 localAdress = new QIPDataV6("localAdress");
		QInvNetworkElement networkElement = QInvNetworkElement.invNetworkElement;
		List<PortChannelDto> results = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getJPAQueryFactory()
				.select(Projections.constructor(PortChannelDto.class, portChannelInterface.id,
						portChannelInterface.interfaceName, portChannelInterface.interfaceIndex,
						portChannelInterface.nodeState, portChannelInterface.description,
						portChannelInterface.isDeviceManagement, portChannelInterface.versionId, networkElement.objectId,
						networkElement.nodeName, networkElement.nodeType, QIPData.iPData.ipAddress, QIPData.iPData.mask,
						QIPDataV6.iPDataV6.ipAddress, QIPDataV6.iPDataV6.prefix, localAdress.ipAddress,
						portChannelInterface.vrf, portChannelInterface.vlanId, portChannelInterface.physicalAddress,
						portChannelInterface.portChannelMode, portChannelInterface.destination

				)).from(portChannelInterface).innerJoin(networkElement)
				.on(portChannelInterface.nodeId.eq(networkElement.id)).leftJoin(QIPData.iPData)
				.on(portChannelInterface.ipDataId.eq(QIPData.iPData.id)).leftJoin(QIPDataV6.iPDataV6)
				.on(portChannelInterface.ipDataV6Id.eq(QIPDataV6.iPDataV6.id)).leftJoin(localAdress)
				.on(portChannelInterface.linkLocalAddress.eq(localAdress.id)).where(predicate)
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		return results;
	}

	private CountSelectCallback countCallback() {
		return new CountSelectCallback() {

			@Override
			public long apply(Predicate... filters) {
				BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(getSelectedVersionId());
				for (int i = 0; i < filters.length; i++) {
					predicate = predicate.and(filters[i]);
				}
				return (int) UcmdbServiceProvider.getInstance().getNodeInterfaceService().getJPAQueryFactory()
						.from(portChannelInterface)
						.innerJoin(QInvNetworkElement.invNetworkElement)
						.on(portChannelInterface.nodeId
								.eq(QInvNetworkElement.invNetworkElement.id))
						.where(predicate).fetchCount();
			}
		};
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PORT_SHOW_REPORT);
	}

	protected void addButtons() {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(PortChannelCsvImportContainer.class));
		addToolbarButton(importCsv);
	}
}
