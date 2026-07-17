package com.nettom.ace.ucmdb.domain.service;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import javax.persistence.EntityNotFoundException;

import org.apache.commons.validator.routines.InetAddressValidator;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.TrafficReportDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.Roles;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPRange;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IpInterfaceProtocol;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QVrf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.ELineLogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalHop;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.TunnelTraffic;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.network.Affinity;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.routeutils.TrafficUtils;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.PIUtil;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.BDInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortChannelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.RingInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface.SubInterfaceRole;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.TunnelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VlanInterface;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.npt.ipinterfaceprotocol.IpInterfaceProtocolInformation;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QOspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.utils.IPAddressValidationUtils;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.vlan.QReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.Vlan;
import com.nettom.ace.ucmdb.domain.repository.version.LogicalInterfaceRepository;
import com.nettom.ace.ucmdb.domain.service.vlan.ReservedVlanService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.IPAddressV6Validation;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class LogicalInterfaceService
		extends UcmdbGenericEntityService<LogicalInterface, String, LogicalInterfaceRepository> {
	private static Logger log = Logger.getLogger(LogicalInterfaceService.class);
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private ServiceInstanceInterfaceService serviceInstanceInterfaceService;
	@Autowired
	private SubInterfaceService subInterfaceService;
	@Autowired
	private OspfService ospfService;
	@Autowired
	private HsrpRecordService hsrpRecordService;
	@Autowired
	private IsisInterfaceConfigurationService isisInterfaceConfigurationService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private IPDataService iPDataService;
	@Autowired
	private IPDataV6Service iPDataV6Service;
	@Autowired
	private IPRangeService iPRangeService;
	@Autowired
	private RoleService roleService;
	@Autowired
	private HsrpService hsrpService;
	@Autowired
	private VpnService vpnService;
	@Autowired
	private VrfService vrfService;
	@Autowired
	private RouteMapService routeMapService;
	@Autowired
	private ReservedVlanService reservedVlanService;
	@Autowired
	private VlanService vlanService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private NeighborRecordService neighborRecordService;
	@Autowired
	private TunnelTrafficService tunnelTrafficService;

	@Autowired
	private AffinityService affinityService;

	public List<LogicalInterface> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}

	public void deleteLoopbackInterfacesForNode(String nodeId, String versionId, PossibleNodeType nodeType)
			throws UcmdbException {
		List<LogicalInterface> loopbakcInterfaces = findByNodeIdAndVersionId(nodeId, versionId);
		if (loopbakcInterfaces != null && !loopbakcInterfaces.isEmpty())
			for (LogicalInterface loopBackInterface : loopbakcInterfaces)
				deleteLoopBackInterface(loopBackInterface.getId(), versionId, false, nodeType);
	}

	public void deleteLoopBackInterface(String loopBackInterfaceId, String versionId, boolean forceDelete,
			PossibleNodeType nodeType) throws UcmdbException {

		LogicalInterface loopBackInterface = loadById(loopBackInterfaceId);
		if (loopBackInterface != null) {
			List<NodeInterface> interfacesListBean = nodeInterfaceService.findByVersionIdAndId(versionId,
					loopBackInterfaceId);
			if (interfacesListBean != null && interfacesListBean.size() != 0) {
				if (forceDelete) {
					for (NodeInterface nodeInterfaceBean : interfacesListBean) {
						nodeInterfaceBean.setPortChannelId(null);
						// getAddPersister().addNodeInterface(nodeInterfaceBean.getNptView());
					}
				} else
					throw new UcmdbException(
							UcmdbI18nManager.getTextParam("ucmdb.exception.portChannel.associated.to.nodeinterfaces",
									loopBackInterface.getInterfaceName()));
			}
			if (loopBackInterface instanceof BDInterface) {
				boolean bdiIsUsed = versionService.checkIfBDInterfaceIsUsed(versionId, loopBackInterfaceId,
						loopBackInterface.getNodeId(), nodeType);
				if (bdiIsUsed) {
					if (forceDelete) {
						List<NodeInterface> nodeInterfaces = nodeInterfaceService.findByVersionIdAndId(versionId,
								loopBackInterface.getNodeId());
						if (nodeInterfaces != null) {
							for (NodeInterface nodeInterfaceBean : nodeInterfaces) {
								Set<ServiceInstanceInterface> serviceInstanceInterfaces = new HashSet<>();
								for (ServiceInstanceInterface serviceIns : serviceInstanceInterfaceService
										.findByNodeInterfaceId(nodeInterfaceBean.getId())) {
									if (serviceIns.getBridgeDomain() != null
											&& serviceIns.getBridgeDomain().equals(loopBackInterfaceId))
										serviceInstanceInterfaces.add(serviceIns);
								}
								if (serviceInstanceInterfaces.size() > 0) {
									for (ServiceInstanceInterface serviceIns : serviceInstanceInterfaces) {
										serviceInstanceInterfaceService.delete(serviceIns);
									}

								}
							}
						}
					} else
						throw new UcmdbException(UcmdbI18nManager.getTextParam(
								"ucmdb.exception.bdInterface.associated.to.serviceInstanceInterfaces",
								loopBackInterface.getInterfaceName()));
				}
			}

			subInterfaceService.removeSubInterfaces(loopBackInterface.getNodeId(), loopBackInterface, versionId,
					nodeType);

			subInterfaceService.deleteIpInterfaceProtocolByInterfaceId(loopBackInterface.getNodeId(),
					loopBackInterface.getId(), versionId, nodeType);

			// versionService.getOspfByNepInterfaceId(versionId,loopBackInterfaceId);

			Ospf ospf = versionService.getOspfByNepInterfaceId(versionId, loopBackInterfaceId);
			if (ospf != null) {
				ospfService.deleteOspf(loopBackInterface.getNodeId(), loopBackInterface.getId(), versionId, nodeType);
			}
			// delete Hsrp
			hsrpRecordService.deleteHsrpRecord(loopBackInterface.getId(), null, versionId);

			// Isis Interface Configuration
			isisInterfaceConfigurationService.findByNodeIdAndVersionId(loopBackInterfaceId, versionId);

			ipAddressingService.deleteIpNode(loopBackInterface.getId(), versionId);

			logicalCircuitService.deleteLogicalCircuitForInterface(versionId, loopBackInterface.getId());

			versionService._considerDecomission(AuthenticationUtils.getUserName(), versionId,
					loopBackInterface.getNodeId(), loopBackInterface);
			delete(loopBackInterface);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
	}
    @Transactional
	public void saveOamIp(String oamip, InvNode node, String versionId) throws UcmdbException {
		String mask = null;
		if (oamip != null && !(oamip.isEmpty()))
			mask = "255.255.255.0";
		LogicalInterface nodevirtualInterface = versionService.getOamInterface(versionId, node.getId());
		LogicalInterface logicalInterface = null;
		if (nodevirtualInterface == null)
			logicalInterface = new LogicalInterface();
		else
			logicalInterface = (LogicalInterface) nodevirtualInterface.clone();
		logicalInterface.setInterfaceName(LogicalInterface.OAM_IP);
		logicalInterface.setLogicalInterfaceType(LogicalInterfaceType.LOOPBACK);
		logicalInterface.setNodeId(node.getId());
		logicalInterface.setNodeType(node.getNodeType());
		logicalInterface.setNodeState(UserTypes.InterfaceState.UP);
		// logicalInterface.setAdminStatus(UserTypes.AdminStatus.NOSHUTDOWN);

		if (oamip != null && !oamip.trim().isEmpty() && IPAddressValidationUtils.validateAddressFormat(oamip)) {
			IPData nodeIpData = new IPData();
			nodeIpData.setIpAddress(oamip);
			nodeIpData.setGateway(null);
			nodeIpData.setMask(mask);
			logicalInterface.setIpData(nodeIpData.getId());
		}

		if (nodevirtualInterface == null) {
			try {
				saveLogicalInterface(logicalInterface.toInvLogicalInterface(), null, null, versionId, false, false,
						true);
			} catch (UcmdbException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (UcmdbWarning e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else {
			try {
				saveLogicalInterface(logicalInterface.toInvLogicalInterface(), null, null, versionId, false, false,
						true);
			} catch (UcmdbException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (UcmdbWarning e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	

	public List<LogicalInterface> findByNodeIdAndVersionIdAndName(String nodeId, String versionId, String name) {
		return getRepository().findByNodeIdAndVersionIdAndInterfaceName(nodeId, versionId, name);
	}

	public List<LogicalInterface> findByNodeIdAndDeviceManagement(String versionId, String nodeId,
			boolean deviceManagement) {

		return findAnyMatching(
				QLogicalInterface.logicalInterface.versionId.eq(versionId).and(QLogicalInterface.logicalInterface.nodeId
						.eq(nodeId).and(QLogicalInterface.logicalInterface.deviceManagement.eq(deviceManagement))));
	}

	public LogicalInterface findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public List<String> getInterfaceNamessByVersionIdAndNodeId(String versionId, String nodeId) {
		QLogicalInterface logicalInterface = QLogicalInterface.logicalInterface;
		return getJPAQueryFactory().select(logicalInterface.interfaceName).from(logicalInterface)
				.where(logicalInterface.versionId.eq(versionId).and(logicalInterface.nodeId.eq(nodeId))).fetch();
	}

	@Transactional
	public void deletelogicalInterface(InvLogicalInterface entity) {
		LogicalInterface logicalInterface = entity.toLogicalInterface();
		delete(logicalInterface);
	}

	@Transactional
	public void saveDeviceManagement(InvLogicalInterface entity) throws UcmdbException, UcmdbWarning {
	    try {
	        // Convert entity to LogicalInterface
	        LogicalInterface logicalInterface = entity.toLogicalInterface();

	        // Default values
	        if (logicalInterface.getAdminStatus() == null) {
	            logicalInterface.setAdminStatus(UserTypes.AdminStatus.NOSHUTDOWN);
	        }
	        if (logicalInterface.getNodeState() == null) {
	            logicalInterface.setNodeState(UserTypes.InterfaceState.UP);
	        }
	        if (logicalInterface.getLinkLocalAddress() == null) {
	            logicalInterface.setLinkLocalAddress("");
	        }

	        // ===== IPv4 Handling =====
	        String ipAddress = entity.getIpAddress();
	        String mask = entity.getMask();
	        String gateway = entity.getGateway();
	        IPData ipData = null;

	        if (logicalInterface.getIpData() != null) {
	            ipData = iPDataService.loadById(logicalInterface.getIpData());
	        }

	        if (ipData != null && ipData.getId() != null) {
	            ipAddress = ipData.getIpAddress();
	            mask = ipData.getMask();
	            gateway = ipData.getGateway();
	        } else {
	            ipData = new IPData();
	            ipData.setIpAddress(ipAddress);
	            ipData.setMask(mask);
	            ipData.setGateway(gateway);
	        }

	        // Validate Roles for IPv4
	        validateRoleForIP(logicalInterface.getNodeId(), ipAddress, logicalInterface.getVersionId());

	        // Validate interface data for IPv4
	        validateLogicalIntrefaceData(
	            logicalInterface.getId(),
	            logicalInterface.getInterfaceName(),
	            ipData,
	            null,
	            logicalInterface.getNodeId(),
	            LogicalInterfaceType.LOOPBACK,
	            null,
	            logicalInterface.getVersionId()
	        );

	        // ===== IPv6 Handling (only if filled) =====
	        boolean hasIPv6 = (logicalInterface.getIpDataV6() != null) 
	                          || (entity.getIpAddressV6() != null && !entity.getIpAddressV6().isEmpty());

	        if (hasIPv6) {
	            String ipAddressV6 = entity.getIpAddressV6();
	            Integer prefix = entity.getPrefix() != null ? Math.round(entity.getPrefix()) : 0;
	            IPDataV6 ipDataV6 = null;

	            if (logicalInterface.getIpDataV6() != null) {
	                ipDataV6 = iPDataV6Service.findByVersionIdAndIpAddress(
	                    logicalInterface.getVersionId(), logicalInterface.getIpDataV6()
	                );
	            }

	            if (ipDataV6 != null && ipDataV6.getId() != null) {
	                ipAddressV6 = ipDataV6.getIpAddress();
	                prefix = ipDataV6.getPrefix() != null ? ipDataV6.getPrefix() : 0;
	            } else {
	                ipDataV6 = new IPDataV6();
	                ipDataV6.setIpAddress(ipAddressV6);
	                ipDataV6.setPrefix(prefix);
	                ipDataV6.setGateway(entity.getGatewayV6());
	            }

	            // Validate Roles for IPv6
	            validateRoleForIPV6(logicalInterface.getNodeId(), ipAddressV6, logicalInterface.getVersionId());

	            // Validate interface data for IPv6
	            validateLogicalIntrefaceDataV6(
	                logicalInterface.getId(),
	                logicalInterface.getInterfaceName(),
	                ipDataV6,
	                null,
	                logicalInterface.getNodeId(),
	                LogicalInterfaceType.LOOPBACK,
	                null,
	                logicalInterface.getVersionId()
	            );
	        }

	        // ===== Link Local IPv6 Handling (only if filled) =====
	        boolean hasLinkLocal = (logicalInterface.getLinkLocalAddress() != null && !logicalInterface.getLinkLocalAddress().isEmpty());

	        if (hasLinkLocal) {
	            String linkLocal = logicalInterface.getLinkLocalAddress();
	            Integer linkPrefix = 0;
	            IPDataV6 linkLocalAddress = iPDataV6Service.findByVersionIdAndIpAddress(
	                logicalInterface.getVersionId(), linkLocal
	            );

	            if (linkLocalAddress != null && linkLocalAddress.getId() != null) {
	                linkLocal = linkLocalAddress.getIpAddress();
	                linkPrefix = linkLocalAddress.getPrefix() != null ? linkLocalAddress.getPrefix() : 0;
	            } else {
	                linkLocalAddress = new IPDataV6();
	                linkLocalAddress.setIpAddress(linkLocal);
	                try {
	                    linkLocalAddress.setPrefix(Integer.parseInt(entity.getRouteDomain()));
	                } catch (NumberFormatException e) {
	                    log.error("Invalid routeDomain value: " + entity.getRouteDomain());
	                }
	                linkPrefix = linkLocalAddress.getPrefix();
	            }

	            // Validate Roles for Link Local IPv6
	            validateRoleForIPV6(logicalInterface.getNodeId(), linkLocal, logicalInterface.getVersionId());

	            // Validate Link Local interface
	            validateLogicalIntrefaceDataV6(
	                logicalInterface.getId(),
	                logicalInterface.getInterfaceName(),
	                linkLocalAddress,
	                null,
	                logicalInterface.getNodeId(),
	                LogicalInterfaceType.LOOPBACK,
	                null,
	                logicalInterface.getVersionId()
	            );
	        }

	        // ===== Save or Update LogicalInterface =====
	        Collection<LogicalInterface> savedLogicalInterfaces = findByNodeIdAndVersionId(
	            logicalInterface.getNodeId(), logicalInterface.getVersionId()
	        );
	        List<String> logicalInterfaceIds = new ArrayList<>();

	        if (logicalInterface.getId() == null || logicalInterface.getId().isEmpty()) {
	            saveLogicalInterface(entity, null, null, logicalInterface.getVersionId(), false, false, true);
	        } else {
	            logicalInterfaceIds.add(logicalInterface.getId());
	            updateLogicalInterface(logicalInterface, null, null, logicalInterface.getVersionId(), false, false, true);
	        }

	        // Delete interfaces not present anymore
	        for (LogicalInterface l : savedLogicalInterfaces) {
	            if (!logicalInterfaceIds.contains(l.getId()) && l.isDeviceManagement()) {
	                deleteLoopBackInterface(l.getId(), logicalInterface.getVersionId(), false, l.getNodeType());
	            }
	        }

	    } catch (UcmdbException | UcmdbWarning e) {
	        e.printStackTrace();
	        throw e;
	    } catch (Exception e) {
	        e.printStackTrace();
	        throw new UcmdbException("Unexpected error during device management save", e);
	    }
	}



	public void validateRoleForIP(String nodeId, String ipAddress, String versionId) throws UcmdbException {
		String message = "";
		boolean valid = false;
		boolean hasFunctionalRole = false;

		if (ipAddress == null || ipAddress.equals("0.0.0.0"))
			return;

		IPRange ipRange =iPRangeService.getSmallerIPRangeForIPAddress(ipAddress, versionId);
		IPData ipData = iPDataService.findByVersionIdAndIpAddress(versionId, ipAddress);
		List<String> ipRoles = new ArrayList<String>();

		if (ipData != null)
			if (ipData.getRole() != null)
				ipRoles.add(ipData.getRole());

		if (ipRange != null)
			if (ipRange.getRole() != null)
				ipRoles.add(ipRange.getRole());

		Collection<ElementAdditionalInfo> elementAdditionalInfos = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().findByElementId(nodeId);

		for (ElementAdditionalInfo addInfo : elementAdditionalInfos)
			if (addInfo instanceof ElementAdditionalInfoFixed) {
				ElementAdditionalInfoFixed info = (ElementAdditionalInfoFixed) addInfo;

				if (info.getFixedRef() != null) {
					ElementCustomizedAttribute customizedAttribute = UcmdbServiceProvider.getInstance()
							.getElementCustomizedAttributeService().loadById(info.getFixedRef());

					if (customizedAttribute.getRole() != null) {
						Role role = roleService.loadById(customizedAttribute.getRole());

						if (customizedAttribute != null && customizedAttribute.getId() != null && role != null
								&& role.getId() != null)
							if (info.getFixedRef() != null && customizedAttribute.getRole() != null
									&& role.getRoleName().equals(Roles.FunctionalRole.toString())) {
								hasFunctionalRole = true;
								if (info.getValue() != null)
									if (ipRoles.contains(info.getValue()))
										valid = true;
							}
					}
				}
			}

		if (hasFunctionalRole && !valid) {
			message = "The role of IP " + ipAddress + " does not apply to the current node's role !";
			throw new UcmdbException(message);
		}
	}



	public void validateRoleForIPV6(String nodeId, String ipAddress, String versionId) throws UcmdbException {
		String message = "";
		boolean valid = false;
		boolean hasFunctionalRole = false;

		// TODO modify the equals
		if (ipAddress == null || ipAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000"))
			return;

		// TODO
		// IPRange ipRange = getSmallerIPRangeForIPAddress(ipAddress, versionId);
		IPDataV6 ipData = iPDataV6Service.findByVersionIdAndIpAddress(versionId, ipAddress);
		List<String> ipRoles = new ArrayList<String>();

		if (ipData != null)
			if (ipData.getRole() != null)
				ipRoles.add(ipData.getRole());

//		if(ipRange != null)
//			if(ipRange.getRole() != null)
//				ipRoles.add(ipRange.getRole());

		Collection<ElementAdditionalInfo> elementAdditionalInfos = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().findByElementId(nodeId);

		for (ElementAdditionalInfo addInfo : elementAdditionalInfos)
			if (addInfo instanceof ElementAdditionalInfoFixed) {
				ElementAdditionalInfoFixed info = (ElementAdditionalInfoFixed) addInfo;

				if (info.getFixedRef() != null) {
					ElementCustomizedAttribute customizedAttribute = UcmdbServiceProvider.getInstance()
							.getElementCustomizedAttributeService().loadById(info.getFixedRef());

					if (customizedAttribute.getRole() != null) {
						Role role = roleService.loadById(customizedAttribute.getRole());

						if (customizedAttribute != null && customizedAttribute.getId() != null && role != null
								&& role.getId() != null)
							if (info.getFixedRef() != null && customizedAttribute.getRole() != null
									&& role.getRoleName().equals(Roles.FunctionalRole.toString())) {
								hasFunctionalRole = true;
								if (info.getValue() != null)
									if (ipRoles.contains(info.getValue()))
										valid = true;
							}
					}
				}
			}

		if (hasFunctionalRole && !valid) {
			message = "The role of IP " + ipAddress + " does not apply to the current node's role !";
			throw new UcmdbException(message);
		}
	}

	public void validateLogicalIntrefaceDataV6(String logicalInterfaceId, String name, IPDataV6 ipAddress,
			Collection<IpInterfaceProtocolInformation> hsrps, String nodeId, LogicalInterfaceType logicalInterfaceType,
			InterfaceState interfaceState, String versionId) throws UcmdbException {
		InvNode node = versionService.findByVersionIdAndNodeId(versionId, nodeId);
		// node = versionService.getRouter(versionId,nodeId);
		// if(node == null)
		// node = versionService.getEthernetSwitch(versionId,nodeId);
		String errorMessage = "";
		if (name == null || name.isEmpty())
			errorMessage = UcmdbI18nManager.getText("exception.savelogicalInterface.nameNotNull");

		// Removed as per Ahmad Sardouk request
		/*
		 * if(LogicalInterfaceType.L3_VLAN.equals(logicalInterfaceType)) { if(ipAddress
		 * == null || ipAddress.isEmpty()) if(InterfaceState.UP.equals(interfaceState))
		 * throw new
		 * NptException(I18nManager.getTextParam("exception.l3vlan.should.have.ip",
		 * name, node.getName())); }
		 */

		if (LogicalInterfaceType.BDI.equals(logicalInterfaceType)) {
			if (!name.startsWith(NptConstants.BDI_NAME_PREFIX))
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.bdInterface.name.wrongFormat", name));

			String[] n = name.split(NptConstants.BDI_NAME_PREFIX);
			String bdiId = "";
			if (n.length > 1)
				bdiId = n[1];

			try {
				Integer.parseInt(bdiId);
			} catch (NumberFormatException e) {
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.bdInterface.name.wrongFormat", name));
			}
		}

		LogicalInterface logicalInterface2 = versionService.getLogicalInterfaceByNodeAndName(versionId, nodeId, name);
		if (logicalInterface2 != null && logicalInterfaceId != null
				&& !logicalInterface2.getId().equals(logicalInterfaceId)) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.interface.name.already.exist"));
			e.setCat(Category.DUPLICATE_NETWORK_ELEMENT);
			throw e;
		}
		if (LogicalInterfaceType.L2_VLAN.equals(logicalInterfaceType)
				|| LogicalInterfaceType.L3_VLAN.equals(logicalInterfaceType)) {
			String s = name.toLowerCase().replace(LogicalInterfaceType.L2_VLAN.toString().toLowerCase(), "");
			StringBuffer logicalDigit = new StringBuffer();

			for (Character c : s.toCharArray())
				if (Character.isDigit(c))
					logicalDigit.append(c);

//			if (node != null)
//				for (NodeInterfaceBean interfaceBean : getPhyInfoService().getAllInterfaces(node)) {
//					for (SubInterface subInterface : interfaceBean.getSubInterfaces()) {
//						String vlanId = subInterface.getVlanId();
//						if (vlanId == null || vlanId.isEmpty())
//							continue;
//						StringBuffer digit = new StringBuffer();
//						
//						for (Character c : vlanId.toCharArray())
//							if (Character.isDigit(c))
//								digit.append(c);
//						
//						if (digit.toString().length() > 0 && logicalDigit.toString().equals(digit.toString()))
//							errorMessage += UcmdbI18nManager
//									.getTextParam("exception.saveLoopBackInterface.vlan.used.in.subinterfaces", name);
//					}
//				}
		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);

		validateIpDataV6(name, node, ipAddress,
				logicalInterfaceId != null ? logicalInterfaceId
						: logicalInterface2 != null ? logicalInterface2.getId() : null,
				hsrps, versionId, interfaceState);
	}

	private void validateIpDataV6(String interfaceName, InvNode node, IPDataV6 ipAddress, String logicalInterfaceId,
			Collection<IpInterfaceProtocolInformation> hsrps, String versionId, InterfaceState interfaceState)
			throws UcmdbException {
		// ip & mask validation
		String errorMessage = "";
		boolean ipIsValid = true, prefixIsValid = true;
		Category cat = null;

		if (ipAddress == null || ipAddress.getIpAddress() == null || ipAddress.getIpAddress().isEmpty())
			ipIsValid = false;
		else
			try {
				if (!validateAddressFormat(ipAddress.getIpAddress())) {
					ipIsValid = false;
				}
			} catch (Exception e1) {
				errorMessage += "\n"
						+ UcmdbI18nManager.getTextParam("ucmdb.exception.ipaddress.wrongFormat", ipAddress);
			}

		if (ipAddress == null || ipAddress.getPrefix() == null)
			prefixIsValid = false; // errorMessage += I18nManager.getText("exception.mask.notNull");

		if (ipIsValid) {
			try {
				checkUsedIpV6ByNodeId(interfaceName, node, ipAddress, logicalInterfaceId, versionId, interfaceState);
			} catch (UcmdbException e) {
				errorMessage += e.getMessage();
				cat = e.getCat();
				ipIsValid = false;
			}
		}

		if (ipIsValid && prefixIsValid && ipAddress.getGateway() != null && !ipAddress.getGateway().isEmpty()
				&& !ipAddress.getGateway().equals("0.0.0.0")) {
			try {
				validateIpDataV6(ipAddress.getIpAddress(), ipAddress.getPrefix(), ipAddress.getGateway(), true);
			} catch (UcmdbException e) {
				errorMessage += "\n" + e.getMessage();
				cat = e.getCat();
			} catch (Exception e) {
				errorMessage += "\n" + e.getMessage();
			}
		}

		if (ipIsValid && prefixIsValid && hsrps != null && hsrps.size() > 0)
			if (!errorMessage.isEmpty())
				throw new UcmdbException(errorMessage, NeTypes.IPDATAV6, cat);
	}

	public static boolean validateAddressFormat(String strAddress) {
		return InetAddressValidator.getInstance().isValidInet6Address(strAddress);
	}

	public static boolean validateIpDataV6(String ipAddress, Integer prefix, String gatewayAddress,
			boolean isVirtualInterface) throws Exception {
		String errorMessage = "";

		validateIpAndPrefix(ipAddress, prefix, isVirtualInterface);

		if (gatewayAddress != null && !gatewayAddress.trim().isEmpty()) {
			if (!validateAddressFormat(gatewayAddress))
				throw new Exception(
						UcmdbI18nManager.getTextParam("ucmdb.exception.gateway.wrongFormat", gatewayAddress));

			if (ipAddress.equals(gatewayAddress))
				throw new Exception(UcmdbI18nManager.getText("ucmdb.exception.ipandGateway.couldntbe.same"));

		}

		if (errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}

	public static boolean validateIpAndPrefix(String ipAddress, Integer prefix, boolean isVirtualInterface)
			throws Exception {
		return validateIpAndPrefix(ipAddress, prefix, isVirtualInterface, false);
	}

	public static boolean validateIpAndPrefix(String ipAddress, Integer prefix, boolean isVirtualInterface,
			boolean isIpam) throws Exception {

		String errorMessage = "";

		if ((ipAddress == null || ipAddress.trim().isEmpty()))
			return true;

		if (!validateAddressFormat(ipAddress) && !ipAddress.equals("")) {
			errorMessage += "\n" + UcmdbI18nManager.getTextParam("ucmdb.exception.ipaddress.wrongFormat", ipAddress);
			throw new Exception(errorMessage);
		}

		if (prefix == null) {
			errorMessage += "\n" + UcmdbI18nManager.getText("ucmdb.exception.prefix.wrongentry");
			throw new Exception(errorMessage);
		}

		if (prefix < 0 || prefix > 128) {
			errorMessage += "\n IP V6 Prefix must be between 0 and 128";
			throw new Exception(errorMessage);
		}

		if (errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);

	}

	public void checkUsedIpV6ByNodeId(String interfaceName, InvNode ne, IPDataV6 ipAddress, String nodeId,
			String versionId, InterfaceState interfaceState) throws UcmdbException {
		IPDataV6 ip = getIPDataByIpV6Identifier(versionId, ipAddress);
		if (ip != null && !ip.getIpStatus().equals(IPStatus.Free)
				&& (nodeId == null || (ip.getNodeId() != null && !ip.getNodeId().equals(nodeId)))) {
			IPDataV6 ipForChecking = new IPDataV6();
			ipForChecking.setIpAddress(ipAddress.getIpAddress());
			ipForChecking.setNodeId(nodeId);

//			List<IpDataV6Report> ipDataReport = getIpDataV6Report(Arrays.asList(ip, ipForChecking), versionId);
//			IpDataV6Report usedReport = new IpDataV6Report();
//
//			if (ipDataReport.size() > 0)
//				usedReport = ipDataReport.get(0);

//			boolean freeUpIPV6 = false;
//
//			if (!freeUpIPV6)
//				if (usedReport.getVrf().equals(ipAddress.getRouteDomain()))
//					throw new UcmdbException(
//							ImporterErrorTemplate.getIpAlreadyUsedeMessage(ne.getNeType().toString(), ne.getNptName(),
//									interfaceName, ipAddress.getIpAddress(), usedReport.getNodeType(),
//									usedReport.getNodeName(), usedReport.getInterfaceName()),
//							NeTypes.IPDATA, Category.IP_ALREADY_USED);
		}
	}

	public IPDataV6 getIPDataByIpV6Identifier(String versionId, IPDataV6 ipAddress) {
		Collection<IPDataV6> ips = iPDataV6Service.findByVersionIdAndNodeId(versionId, ipAddress.getIpAddress());

		if (ips == null || ips.isEmpty())
			return null;

		return ips.stream().filter(o -> o.getIpIdentifier().equals(ipAddress.getIpIdentifier())).findFirst()
				.orElse(null);
	}

	public void validateLogicalIntrefaceData(String logicalInterfaceId, String name, IPData ipAddress,
			Collection<IpInterfaceProtocolInformation> hsrps, String nodeId, LogicalInterfaceType logicalInterfaceType,
			InterfaceState interfaceState, String versionId) throws UcmdbException {
		InvNode node = versionService.findByVersionIdAndNodeId(versionId, nodeId);
		String errorMessage = "";

		if (name == null || name.isEmpty())
			errorMessage = UcmdbI18nManager.getText("exception.savelogicalInterface.nameNotNull");

		if (LogicalInterfaceType.BDI.equals(logicalInterfaceType)) {
			if (!name.startsWith(NptConstants.BDI_NAME_PREFIX))
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.bdInterface.name.wrongFormat", name));

			String[] n = name.split(NptConstants.BDI_NAME_PREFIX);
			String bdiId = "";
			if (n.length > 1)
				bdiId = n[1];

			try {
				Integer.parseInt(bdiId);
			} catch (NumberFormatException e) {
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.bdInterface.name.wrongFormat", name));
			}
		}

		LogicalInterface logicalInterface2 = versionService.getLogicalInterfaceByNodeAndName(versionId, nodeId, name);
		if (logicalInterface2 != null && logicalInterfaceId != null
				&& !logicalInterface2.getId().equals(logicalInterfaceId)) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.interface.name.already.exist"));
			e.setCat(Category.DUPLICATE_NETWORK_ELEMENT);
			throw e;
		}
		if (LogicalInterfaceType.L2_VLAN.equals(logicalInterfaceType)
				|| LogicalInterfaceType.L3_VLAN.equals(logicalInterfaceType)) {
			String s = name.toLowerCase().replace(LogicalInterfaceType.L2_VLAN.toString().toLowerCase(), "");
			StringBuffer logicalDigit = new StringBuffer();
			for (Character c : s.toCharArray()) {
				if (Character.isDigit(c))
					logicalDigit.append(c);
			}
//			if (node != null)
//				for (NodeInterfaceBean interfaceBean : getPhyInfoService().getAllInterfaces(node)) {
//					for (SubInterface subInterface : interfaceBean.getSubInterfaces()) {
//						String vlanId = subInterface.getVlanId();
//						if (vlanId == null || vlanId.isEmpty())
//							continue;
//						StringBuffer digit = new StringBuffer();
//						for (Character c : vlanId.toCharArray()) {
//							if (Character.isDigit(c))
//								digit.append(c);
//						}
//						if (digit.toString().length() > 0 && logicalDigit.toString().equals(digit.toString()))
//							errorMessage += UcmdbI18nManager
//									.getTextParam("exception.saveLoopBackInterface.vlan.used.in.subinterfaces", name);
//					}
//				}
		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);

		iPDataService.validateIpData(name, node, ipAddress,
				logicalInterfaceId != null ? logicalInterfaceId
						: logicalInterface2 != null ? logicalInterface2.getId() : null,
				hsrps, versionId, interfaceState);
	}

	public Hsrp getHsrpByIp(String versionId, String hsrpIp) {
		if (hsrpIp == null)
			return null;

		for (Hsrp hsrp : hsrpService.findAnyMatching(QHsrp.hsrp.versionId.eq(versionId))) {
			IPData ipData = iPDataService.loadById(hsrp.getHsrpIp());

			if (ipData != null && ipData.getId() != null)
				if (hsrp.getHsrpIp() != null && ipData.getIpAddress() != null && ipData.getIpAddress().equals(hsrpIp))
					return hsrp;
		}
		return null;
	}

	public void updateLogicalInterface(LogicalInterface clientLogicalInterface,
			Collection<IpInterfaceProtocolInformation> newProtocols, Map<Integer, ReservedVlan> reservedVlans,
			String versionId, boolean autoImporterSource, boolean overrideReserved, boolean isDeviceManagement)
			throws UcmdbException, UcmdbWarning {

		InvNode node = versionService.findByVersionIdAndNodeId(versionId, clientLogicalInterface.getNodeId());

		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));

		LogicalInterface logicalInterface = findByIdAndVersionId(clientLogicalInterface.getId(), versionId);
		if (logicalInterface == null)
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.updateLoopBackInterface.loopBackInterface.notFound"));

		List<IpInterfaceProtocolInformation> hsrps = new ArrayList<IpInterfaceProtocolInformation>();
		Collection<IpInterfaceProtocolInformation> subinterfacesProtocols = new ArrayList<IpInterfaceProtocolInformation>();
		Collection<IpInterfaceProtocolInformation> logicalProtocols = new ArrayList<IpInterfaceProtocolInformation>();

		if (newProtocols != null)
			for (IpInterfaceProtocolInformation info : newProtocols) {
				if (info.getSubInterface() != null)
					subinterfacesProtocols.add(info);

				if (!info.getProtocolType().equals(NptConstants.HSRP))
					logicalProtocols.add(info);
				else
					hsrps.add(info);
			}

		String name = clientLogicalInterface.getInterfaceName();

		IPData ipData = clientLogicalInterface.getIpData()==null? null : iPDataService.loadById(clientLogicalInterface.getIpData());

//		if (ipData != null && ipData.getId() != null) {
		// String description = data[1];
		String ipAddress = clientLogicalInterface.getIpData() != null ? ipData.getIpAddress() : null;
		String mask = ipData != null ? ipData.getMask() : null;
		String gateway = ipData != null ? ipData.getGateway() : null;
		String routeDomain = ipData != null ? ipData.getRouteDomain() : null;
		// String ipAddress = data[3];
		// String mask = data[4];
		// String gateway = null;// loopbackinterface for a node
		// if(data.length > 9)
		// {
		// gateway = data[8];
		// }
		validateLogicalIntrefaceData(clientLogicalInterface.getId(), name, ipData, hsrps,
				clientLogicalInterface.getNodeId(), logicalInterface.getLogicalInterfaceType(),
				clientLogicalInterface.getNodeState(), versionId);
//		}

		IPDataV6 ipDataV6 = iPDataV6Service.findByVersionIdAndIpAddress(clientLogicalInterface.getVersionId(),
				clientLogicalInterface.getIpDataV6());

//		if (ipDataV6 == null)
//			ipDataV6 = iPDataV6Service.findByVersionIdAndIpAddress(versionId, clientLogicalInterface.getIpDataV6());

		String ipAddressV6 = null, gatewayV6 = null, routeDomainV6 = null;
		Integer prefix = null;

		if (ipDataV6 != null && ipDataV6.getId() != null) {
			ipAddressV6 = ipDataV6 != null ? ipDataV6.getIpAddress() : null;
			prefix = ipDataV6 != null ? ipDataV6.getPrefix() : null;
			gatewayV6 = ipDataV6 != null ? ipDataV6.getGateway() : null;
			routeDomainV6 = ipDataV6 != null ? ipDataV6.getRouteDomain() : null;
		}

		validateLogicalIntrefaceDataV6(clientLogicalInterface.getId(), name, ipDataV6, hsrps,
				clientLogicalInterface.getNodeId(), logicalInterface.getLogicalInterfaceType(),
				clientLogicalInterface.getNodeState(), versionId);
//		}

		IPDataV6 linkLocalAddress = iPDataV6Service.findByVersionIdAndIpAddress(clientLogicalInterface.getVersionId(),
				clientLogicalInterface.getLinkLocalAddress());

		if (linkLocalAddress == null)
			linkLocalAddress = iPDataV6Service.findByVersionIdAndIpAddress(versionId,
					clientLogicalInterface.getLinkLocalAddress());

		String linkLocal = null, routeDomainLocal = null;

		if (linkLocalAddress != null && linkLocalAddress.getId() != null) {
			linkLocal = linkLocalAddress != null ? linkLocalAddress.getIpAddress() : null;
			routeDomainLocal = linkLocalAddress != null ? linkLocalAddress.getRouteDomain() : null;
		}

		validateLogicalIntrefaceDataV6(clientLogicalInterface.getId(), name, linkLocalAddress, hsrps,
				clientLogicalInterface.getNodeId(), logicalInterface.getLogicalInterfaceType(),
				clientLogicalInterface.getNodeState(), versionId);
//		}

		logicalInterface.setInterfaceName(clientLogicalInterface.getInterfaceName());
		logicalInterface.setDescription(clientLogicalInterface.getDescription());
		logicalInterface.setNodeState(clientLogicalInterface.getNodeState());
		logicalInterface.setAdminStatus(clientLogicalInterface.getAdminStatus());
		logicalInterface.setExternalCode(logicalInterface.getId() + "_" + clientLogicalInterface.getInterfaceName());
		logicalInterface.setDumpsScript(clientLogicalInterface.getDumpsScript());
		logicalInterface.setCommandLine(clientLogicalInterface.getCommandLine());
		logicalInterface.setPhysicalAddress(clientLogicalInterface.getPhysicalAddress());

		Vpn vpn = vpnService.findByVersionIdAndVpnId(versionId, clientLogicalInterface.getVrf());
		logicalInterface.setPolicy(clientLogicalInterface.getPolicy());
		// VpnBean vpn =
		// NepServices.getVersionService().getVpnBeanById(versionId,data[5]);
		if (vpn == null) {
			String oldVpnId = logicalInterface.getVrf();
			logicalInterface.setVrf(null);
			setVrfStatus(oldVpnId, false, versionId);
		} else {
			if (VrfStatus.Reserved.equals(vpn.getVrfStatus())) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.vpn.reserved", vpn.getName()));
				e.setCat(Category.Is_RESERVED);
				throw e;
			}
			logicalInterface.setVrf(vpn.getId());
			setVrfStatus(vpn.getId(), true, versionId);
		}
		// setVlanId(logicalInterface, name, autoImporterSource, versionId);
		boolean clientIp = true;

		if (clientLogicalInterface.getIpData() == null)
			clientIp = false;
		else if (ipData.getIpAddress() == null || ipData.getIpAddress().isEmpty())
			clientIp = false;
		IPData ip = null;
		IPData ipDataLogical = logicalInterface.getIpData()==null?null :iPDataService.loadById(logicalInterface.getIpData());

		if (ipDataLogical != null && !clientIp) {
			ipAddressingService.deleteIpNode(logicalInterface.getId(), versionId);
		} else if (logicalInterface.getIpData() != null && ipDataLogical.getIpAddress().equals(ipAddress)
				&& (ipDataLogical.getMask() == null && mask == null
						|| (ipDataLogical.getMask() != null && ipDataLogical.getMask().equals(mask)))
				&& ((ipDataLogical.getGateway() == null && gateway == null)
						|| (ipDataLogical.getGateway() != null && ipDataLogical.getGateway().equals(gateway)))
				&& ((ipDataLogical.getRouteDomain() == null && routeDomain == null)
						|| (ipDataLogical.getRouteDomain() != null
								&& ipDataLogical.getRouteDomain().equals(routeDomain)))) {
			ip = ipDataLogical;
		} else if (ipAddress != null && !ipAddress.equals("")) {
			String ipdataId =iPDataService.saveIPAddressing(node, logicalInterface.getId(),
					clientLogicalInterface.getInterfaceName(), null, ipData, versionId, autoImporterSource,
					logicalInterface.getNodeState());
			ip = iPDataService.findByVersionIdAndId(versionId, ipdataId);
		}
		if(ip!=null)
		logicalInterface.setIpData(ip.getId());
		clientIp = true;

		if (clientLogicalInterface.getIpDataV6() == null)
			clientIp = false;
		else if (ipDataV6.getIpAddress() == null || ipDataV6.getIpAddress().isEmpty())
			clientIp = false;

		IPDataV6 ipV6 = null;
		 
		IPDataV6 ipDataV6Logical = logicalInterface.getIpDataV6()==null? null:iPDataV6Service.loadById(logicalInterface.getIpDataV6());

		if (ipDataV6Logical != null && !clientIp) {
			ipAddressingService.deleteIpNode(logicalInterface.getId(), versionId);
		} else if (ipDataV6Logical != null && ipDataV6Logical.getIpAddress().equals(ipAddressV6)
				&& (ipDataV6Logical.getPrefix() == null && mask == null
						|| (ipDataV6Logical.getPrefix() != null && ipDataV6Logical.getPrefix().equals(prefix)))
				&& ((ipDataV6Logical.getGateway() == null && gatewayV6 == null)
						|| (ipDataV6Logical.getGateway() != null && ipDataV6Logical.getGateway().equals(gatewayV6)))
				&& ((ipDataV6Logical.getRouteDomain() == null && routeDomainV6 == null)
						|| (ipDataV6Logical.getRouteDomain() != null
								&& ipDataV6Logical.getRouteDomain().equals(routeDomainV6)))) {
			ipV6 = ipDataV6Logical;
		} else if (ipAddressV6 != null && !ipAddressV6.equals("")) {
			String ipdataId =iPDataV6Service.saveIPAddressingV6(node, logicalInterface.getId(),
					clientLogicalInterface.getInterfaceName(), null, linkLocalAddress, versionId, autoImporterSource,
					false);
			ipV6 = iPDataV6Service.findByVersionIdAndId(versionId, ipdataId).get(0);
//					NepServices.getVersionService().getIpDataV6(versionId, ipdataId);
		}
if(ipV6!=null)
		logicalInterface.setIpDataV6(ipV6.getId());
		clientIp = true;

		if (linkLocalAddress == null)
			clientIp = false;
		else if (linkLocalAddress.getIpAddress() == null || linkLocalAddress.getIpAddress().isEmpty())
			clientIp = false;

		IPDataV6 ipLinkLocal = null;
		IPDataV6 ipLinkLocalLogical = logicalInterface.getLinkLocalAddress()==null?null:iPDataV6Service.loadById(logicalInterface.getLinkLocalAddress());
		if (ipLinkLocalLogical != null && !clientIp) {
			ipAddressingService.deleteIpNode(logicalInterface.getId(), versionId);

		} else if (ipLinkLocalLogical != null && ipLinkLocalLogical.getIpAddress().equals(ipLinkLocal)
				&& ((ipLinkLocalLogical.getRouteDomain() == null && routeDomainLocal == null)
						|| (ipLinkLocalLogical.getRouteDomain() != null
								&& ipLinkLocalLogical.getRouteDomain().equals(routeDomainLocal)))) {
			ipLinkLocal = ipLinkLocalLogical;
		} else if (linkLocal != null && !linkLocal.equals("")) {
			String ipdataId = iPDataV6Service.saveIPAddressingV6(node, logicalInterface.getId(),
					clientLogicalInterface.getInterfaceName(), null, linkLocalAddress, versionId, autoImporterSource,
					true);
			ipLinkLocal = iPDataV6Service.findByVersionIdAndId(versionId, ipdataId).get(0);
		}

		if (ipLinkLocal != null)
			logicalInterface.setLinkLocalAddress(ipLinkLocal.getId());

		logicalInterface.setVersionId(versionId);
		logicalInterface.setNodeId(clientLogicalInterface.getNodeId());
		logicalInterface.setNodeType(clientLogicalInterface.getNodeType());
		logicalInterface.setDeviceManagement(isDeviceManagement);

		if (/* data[7] */clientLogicalInterface.getRouteMap() != null) {
			List<RouteMap> routeMaps = versionService.getRouteMapByNodeId(versionId, node.getId());
			RouteMap routeMapToAssigned = null;
			for (RouteMap routeMap : routeMaps) {
				RouteMap routeMapClient = routeMapService.loadById(clientLogicalInterface.getRouteMap());

				if (routeMapClient != null && routeMapClient.getId() != null)
					if (routeMap.getId().equalsIgnoreCase(/* data[7] */routeMapClient.getId()))
						routeMapToAssigned = routeMap;
			}

			if (routeMapToAssigned == null)
				logicalInterface.setRouteMap(null);

			logicalInterface.setRouteMap(routeMapToAssigned.getId());
		} else
			logicalInterface.setRouteMap(null);

		OspfType oldOspfType = logicalInterface.getOspfType();
		// OspfType ospfType = null;
		// if(data[6] != null)
		// ospfType = OspfType.valueOf(data[6]);
		if (clientLogicalInterface.getOspfType() != null)
			logicalInterface.setOspfType(clientLogicalInterface.getOspfType());
		else
			logicalInterface.setOspfType(null);

		logicalInterface.setPossibleLevel(clientLogicalInterface.getPossibleLevel());
		logicalInterface.setVlanId(clientLogicalInterface.getVlanId()/* data[9] */);
		logicalInterface.setCVlanId(clientLogicalInterface.getCVlanId());

		setVlanId(logicalInterface, name, autoImporterSource, reservedVlans, overrideReserved, versionId);

		if (autoImporterSource || overrideReserved) {
			overRideReservedVlans(
					(logicalInterface.getVlanId() == null || logicalInterface.getVlanId().isEmpty()) ? null
							: Integer.parseInt(logicalInterface.getVlanId()),
					clientLogicalInterface.getNodeId(), versionId);
			overRideReservedVlans(
					(logicalInterface.getCVlanId() == null || logicalInterface.getCVlanId().isEmpty()) ? null
							: Integer.parseInt(logicalInterface.getCVlanId()),
					clientLogicalInterface.getNodeId(), versionId);
		}

		logicalInterface.setVlanSetTrunk(clientLogicalInterface.getVlanSetTrunk()/* data[10] */);

		if (clientLogicalInterface.getVlanState() != null
				&& LogicalInterfaceType.L2_VLAN.equals(logicalInterface.getLogicalInterfaceType()))
			logicalInterface.setVlanState(clientLogicalInterface.getVlanState());

		String warningMsg = null;
		try {
			saveSubinterfacesForLogical(node, clientLogicalInterface.getSubInterfaces(), logicalInterface,
					subinterfacesProtocols, versionId, autoImporterSource);
		} catch (UcmdbWarning e) {
			warningMsg = e.getMessage();
		}
		// if(data.length > 13)
		// {
		logicalInterface.setProtocol(clientLogicalInterface.getProtocol()/* data[13] */);
		logicalInterface.setDestination(clientLogicalInterface.getDestination()/* data[14] */);
		logicalInterface.setPath(clientLogicalInterface.getPath()/* data[15] */);
		logicalInterface.setMetric(clientLogicalInterface.getMetric()/* data[16] */);
		logicalInterface.setInterfaceId(clientLogicalInterface.getInterfaceId()/* data[17] */);
		// }
		// logicalInterface.setActualDemandsMbps(null);
		// if(data[18] != null)
		logicalInterface.setActualDemandsMbps(clientLogicalInterface.getActualDemandsMbps());

		// update MPLS attributes
		logicalInterface.setEnableMplsConfiguration(clientLogicalInterface.getEnableMplsConfiguration());
		logicalInterface.setEnableMplsLdp(clientLogicalInterface.getEnableMplsLdp());
		logicalInterface.setDelay(clientLogicalInterface.getDelay());
		logicalInterface.setEnableMtu(clientLogicalInterface.getEnableMtu());
		logicalInterface.setMplsTsvpTe(clientLogicalInterface.getMplsTsvpTe());
		logicalInterface.setAuthentication(clientLogicalInterface.getAuthentication());
		logicalInterface.setAuthenticationKey(clientLogicalInterface.getAuthenticationKey());
		logicalInterface.setKeychainName(clientLogicalInterface.getKeychainName());
		logicalInterface.setEnableHello(clientLogicalInterface.getEnableHello());
		logicalInterface.setEnableMplsTe(clientLogicalInterface.getEnableMplsTe());
		logicalInterface.setMplsl2vcId(clientLogicalInterface.getMplsl2vcId());
		logicalInterface.setMplsL2vcIp(clientLogicalInterface.getMplsL2vcIp());

		if (logicalInterface instanceof TunnelInterface) {
			((TunnelInterface) logicalInterface)
					.setMplsTeBypassTunnel(((TunnelInterface) clientLogicalInterface).getMplsTeBypassTunnel());
			((TunnelInterface) logicalInterface).setCommit(((TunnelInterface) clientLogicalInterface).getCommit());
			((TunnelInterface) logicalInterface)
					.setBandwidth(((TunnelInterface) clientLogicalInterface).getBandwidth());
			((TunnelInterface) logicalInterface).setHoldTime(((TunnelInterface) clientLogicalInterface).getHoldTime());
			((TunnelInterface) logicalInterface)
					.setMplsTeIgpMetric(((TunnelInterface) clientLogicalInterface).getMplsTeIgpMetric());
			((TunnelInterface) logicalInterface)
					.setMplsTeIgpValue(((TunnelInterface) clientLogicalInterface).getMplsTeIgpValue());
			((TunnelInterface) logicalInterface).setMplsTeOrdinaryLspConstraint(
					((TunnelInterface) clientLogicalInterface).getMplsTeOrdinaryLspConstraint());
			((TunnelInterface) logicalInterface).setDynamicMplsTeOrdinaryLspConstraint(
					((TunnelInterface) clientLogicalInterface).getDynamicMplsTeOrdinaryLspConstraint());
			((TunnelInterface) logicalInterface)
					.setLspAttribute(((TunnelInterface) clientLogicalInterface).getLspAttribute());
			((TunnelInterface) logicalInterface).setEnableMplsTePassiveTunnel(
					((TunnelInterface) clientLogicalInterface).getEnableMplsTePassiveTunnel());
			((TunnelInterface) logicalInterface).setPathname(((TunnelInterface) clientLogicalInterface).getPathname());
			((TunnelInterface) logicalInterface)
					.setSecondaryPath(((TunnelInterface) clientLogicalInterface).getSecondaryPath());
			((TunnelInterface) logicalInterface)
					.setPathMetric(((TunnelInterface) clientLogicalInterface).getPathMetric());
			((TunnelInterface) logicalInterface)
					.setSetupPriority(((TunnelInterface) clientLogicalInterface).getSetupPriority());
			((TunnelInterface) logicalInterface)
					.setHoldPriority(((TunnelInterface) clientLogicalInterface).getHoldPriority());
			((TunnelInterface) logicalInterface)
					.setMplsProtectedInterface(((TunnelInterface) clientLogicalInterface).getMplsProtectedInterface());
			((TunnelInterface) logicalInterface).setLabel(((TunnelInterface) clientLogicalInterface).getLabel());
			((TunnelInterface) logicalInterface)
					.setMplsSignalingProtocol(((TunnelInterface) clientLogicalInterface).getMplsSignalingProtocol());
			((TunnelInterface) logicalInterface).setTunnelId(((TunnelInterface) clientLogicalInterface).getTunnelId());
			((TunnelInterface) logicalInterface)
					.setEnableStatistic(((TunnelInterface) clientLogicalInterface).getEnableStatistic());
			((TunnelInterface) logicalInterface)
					.setTunnelProtocolMplsTe(((TunnelInterface) clientLogicalInterface).getTunnelProtocolMplsTe());
		}

		if (logicalInterface instanceof RingInterface) {
			((RingInterface) logicalInterface).setRprTotalBW(((RingInterface) clientLogicalInterface).getRprTotalBW());
			((RingInterface) logicalInterface)
					.setEastRprFairnessA1BW(((RingInterface) clientLogicalInterface).getEastRprFairnessA1BW());
			((RingInterface) logicalInterface)
					.setWestRprFairnessA1BW(((RingInterface) clientLogicalInterface).getWestRprFairnessA1BW());
			((RingInterface) logicalInterface)
					.setEastRprFairnessAllocBW(((RingInterface) clientLogicalInterface).getEastRprFairnessAllocBW());
			((RingInterface) logicalInterface)
					.setWestRprFairnessAllocBW(((RingInterface) clientLogicalInterface).getWestRprFairnessAllocBW());
			((RingInterface) logicalInterface)
					.setEastRprFairnessWeight(((RingInterface) clientLogicalInterface).getEastRprFairnessWeight());
			((RingInterface) logicalInterface)
					.setWestRprFairnessWeight(((RingInterface) clientLogicalInterface).getWestRprFairnessWeight());
			((RingInterface) logicalInterface).setEastRprFairnessReservedBW(
					((RingInterface) clientLogicalInterface).getEastRprFairnessReservedBW());
			((RingInterface) logicalInterface).setWestRprFairnessReservedBW(
					((RingInterface) clientLogicalInterface).getWestRprFairnessReservedBW());
			((RingInterface) logicalInterface)
					.setLocalMacAddress(((RingInterface) clientLogicalInterface).getLocalMacAddress());
			((RingInterface) logicalInterface)
					.setEastNeighborMacAddress(((RingInterface) clientLogicalInterface).getEastNeighborMacAddress());
			((RingInterface) logicalInterface)
					.setWestNeighborMacAddress(((RingInterface) clientLogicalInterface).getWestNeighborMacAddress());

		}

		if (logicalInterface instanceof BDInterface) {
			((BDInterface) logicalInterface)
					.setEncapsulation(((BDInterface) clientLogicalInterface).getEncapsulation());
			((BDInterface) logicalInterface).setSplitHorizon(((BDInterface) clientLogicalInterface).getSplitHorizon());
		}

		if (logicalInterface instanceof ServiceInterface) {
			logicalInterface.setPortChannelId(clientLogicalInterface.getPortChannelId());
			logicalInterface.setPortChannelMode(clientLogicalInterface.getPortChannelMode());
			validateAssociation(logicalInterface, versionId);
		}

//		NepRegistry.getVersion().getLogicalInterfaceRepository().save(versionId, logicalInterface);
//		VersionUpdateManager.getInstance().addLogicalInterface(versionId, logicalInterface);
//		getAddPersister().addNodeInterface(logicalInterface);

		save(logicalInterface);
		logicalProtocols.addAll(subinterfacesProtocols);
		logicalProtocols.addAll(hsrps);
		saveIpProtocolsForLogicalInterface(node.getId(), logicalInterface, logicalProtocols, null,
				logicalInterface instanceof VlanInterface, autoImporterSource, versionId);
		if (warningMsg != null)
			throw new UcmdbWarning(warningMsg, null);
	}

	public void overRideReservedVlans(Integer vlanTag, String nodeId, String versionId) {

		if (nodeId == null || vlanTag == null)
			return;

		// use iterator to delete data from map directly
		Iterator<ReservedVlan> iter = reservedVlanService
				.findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId)).iterator();

		while (iter.hasNext()) {

			ReservedVlan reservedToDelete = iter.next();

			if (reservedToDelete.getVlan() != null) {
				Vlan vlan = vlanService.loadById(reservedToDelete.getVlan());

				if (reservedVlanService.isVlanTagEqual(vlan, vlanTag) && reservedToDelete.getNodeId().equals(nodeId)) {

					iter.remove();

					reservedVlanService.delete(reservedToDelete);
//				getAddPersister().removeReservedVlan(reservedToDelete.getId());
//				getDeletePersister().addReservedVlan(reservedToDelete);
				}
			}
		}
	}

	public void setVrfStatus(String vpnId, boolean isUsed, String versionId) {
		if (vpnId == null)
			return;
		if (!isUsed) {
			boolean vpnIsUsed = false;

			for (Vrf vrf1 : vrfService.findAnyMatching(QVrf.vrf.versionId.eq(versionId))) {
				Vpn vpn = vpnService.loadById(vrf1.getVpn());

				if (vpn != null && vpn.getId() != null)
					if (vpnId.equals(vpn.getId()))
						vpnIsUsed = true;
			}

			for (LogicalInterface logicalInterface : findAnyMatching(
					QLogicalInterface.logicalInterface.versionId.eq(versionId)))
				if (logicalInterface.getVrf() != null && logicalInterface.getVrf().equals(vpnId))
					vpnIsUsed = true;

			if (!vpnIsUsed) {
				Vpn vpnBean = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
				if (vpnBean != null) {
					vpnBean.setVrfStatus(VrfStatus.Free);
					vpnService.save(vpnBean);
//					getAddPersister().addVpn(vpnBean);
//					VersionUpdateManager.getInstance().addVpn(versionId, vpnBean);
				}
			}
		} else {
			Vpn vpn = vpnService.findByVersionIdAndVpnId(versionId, vpnId);
			vpn.setVrfStatus(VrfStatus.UsedByNetwork);
			vpnService.save(vpn);
//			getAddPersister().addVpn(vpn);
//			VersionUpdateManager.getInstance().addVpn(versionId, vpn);
		}
	}

	private void setVlanId(LogicalInterface logicalInterface, String name, boolean isImporter,
			Map<Integer, ReservedVlan> reservedVlans, boolean overrideReserved, String versionId)
			throws UcmdbException {

		String vlan = getVLanIdforLogicalIntereface(logicalInterface, name);

		if (!isImporter && !overrideReserved) {
			if (reservedVlans == null)
				checkReservedVlans(vlan, logicalInterface.getNodeId(), versionId);
			else
				checkReservedVlans(vlan, reservedVlans, versionId);
		}
		String oldVlanId = null;
		if (logicalInterface.getId() != null) {
			LogicalInterface logInterface = findByIdAndVersionId(logicalInterface.getId(), versionId);
			if (logInterface != null && logInterface.getVlanId() != null)
				oldVlanId = logInterface.getVlanId();
		}
		vlanService.saveVlanForNepObject(oldVlanId, vlan, logicalInterface.getId(), versionId);
		logicalInterface.setVlanId(vlan);

		String cvlan = logicalInterface.getCVlanId();
		if (!isImporter && !overrideReserved) {
			if (reservedVlans == null)
				checkReservedVlans(cvlan, logicalInterface.getNodeId(), versionId);
			else
				checkReservedVlans(cvlan, reservedVlans, versionId);
		}
		String oldCVlanId = null;
		if (logicalInterface.getId() != null) {
			LogicalInterface logInterface = findByIdAndVersionId(logicalInterface.getId(), versionId);
			if (logInterface != null && logInterface.getCVlanId() != null)
				oldCVlanId = logInterface.getCVlanId();
		}
		vlanService.saveVlanForNepObject(oldCVlanId, cvlan, logicalInterface.getId(), versionId);
		logicalInterface.setCVlanId(cvlan);
	}

	private void validateAssociation(LogicalInterface logicalInterface, SubInterface subInterface, String versionId)
			throws UcmdbWarning {
		if (subInterface.getLogicalInterfaceId() != null && !subInterface.getLogicalInterfaceId().isEmpty()) {

			if (!(logicalInterface instanceof ServiceInterface)) {
				logicalInterface.setPortChannelId(null);
				throw new UcmdbWarning(subInterface.toString() + " can't be associated to any other interface");
			} else {
				LogicalInterface parentInterface = findByIdAndVersionId(subInterface.getLogicalInterfaceId(),
						versionId);

				if (parentInterface == null) {
					logicalInterface.setPortChannelId(null);
					throw new UcmdbWarning("Parent Bridge interface not found");
				}

				if (!LogicalInterfaceType.BDI.equals(parentInterface.getLogicalInterfaceType())
						&& !LogicalInterfaceType.PORTCHANNEL.equals(parentInterface.getLogicalInterfaceType())) {
					logicalInterface.setPortChannelId(null);
					throw new UcmdbWarning(
							parentInterface.getInterfaceName() + " is not a Bridge Domain or a Port-Channel Interface");
				}
			}
		}
	}

	private void validateAssociation(LogicalInterface logicalInterface, String versionId) throws UcmdbWarning {
		if (logicalInterface.getPortChannelId() != null && !logicalInterface.getPortChannelId().isEmpty()) {
			if (!(logicalInterface instanceof ServiceInterface)) {
				logicalInterface.setPortChannelId(null);
				throw new UcmdbWarning(
						logicalInterface.getInterfaceName() + " can't be associated to any other interface");
			} else {
				LogicalInterface parentInterface = findByIdAndVersionId(logicalInterface.getPortChannelId(), versionId);

				if (parentInterface == null) {
					logicalInterface.setPortChannelId(null);
					throw new UcmdbWarning("Parent Bridge interface not found");
				}

				if (!LogicalInterfaceType.BDI.equals(parentInterface.getLogicalInterfaceType())
						&& !LogicalInterfaceType.PORTCHANNEL.equals(parentInterface.getLogicalInterfaceType())) {
					logicalInterface.setPortChannelId(null);
					throw new UcmdbWarning(parentInterface.getInterfaceName() + " is not a Bridge Domain Interface");
				}
			}
		}
	}

	public void checkReservedVlans(String vlanId, Map<Integer, ReservedVlan> reservedVlans, String versionId)
			throws UcmdbException {
		if (vlanId == null || vlanId.isEmpty())
			return;

		int vlanTag = 0;

		try {
			vlanTag = Integer.valueOf(vlanId);
		} catch (NumberFormatException e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.vlanTag.should.be.number", vlanId));
		}

		if (vlanTag <= 0 || vlanTag > 4095)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.vlanTag.outside.limit", vlanTag));

		Vlan vlan = vlanService.findByVersionIdAndVlanTag(versionId, vlanTag);

		if (vlan == null)
			return;

		if (reservedVlans != null && reservedVlans.get(vlanTag) != null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.vlanTag.cannot.use.reserved.vlan", vlanTag));
	}

	public void checkReservedVlans(String vlanId, String nodeId, String versionId) throws UcmdbException {
		Map<Integer, ReservedVlan> reservedVlans = findReservedVlanByNode(versionId, nodeId);
		checkReservedVlans(vlanId, reservedVlans, versionId);
	}

	public Map<Integer, ReservedVlan> findReservedVlanByNode(String versionId, String nodeId) {
		Map<Integer, ReservedVlan> map = new HashMap<Integer, ReservedVlan>();

		for (ReservedVlan reserved : reservedVlanService
				.findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId)))
			if (reserved.getNodeId().equals(nodeId))
				if (reserved.getVlan() != null) {
					Vlan vlan = vlanService.loadById(reserved.getVlan());
					if (vlan != null)
						map.put(vlan.getVlanTag(), reserved);
				}

		return map;
	}

	public static String getVLanIdforLogicalIntereface(LogicalInterface logicalInterface, String name) {
		String vlan = null;

		if (name.toLowerCase().contains("vlan")) {
			name = name.toLowerCase().replace(LogicalInterfaceType.L2_VLAN.toString().toLowerCase(), "");
			StringBuffer vlanId = new StringBuffer();

			for (Character c : name.toCharArray())
				if (Character.isDigit(c))
					vlanId.append(c);

			vlan = vlanId.toString();
		} else
			vlan = logicalInterface.getVlanId();

		return vlan;
	}

	public static boolean isLinkLocalAddress(String strAddress) {
		InetAddress inetAdd;
		try {
			inetAdd = InetAddress.getByName(strAddress);
		} catch (UnknownHostException e) {
			return false;
		}

		return inetAdd.isLinkLocalAddress();
	}

	private void addToUsedIPV6s(IPDataV6 ipData, String versionId) {
		IPDataV6 ipDataGetted = getIPDataByIpV6Identifier(versionId, ipData);

		if (ipDataGetted != null)
			iPDataV6Service.delete(ipDataGetted);

		iPDataV6Service.save(ipData);
	}

	private IPDataV6 getLinkLocalByNodeId(String nodeId, String versionId) {
		Iterable<IPDataV6> ips = iPDataV6Service.findByVersionIdAndNodeId(versionId, nodeId);

		if (ips != null && ips.iterator().hasNext())
			for (IPDataV6 ipDataV6 : ips) {
				try {
					if (isLinkLocalAddress(ipDataV6.getIpAddress()))
						return ipDataV6;
				} catch (Exception e) {
				}
			}

		return null;
	}

	public IPDataV6 getNoneLinkLocalIpDataV6ByNodeId(String nodeId, String versionId) {
		IPDataV6 ipDataV6 = null;
		Iterable<IPDataV6> ips = iPDataV6Service.findByVersionIdAndNodeId(versionId, nodeId);

		if (ips != null && ips.iterator().hasNext()) {
			ipDataV6 = ips.iterator().next();
			try {
				if (!isLinkLocalAddress(ipDataV6.getIpAddress()))
					return ipDataV6;
			} catch (Exception e) {
			}
		}

		return null;
	}


	@Transactional
	public void saveSubinterfacesForLogical(InvNode node, Collection<SubInterface> subInterfaces,
			LogicalInterface logicalInterface, Collection<IpInterfaceProtocolInformation> subinterfacesProtocols,
			String versionId, boolean autoImporterSource) throws UcmdbWarning {

		StringBuffer errorMessage = new StringBuffer();
		logicalInterface.setHasSubInterface(false);
		List<SubInterface> subInterfacesToSave = new ArrayList<SubInterface>();
		Collection<IpInterfaceProtocolInformation> interfaceProtocolInformationsToSave = new ArrayList<IpInterfaceProtocolInformation>();
		LogicalInterface logicalInterfaceFromVersion = findByIdAndVersionId(logicalInterface.getId(), versionId);
		Collection<SubInterface> oldSubinterfaces = logicalInterfaceFromVersion == null ? new ArrayList<SubInterface>()
				: logicalInterfaceFromVersion.getSubInterfaces();

		if (subInterfaces != null) {
			for (SubInterface subInterface : subInterfaces) {
				if (subInterface.getIndex() == null || subInterface.getIndex().equals(0)) {
					errorMessage.append("\n" + UcmdbI18nManager.getText("ucmdb.exception.subInterfaceIndex.notNull"));
					continue;
				}

				IPData ipData = null;

				if (subInterface.getIpdata() != null)
					ipData = iPDataService.loadById(subInterface.getIpdata());

				if (ipData != null) {
					String ipAddress = null, mask = null, routeDomain = null;
					if (ipData != null && ipData.getIpAddress() != null && ipData.getMask() != null) {
						// errorMessage.append("\n" +
						// I18nManager.getTextParam("exception.subInterface.ipDataNull",
						// logicalInterface.getNetStatus(), subInterface.getIndex()));
						// continue;
						// }
						ipAddress = ipData.getIpAddress();
						mask = ipData.getMask();
						routeDomain = ipData.getRouteDomain();
						if (ipAddress == null || ipAddress.isEmpty()) {
							errorMessage.append(UcmdbI18nManager.getTextParam("ucmdb.exception.ipAddress.notNull"));
							subInterface.setIpdata(null);
							// continue;
						}

						else if (ipAddress != null && !IPAddressValidation.validateAddressFormat(ipAddress)) {
							errorMessage.append(
									UcmdbI18nManager.getTextParam("ucmdb.xception.ipaddress.wrongFormat", ipAddress));
							ipAddress = null;
							mask = null;
							subInterface.setIpdata(null);
							// continue;
						}

						if (mask == null || mask.isEmpty()) {
							errorMessage.append("\n" + UcmdbI18nManager.getText("ucmdb.exception.mask.notNull"));
							ipAddress = null;
							mask = null;
							subInterface.setIpdata(null);
							// continue;
						} else if (mask != null && !IPAddressValidation.validateAddressFormat(mask)) {
							errorMessage.append("\n"
									+ UcmdbI18nManager.getTextParam("ucmdb.exception.subnetMask.wrongFormat", mask));
							ipAddress = null;
							mask = null;
							subInterface.setIpdata(null);
							continue;
						}
					} else
						subInterface.setIpdata(null);

					String ipAddressv6 = null, routeDomainv6 = null;
					Integer prefix = null;

					IPDataV6 ipDataV6 = null;

					if (subInterface.getIpDataV6() != null)
						ipDataV6 = iPDataV6Service.loadById(subInterface.getIpDataV6());

//				if(ipDataV6 != null)
					if (ipDataV6 != null && ipDataV6.getIpAddress() != null && ipDataV6.getPrefix() != null) {
						// errorMessage.append("\n" +
						// I18nManager.getTextParam("exception.subInterface.ipDataNull",
						// logicalInterface.getNetStatus(), subInterface.getIndex()));
						// continue;
						// }
						ipAddressv6 = ipDataV6.getIpAddress();
						prefix = ipDataV6.getPrefix();
						routeDomainv6 = ipDataV6.getRouteDomain();

						if (ipAddressv6 == null || ipAddressv6.isEmpty()) {
							errorMessage
									.append("\n" + UcmdbI18nManager.getTextParam("ucmdb.exception.ipAddress.notNull"));
							subInterface.setIpDataV6(null);
							// continue;
						} else
							try {
								if (ipAddressv6 != null && !validateAddressFormat(ipAddressv6)) {
									errorMessage.append("\n" + UcmdbI18nManager
											.getTextParam("ucmdb.exception.ipaddress.wrongFormat", ipAddress));
									ipAddressv6 = null;
									subInterface.setIpDataV6(null);
									// continue;
								}
							} catch (Exception e) {
								ipAddressv6 = null;
								subInterface.setIpDataV6(null);
							}

						if (prefix == null) {
							errorMessage.append("\n" + UcmdbI18nManager.getText("exception.pefix.notNull"));
							ipAddressv6 = null;
							subInterface.setIpDataV6(null);
							// continue;
						}

					} else {
						ipAddressv6 = null;
						subInterface.setIpDataV6(null);
					}

					IPDataV6 linkLocalAddress = null;

					if (subInterface.getIpDataV6() != null)
						linkLocalAddress = iPDataV6Service.loadById(subInterface.getLinkLocalAddress());

//				if(linkLocalAddress != null)

					String linkLocal = null, routeDomainLocal = null;
					if (linkLocalAddress != null && linkLocalAddress.getIpAddress() != null
							&& linkLocalAddress.getPrefix() != null) {
						// errorMessage.append("\n" +
						// I18nManager.getTextParam("exception.subInterface.ipDataNull",
						// logicalInterface.getNetStatus(), subInterface.getIndex()));
						// continue;
						// }
						linkLocal = linkLocalAddress.getIpAddress();
						routeDomainLocal = linkLocalAddress.getRouteDomain();

						if (linkLocal == null || linkLocal.isEmpty()) {
							errorMessage.append(UcmdbI18nManager.getTextParam("ucmdb.exception.ipAddress.notNull"));
							subInterface.setLinkLocalAddress(null);
							linkLocal = null;
							// continue;
						} else
							try {
								if (linkLocal != null && !validateAddressFormat(linkLocal)
										&& !isLinkLocalAddress(linkLocal)) {
									errorMessage.append(UcmdbI18nManager
											.getTextParam("ucmdb.exception.ipaddress.wrongFormat", ipAddress));
									linkLocal = null;
									subInterface.setLinkLocalAddress(null);
									// continue;
								}
							} catch (Exception e) {
								linkLocal = null;
								subInterface.setLinkLocalAddress(null);
							}
					} else {
						linkLocal = null;
						subInterface.setLinkLocalAddress(null);
					}

					SubInterface newSubInterface = null;

					try {
						newSubInterface = getSubInterfaceByIndex(versionId, node, logicalInterface.getInterfaceName(),
								subInterface.getIndex(), subInterface.getSubInterfaceRole(), ipAddress, ipAddressv6,
								linkLocal);
					} catch (UcmdbException e) {
						newSubInterface = null;
					}

					if (newSubInterface == null) {
						newSubInterface = new SubInterface();
						newSubInterface.setId(getIdStatic());
					}

					newSubInterface.setNodeInterfaceId(logicalInterface.getId());
					newSubInterface.setVlanId(subInterface.getVlanId());
					newSubInterface.setCVlanId(subInterface.getCVlanId());
					newSubInterface.setIndex(subInterface.getIndex());
					newSubInterface.setSubInterfaceName(logicalInterface.getInterfaceName());
					newSubInterface.setDescription(subInterface.getDescription());
					newSubInterface.setActualDemandsMbps(subInterface.getActualDemandsMbps());
					newSubInterface.setSubInterfaceRole(subInterface.getSubInterfaceRole());

					newSubInterface.setEnableMplsConfiguration(subInterface.getEnableMplsConfiguration());
					newSubInterface.setEnableMplsLdp(subInterface.getEnableMplsLdp());
					newSubInterface.setDelay(subInterface.getDelay());
					newSubInterface.setEnableMtu(subInterface.getEnableMtu());
					newSubInterface.setMplsTsvpTe(subInterface.getMplsTsvpTe());
					newSubInterface.setAuthentication(subInterface.getAuthentication());
					newSubInterface.setAuthenticationKey(subInterface.getAuthenticationKey());
					newSubInterface.setKeychainName(subInterface.getKeychainName());
					newSubInterface.setEnableHello(subInterface.getEnableHello());
					newSubInterface.setEnableMplsTe(subInterface.getEnableMplsTe());
					newSubInterface.setMplsL2vcIp(subInterface.getMplsL2vcIp());
					newSubInterface.setMplsl2vcId(subInterface.getMplsl2vcId());
					newSubInterface.setPhysicalAddress(subInterface.getPhysicalAddress());
					newSubInterface.setEncapsulationType(subInterface.getEncapsulationType());
					newSubInterface.setAdminStatus(subInterface.getAdminStatus());
					newSubInterface.setNodeState(subInterface.getNodeState());

					newSubInterface.setLogicalInterfaceId(subInterface.getLogicalInterfaceId());
					validateAssociation(logicalInterface, subInterface, versionId);

					if (ipAddress != null) {
						try {
							iPDataService.checkUsedIpByNodeId(subInterface.getName(), node, ipData,
									newSubInterface.getId(), versionId, newSubInterface.getNodeState());
						} catch (UcmdbException e) {
							errorMessage.append("\n" + e.getMessage());
							ipAddress = null;
						}

						IPData ip = null;
						String ipdataId = "";

						try {
							if ((ipAddress != null && !ipAddress.trim().isEmpty())
									|| (mask != null && !mask.trim().isEmpty())) {
								ipdataId =iPDataService.saveIPAddressing(node, newSubInterface.getId(),
										logicalInterface.getInterfaceName() + "." + newSubInterface.getIndex(), null,
										ipData, versionId, autoImporterSource, newSubInterface.getNodeState());
							} else
								ipAddressingService.deleteIpNode(newSubInterface.getId(), versionId);
						} catch (UcmdbException e) {
							errorMessage.append(e.getMessage());
							ipdataId = null;
						}

						ip = versionService.getIpData(versionId, ipdataId);
						newSubInterface.setIpdata(ip.getId());
					}

					if (ipAddressv6 != null) {
						try {
							checkUsedIpV6ByNodeId(subInterface.getName(), node, ipDataV6, newSubInterface.getId(),
									versionId, newSubInterface.getNodeState());
						} catch (UcmdbException e) {
							errorMessage.append("\n" + e.getMessage());
							ipAddressv6 = null;
							// continue;
						}

						IPDataV6 ipV6 = null;
						String ipdataIdV6 = "";
						try {
							if ((ipAddressv6 != null && !ipAddressv6.trim().isEmpty()) || (prefix != null)) {
								ipdataIdV6 =iPDataV6Service. saveIPAddressingV6(node, newSubInterface.getId(),
										logicalInterface.getInterfaceName() + "." + newSubInterface.getIndex(), null,
										ipDataV6, versionId, autoImporterSource, false);
							}
						} catch (UcmdbException e) {
							errorMessage.append(e.getMessage());
							// continue;
						}

						ipV6 = iPDataV6Service.findByVersionIdAndId(versionId, ipdataIdV6).get(0);
						newSubInterface.setIpDataV6(ipV6.getId());
					}

					if (linkLocal != null) {
						try {
							checkUsedIpV6ByNodeId(subInterface.getName(), node, linkLocalAddress,
									newSubInterface.getId(), versionId, newSubInterface.getNodeState());
						} catch (UcmdbException e) {
							errorMessage.append("\n" + e.getMessage());
							linkLocal = null;
							// continue;
						}

						IPDataV6 ipLinkLocal = null;
						String ipdataIdLinkLocal = "";

						try {
							if ((linkLocal != null && !linkLocal.trim().isEmpty())) {
								ipdataIdLinkLocal =iPDataV6Service. saveIPAddressingV6(node, newSubInterface.getId(),
										logicalInterface.getInterfaceName() + "." + newSubInterface.getIndex(), null,
										linkLocalAddress, versionId, autoImporterSource, true);
							}
						} catch (UcmdbException e) {
							errorMessage.append(e.getMessage());
							// continue;
						}

						ipLinkLocal = iPDataV6Service.findByVersionIdAndId(versionId, ipdataIdLinkLocal).get(0);
						newSubInterface.setLinkLocalAddress(ipLinkLocal.getId());
					}

					subInterfaceService.save(newSubInterface);
//					getAddPersister().addSubInterface(newSubInterface);
//					VersionUpdateManager.getInstance().addSubInterface(versionId, newSubInterface);

					subInterfacesToSave.add(newSubInterface);

					for (IpInterfaceProtocolInformation protocol : subinterfacesProtocols) {
						if (!protocol.getSubInterface().getIndex().equals(newSubInterface.getIndex()))
							continue;

						if (protocol.getProtocolType().equals(NptConstants.HSRP) && ipAddress != null) {
							IPData hsrpIp = protocol.getHsrpIpData();
							IPData interfaceIp = new IPData();
							interfaceIp.setIpAddress(ipAddress);
							interfaceIp.setMask(mask);
							interfaceIp.setRouteDomain(routeDomain);
							hsrpIp.setMask(mask);

							try {
								versionService.validateHsrpIp(interfaceIp, hsrpIp, versionId, null);
								Hsrp hsrp = hsrpService.findByVersionIdAndHsrpId(versionId, hsrpIp.getIpAddress());
								String ipNodeId = null;
								if (hsrp != null)
									ipNodeId = hsrp.getId();

								iPDataService.checkUsedIpByNodeId(subInterface.getName(), node, hsrpIp, ipNodeId,
										versionId, subInterface.getNodeState());
							} catch (UcmdbException e) {
								errorMessage.append(e.getMessage());
								continue;
							}
						}

						protocol.setSubInterface(newSubInterface);
						interfaceProtocolInformationsToSave.add(protocol);
					}
				}
			}

			if (oldSubinterfaces != null && !oldSubinterfaces.isEmpty()) {
				for (SubInterface s : oldSubinterfaces) {
					if (!subInterfacesToSave.contains(s)) {
						try {
							String nodeId = logicalInterface.getNodeId();
							if (nodeId != null) {
								deleteIpInterfaceProtocolByInterfaceId(nodeId, s.getId(), versionId);
//								deleteService.considerDeleteSubInterface(versionId, nodeId, s);
							}
						} catch (UcmdbException e) {
							// log.error(e.getMessage());
						}

						subInterfaceService.save(s);
//						getDeletePersister().addSubInterface(s);
//						getAddPersister().removeSubInterface(s.getId());
//
//						VersionUpdateManager.getInstance().deleteSubInterface(versionId, s);

						if (s.getIpdata() != null || (s.getIpDataV6() != null && s.getLinkLocalAddress() != null))
							ipAddressingService.deleteIpNode(s.getId(), versionId);
					}
				}
			}

			if (subInterfacesToSave.size() > 0)
				logicalInterface.setHasSubInterface(true);

			logicalInterface.setSubInterfaces(subInterfacesToSave);
			subinterfacesProtocols = interfaceProtocolInformationsToSave;
			if (errorMessage.length() > 0)
				throw new UcmdbWarning(errorMessage.toString(), null);
		}
	}

	public SubInterface getSubInterfaceByIndex(String versionId, InvNode telecomNode, String interfaceName,
			Integer subInterfaceIndex) throws UcmdbException {
		return getSubInterfaceByIndex(versionId, telecomNode, interfaceName, subInterfaceIndex,
				SubInterfaceRole.SubInterface, null, null, null);
	}

	public SubInterface getSubInterfaceByIndex(String versionId, InvNode telecomNode, String interfaceName,
			Integer subInterfaceIndex, SubInterfaceRole subInterfaceRole, String ip, String ipV6, String ipLinkLocal)
			throws UcmdbException {

		if (subInterfaceIndex == null) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.subInterfaceIndex.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		AbstractInterface abstractInterface = null;

//		try {
		// Searching for physical interface if exists
		NodeInterfaceBean nodeInterface =nodeInterfaceService.getNodeInterfaceByName(versionId, telecomNode, interfaceName);
		if (nodeInterface != null && nodeInterface.getId() == null)
			nodeInterface = nodeInterfaceService.getNodeInterfaceByKey(telecomNode, nodeInterface.getKey());
		if (nodeInterface != null)
			abstractInterface = nodeInterface.getNodeInterface();
//		} catch (UcmdbException e) {
		// if a physical interface was not found we check for a logical interface
		abstractInterface = getLogicalInterfaceByName(versionId, telecomNode, interfaceName);
//		}
		// if any interface was found we check for the subinterface
		if (abstractInterface != null) {
			for (SubInterface subI : subInterfaceService
					.findAnyMatching(QSubInterface.subInterface.nodeInterfaceId.eq(abstractInterface.getId()))) {
				IPData ipData = null;
				IPDataV6 ipDataV6 = null;
				IPDataV6 linkLocalAddress = null;

				if (subI.getIpdata() != null)
					ipData = iPDataService.loadById(subI.getIpdata());

				if (subI.getIpDataV6() != null)
					ipDataV6 = iPDataV6Service.loadById(subI.getIpDataV6());

				if (subI.getIpDataV6() != null)
					linkLocalAddress = iPDataV6Service.loadById(subI.getLinkLocalAddress());

				if (subI.getIndex() != null && subI.getIndex().equals(subInterfaceIndex)
						&& subI.getSubInterfaceRole() != SubInterfaceRole.SecondaryIp)
					return subI;
				else if (subI.getSubInterfaceRole() == SubInterfaceRole.SecondaryIp
						&& subInterfaceRole == SubInterfaceRole.SecondaryIp && ipData != null
						&& ipData.getIpAddress().equals(ip)
						|| (ipDataV6 != null && ipDataV6.getIpAddress().equals(ipV6) && linkLocalAddress != null
								&& linkLocalAddress.getIpAddress().equals(ipLinkLocal)))
					return subI;
			}
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.subInterface.notFoundforNode", subInterfaceIndex,
							interfaceName, telecomNode.toString()));
			e.setCat(Category.MISSING_INTERFACE);
			throw e;
		} else {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.interface.notFoundforNode", subInterfaceIndex,
							interfaceName, telecomNode.toString()));
			e.setCat(Category.MISSING_INTERFACE);
			throw e;
		}
	}

	public void deleteIpInterfaceProtocolByInterfaceId(String nodeId, String nepInterfaceId, String versionId)
			throws UcmdbException {
		String errorMessage = "";
		Category cat = null;

		if (nodeId == null || nodeId.isEmpty()) {
			errorMessage = UcmdbI18nManager.getText("ucmdb.exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		} else {
			InvNode telecomNode = versionService.findByVersionIdAndNodeId(versionId, nodeId);
			if (telecomNode == null) {
				errorMessage = UcmdbI18nManager.getText("ucmdb.exception.node.notFound");
				cat = Category.MISSING_NODE;
			}
		}

		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			errorMessage += "\n"
					+ UcmdbI18nManager.getText("ucmdb.exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		try {
			List<HsrpRecord> records = new ArrayList<HsrpRecord>(
					hsrpRecordService.findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId));
			for (HsrpRecord hsrpRecord : records) {
				deleteHsrpRecord(nepInterfaceId, hsrpRecord.getHsrpGroup(), versionId);
			}
		} catch (UcmdbException e) {
			errorMessage += "\n" + e.getMessage();
//			log.error(e.getMessage());
		}

		try {
			removeAllVrf(nepInterfaceId, versionId, versionService);
		} catch (UcmdbException e1) {
			errorMessage += "\n" + e1.getMessage();
//			log.error(e1.getMessage());
		}

		try {
			Ospf ospf = versionService.getOspfByNepInterfaceId(versionId, nepInterfaceId);
			if (ospf != null)
				deleteOspf(nodeId, nepInterfaceId, versionId);

		} catch (UcmdbException e) {
			errorMessage += "\n" + e.getMessage();
//			log.error(e.getMessage());
		}

		try {
			IsisInterfaceConfiguration isis = isisInterfaceConfigurationService
					.findIsisInterfaceByNepInterfaceIdAndVersionId(nepInterfaceId, versionId);
			if (isis != null)
				deleteIsisInterfaceConfiguration(nepInterfaceId, versionId);

		} catch (UcmdbException e) {
			errorMessage += "\n" + e.getMessage();
//			log.error(e.getMessage());
		}
		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);
	}

	private void removeAllVrf(String nepInterfaceId, String versionId, VersionService versionService)
			throws UcmdbException {
		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			UcmdbException e = new UcmdbException("ucmdb.exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		Collection<Vrf> vrfList = new ArrayList<Vrf>();
		Collection<Vrf> savedVrf = vrfService.findByVersionIdAndVrfId(versionId, nepInterfaceId);

		if (savedVrf == null || savedVrf.size() == 0)
			return;

		for (Vrf vrf : savedVrf)
			vrfList.add(vrf);

		for (Vrf vrf : vrfList) {
			try {
				deleteVrf(nepInterfaceId, vrf.getId(), versionId);
			} catch (UcmdbException e) {
				log.error(e.getMessage());
			}
		}
	}

	public void deleteVrf(String nepInterfaceId, String vrfId, String versionId) throws UcmdbException {
		Vrf vrf = getVrfById(versionId, vrfId, nepInterfaceId);

		Vpn vpn = null;

		if (vrf.getVpn() != null)
			vpn = vpnService.loadById(vrf.getVpn());

		if (vpn != null) {
			String vpnId = vpn.getId();
			vrfService.delete(vrf);
//		VersionUpdateManager.getInstance().removeVrf(versionId, vrf);
//		getDeletePersister().addIpInterfaceProtocol(vrf);
//		getAddPersister().removeIpInterfaceProtocol(vrf.getId());
			setVrfStatus(vpnId, false, versionId);
		}
	}

	public Vrf getVrfById(String versionId, String vrfId, String nepInterfaceId) throws UcmdbException {
		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.ipInterfaceProtocol.nepInterfaceId.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		if (vrfId == null || vrfId.isEmpty()) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vrfId.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		Collection<Vrf> vrfList = vrfService.findByVersionIdAndVrfId(versionId, nepInterfaceId);

		if (vrfList != null)
			for (Vrf v : vrfList)
				if (v.getId().equals(vrfId))
					return v;

		UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.vrf.notFound"));
		e.setCat(Category.MISSING_DATA);
		throw e;
	}

	public LogicalInterface getLogicalInterfaceByName(String versionId, InvNode telecomNode, String interfaceName)
			throws UcmdbException {
		
		return findAnyMatching(QLogicalInterface.logicalInterface.nodeId.eq(telecomNode.getId()).and(QLogicalInterface.logicalInterface.versionId.eq(versionId))
				.and(QLogicalInterface.logicalInterface.interfaceName.equalsIgnoreCase(interfaceName))).stream()
				.findFirst().orElseThrow(() -> {
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam(
							"ucmdb.exception.interface.notFoundforNode", interfaceName, telecomNode.toString()));
					e.setCat(Category.MISSING_INTERFACE);
					return e;
				});

		 

	}

	private void saveIpProtocolsForLogicalInterface(String nodeId, LogicalInterface logicalInterface,
			Collection<IpInterfaceProtocolInformation> newProtocols, OspfType oldOspfType, boolean isVlanInterface,
			boolean autoImporterSource, String versionId) throws UcmdbException {

		Map<String, Collection<IpInterfaceProtocolInformation>> protocols = new HashMap<String, Collection<IpInterfaceProtocolInformation>>();
		List<IpInterfaceProtocolInformation> otherProtocols = new ArrayList<IpInterfaceProtocolInformation>();

		protocols.put(logicalInterface.getId(), otherProtocols);

		IpInterfaceProtocolInformation ospfProtocol = null, isisProtocol = null;

		List<IpInterfaceProtocolInformation> hsrps = new ArrayList<IpInterfaceProtocolInformation>();

		if (newProtocols != null)
			for (IpInterfaceProtocolInformation p : newProtocols) {
				if (p.getProtocolType().equals(NptConstants.HSRP))
					hsrps.add(p);
				else
					otherProtocols.add(p);

				if (p.getProtocolType().equals(NptConstants.OSPF))
					ospfProtocol = p;

				if (p.getProtocolType().equals(NptConstants.ISIS))
					isisProtocol = p;
			}

		if (hsrps.size() == 0 || logicalInterface.getIpData() == null) {
			for (SubInterface subInterface : logicalInterface.getSubInterfaces())
				deleteHsrpRecord(subInterface.getId(), null, versionId);

			deleteHsrpRecord(logicalInterface.getId(), null, versionId);
		}

		if (autoImporterSource)
			return;

		// ospf
		OspfType ospfType = logicalInterface.getOspfType();

		if ((oldOspfType != null && !oldOspfType.equals(OspfType.NONE)
				&& (ospfType == null || ospfType.equals(OspfType.NONE)))
				|| (ospfProtocol == null || logicalInterface.getIpData() == null)) {
			deleteOspf(nodeId, logicalInterface.getId(), versionId);
			for (SubInterface subInterface : logicalInterface.getSubInterfaces())
				deleteOspf(nodeId, subInterface.getId(), versionId);

		} else if (!OspfType.NONE.equals(ospfType) && logicalInterface.getIpData() != null && ospfProtocol != null) {
			Ospf ospf = new Ospf();
			ospf.setNepInterfaceId(logicalInterface.getId());
			ospf.setParentInterfaceId(null);
			ospf.setOspfType(ospfType);
			ospf.setVersionId(versionId);
			ospf.setOspfCost(ospfProtocol.getOspfCost());
			ospf.setOspfIdpSync(ospfProtocol.getOspfIdpSync());
			ospf.setOspfKeychainName(ospfProtocol.getOspfKeychainName());
			ospf.setOspfkeyId(ospfProtocol.getOspfkeyId());
			ospf.setOspfMode(ospfProtocol.getOspfMode());
			ospf.setOspfTextType(ospfProtocol.getOspfTextType());
			ospf.setOspfTimerLdpSync(ospfProtocol.getOspfTimerLdpSync());
			ospf.setOspfTimerHello(ospfProtocol.getOspfTimerHello());
			ospf.setOspfTimerDead(ospfProtocol.getOspfTimerDead());

			// ipAddressingService.saveOspf(nodeId, logicalInterface.getIpData().getId(),
			// ospf, versionId);
			for (SubInterface subInterface : logicalInterface.getSubInterfaces()) {
				ospf.setNepInterfaceId(subInterface.getId());
				ospf.setParentInterfaceId(logicalInterface.getId());

				IPData ipData = null;

				if (subInterface.getIpdata() != null)
					ipData = iPDataService.loadById(subInterface.getIpdata());

				if (ipData != null)
					ospfService.saveOspf(nodeId, ipData.getId(), ospf, versionId);
			}
		}

		if (isisProtocol == null) {
			deleteIsisInterfaceConfiguration(logicalInterface.getId(), versionId);
		}

		String interfaceName = logicalInterface.getInterfaceName();
		Long vlanId = null;
		if (isVlanInterface) {
			String vlan = interfaceName.toLowerCase().split("vlan")[1];
			try {
				vlanId = Long.parseLong(vlan);
			} catch (NumberFormatException e) {

			}
		}

		if (vlanId != null)
			for (IpInterfaceProtocolInformation hsrp : hsrps)
				hsrp.setVlanId(vlanId);

		otherProtocols.addAll(hsrps);
		if (otherProtocols.size() > 0/* && logicalInterface.getIpData() != null */)
			saveIpInterfaceProtocol(nodeId, protocols, versionId, autoImporterSource);
		else
			deleteIpInterfaceProtocolByInterfaceId(nodeId, logicalInterface.getId(), versionId);
	}

	public void deleteIsisInterfaceConfiguration(String nepInterfaceId, String versionId) throws UcmdbException {
		IsisInterfaceConfiguration isis = isisInterfaceConfigurationService
				.findIsisInterfaceByNepInterfaceIdAndVersionId(nepInterfaceId, versionId);
		if (isis != null) {
			isisInterfaceConfigurationService.delete(isis);

//			VersionUpdateManager.getInstance().removeIsisInterfaceConfiguration(versionId, isis.getNepInterfaceId());
//			getDeletePersister().addIpInterfaceProtocol(isis);
//			getAddPersister().removeIpInterfaceProtocol(isis.getId());
		}
	}

	public void deleteOspf(String nodeId, String nepInterfaceId, String versionId) throws UcmdbException {
		Category cat = null;
		String errorMessage = "";

		if (nodeId == null || nodeId.isEmpty()) {
			errorMessage = UcmdbI18nManager.getText("ucmdb.exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		} else {
			InvNode telecomNode = versionService.findByVersionIdAndNodeId(versionId, nodeId);
			if (telecomNode == null) {
				errorMessage += UcmdbI18nManager.getText("ucmdb.exception.node.notFound");
				cat = Category.MISSING_NODE;
			}
		}

		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			errorMessage += UcmdbI18nManager.getText("ucmdb.exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		Ospf ospf = versionService.getOspfByNepInterfaceId(versionId, nepInterfaceId);

		if (ospf == null)
			return;

		// remove associated record in OspfRoutingProtocol for the node id
		List<OspfRoutingProtocol> ospfRoutingProtocolList = (List<OspfRoutingProtocol>) versionService
				.getOspfRoutingByNodeId(versionId, nodeId);

		if (ospfRoutingProtocolList != null && ospfRoutingProtocolList.size() > 0) {
			for (OspfRoutingProtocol existingOspfRP : ospfRoutingProtocolList) {
				Set<OspfEntries> newEntries = null;
				if (existingOspfRP != null && existingOspfRP.getOspfEntries() != null
						&& existingOspfRP.getOspfEntries().size() > 0) {
					newEntries = new HashSet<OspfEntries>(existingOspfRP.getOspfEntries());
					boolean isExist = false;
					for (OspfEntries entry : existingOspfRP.getOspfEntries()) {
						if (entry.getOspfInterfaceId() != null && entry.getOspfInterfaceId().equals(ospf.getId())) {
							newEntries.remove(entry);
							isExist = true;
							break;
						}
					}

					if (isExist) {
						existingOspfRP.setOspfEntries(newEntries);
						ospfRoutingProtocolService.save(existingOspfRP);
//						getAddPersister().addOspfRoutingProtocol(existingOspfRP);
					}
				}
			}
		}

		ospfService.delete(ospf);
//		getDeletePersister().addIpInterfaceProtocol(ospf);
//		getAddPersister().removeIpInterfaceProtocol(ospf.getId());
//		VersionUpdateManager.getInstance().removeOspf(versionId, ospf.getNepInterfaceId());
	}

	public void deleteHsrpRecord(String nepInterfaceId, Integer hsrpGroup, String versionId) throws UcmdbException {
		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.ipInterfaceProtocol.nepInterfaceId.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		List<HsrpRecord> hsrpRecords = new ArrayList<HsrpRecord>();
		if (hsrpGroup == null) {
			hsrpRecords.addAll(hsrpRecordService.findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId));
		} else {
			HsrpRecord hsrpRecord = hsrpRecordService.findByVersionIdAndNepInterfaceIdAndHsrpGroup(versionId,
					nepInterfaceId, hsrpGroup);
			if (hsrpRecord == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.hsrpRecord.notFound"));
				e.setCat(Category.MISSING_DATA);
				throw e;
			}
			hsrpRecords.add(hsrpRecord);
		}

		for (HsrpRecord hsrpRecord : hsrpRecords) {
			deleteHsrpRecordFromHsrp(hsrpRecord, versionId);

			hsrpRecordService.delete(hsrpRecord);
//			VersionUpdateManager.getInstance().removeHsrpRecord(versionId, nepInterfaceId, hsrpRecord.getId());
//			getDeletePersister().addIpInterfaceProtocol(hsrpRecord);
//			getAddPersister().removeIpInterfaceProtocol(hsrpRecord.getId());
		}
	}

	private void deleteHsrpRecordFromHsrp(HsrpRecord hsrpRecord, String versionId) throws UcmdbException {
		Hsrp hsrp = hsrpService.findByVersionIdAndHsrpId(versionId, hsrpRecord.getHsrpId());

		if (hsrp == null)
			return;

		if (hsrp.getHsrpRecords() != null) {
			Collection<HsrpRecord> records = new ArrayList<HsrpRecord>(hsrp.getHsrpRecords());
			for (HsrpRecord record : records)
				if (record.getId().equals(hsrpRecord.getId()))
					hsrp.getHsrpRecords().remove(record);
		}

		if (hsrp.getHsrpRecords().size() == 0) {
//			VersionUpdateManager.getInstance().removeHsrp(versionId, hsrp.getHsrpIp().getIpAddress());
			deleteIpNode(hsrp.getId(), versionId);
//			getDeletePersister().addHsrp(hsrp);
//			getAddPersister().removeHsrp(hsrp.getId());
			hsrpService.delete(hsrp);
		} else {
//			VersionUpdateManager.getInstance().addHsrp(versionId, hsrp);
//			getAddPersister().addHsrp(hsrp);
			hsrpService.save(hsrp);
		}
	}

	public void deleteIpNode(String nodeId, String versionId) {
		Vector<IPData> listIPDataRelatedToNode = getListIPDataForNode(nodeId, versionId);

		for (int i = 0; i < listIPDataRelatedToNode.size(); i++) {
			String id = listIPDataRelatedToNode.get(i).getId();
			String ip = listIPDataRelatedToNode.get(i).getIpAddress();
			deleteIPAdressAndALLRelatedInfo(id, ip, versionId);
		}

		List<IPDataV6> listIPV6DataRelatedToNode = iPDataV6Service.findByVersionIdAndNodeId(versionId, nodeId);

		for (int i = 0; i < listIPV6DataRelatedToNode.size(); i++) {
			String id = listIPV6DataRelatedToNode.get(i).getId();
			String ip = listIPV6DataRelatedToNode.get(i).getIpAddress();
			deleteIPAdressV6AndALLRelatedInfo(id, ip, versionId);
		}

		Ospf ospf = versionService.getOspfByNepInterfaceId(versionId, nodeId);

		for (OspfRoutingProtocol ospfRoutingProtocol : ospfRoutingProtocolService
				.findAnyMatching(QOspfRoutingProtocol.ospfRoutingProtocol.versionId.eq(versionId))) {
			Set<OspfEntries> entries = new HashSet<OspfEntries>();
			for (OspfEntries entry : ospfRoutingProtocol.getOspfEntries()) {
				if (entry != null && entry.getOspfInterfaceId() != null && ospf != null
						&& entry.getOspfInterfaceId().equals(ospf.getId())) {
					continue;
				}
				entries.add(entry);
			}
			ospfRoutingProtocol.setOspfEntries(entries);
			ospfRoutingProtocolService.save(ospfRoutingProtocol);
//			getAddPersister().addOspfRoutingProtocol(ospfRoutingProtocol);
//			getVersionRegistry().getOspfRoutingProtocolRepository().load(versionId, ospfRoutingProtocol);
		}
	}

	public Vector<IPData> getListIPDataForNode(String nodeId, String versionId) {
		Vector<IPData> listIPData = new Vector<IPData>();
		Iterator<IPData> ipIterator = iPDataService.findAnyMatching(QIPData.iPData.versionId.eq(versionId)).iterator();

		while (ipIterator.hasNext()) {
			IPData ipData = ipIterator.next();

			if (nodeId.equals(ipData.getNodeId()))
				listIPData.add(ipData);
		}

		return listIPData;
	}

	public void deleteIPAdressAndALLRelatedInfo(String ipId, String ipAddress, String versionId) {
		if (ipAddress == null)
			return;
		IPData ipData = versionService.getIpData(versionId, ipId);

		if (!alreadyUsedIP(ipData, versionId))
			return;

		if (ipData != null) {
			List<NeighborRecord> records = iPDataService.getNeighborRecordsByIp(versionId, ipData.getIpAddress());

			if (records != null && !records.isEmpty()) {
				records.forEach(r -> neighborRecordService.delete(r));
				considerDeleteNeighborRecords(records);
			}

//			getVersionRegistry().getIPDataRepository().remove(versionId, ipData.getId());
//			getAddPersister().removeIpData(ipData.getId());
//			getDeletePersister().addIpData(ipData);
			iPDataService.delete(ipData);
		}
	}

	private boolean alreadyUsedIP(IPData ipData, String versionId) {
		if (iPDataService.findByVersionIdAndIpAddress(versionId, ipData.getIpAddress()) != null)
			return true;
		else
			return false;
	}

	public void deleteIPAdressV6AndALLRelatedInfo(String ipId, String ipAddress, String versionId) {
		if (ipAddress == null || !alreadyUsedIPV6(ipAddress, versionId))
			return;

		IPDataV6 ipData = versionService.getIpDataV6(versionId, ipId);
		if (ipData != null) {
			iPDataV6Service.delete(ipData);
//			getVersionRegistry().getIPDataV6Repository().remove(versionId, ipData.getId());
//			getAddPersister().removeIpData(ipData.getId());
//			getDeletePersister().addIpDataV6(ipData);
		}
	}

	private boolean alreadyUsedIPV6(String ipAddress, String versionId) {
		return iPDataV6Service.findByVersionIdAndIpAddress(versionId, ipAddress) != null;
	}

	public void saveIpInterfaceProtocol(String nodeId,
			Map<String, Collection<IpInterfaceProtocolInformation>> ipInterfaceProtocolMap, String versionId,
			boolean isAutoImporter) throws UcmdbException {

		if (ipInterfaceProtocolMap == null || ipInterfaceProtocolMap.size() == 0)
			return;

		if (nodeId == null || nodeId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.nodeId.notNull"));

		Collection<IpInterfaceProtocolInformation> ipPInfo = new ArrayList<IpInterfaceProtocolInformation>();
		Map<String, List<String>> savedProtocols = new HashMap<String, List<String>>();
		String errorMessage = "";

		InvNode node = versionService.findByVersionIdAndNodeId(versionId, nodeId);
		if (node == null)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.node.notFound"));

		Set<String> keys = new LinkedHashSet<String>(ipInterfaceProtocolMap.keySet());
		for (String key : keys) {
			NodeInterface nodeInterface = null;
			try {
				nodeInterface = getNodeInterfaceBySBI(node, key);
			} catch (Exception e) {
//				log.error(e.getMessage());
			}
			if (nodeInterface == null) {
				LogicalInterface logicalInterface = findByIdAndVersionId(key, versionId);

				if (logicalInterface == null) {
					ipInterfaceProtocolMap.remove(key);
					throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.interface.notFound"));
				}

				for (IpInterfaceProtocolInformation info : ipInterfaceProtocolMap.get(key))
					info.setNodeInterface(logicalInterface);
			}

			if (ipInterfaceProtocolMap.get(key) != null && ipInterfaceProtocolMap.get(key).size() > 0)
				ipPInfo.addAll(ipInterfaceProtocolMap.get(key));
		}

		for (IpInterfaceProtocolInformation ipInterfaceProtocol : ipPInfo) {
			try {
				String nepInterfaceId = null, parentInterfaceId = null;
				Long vlanId = ipInterfaceProtocol.getVlanId();
				String nodeInterfaceId = null, nepInterfaceName = null;
				NepObject nepInterface = null;
				Integer subInterfaceIndex = null;
				AbstractInterface nodeInterface = null;

				nepInterfaceName = ipInterfaceProtocol.getNodeInterface().getInterfaceName();
				subInterfaceIndex = (ipInterfaceProtocol.getSubInterface() == null ? null
						: ipInterfaceProtocol.getSubInterface().getIndex());
				if (ipInterfaceProtocol.getNodeInterface() instanceof LogicalInterface) {
					nodeInterface = findByIdAndVersionId(ipInterfaceProtocol.getNodeInterface().getId(), versionId);
					nodeInterfaceId = ipInterfaceProtocol.getNodeInterface().getId();
				} else {
					NodeInterfaceBean ni =nodeInterfaceService.getNodeInterfaceByName(versionId, node, nepInterfaceName);
					if (ni.getId() == null)
						ni = nodeInterfaceService.getNodeInterfaceByKey(ni.getNode(), ni.getKey());
					nodeInterface = ni.getNodeInterface();
					nodeInterfaceId = nodeInterface.getId();
				}

				if (subInterfaceIndex != null) {
					SubInterface s = getSubInterfaceByIndex(versionId, node, nepInterfaceName, subInterfaceIndex);
					if (s == null)
						throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.subInterface.notFound"));

					nepInterfaceId = s.getId();
					nepInterface = s;
					parentInterfaceId = nodeInterface.getId();
				} else {
					nepInterface = nodeInterface;
					nepInterfaceId = nodeInterfaceId;
				}

				String id = null;
				if (ipInterfaceProtocol.getProtocolType().equals(NptConstants.VRF)) {
					String vpnId = ipInterfaceProtocol.getVpn().getId();
					Vrf vrf = vrfService.saveVrf(nepInterfaceId, parentInterfaceId, vlanId, vpnId, false, versionId);
					vrf.setPolicy(ipInterfaceProtocol.getPolicy());
					id = vrf.getId();

				} else if (ipInterfaceProtocol.getProtocolType().equals(NptConstants.HSRP)) {
					Integer hsrpGroup = ipInterfaceProtocol.getGroup();
					Integer hsrpPriority = ipInterfaceProtocol.getPriority();
					HsrpRecord hsrpRecord = new HsrpRecord();
					hsrpRecord.setNepInterfaceId(nepInterfaceId);
					hsrpRecord.setParentInterfaceId(parentInterfaceId);
					hsrpRecord.setVlanId(vlanId);
					hsrpRecord.setHsrpGroup(hsrpGroup);
					hsrpRecord.setHsrpPriority(hsrpPriority);
					hsrpRecord.setHsrpType(ipInterfaceProtocol.getHsrpType());
					hsrpRecord.setTrack(ipInterfaceProtocol.getTrack());
					hsrpRecord.setReduction(ipInterfaceProtocol.getReduction());
					hsrpRecord.setAuthentication(ipInterfaceProtocol.getAuthentication());
					hsrpRecord = hsrpRecordService.saveHsrpRecord(node, hsrpRecord, ipInterfaceProtocol.getHsrpIpData(),
							versionId, isAutoImporter);
					id = hsrpRecord.getId();

				} else if (ipInterfaceProtocol.getProtocolType().equals(NptConstants.OSPF)) {
					String ipId = null;
					try {
						IPData ipData = iPDataService.getIpDataByNepInterface(node, nepInterface, nepInterfaceName);
						ipId = ipData.getId();
					} catch (Exception ex) {

					}

					Ospf ospf = new Ospf();
					ospf.setNepInterfaceId(nepInterfaceId);
					ospf.setParentInterfaceId(parentInterfaceId);
					ospf.setVersionId(versionId);
					ospf.setOspfType(ipInterfaceProtocol.getOspfType());
					ospf.setOspfCost(ipInterfaceProtocol.getOspfCost());
					ospf.setOspfIdpSync(ipInterfaceProtocol.getOspfIdpSync());
					ospf.setOspfKeychainName(ipInterfaceProtocol.getOspfKeychainName());
					ospf.setOspfkeyId(ipInterfaceProtocol.getOspfkeyId());
					ospf.setOspfMode(ipInterfaceProtocol.getOspfMode());
					ospf.setOspfTextType(ipInterfaceProtocol.getOspfTextType());
					ospf.setOspfTimerLdpSync(ipInterfaceProtocol.getOspfTimerLdpSync());
					ospf.setOspfTimerHello(ipInterfaceProtocol.getOspfTimerHello());
					ospf.setOspfTimerDead(ipInterfaceProtocol.getOspfTimerDead());
					ospf = ospfService.saveOspf(node.getId(), ipId, ospf, versionId);
					id = ospf.getId();
				} else if (ipInterfaceProtocol.getProtocolType().equals(NptConstants.ISIS)) {
					// IPData ip = getIpDataByNepInterface(node, nepInterface, nepInterfaceName);
					IsisInterfaceConfiguration ospf = new IsisInterfaceConfiguration();
					ospf.setNepInterfaceId(nepInterfaceId);
					ospf.setParentInterfaceId(parentInterfaceId);
					ospf.setVersionId(versionId);
					ospf.setProcessId(ipInterfaceProtocol.getIsisProcess());
					ospf.setIsisLevel(ipInterfaceProtocol.getIsisLevel());
					ospf.setCircuitType(ipInterfaceProtocol.getCircuitType());
					ospf.setAuthenticationMode(ipInterfaceProtocol.getAuthenticationMode());
					ospf.setCost(ipInterfaceProtocol.getIsisCost());
					ospf.setTimerHello(ipInterfaceProtocol.getTimerHello());
					ospf.setTimerHoldingMultiplier(ipInterfaceProtocol.getTimerHoldingMultiplier());
					ospf.setTimerLdpCost(ipInterfaceProtocol.getTimerLdpCost());
					ospf.setIsisComment(ipInterfaceProtocol.getIsisComment());

					ospf = isisInterfaceConfigurationService.saveIsisInterfaceConfiguration(node.getId(), ospf,
							versionId);
					id = ospf.getId();
				}
				if (savedProtocols.get(nodeInterfaceId) == null)
					savedProtocols.put(nodeInterfaceId, new ArrayList<String>());

				savedProtocols.get(nodeInterfaceId).add(id);
			} catch (UcmdbException e) {
				errorMessage += e.getMessage();
//				log.error(e.getMessage());
			}
		}

		try {
			removeOldIpInterfaceProtocols(node.getId(), savedProtocols, versionId, versionService);
		} catch (UcmdbException e) {
			errorMessage += e.getMessage();
		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);
	}

	private NodeInterface getNodeInterfaceBySBI(InvNode node, String key) throws UcmdbException {
		if (!key.contains("/"))
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.mplsService.saveIpInterfaceProtocol.wrongEntryOfKey"));

		String[] inetrafaceIndexes = key.split("/");

		if (inetrafaceIndexes.length != 3 && inetrafaceIndexes.length != 5)
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.mplsService.saveIpInterfaceProtocol.wrongEntryOfKey"));

		int cabinet = 1, shelf = 1, slot = 0, board = 0, iIndex = 0;

		try {
			if (inetrafaceIndexes.length == 3) {
				slot = Integer.parseInt(inetrafaceIndexes[0]);
				board = Integer.parseInt(inetrafaceIndexes[1]);
				iIndex = Integer.parseInt(inetrafaceIndexes[2]);
			} else if (inetrafaceIndexes.length == 5) {
				cabinet = Integer.parseInt(inetrafaceIndexes[0]);
				shelf = Integer.parseInt(inetrafaceIndexes[1]);
				slot = Integer.parseInt(inetrafaceIndexes[2]);
				board = Integer.parseInt(inetrafaceIndexes[3]);
				iIndex = Integer.parseInt(inetrafaceIndexes[4]);
			}
		} catch (NumberFormatException n) {
			throw new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.mplsService.saveIpInterfaceProtocol.wrongEntryOfKey"));
		}

		return getNodeInterfaceBean(cabinet, shelf, slot, board, iIndex);
	}

	public NodeInterface getNodeInterfaceBean(int cabinet, int shelf, int slot, int indexOnSlot, int indexOnBoard) {
		return PIUtil.getNodeInterfaceBean(cabinet, shelf, slot, indexOnSlot, indexOnBoard, new ArrayList<>());
	}

	private void removeOldIpInterfaceProtocols(String nodeId, Map<String, List<String>> savedProtocols,
			String versionId, VersionService versionService) throws UcmdbException {
		List<IpInterfaceProtocol> listToRemove = new ArrayList<IpInterfaceProtocol>();

		String errorMessage = "";
		for (String nodeInterfaceId : savedProtocols.keySet()) {
			try {
				AbstractInterface abstractInterface = null;
				NodeInterfaceBean nodeInterface = versionService.getNodeInterfaceBean(versionId, nodeInterfaceId);

				if (nodeInterface == null) {
					LogicalInterface l = findByIdAndVersionId(nodeInterfaceId, versionId);
					abstractInterface = l;
					if (l == null)
						throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.interface.notFound"));
				} else {
					abstractInterface = nodeInterface.getNodeInterface();
				}

				List<IpInterfaceProtocol> savedIds = getProtocolListByInterfaceId(nodeInterfaceId, versionId,
						versionService);

				if (abstractInterface.getSubInterfaces() != null)
					for (SubInterface s : abstractInterface.getSubInterfaces()) {
						List<IpInterfaceProtocol> ids = getProtocolListByInterfaceId(s.getId(), versionId,
								versionService);
						if (ids != null)
							savedIds.addAll(ids);
					}
				List<String> newProtocolIds = savedProtocols.get(nodeInterfaceId);
				for (IpInterfaceProtocol protocol : savedIds) {
					if (!newProtocolIds.contains(protocol.getId()))
						listToRemove.add(protocol);
				}
			} catch (UcmdbException e1) {
//				log.error(e1.getMessage());
				errorMessage += e1.getMessage();
			}
		}

		for (IpInterfaceProtocol protocolIdToRemove : listToRemove) {
			String interfaceId = protocolIdToRemove.getNepInterfaceId();
			try {
				if (protocolIdToRemove instanceof Vrf)
					deleteVrf(protocolIdToRemove.getNepInterfaceId(), protocolIdToRemove.getId(), versionId);
				else if (protocolIdToRemove instanceof HsrpRecord)
					deleteHsrpRecord(interfaceId, ((HsrpRecord) protocolIdToRemove).getHsrpGroup(), versionId);
				else if (protocolIdToRemove instanceof Ospf)
					deleteOspf(nodeId, interfaceId, versionId);
				else if (protocolIdToRemove instanceof IsisInterfaceConfiguration)
					deleteIsisInterfaceConfiguration(interfaceId, versionId);
			} catch (UcmdbException e) {
				errorMessage += e.getMessage();
//				log.error(e.getMessage());
			}

		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);
	}

	private List<IpInterfaceProtocol> getProtocolListByInterfaceId(String interfaceId, String versionId,
			VersionService versionService) {
		List<IpInterfaceProtocol> protocolIds = new ArrayList<IpInterfaceProtocol>();

		List<HsrpRecord> hsrpRecords = hsrpRecordService.findByVersionIdAndNepInterfaceId(versionId, interfaceId);
		if (hsrpRecords != null)
			protocolIds.addAll(hsrpRecords);

		Ospf ospf = versionService.getOspfByNepInterfaceId(versionId, interfaceId);
		if (ospf != null)
			protocolIds.add(ospf);

		Collection<Vrf> vrfs = vrfService.findByVersionIdAndNepInterfaceId(versionId, interfaceId);
		if (vrfs != null && vrfs.size() > 0)
			for (Vrf vrf : vrfs) {
				protocolIds.add(vrf);
			}
		return protocolIds;
	}
   @Transactional
	public String saveLogicalInterface(InvLogicalInterface entity, Collection<IpInterfaceProtocolInformation> hsrps,
			Map<Integer, ReservedVlan> reservedVlans, String versionId, boolean autoImporterSource,
			boolean overrideReserved, boolean isDeviceManagement) throws UcmdbException, UcmdbWarning {
		LogicalInterface logicalInterface;

		
		    logicalInterface = entity.toLogicalInterface();
		
		
		

		if (logicalInterface == null)
			return null;

		StringBuffer warningMsg = new StringBuffer();
		String nodeId = logicalInterface.getNodeId();
		InvNode node = versionService.findByVersionIdAndNodeId(versionId, nodeId);

		if (node == null) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.notFound"));
			e.setCat(Category.MISSING_OBJECT);
			throw e;
		}

		Collection<IpInterfaceProtocolInformation> subinterfacesProtocols = new ArrayList<IpInterfaceProtocolInformation>();
		Collection<IpInterfaceProtocolInformation> logicalProtocols = new ArrayList<IpInterfaceProtocolInformation>();

		if (hsrps != null)
			for (IpInterfaceProtocolInformation info : hsrps) {
				if (info.getSubInterface() != null)
					subinterfacesProtocols.add(info);
				else
					logicalProtocols.add(info);
			}

		IPData ipData = null;

		if (logicalInterface.getIpData() != null)
			ipData = iPDataService.loadById(logicalInterface.getIpData());
		else {
			ipData = new IPData();
			ipData.setIpAddress(entity.getIpAddress());
			ipData.setMask(entity.getMask());
			ipData.setGateway(entity.getGateway());
		}

		String ipAddress = ipData != null ? ipData.getIpAddress() : null;
		String name = logicalInterface.getInterfaceName();

		if (logicalInterface instanceof VlanInterface && logicalInterface.getVlanId() != null
				&& !logicalInterface.getVlanId().isEmpty()) {
			if (node.getManufacturerName()!=null && ManufacturerValue.Huawei.equals(ManufacturerValue.valueOf(node.getManufacturerName())))
				name = (LogicalInterfaceType.L2_VLAN.equals(logicalInterface.getLogicalInterfaceType())
						? LogicalInterfaceType.L2_VLAN.toString()
						: "Vlanif") + logicalInterface.getVlanId();
			else
				name = (LogicalInterfaceType.L2_VLAN.equals(logicalInterface.getLogicalInterfaceType())
						? LogicalInterfaceType.L2_VLAN.toString()
						: "Vlan") + logicalInterface.getVlanId();
			logicalInterface.setInterfaceName(name);
		}

		validateLogicalIntrefaceData(null, name, ipData, logicalProtocols, nodeId,
				logicalInterface.getLogicalInterfaceType(), logicalInterface.getNodeState(), versionId);

		IPDataV6 ipDataV6 = null;

		if (logicalInterface.getIpDataV6() != null)
			ipDataV6 = iPDataV6Service.findByVersionIdAndIpAddress(logicalInterface.getVersionId(),
					logicalInterface.getIpDataV6());
		if (ipDataV6 == null) {
			ipDataV6 = new IPDataV6();
			ipDataV6.setIpAddress(entity.getIpAddressV6());
			try {
			ipDataV6.setPrefix(Integer.parseInt(entity.getRouteDomain()));
			} catch (NumberFormatException e) {
	            log.error("Invalid routeDomain value: "+ entity.getRouteDomain());
	        }
			ipDataV6.setGateway(entity.getGatewayV6());
		}

		String ipAddressV6 = ipDataV6 != null ? ipDataV6.getIpAddress() : null;

		validateLogicalIntrefaceDataV6(null, name, ipDataV6, logicalProtocols, nodeId,
				logicalInterface.getLogicalInterfaceType(), logicalInterface.getNodeState(), versionId);

		IPDataV6 linkLocalAddress = null;

		if (logicalInterface.getIpDataV6() != null)
			linkLocalAddress = iPDataV6Service.findByVersionIdAndIpAddress(logicalInterface.getVersionId(),
					logicalInterface.getIpDataV6());

		if (linkLocalAddress == null) {
			linkLocalAddress = new IPDataV6();
			linkLocalAddress.setIpAddress(entity.getLinkLocalAddress());
			try {
			linkLocalAddress.setPrefix(Integer.parseInt(entity.getRouteDomain()));
		} catch (NumberFormatException e) {
            // log warning or keep prefix null
            log.error("Invalid routeDomain value: "+ entity.getRouteDomain());
        }
		}

		validateLogicalIntrefaceDataV6(null, name, linkLocalAddress, logicalProtocols, nodeId,
				logicalInterface.getLogicalInterfaceType(), logicalInterface.getNodeState(), versionId);

		logicalInterface.setId(getIdStatic());
		Integer vlan = null, cvlan = null;

		if (logicalInterface.getVlanId() != null && !logicalInterface.getVlanId().trim().isEmpty())
			try {
				vlan = Integer.parseInt(logicalInterface.getVlanId());
			} catch (Exception e) {
			}

		if (logicalInterface.getCVlanId() != null && !logicalInterface.getCVlanId().trim().isEmpty())
			try {
				cvlan = Integer.parseInt(logicalInterface.getCVlanId());
			} catch (Exception e) {
			}

		if (autoImporterSource || overrideReserved) {
			reservedVlanService.overRideReservedVlans(vlan, nodeId, versionId);
			reservedVlanService.overRideReservedVlans(cvlan, nodeId, versionId);
		}

		if (logicalInterface instanceof VlanInterface)
			setVlanId(logicalInterface, logicalInterface.getInterfaceName(), autoImporterSource, reservedVlans,
					overrideReserved, versionId);

		if (logicalInterface instanceof PortChannelInterface) {
			setPortChannelIndex(logicalInterface, logicalInterface.getInterfaceName(), versionId);
			setVlanId(logicalInterface, logicalInterface.getInterfaceName(), autoImporterSource, reservedVlans,
					overrideReserved, versionId);
		}

		RouteMap rMap = null;

		if (logicalInterface.getRouteMap() != null)
			rMap = routeMapService.loadById(logicalInterface.getRouteMap());

		if (logicalInterface.getRouteMap() != null && rMap.getId() != null) {
			List<RouteMap> routeMaps = routeMapService.findByVersionIdAndNodeId(versionId, node.getId());
			RouteMap routeMapToAssigned = null;

			for (RouteMap routeMap : routeMaps)
				if (routeMap.getId().equalsIgnoreCase(rMap.getId()))
					routeMapToAssigned = routeMap;

			if (routeMapToAssigned == null)
				logicalInterface.setRouteMap(null);

			logicalInterface.setRouteMap(routeMapToAssigned.getId());
		} else
			logicalInterface.setRouteMap(null);

		logicalInterface.setPolicy(logicalInterface.getPolicy());
		Vpn vpn = vpnService.findByVersionIdAndVpnId(versionId, logicalInterface.getVrf());

		if (vpn == null)
			logicalInterface.setVrf(null);
		else {
			if (VrfStatus.Reserved.equals(vpn.getVrfStatus())) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.vpn.reserved", vpn.getName()));
				e.setCat(Category.Is_RESERVED);
				throw e;
			}

			logicalInterface.setVrf(vpn.getId());
			setVrfStatus(vpn.getId(), true, versionId);
		}

		if (logicalInterface.getVlanSetTrunk() != null && !logicalInterface.getVlanSetTrunk().isEmpty()) {
			try {
				validateVlanIdsSetTrunk(logicalInterface.getVlanSetTrunk());
			} catch (UcmdbWarning e) {
				warningMsg.append(e.getMessage() + "\n");
				logicalInterface.setVlanSetTrunk(null);
			}
		} else
			logicalInterface.setVlanSetTrunk(null);

		IPData ip = null;
		IPData ip_ = null;

		if (logicalInterface.getIpData() != null)
			ip_ = iPDataService.loadById(logicalInterface.getIpData());

		if (ipAddress != null && !ipAddress.equals("")) {
			ip_ = ipData;
			String ipdataId =iPDataService.saveIPAddressing(node, logicalInterface.getId(), logicalInterface.getInterfaceName(),
					null, ip_, versionId, autoImporterSource, logicalInterface.getNodeState());
			ip = versionService.getIpData(versionId, ipdataId);
		}

		logicalInterface.setIpData(ip==null?null:ip.getId());

		IPDataV6 ipV6 = null;
		IPDataV6 ipV6_ = null;

		if (logicalInterface.getIpDataV6() != null)
			ipV6_ = iPDataV6Service.findByVersionIdAndIpAddress(logicalInterface.getVersionId(),
					logicalInterface.getIpDataV6());

		if (ipAddressV6 != null && !ipAddressV6.equals("")) {
			ipV6_ = ipDataV6;
			String ipdataId = iPDataV6Service.saveIPAddressingV6(node, logicalInterface.getId(), logicalInterface.getInterfaceName(),
					null, ipV6_, versionId, autoImporterSource, false);
			ipV6 = versionService.getIpDataV6(versionId, ipdataId);
		}

		logicalInterface.setIpDataV6(ipV6==null?null:ipV6.getId());

		String linkLocalAddress_ = linkLocalAddress != null ? linkLocalAddress.getIpAddress() : null;

		IPDataV6 linkLocal = null;
		IPDataV6 linkLocal_ = null;

		if (logicalInterface.getIpDataV6() != null)
			linkLocal_ = iPDataV6Service.findByVersionIdAndIpAddress(logicalInterface.getVersionId(),
					logicalInterface.getLinkLocalAddress());

		if (linkLocalAddress_ != null && !linkLocalAddress_.equals("")) {
			linkLocal_ = linkLocalAddress;
			String ipdataId =iPDataV6Service. saveIPAddressingV6(node, logicalInterface.getId(), logicalInterface.getInterfaceName(),
					null, linkLocal_, versionId, autoImporterSource, true);
			linkLocal = versionService.getIpDataV6(versionId, ipdataId);
		}

		logicalInterface.setLinkLocalAddress(linkLocal==null?null:linkLocal.getId());
		logicalInterface.setVersionId(versionId);
		logicalInterface.setNodeId(nodeId);
		logicalInterface.setExternalCode(logicalInterface.getId() + "_" + logicalInterface.getInterfaceName());
		logicalInterface.setDeviceManagement(isDeviceManagement);

		try {
			saveSubinterfacesForLogical(node, logicalInterface.getSubInterfaces(), logicalInterface,
					subinterfacesProtocols, versionId, autoImporterSource);
		} catch (UcmdbWarning e) {
			warningMsg.append(e.getMessage());
		}

		logicalProtocols.addAll(subinterfacesProtocols);

		if (logicalInterface.getPortChannelId() != null && logicalInterface instanceof ServiceInterface)
			validateAssociation(logicalInterface, versionId);
		else {
			logicalInterface.setPortChannelMode(null);
			logicalInterface.setPortChannelId(null);
		}

//		VersionUpdateManager.getInstance().addLogicalInterface(versionId, logicalInterface);
//		NepRegistry.getVersion().getLogicalInterfaceRepository().save(versionId, logicalInterface);
//		getAddPersister().addNodeInterface(logicalInterface);

		save(logicalInterface);

		saveIpProtocolsForLogicalInterface(node.getId(), logicalInterface, logicalProtocols, null,
				logicalInterface instanceof VlanInterface, autoImporterSource, versionId);

		if (warningMsg != null && warningMsg.length() != 0)
			throw new UcmdbWarning(warningMsg.toString(), logicalInterface.getId());

		return logicalInterface.getId();
	}

	private void setPortChannelIndex(LogicalInterface logicalInterface, String name, String versionId) {
		if (!name.toLowerCase().contains("port-channel") && !name.toLowerCase().contains("lag")
				&& !name.toLowerCase().contains("bundle-ether"))
			return;

		StringBuffer index = new StringBuffer();

		for (Character c : name.toCharArray())
			if (Character.isDigit(c))
				index.append(c);

		((PortChannelInterface) logicalInterface).setPortChannelIndex(index.toString());
	}

	public void validateVlanIdsSetTrunk(String vlanIdsTrunk) throws UcmdbWarning {
		try {
			VlanUtils.validateVlanIdsSetTrunk(vlanIdsTrunk);
		} catch (Exception e) {
			throw new UcmdbWarning(e.getMessage(), null);
		}
	}

	@Transactional
	public LogicalInterface saveInterface(LogicalInterface logicalInterface) {
		LogicalInterface interfaceToSave = null;
		if (logicalInterface.getId() == null) {
			logicalInterface.setId(getIdStatic());
			interfaceToSave = logicalInterface;
		} else {
			LogicalInterface existing = loadById(logicalInterface.getId());
			if (existing == null)
				throw new EntityNotFoundException();
			interfaceToSave = logicalInterface;
		}
		return save(interfaceToSave);
	}

	public void considerDeleteNeighborRecords(Collection<NeighborRecord> neighborRecordsToDelete) {
//		for(NeighborRecord record : neighborRecordsToDelete)
//			considerDecomission(AppUserUtil.getUserName(), record);
	}

//	public void considerDecomission(String username, NeighborRecord neighborRecord) {
//		if (!decomissionTracingEnabled)
//			return;
//
//		try {
//			w.lock();
//			HashSet<NeighborRecord> records = neighborRecordPerUser.get(username);
//			if (records == null) {
//				records = new HashSet<NeighborRecord>();
//				neighborRecordPerUser.put(username, records);
//			}
//			records.add(neighborRecord);
//		} catch (Exception exception) {
//			log.error(exception);
//		} finally {
//			w.unlock();
//		}
//	}

	public List<TrafficReportDto> getTrafficReportForAllTunnels(String versionId) {
		List<TrafficReportDto> data = new ArrayList<TrafficReportDto>();

		for (LogicalCircuit oCircuit : versionService.getLogicalCircuits(versionId)) {
			data.addAll(fillTrafficReportByTunnel(versionId, oCircuit));
		}

		return data;
	}

	private List<TrafficReportDto> fillTrafficReportByTunnel(String versionId, LogicalCircuit oCircuit) {
		List<TrafficReportDto> data = new ArrayList<TrafficReportDto>();

		List<TunnelTraffic> traffics = tunnelTrafficService.getTunnelTrafficByTunnelId(oCircuit.getId());
		System.out.println("id " + oCircuit.getId());
		List<LogicalHop> oHops = UcmdbServiceProvider.getInstance().getLogicalHopService()
				.findByLogicalCircuitId(oCircuit.getId());

		Customer customer = null;
		CircuitType serviceType = null;
		String siteComment = null;

		if (oCircuit instanceof ELineLogicalCircuit) {
			ELineLogicalCircuit eLineLogicalCircuit = (ELineLogicalCircuit) oCircuit;
			if (eLineLogicalCircuit.getCustomerId() != null) {
				customer = UcmdbServiceProvider.getInstance().getCustomerService().getRepository()
						.findById(eLineLogicalCircuit.getCustomerId()).orElse(null);
			}
			if (eLineLogicalCircuit.getServiceTypeId() != null) {
				serviceType = UcmdbServiceProvider.getInstance().getCircuitTypeServices().getRepository()
						.findById(eLineLogicalCircuit.getProtectedCircuitId()).orElse(null);
			}
			siteComment = eLineLogicalCircuit.getSiteComment();
		}
		InvNode startNode = versionService.findByNodeIdAndNodeTypeAndVersionId(oCircuit.getStartNodeId(),
				oCircuit.getStartNodeType(), versionId);
		InvNode endNode = versionService.findByNodeIdAndNodeTypeAndVersionId(oCircuit.getEndNodeId(),
				oCircuit.getEndNodeType(), versionId);
		LogicalHop startHop = oHops.get(0);
		LogicalHop endHop = oHops.get(oHops.size() - 1);

		String startPort = getLogicalHopPortStartOrEnd(startHop.getInterface1Type(), startHop.getInterface1Id(),
				versionId);
		String endPort = getLogicalHopPortStartOrEnd(endHop.getInterface1Type(), endHop.getInterface1Id(), versionId);

		Affinity affinity = oCircuit.getAffinity() != null
				? affinityService.getRepository().findById(oCircuit.getAffinity()).orElse(null)
				: null;

		for (TunnelTraffic tunnelTraffic : traffics) {
			Node node = versionService.findNodeByNodeIdAndNodeTypeAndVersionId(tunnelTraffic.getNodeId(),
					tunnelTraffic.getNodeType(), versionId);
			if (node != null) {
				TrafficReportDto row = new TrafficReportDto();

				String nodeType = tunnelTraffic.getNodeType().toString();
				if (node instanceof CircuitTraffic)
					nodeType = "Circuit";

				Map<String, Float> oMap = TrafficUtils.getNodeTraffic((DimTrafficNode) node);
				float capacity = 0f;
				for (Float c : oMap.values()) {
					capacity += c;
				}

				capacity = capacity / 1024;

				row.setTunnelName(oCircuit.getName());
				row.setIdentifier(oCircuit.getIdentifier());
				row.setNodeName(node.getName());
				row.setNodeType(nodeType);
				row.setCapacity(capacity + "");
				row.setStartNode(startNode != null ? startNode.getObjectId() : null);
				row.setEndNode(endNode != null ? endNode.getObjectId() : null);
				row.setStartPort(startPort);
				row.setEndPort(endPort);
				row.setStartSite(startNode != null ? startNode.getSiteObjectId() : null);
				row.setEndSite(endNode != null ? endNode.getSiteObjectId() : null);
				row.setAffinityId(oCircuit.getAffinity() != null ? affinity.getAffinityId() : null);
				row.setAffinityName(oCircuit.getAffinity() != null ? affinity.getName() : null);
				row.setCustomer(customer != null ? customer.getCustomerName() : "");
				row.setServiceType(serviceType != null ? serviceType.toString() : "");
				row.setSiteComment(siteComment != null ? siteComment.toString() : "");
				data.add(row);
			}
		}
		return data;
	}

	private String getLogicalHopPortStartOrEnd(InterfaceTypeForCircuit interfaceType, String interfaceId,
			String versionId) {
		if (interfaceType == InterfaceTypeForCircuit.PHYSICALINTERFACE) {
			return UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(interfaceId).getKey();
//			return versionService.getNodeInterfaceBean(versionId,interfaceId).toString();
		} else if (interfaceType == InterfaceTypeForCircuit.MANAGEMENTINTERFACE) {
			return UcmdbServiceProvider.getInstance().getVirtualInterfaceService().getRepository().findById(interfaceId)
					.toString();
		} else if (interfaceType == InterfaceTypeForCircuit.LOGICALINTERFACE) {
			return getRepository().findById(interfaceId).toString();
		} else if (interfaceType == InterfaceTypeForCircuit.SUBINTERFACE) {
			return UcmdbServiceProvider.getInstance().getSubInterfaceService().getRepository().findById(interfaceId)
					.toString();
		}
		return "";
	}
	 
	public void testLogicalInterface(String objectId, String nodeType, String nodeInterfaceName, String ipAddress, String subnetMask, String ipAddressV6, Integer prefix, String ipLinkLocal, String vlanId, String vlanTrunk) throws UcmdbException {
		
		String message = "\n" /* + I18nManager.getTextParam("exception.ipData.missing.data", ipAddress) */;
		boolean added = true;
		
		if(objectId == null || objectId.isEmpty())
		{
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.objectId.notNull");
			added = false;
		}
		else if(objectId.length() > 100)
		{
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.objectId.less.characters");
			added = false;
		}
		
		if(nodeType == null || nodeType.isEmpty())
		{
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeType.notNull");
			added = false;
		}
		else if(nodeType.length() > 100)
		{
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeType.less.characters");
			
			added = false;
		}
		
		if(nodeInterfaceName == null || nodeInterfaceName.isEmpty())
		{
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeInterface.name.notNull");
			added = false;
		}
		else if(nodeInterfaceName.length() > 100)
		{
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeInterface.name.less.characters");
			added = false;
		}
		if(ipAddress != null && subnetMask != null && !ipAddress.isEmpty() && !subnetMask.isEmpty())
		{
			IPAddressValidation addressValidation = new IPAddressValidation();
			try
			{
				addressValidation.validateIpAndMask(ipAddress, subnetMask, true);
			}
			catch(Exception e)
			{
				throw new UcmdbException(e.getMessage());
			}
		}
		if(ipAddressV6 != null && prefix != null && !ipAddressV6.isEmpty() )
		{
			
			try
			{
				IPAddressV6Validation.validateIpAndPrefix(ipAddressV6, prefix, true);
			}
			catch(Exception e)
			{
				throw new UcmdbException(e.getMessage());
			}
		}
		if(ipLinkLocal != null && !ipLinkLocal.isEmpty() )
		{
			
			try
			{
				IPAddressV6Validation.validateIpAndPrefix(ipLinkLocal, 10, true);
				IPAddressV6Validation.isLinkLocalAddress(ipLinkLocal);
			}
			catch(Exception e)
			{
				throw new UcmdbException(e.getMessage());
			}
		}
		if(vlanId != null && !vlanId.trim().isEmpty())
		{
			try
			{
				Long.parseLong(vlanId);
			}
			catch(NumberFormatException e)
			{
				message += "\n" + vlanId + " " + UcmdbI18nManager.getText("exception.vlanId.wrongFormat");
				added = false;
			}
		}
		
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			
			throw e;
		}
		
	}
	
}