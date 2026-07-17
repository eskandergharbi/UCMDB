package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.ippool.IPPoolDto;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommand;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QNEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameterInstance;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.QosConfigurationItemService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;

public class IPPoolView extends GenericView<IPPoolDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 536130671950965653L;

	public IPPoolView() {
		getStyle().set("border", "none");
		getStyle().set("padding", "0.357rem");
	}

	@Override
	protected List<Expression<?>> getExpression() {
		QIPData qipData = QIPData.iPData;
		QNpsZone qZone = QNpsZone.npsZone;
		QInvNetworkElement qElement = QInvNetworkElement.invNetworkElement;

		return Arrays.asList(qipData.ipAddress, qipData.mask, qipData.ipStatus, qipData.requester, qipData.assignedBy,
				qipData.date, qZone.name, qElement.siteName, qElement.objectId, qElement.nodeName);
	}

	@Override
	public long count(Predicate... filters) {
		long count = 0;
		try {
			// getting necessary info
			List<Tuple> dataTuples = getTupleList(filters);
			// get ip pool data size
			count = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getIPPoolData(dataTuples).size();
		} catch (Exception e) {
			getLogger().warn(e.getMessage(), e);
			NotificationManager.showErrorNotification(e.getMessage(), e);
		}
		return count;
	}

	@Override
	public List<IPPoolDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		List<IPPoolDto> ipPoolDtoList = new ArrayList<IPPoolDto>();
		try {
			// getting necessary info
			List<Tuple> dataTuples = getTupleList(filters);
			// get ip pool data
			List<IPData> ipDataList = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getIPPoolData(dataTuples);
			// fill remaining data of the IPPoolDto
			fillIpPoolDtoList(ipPoolDtoList, ipDataList);		
		} catch (Exception e) {
			getLogger().warn(e.getMessage(), e);
			NotificationManager.showErrorNotification(e.getMessage(), e);
		}
		return ipPoolDtoList;
	}

	@Override
	protected void setupGrid() {
		addColumn(IPPoolDto::getIpAddress, "IP_ADDRESS", "IP Address", QIPData.iPData.ipAddress);
		addColumn(IPPoolDto::getMask, "MASK", "Mask", QIPData.iPData.mask);
		addColumn(IPPoolDto::getStatusName, "STATUS", "Status", QIPData.iPData.ipStatus);
		addColumn(IPPoolDto::getNetworkIp, "NETWORK_IP", "Network IP", null);
		addColumn(IPPoolDto::getBroadcast, "BROADCAST_ IP", "Broadcast IP", null);
		addColumn(IPPoolDto::getRequester, "REQUESTER", "Requester", QIPData.iPData.requester);
		addColumn(IPPoolDto::getAssignedBy, "ASSIGNED_BY", "Assigned By", QIPData.iPData.assignedBy);
		addColumn(IPPoolDto::getZone, "ZONE", "Zone", QNpsZone.npsZone.name);
		addColumn(IPPoolDto::getDate, "DATE", "Date", QIPData.iPData.date);

		addColumn(IPPoolDto::getSite, "SITE", "Site", QInvNetworkElement.invNetworkElement.siteName);
		addColumn(IPPoolDto::getNodeObjectId, "NODE", "Node", QInvNetworkElement.invNetworkElement.objectId);
		addColumn(IPPoolDto::getNodeName, "NODE_NAME", "Node Name", QInvNetworkElement.invNetworkElement.nodeName);
		addColumn(IPPoolDto::getVlan, "VLAN", "Vlan", null);
		super.setupGrid();
		setPadding(false);
		setMargin(false);
	}
	
	// returns the List of Tuples that contain for each tuple:
	// a configId, commandId of a commandInstance, displayName of a parameter, parameter value of a parameter instance 
	private List<Tuple> getTupleList(Predicate... filters){
		QNEConfigurationItem neConfigurationItem = QNEConfigurationItem.nEConfigurationItem;
		QCommandInstance commandInstance = QCommandInstance.commandInstance;
		QCommand command = QCommand.command;
		QParameterInstance parameterInstance = QParameterInstance.parameterInstance;
		QParameter parameter = QParameter.parameter;
		QRouter router = QRouter.router;
		JPAQueryFactory queryFactory = UcmdbServiceProvider.getInstance().getRouterService().getJPAQueryFactory();
		String versionId = getSelectedVersionId();
		QosConfigurationItemService qosService = UcmdbServiceProvider.getInstance().getQosConfigurationItemService();
		BooleanExpression predicate = neConfigurationItem.neId
				.in(queryFactory.select(router.id).from(router).where(router.versionId.eq(versionId)))
				.and(neConfigurationItem.versionId.eq(versionId)).and(command.category.equalsIgnoreCase(qosService.CATEGORY_IP_POOL))
				.and(parameter.displayName.in(qosService.POOL_NAME, qosService.MASK,qosService.IP_ADDRESS, qosService.START_IP, qosService.END_IP))
				.and(commandInstance.command.upper().in(qosService.COMMAND_GATEWAY, qosService.COMMAND_SECTION));

		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}

		// getting necessary info
		return queryFactory
				.select(neConfigurationItem.id, commandInstance.command, parameter.displayName,
						parameterInstance.parameterValue)
				.from(commandInstance).innerJoin(neConfigurationItem)
				.on(commandInstance.qosConfigurationItem.eq(neConfigurationItem.id)).innerJoin(command)
				.on(command.id.eq(commandInstance.command)).innerJoin(parameterInstance)
				.on(parameterInstance.commandInstance.eq(commandInstance.id)).innerJoin(parameter)
				.on(parameter.id.eq(parameterInstance.parameter)).where(predicate)
				.orderBy(neConfigurationItem.id.asc(), commandInstance.command.asc(),
						parameterInstance.parameterValue.asc())
				.fetch();	
	}

	private boolean handleByHsrp(IPPoolDto ipPoolDto, IPData ipData, String versionId, VersionService versionService) {
		UcmdbServiceProvider serviceProvider = UcmdbServiceProvider.getInstance();
		Hsrp hsrp = serviceProvider.getHsrpService().getHsrpByVersionIdAndIp(versionId, ipData.getIpAddress());
		if (hsrp == null)
			return false;

		List<HsrpRecord> hsrpRecords = serviceProvider.getHsrpRecordService().findByHsrpId(hsrp.getId());
		for (HsrpRecord hsrpRecord : hsrpRecords) {
			String interfaceId = hsrpRecord.getNepInterfaceId();
			String parentInterfacId = hsrpRecord.getParentInterfaceId();
			if (interfaceId != null && !interfaceId.isEmpty()) {
				NodeInterfaceBean hsrpInterface = null;
				if (parentInterfacId == null || parentInterfacId.isEmpty()) {
					hsrpInterface = versionService.getNodeInterfaceBean(versionId, interfaceId);
				} else {
					hsrpInterface = versionService.getNodeInterfaceBean(versionId, parentInterfacId);
				}

				InvNetworkElement invNetworkElement = null;
				InvNode node = null;
				LogicalInterface loopbackInterface = null;

				if (hsrpInterface == null) {
					if (parentInterfacId == null || parentInterfacId.isEmpty()) {
						loopbackInterface = serviceProvider.getLogicalInterfaceService()
								.findByIdAndVersionId(interfaceId, versionId);
						if (null == loopbackInterface)
							continue;
					} else {
						loopbackInterface = serviceProvider.getLogicalInterfaceService()
								.findByIdAndVersionId(parentInterfacId, versionId);
						if (null == loopbackInterface)
							continue;
					}

					invNetworkElement = serviceProvider.getInvNetworkElementService().findByVersionIdAndId(versionId,
							loopbackInterface.getNodeId());
				} else {
					node = hsrpInterface.getNode();
				}

				if (invNetworkElement != null) {
					ipPoolDto.setNodeObjectId(invNetworkElement.getObjectId());
					ipPoolDto.setNodeName(invNetworkElement.getNodeName());
					ipPoolDto.setSite(invNetworkElement.getSiteName());
				} else if (node != null) {
					ipPoolDto.setNodeObjectId(node.getObjectId());
					ipPoolDto.setNodeName(node.getName());
					ipPoolDto.setSite(node.getSiteName());
				} else {
					continue;
				}

				ipPoolDto.setVlan(hsrpRecord.getVlanId() != null ? hsrpRecord.getVlanId().toString() : "");
			}
		}
		return true;
	}
	
	private void fillIpPoolDtoList(List<IPPoolDto> ipPoolDtoList, List<IPData> ipDataList) {
		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();
		String versionId = getSelectedVersionId();
		for (IPData ipData : ipDataList) {
			IPPoolDto ipPoolDto = new IPPoolDto();
			ipPoolDto.setIpAddress(ipData.getIpAddress());
			ipPoolDto.setMask(ipData.getMask());
			ipPoolDto.setStatus(ipData.getIpStatus());
			IPSubnetUtils ipSubnetUtils = null;
			if (!ipData.getMask().equals("255.255.255.255"))
				ipSubnetUtils = new IPSubnetUtils(ipData.getIpAddress(), ipData.getMask());
			if (ipSubnetUtils != null) {
				ipPoolDto.setNetworkIp(ipSubnetUtils.getInfo().getNetworkAddress());
				ipPoolDto.setBroadcast(ipSubnetUtils.getInfo().getBroadcastAddress());
			}

			handleByHsrp(ipPoolDto, ipData, versionId, versionService);
			ipPoolDtoList.add(ipPoolDto);
		}
	}
}
