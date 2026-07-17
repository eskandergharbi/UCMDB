package com.nettom.ace.ucmdb.domain.service.common;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
 
import org.apache.commons.validator.routines.InetAddressValidator;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementSubInterface;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord.HsrpType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface.SubInterfaceRole;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.service.model.IpDataReport;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.HsrpService;
import com.nettom.ace.ucmdb.domain.service.IPDataService;
import com.nettom.ace.ucmdb.domain.service.IPDataV6Service;
import com.nettom.ace.ucmdb.domain.service.IPRangeService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NeighborRecordService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.SubInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VirtualInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VlanService;
import com.nettom.ace.ucmdb.domain.service.VpnService;
import com.nettom.ace.ucmdb.domain.service.VrfService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvPhysConfTemplateService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.utils.VersionUtil;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;

public class SubInterfaceServerCsvHandler extends ServerCsvHandler {

 
	private IPDataService ipDataService;
	private IPDataV6Service ipDataV6Service;
	private VlanService vlanService;
	private NodeInterfaceService nodeInterfaceService;
	private InvNetworkElementService invNetworkElementService;
	private SubInterfaceService subInterfaceService;
	private PhysicalConfigurationService physicalConfigurationService;
	private IPRangeService ipRangeService;
	private LogicalInterfaceService logicalInterfaceService;
	private HsrpService hsrpService;
	private VirtualInterfaceService virtualInterfaceService;
	private NeighborRecordService neighborRecordService;
	private VrfService vrfService;
	private VpnService vpnService;
	private InvPhysConfTemplateService invPhysConfTemplateService;

	public SubInterfaceServerCsvHandler(Attribute[] attributes, String versionId, IPDataService ipDataService,
			IPDataV6Service ipDataV6Service, VlanService vlanService, NodeInterfaceService nodeInterfaceService,
			InvNetworkElementService invNetworkElementService, LogicalInterfaceService logicalInterfaceService,
			IPRangeService ipRangeService, VrfService vrfService, NeighborRecordService neighborRecordService,
			PhysicalConfigurationService physicalConfigurationService, VpnService vpnService, HsrpService hsrpService,
			InvPhysConfTemplateService invPhysConfTemplateService, VirtualInterfaceService virtualInterfaceService,
			SubInterfaceService subInterfaceService) {
		super(attributes, versionId);
		this.ipDataService = ipDataService;
		this.ipDataV6Service = ipDataV6Service;
		this.vlanService = vlanService;
		this.nodeInterfaceService = nodeInterfaceService;
		this.invNetworkElementService = invNetworkElementService;
		this.subInterfaceService = subInterfaceService;
		this.physicalConfigurationService = physicalConfigurationService;
		this.ipRangeService = ipRangeService;
		this.logicalInterfaceService = logicalInterfaceService;
		this.hsrpService = hsrpService;
		this.virtualInterfaceService = virtualInterfaceService;
		this.neighborRecordService = neighborRecordService;
		this.vrfService = vrfService;
		this.vpnService = vpnService;
		this.invPhysConfTemplateService = invPhysConfTemplateService;
	}

	@Override
	public void line(Object object, int lineNumber) {
		String[] cols = new String[0];
		if (object instanceof ElementSubInterface) {
			cols = buildValues((ElementSubInterface) object);
		}
		line(cols, lineNumber);
	}

	protected String[] buildValues(ElementSubInterface element) {
		String[] cols = new String[15];

		cols[0] = strValue(element.getObjectId());
		cols[1] = strValue(element.getObjectType());
		cols[2] = strValue(element.getParentInterfaceName());
		cols[3] = strValue(element.getSubInterfaceIndex());
		cols[4] = strValue(element.getIpAddress());
		cols[5] = strValue(element.getSubnetMask());
		cols[6] = strValue(element.getIpAddressV6());
		cols[7] = strValue(element.getPrefix());
		cols[8] = strValue(element.getLinkLocalAddress());
		cols[9] = strValue(element.getVlanId());
		cols[10] = strValue(element.getPhysicalAddress());
		cols[11] = strValue(element.getCVlanId());
		cols[12] = strValue(element.getEncapsulationType());
		cols[13] = strValue(element.getAdminStatus());
		cols[14] = strValue(element.getNodeState());

		if (attribute == null || attribute.length == 0) {
			attribute = new Attribute[7];
			for (int i = 0; i < attribute.length; i++) {
				attribute[i] = new Attribute("");
				attribute[i].setCol(i);
			}
		}

		return cols;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				boolean result = true;
				StringBuffer message = new StringBuffer();
				String objectId = valueTab[0];
				String objectType = valueTab[1];
				String parentInterfaceName = valueTab[2];
				String subInterfaceIndex = valueTab[3];
				String ipAddress = valueTab[4];
				String subnetMask = valueTab[5];
				String ipAddressV6 = valueTab[6];

				Integer prefix = null;

				try {
					prefix = Integer.valueOf(valueTab[7]);
				} catch (Exception e) {
					//
				}
				String linkLocalAddress = valueTab[8];
				String vlanId = valueTab[9];
				String mac = valueTab[10];
				String cvlanId = valueTab[11];
				String encapsulationType = valueTab[12];
				String adminStatus = valueTab[13];
				String interfaceState = valueTab[14];

				try {
					testSubInterface(subInterfaceIndex, objectId, objectType, parentInterfaceName, ipAddress,
							subnetMask, vlanId, cvlanId);
				} catch (UcmdbException e) {
					result = false;
					message.append(e.getMessage());
				}

				if ((ipAddress != null && !ipAddress.trim().isEmpty())
						|| (subnetMask != null && !subnetMask.trim().isEmpty())) {
					boolean isVirtualInterface = false;
					if (parentInterfaceName.equals("NONE"))
						isVirtualInterface = true;
 					try {
						IPAddressValidation.validateIpAndMask(ipAddress, subnetMask, isVirtualInterface);
					} catch (Exception e) {
						result = false;
						message.append(e.getMessage());
					}
				}

				if ((ipAddressV6 != null && !ipAddressV6.trim().isEmpty())) {
					boolean isVirtualInterface = false;
					if (parentInterfaceName.equals("NONE"))
						isVirtualInterface = true;

					try {
						validateIpAndPrefix(ipAddressV6, prefix, isVirtualInterface);
					} catch (Exception e) {
						result = false;
						message.append(e.getMessage());
					}
				}

				if ((linkLocalAddress != null && !linkLocalAddress.trim().isEmpty())) {
					boolean isVirtualInterface = false;
					if (parentInterfaceName.equals("NONE"))
						isVirtualInterface = true;

					try {
						validateIpAndPrefix(linkLocalAddress, 10, isVirtualInterface);
						isLinkLocalAddress(linkLocalAddress);
					} catch (Exception e) {
						result = false;
						message.append(e.getMessage());
					}
				}

				if (result == false)
					addError("ucmdb.exception.sub.interface.importerror", _lineNumber, message.toString());
				else {
					List<String> row = new ArrayList<String>();
					row.add(0, objectId);
					row.add(1, objectType);
					row.add(2, parentInterfaceName);
					row.add(3, subInterfaceIndex);
					row.add(4, ipAddress);
					row.add(5, subnetMask);
					row.add(6, ipAddressV6);
					try {
						row.add(7, String.valueOf(prefix));
					} catch (Exception e) {
						//
					}
					row.add(8, linkLocalAddress);
					row.add(9, vlanId);
					row.add(10, mac);
					row.add(11, cvlanId);
					row.add(12, encapsulationType);
					row.add(13, adminStatus);
					row.add(14, interfaceState);
					lineList.add(row);
				}
			} catch (Exception e) {
				getLogger().error("Error while parsing sub interface line",e);
			}
		}

	}

	@Override
	public void endDocument() {

		if (lineList.size() != 0) {
			try {
				for (int i = 0; i < lineList.size(); i++) {
					List<String> link = lineList.get(i);
					if (link != null) {
						String objectId = link.get(0).trim();
						String objectType = link.get(1);
						String interfaceName = link.get(2).trim();
						String subInterfaceIndex = link.get(3).trim();
						String ipAddress = link.get(4).trim();
						String subnetMask = link.get(5).trim();
						String ipAddressV6 = link.get(6).trim();

						Integer prefix = null;
						try {
							prefix = Integer.valueOf(link.get(7));
						} catch (Exception e) {
							//
						}
						String linkLocalAddress = link.get(8).trim();
						String vlanId = null;
						String mac = link.get(10);
						String cvlanId = link.get(11);
						String encapsulationType = link.get(12).trim();
						String adminStatus = link.get(13);
						String interfaceState = link.get(14);

						if (link.get(9) != null && !link.get(9).isEmpty())
							vlanId = link.get(9).trim();

						InvNode node = versionService.findByObjectIdAndNodeTypeAndVersionId(objectId,
								PossibleNodeType.valueOfType(objectType), versionId);

						if (node == null) {
							addError("ucmdb.exception.node.not.found", Category.MISSING_DATA, objectId);
							continue;
						}

						try {

							NodeInterfaceBean nodeInterface = null;
							try {
								nodeInterface = nodeInterfaceService.getNodeInterfaceByName(versionId, node,
										interfaceName);
							} catch (Exception e) {
								e.printStackTrace();
								nodeInterface = nodeInterfaceService.getNodeInterfaceByKey(node, interfaceName);

							}
							if (nodeInterface != null && nodeInterface.getNodeInterface().getId() == null) {
								 
//									

									 NodeInterface createdInterface=nodeInterfaceService.saveInterface(nodeInterface.getNodeInterface());
									 nodeInterface.setId(createdInterface.getId());
								
							} else {
								addError("ucmdb.exception.node.interface.not.found.on.node", Category.MISSING_INTERFACE,
										interfaceName, objectId);
								continue;
							}

							nodeInterface = nodeInterfaceService.getNodeInterfaceByKey(node, nodeInterface.getKey());
							if (nodeInterface == null) {
								addError("ucmdb.exception.node.interface.not.found.on.node", Category.MISSING_INTERFACE,
										interfaceName, objectId);
								continue;
							}

							Integer index = Integer.parseInt(subInterfaceIndex);
							SubInterface subI = null;
							try {
								subI = logicalInterfaceService.getSubInterfaceByIndex(versionId, node, interfaceName,
										index, SubInterfaceRole.SubInterface, ipAddress, ipAddressV6, linkLocalAddress);
							} catch (UcmdbException e) {
								getLogger().error("",e);
							}

							if (subI == null) {
								subI = new SubInterface();
								subI.setId(subInterfaceService.getIdStatic());
								subI.setIndex(index);
								subI.setSubInterfaceName(nodeInterface.getNodeInterfaceName());
 								nodeInterface.getSubInterfaces().add(subI);
							}

							subI.setNodeInterfaceId(nodeInterface.getId());
							subI.setPhysicalAddress(mac);
							subI.setEncapsulationType(encapsulationType);
							try {
								subI.setAdminStatus(AdminStatus.fromString(adminStatus));
							} catch (Exception ex) {
								getLogger().error("Error while parsing admin status",ex);
							}

							try {
								subI.setNodeState(InterfaceState.valueOf(interfaceState));
							} catch (Exception ex) {
								getLogger().error("Error while parsing interface type",ex);
							}
							String nodeId = subI.getId();

							// save ipdata for subInterface
							IPData ipData = null;
							try {
								if ((ipAddress != null && !ipAddress.trim().isEmpty())
										|| (subnetMask != null && !subnetMask.trim().isEmpty())) {

										ipData = new IPData();
										ipData.setIpAddress(ipAddress);
										ipData.setNodeId(nodeId);
										ipData.setIndex(String.valueOf(index));
										ipData.setNetworkInterfaceName(interfaceName);
										ipData.setVersionId(versionId);
									

									String ipdataId =ipDataService.saveIPAddressing(node, nodeId, interfaceName, index + "", ipData,
											versionId, false, subI.getNodeState());
									ipData = versionService.getIpData(versionId, ipdataId);
								}
							} catch (UcmdbException ex) {
								addError(ex.getMessage(), ex.getCat());

//								if (Category.IP_ALREADY_USED.equals(ex.getCat()) && node != null
//										&& node.getNptName() != null)
//									ErrorHandler.getInstance().addIpConflictErrorData(ipAddress,
//											node != null ? node.getNptName() : null);
							}
							subI.setIpdata(ipData.getId());

							// save ipdataV6 for subInterface
							IPDataV6 ipV6 = null;
							try {
								if ((ipAddressV6 != null && !ipAddressV6.trim().isEmpty()) || prefix != null) {
									String ipdataId =ipDataV6Service. saveIPAddressingV6(node, nodeId, interfaceName, index + "",
											new IPDataV6(ipAddress), versionId, false, false);
									ipV6 = versionService.getIpDataV6(versionId, ipdataId);
									subI.setIpDataV6(ipV6.getId());
								}
							} catch (UcmdbException ex) {
								addError(ex.getMessage(), ex.getCat());

//								if (Category.IP_ALREADY_USED.equals(ex.getCat()) && node != null
//										&& node.getNptName() != null)
//									ErrorHandler.getInstance().addIpConflictErrorData(ipAddressV6,
//											node != null ? node.getNptName() : null);
							}
							

							// save iplinkLocal for subInterface
							IPDataV6 ipLinkLocal = null;
							try {
								if ((linkLocalAddress != null && !linkLocalAddress.trim().isEmpty())) {
									String ipLinkLocalId =ipDataV6Service. saveIPAddressingV6(node, nodeId, interfaceName, index + "",
											new IPDataV6(ipAddress), versionId, false, true);
									ipLinkLocal = versionService.getIpDataV6(versionId, ipLinkLocalId);
									subI.setLinkLocalAddress(ipLinkLocal.getId());

								}
							} catch (UcmdbException ex) {
								addError(ex.getMessage(), ex.getCat());

//								if (Category.IP_ALREADY_USED.equals(ex.getCat()) && node != null
//										&& node.getNptName() != null)
//									ErrorHandler.getInstance().addIpConflictErrorData(linkLocalAddress,
//											node != null ? node.getNptName() : null);
							}

							if (vlanId != null)
							 vlanService.checkVlanId(nodeInterface.getNode(), vlanId, versionId);

							if (cvlanId != null)
								vlanService.checkVlanId(nodeInterface.getNode(), cvlanId, versionId);

							vlanService.saveVlanForNepObject(subI.getVlanId(), vlanId, subI.getId(), versionId);
							vlanService.saveVlanForNepObject(subI.getCVlanId(), cvlanId, subI.getId(), versionId);

							subI.setVlanId(vlanId);
							subI.setCVlanId(cvlanId);
         					subInterfaceService.save(subI);

 					} catch (UcmdbException e) {
							addError(e.getMessage(), e.getCat());
						}
					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testSubInterface(String subInterfaceIndex, String objectType, String parentNodeObjectId,
			String nodeInterfaceName, String ipAddress, String mask, String vlanId, String cVlanId)
			throws UcmdbException {

		String message = UcmdbI18nManager.getTextParam("exception.subInterface.missing.data", nodeInterfaceName,
				subInterfaceIndex);
		boolean added = true;

		if (parentNodeObjectId == null || parentNodeObjectId.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.objectId.notNull");
			added = false;
		} else if (parentNodeObjectId.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("exception.objectId.less.characters");
			added = false;
		}

		if (objectType == null || objectType.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.nodeType.notNull");
			added = false;
		} else if (objectType.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("exception.nodeType.less.characters");
			added = false;
		}

		if (nodeInterfaceName == null || nodeInterfaceName.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.nodeInterface.name.notNull");
			added = false;
		} else if (nodeInterfaceName.length() > 100) {
			message = "\n" + UcmdbI18nManager.getText("exception.nodeInterface.name.less.characters");
			added = false;
		}

		if (subInterfaceIndex == null || subInterfaceIndex.isEmpty()) {
			message += "\n" + UcmdbI18nManager.getText("exception.subInterfaceIndex.notNull");
			added = false;
		} else {
			try {
				Integer.parseInt(subInterfaceIndex);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.subInterfaceIndex.wrongFormat");
				added = false;
			}
		}

		if (vlanId != null && !vlanId.isEmpty()) {
			try {
				Long.parseLong(vlanId.trim());
				if (cVlanId != null && !cVlanId.isEmpty())
					Long.parseLong(cVlanId.trim());
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("exception.vlanId.wrongFormat");
				added = false;
			}
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			throw e;
		}
	}

	public static boolean validateIpAndPrefix(String ipAddress, Integer prefix, boolean isVirtualInterface)
			throws Exception {

		String errorMessage = "";

		if ((ipAddress == null || ipAddress.trim().isEmpty()))
			return true;

		if (!validateAddressFormat(ipAddress) && !ipAddress.equals("")) {
			errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress);
			throw new Exception(errorMessage);
		}

		if (prefix == null) {
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.prefix.wrongentry");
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

	public static boolean validateAddressFormat(String strAddress) {
		return InetAddressValidator.getInstance().isValidInet6Address(strAddress);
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


	public IPDataV6 getIPDataByIpV6Identifier(String versionId, IPDataV6 ipAddress) {
		return ipDataV6Service.findByVersionIdAndIpAddress(versionId, ipAddress.getIpAddress());
	}

	private IPDataV6 getLinkLocalByNodeId(String nodeId, String versionId) {
		Iterable<IPDataV6> ips = ipDataV6Service.findByVersionIdAndNodeId(versionId, nodeId);
//		Iterable<IPDataV6> ips = ipDataQuery.findByNodeId(versionId, nodeId);

		if (ips != null && ips.iterator().hasNext()) {
			for (IPDataV6 ipDataV6 : ips) {
				try {
					if (isLinkLocalAddress(ipDataV6.getIpAddress()))
						return ipDataV6;
				} catch (Exception e) {
				}
			}
		}
		return null;
	}

	public IPDataV6 getNoneLinkLocalIpDataV6ByNodeId(String nodeId, String versionId) {
		IPDataV6 ipDataV6 = null;

		Iterable<IPDataV6> ips = ipDataV6Service.findByVersionIdAndNodeId(versionId, nodeId);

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


	public IPData getIPDataByIpIdentifier(String versionId, IPData ipAddress) {
		return ipDataService.findByVersionIdAndIpAddress(versionId, ipAddress.getIpAddress());
	}

	public IPData getIpDataByNodeId(String nodeId, String versionId) {
		Collection<IPData> ips = ipDataService.findByNodeIdAndVersionId(nodeId, versionId);

		if (ips == null || ips.isEmpty())
			return null;
		return ips.iterator().next();
	}

 
	public boolean freeUpIPV4(String versionId, IPData ipAddress, InterfaceState state) {
		if (state == null || !InterfaceState.UP.equals(state))
			return false;

		if (versionService == null || ipAddress == null || ipAddress.getIpAddress() == null) {
			return false;
		}

		AbstractInterface oldInterface = getInterfaceByIp(versionId, ipAddress.getIpAddress());

		if (oldInterface != null) {
			if (oldInterface.getIpData() != null && oldInterface.getIpData().equals(ipAddress.getIpAddress())) {
				if (oldInterface.getNodeState() != null && !InterfaceState.UP.equals(oldInterface.getNodeState())) {
					deleteIPAdressAndALLRelatedInfo(ipAddress.getId(), ipAddress.getIpAddress(), versionId);
					oldInterface.setIpData(null);
//					getAddPersister().addNodeInterface(oldInterface);
					return true;
				}
			} else if (oldInterface.getSubInterfaces() != null) {// IP configured onSubinterface
				Collection<SubInterface> subInterfaces = oldInterface.getSubInterfaces();
				SubInterface oldSubinterface = null;

				for (SubInterface subInterface : subInterfaces) {
					IPData subIpData = ipDataService.loadById(subInterface.getIpdata());
					if (subIpData != null && ipAddress.getIpAddress().equals(subIpData.getIpAddress())) {
						oldSubinterface = subInterface;
						break;
					}
				}
				if (oldSubinterface != null && oldSubinterface.getNodeState() != null
						&& !InterfaceState.UP.equals(oldSubinterface.getNodeState())) {
					deleteIPAdressAndALLRelatedInfo(ipAddress.getId(), ipAddress.getIpAddress(), versionId);

					oldSubinterface.setIpdata(null);
					subInterfaceService.save(oldSubinterface);
//					getAddPersister().addSubInterface(oldSubinterface);
//					VersionUpdateManager.getInstance().addSubInterface(versionId, oldSubinterface);

					oldInterface.setSubInterfaces(subInterfaces);
//					nodeInterfaceService.save(oldInterface);
//					getAddPersister().addNodeInterface(oldInterface);
					return true;
				}
			}
		}
		return false;
	}

	public AbstractInterface getInterfaceByIp(String versionId, String ip, Set<String> preferedDomains)
			throws UcmdbException {
		if (ip == null)
			return null;
		AbstractInterface interfaceToReturn = getNodeInterfaceByIp(versionId, ip, preferedDomains);
		if (interfaceToReturn == null)
			interfaceToReturn = getLogicalInterfacesByIP(versionId, ip, preferedDomains);
		if (interfaceToReturn == null)
			interfaceToReturn = getInterfaceFromHsrpIp(versionId, ip, preferedDomains);
		if (interfaceToReturn == null)
			interfaceToReturn = getVirtualInterfacesByIP(versionId, ip, preferedDomains);

		return interfaceToReturn;
	}

	public NodeInterface getNodeInterfaceByIp(String versionId, String ipAddress, Set<String> preferedDomains)
			throws UcmdbException {
		if (ipAddress == null || ipAddress.isEmpty())
			return null;

		IPData ipData = getIPDataByIp(versionId, ipAddress, preferedDomains);

		if (ipData != null) {
			String ipInterfaceId = ipData.getNodeId();
			if (ipInterfaceId == null)
				return null;
			NodeInterfaceBean ipInterface = versionService.getNodeInterfaceBean(versionId, ipInterfaceId);
			if (ipInterface != null && ipInterface.getIpData() != null
					&& ipInterface.getIpData().equals(ipData.getId()))
				return ipInterface.getNodeInterface();

			SubInterface subInterface = subInterfaceService.findByNodeInterfaceIdAndVersionId(ipInterfaceId, versionId)
					.get(0);
			if (subInterface != null) {
				NodeInterfaceBean oNodeInterfaceBean = versionService.getNodeInterfaceBean(versionId,
						subInterface.getNodeInterfaceId());
				if (oNodeInterfaceBean != null)
					return oNodeInterfaceBean.getNodeInterface();
			}
		}
		return null;
	}

	public IPData getIPDataByIp(String versionId, String ipAddress, Set<String> preferedDomains) throws UcmdbException {
		return ipDataService.findByVersionIdAndIpAddress(versionId, ipAddress);

//		if(ips != null) {
//			IPData defaultDomainIp = ips.stream().filter(ip -> ip.getRouteDomain() == null || ip.getRouteDomain().isEmpty()).findFirst().orElse(null);
//			
//			if(preferedDomains != null && !preferedDomains.isEmpty()) {
//				final Set<String> pd = preferedDomains.stream().filter(o -> o != null).map(o -> o.toLowerCase()).collect(Collectors.toSet());
//				
//				List<IPData> filteredIps = ips.stream().filter(ip -> ip.getRouteDomain() != null && pd.contains(ip.getRouteDomain().toLowerCase())).collect(Collectors.toList());
//				
//				if(filteredIps.size() == 1)
//					return filteredIps.get(0);
//				else if(filteredIps.size() > 1)
//					throw new UcmdbException("Duplicate IP Address " + ipAddress + " over domain(s) " + preferedDomains);
//			}
//			
//			if(defaultDomainIp != null)
//				return defaultDomainIp;
//			
//			throw new UcmdbException("Duplicate IP Address " + ipAddress + " over domain(s) " + preferedDomains);
//		}
//		else
//			return null;
	}

	public LogicalInterface getLogicalInterfacesByIP(String versionId, String ipAddress, Set<String> preferedDomains)
			throws UcmdbException {
		if (ipAddress == null || ipAddress.isEmpty())
			return null;

		IPData ipData = getIPDataByIp(versionId, ipAddress, preferedDomains);

		if (ipData == null)
			return null;

		String ipInterfaceId = ipData.getNodeId();

		if (ipInterfaceId == null)
			return null;

		LogicalInterface logicalInterface = logicalInterfaceService.findByIdAndVersionId(ipInterfaceId, versionId);

		if (logicalInterface != null && logicalInterface.getIpData() != null
				&& logicalInterface.getIpData().equals(ipData.getId()))
			return logicalInterface;

		SubInterface subInterface = subInterfaceService.findByIdAndVersionId(ipInterfaceId, versionId);

		if (subInterface != null)
			return logicalInterfaceService.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);

		return null;
	}

	private AbstractInterface getInterfaceFromHsrpIp(String versionId, String ip, Set<String> preferedDomains)
			throws UcmdbException {

		if (ip == null || ip.isEmpty())
			return null;

		AbstractInterface interfaceToReturn = null;// can be NodeInterfaceBean or LogicalInterface
		Hsrp hsrp = getHsrpByIp(versionId, ip, preferedDomains);
		if (hsrp != null && hsrp.getHsrpRecords().size() > 0) {
			HsrpRecord validRecord = null;
			for (HsrpRecord hsrpRecord : hsrp.getHsrpRecords()) {
				if (validRecord == null || hsrpRecord.getHsrpPriority() > validRecord.getHsrpPriority())
					validRecord = hsrpRecord;
			}
			if (validRecord != null) {
				if (validRecord.getParentInterfaceId() != null) {
					NodeInterfaceBean nodeInterfaceBean = null;
					nodeInterfaceBean = versionService.getNodeInterfaceBean(versionId,
							validRecord.getParentInterfaceId());
					if (nodeInterfaceBean != null)
						interfaceToReturn = nodeInterfaceBean.getNodeInterface();
					else
						interfaceToReturn = logicalInterfaceService
								.findByIdAndVersionId(validRecord.getParentInterfaceId(), versionId);
				} else {
					NodeInterfaceBean nodeInterfaceBean = null;
					nodeInterfaceBean = versionService.getNodeInterfaceBean(versionId, validRecord.getNepInterfaceId());
					if (nodeInterfaceBean != null)
						interfaceToReturn = nodeInterfaceBean.getNodeInterface();
					else
						interfaceToReturn = logicalInterfaceService
								.findByIdAndVersionId(validRecord.getNepInterfaceId(), versionId);
				}
			}
		}

		return interfaceToReturn;
	}

	public Hsrp getHsrpByIp(String versionId, String hsrpIp, Set<String> preferedDomains) throws UcmdbException {
		Hsrp hsrp = null;

		for (Hsrp v : hsrpService.findAnyMatching(QHsrp.hsrp.versionId.eq(versionId)))
			if (v.getHsrpIp() != null && v.getHsrpIp() != null && v.getHsrpIp().equals(hsrpIp)) {
				hsrp = v;
				break;
			}

		return hsrp;
	}

	public VirtualInterface getVirtualInterfacesByIP(String versionId, String ipAddress, Set<String> preferedDomains)
			throws UcmdbException {
		if (ipAddress == null || ipAddress.trim().isEmpty())
			return null;

		IPData ipData = getIPDataByIp(versionId, ipAddress, preferedDomains);

		if (ipData == null)
			return null;

		String ipInterfaceId = ipData.getNodeId();

		if (ipInterfaceId == null)
			return null;

		VirtualInterface virtualInterface = virtualInterfaceService.findByIdAndVersionId(ipInterfaceId, versionId);

		if (virtualInterface != null && virtualInterface.getIpData() != null
				&& virtualInterface.getIpData().equals(ipData.getId()))
			return virtualInterface;

		SubInterface subInterface = subInterfaceService.findByIdAndVersionId(ipInterfaceId, versionId);

		if (subInterface != null)
			return virtualInterfaceService.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);

		return null;
	}

	@Deprecated
	public AbstractInterface getInterfaceByIp(String versionId, String ip) {
		if (ip == null)
			return null;

		AbstractInterface interfaceToReturn = null;
		boolean isIpV6 = false;

		try {
			isIpV6 = validateIp(ip, null, null, true);
		} catch (Exception e) {
			// TODO nothing to do
		}

		if (!isIpV6) {

			interfaceToReturn = versionService.getNodeInterfaceByIp(versionId, ip);

			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getLogicalInterfacesByIP(versionId, ip);
			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getInterfaceFromHsrpIp(versionId, ip);
			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getVirtualInterfacesByIP(versionId, ip);
		} else {

			interfaceToReturn = versionService.getNodeInterfaceByIp(versionId, ip);

			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getLogicalInterfacesByIPV6(versionId, ip);
			// TODO fill when HSRP is added for IPV6
			if (interfaceToReturn == null)
				interfaceToReturn = versionService.getVirtualInterfacesByIPV6(versionId, ip);
		}

		return interfaceToReturn;
	}

	public static boolean validateIp(String ipAddress, Integer prefix, String gatewayAddress,
			boolean isVirtualInterface) throws Exception {
		String errorMessage = "";
		try {
			validateIpAndPrefix(ipAddress, prefix, isVirtualInterface);
		} catch (Exception e) {
			errorMessage = e.getMessage();
			throw new Exception(errorMessage);
		}
		if (ipAddress != null && ipAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000") && prefix != null
				&& gatewayAddress != null && gatewayAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000"))
			return true;
		if (ipAddress != null && prefix != null && gatewayAddress != null && !gatewayAddress.trim().isEmpty()) {
			if (!validateAddressFormat(gatewayAddress)) {
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.gateway.wrongFormat", gatewayAddress);
				throw new Exception(errorMessage);
			}
			if (ipAddress.equals(gatewayAddress)) {
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.ipandGateway.couldntbe.same");
				throw new Exception(errorMessage);
			}
		}
		if (errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}

	public void deleteIPAdressAndALLRelatedInfo(String ipId, String ipAddress, String versionId) {
		if (ipAddress == null || !alreadyUsedIP(ipAddress, versionId))
			return;

		IPData ipData = versionService.getIpData(versionId, ipId);
		if (ipData != null) {
			ipDataService.delete(ipData);
//			getVersionRegistry().getIPDataRepository().remove(versionId, ipData.getIpAddress());
			ipData.setIpStatus(IPStatus.Free);
			ipData.setNodeId(null);
			ipData.setNetworkInterfaceName(null);
			ipData.setIndex(null);

			ipDataService.save(ipData);
//			getAddPersister().addIpData(ipData);
//			getVersionRegistry().getIPDataRepository().put(versionId, ipData.getIpAddress(), ipData);
//			VersionUpdateManager.getInstance().addIpInSameRange(versionId, ipData);

			List<NeighborRecord> records = neighborRecordService.findByIdAndVersionId(ipData.getIpAddress(), versionId);
			records.forEach(n -> neighborRecordService.delete(n));
			neighborRecordService.considerDeleteNeighborRecords(records);
		}
	}

	private boolean alreadyUsedIP(String ipAddress, String versionId) {
		if (ipDataService.findByVersionIdAndIpAddress(versionId, ipAddress) != null)
			return true;
		else
			return false;
	}

	public List<IpDataReport> getIpDataReport(Collection<IPData> ips, String versionId) {
		List<IpDataReport> ipDataReport = new ArrayList<IpDataReport>();
		Map<String, SubInterface> subInterfacesMap = VersionUtil.toSubInterfaceMap(subInterfaceService.findAll());
		for (IPData ipData : ips) {
			String nodeName = null;
			String nodeType = "";
			String nodeInterfaceName = "";
			String subInterfaceIndex = "";
			String dumpsDescription = "";
			NodeInterfaceBean nodeInterfaceBean = null;
			if (ipData.getNodeId() != null)
				nodeInterfaceBean = versionService.getNodeInterfaceBean(versionId, ipData.getNodeId());
			VirtualInterface virtualInterface = null;
			LogicalInterface loopbackInterface = null;
			SubInterface subInterface = null;
			String vrf = "";
			String vlan = "";
			if (nodeInterfaceBean != null && nodeInterfaceBean.getNode() != null) {
				nodeName = nodeInterfaceBean.getNode().getName();
				nodeType = nodeInterfaceBean.getNode().getNodeType().toString();
				nodeInterfaceName = nodeInterfaceBean.toString();
				dumpsDescription = nodeInterfaceBean.getDescription() == null ? "" : nodeInterfaceBean.getDescription();
				Collection<Vrf> vrfs = vrfService.findByVersionIdAndNepInterfaceId(versionId,
						nodeInterfaceBean.getId());
				if (vrfs != null && vrfs.size() > 0) {
					for (Vrf vrf2 : vrfs) {
						vrf = vpnService.findByVersionIdAndVpnId(versionId, vrf2.getVpn()).getName() + "";
						vlan = (vrf2.getVlanId() != null ? vrf2.getVlanId().toString() : "") + "";
						break;
					}
				} else {
					vlan = nodeInterfaceBean.getVlanId();
					if (vlan == null || vlan.length() < 0)
						vlan = nodeInterfaceBean.getVlanSetTrunk();
					if (vlan == null || vlan.isEmpty())
						vlan = "";
				}
				if (nodeName != null) {
					ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(), ipData.getGateway(),
							nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan, ipData.getIpStatus(),
							ipRangeService.loadById(ipData.getIpRange()), ipData.getDescription(), dumpsDescription,
							nodeType, nodeInterfaceBean.getNode()));

				}
			} else {
				if (ipData.getNodeId() != null)
					virtualInterface = virtualInterfaceService.findByIdAndVersionId(ipData.getNodeId(), versionId);

				if (virtualInterface != null) {
					InvNode invNode = versionService.findByVersionIdAndNodeId(versionId, virtualInterface.getNodeId());
					if (invNode == null)
						continue;

					nodeName = invNode.getName();
					nodeType = invNode.getNodeType().toString();

					nodeInterfaceName = virtualInterface.getInterfaceName();

					ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(), ipData.getGateway(),
							nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan, ipData.getIpStatus(),
							ipRangeService.loadById(ipData.getIpRange()), ipData.getDescription(), dumpsDescription,
							nodeType, invNode));

				} else {
					if (ipData.getNodeId() != null)
						loopbackInterface = logicalInterfaceService.findByIdAndVersionId(ipData.getNodeId(), versionId);
					if (loopbackInterface != null) {
						InvNode invNode = versionService.findByVersionIdAndNodeId(versionId,
								loopbackInterface.getNodeId());

						if (invNode != null) {
							nodeName = invNode.getName();
							nodeType = invNode.getNodeType().toString();
						}
						nodeInterfaceName = loopbackInterface.getInterfaceName();
						dumpsDescription = loopbackInterface.getDescription() == null ? ""
								: loopbackInterface.getDescription();
						Vpn vrfBean = vpnService.findByVersionIdAndVpnId(versionId, loopbackInterface.getVrf());
						vrf = "";
						if (vrfBean != null) {
							vrf = vrfBean.getName();
						}
						if (loopbackInterface.getVlanId() != null)
							vlan = loopbackInterface.getVlanId();
						if (nodeName != null) {
							ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
									ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan,
									ipData.getIpStatus(), ipRangeService.loadById(ipData.getIpRange()),
									ipData.getDescription(), dumpsDescription, nodeType, invNode));

						}
					} else {
						if (ipData.getNodeId() != null)
							subInterface = subInterfacesMap.get(ipData.getNodeId());
						if (subInterface != null) {
							NodeInterfaceBean interfaceBean = versionService.getNodeInterfaceBean(versionId,
									subInterface.getNodeInterfaceId());
							InvNode ne = null;
							if (interfaceBean != null) {
								nodeName = interfaceBean.getNode().getName();
								nodeType = interfaceBean.getNode().getNodeType().toString();
								nodeInterfaceName = interfaceBean.toString();
								dumpsDescription = interfaceBean.getDescription() == null ? ""
										: interfaceBean.getDescription();
								ne = interfaceBean.getNode();
							} else {
								LogicalInterface loopBackInterface2 = logicalInterfaceService
										.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);
								if (loopBackInterface2 != null) {
									InvNode invNode = versionService.findByVersionIdAndNodeId(versionId,
											loopBackInterface2.getNodeId());
									nodeName = invNode.getName();
									nodeType = invNode.getNodeType().toString();
									nodeInterfaceName = loopBackInterface2.toString();
									dumpsDescription = loopBackInterface2.getDescription() == null ? ""
											: loopBackInterface2.getDescription();
									ne = invNode;
								}
							}
							subInterfaceIndex = subInterface.getIndex() + "";
							if (subInterface.isSecondaryIp()) {
								subInterfaceIndex = "Secondary";
							} else
								nodeInterfaceName = subInterface.getName();
							Collection<Vrf> vrfs = vrfService.findByVersionIdAndNepInterfaceId(versionId,
									subInterface.getId());
							if (vrfs != null && vrfs.size() > 0) {
								for (Vrf vrf2 : vrfs) {
									vrf = vpnService.findByVersionIdAndVpnId(versionId, vrf2.getVpn()).getName() + "";
									vlan = (vrf2.getVlanId() != null ? vrf2.getVlanId().toString() : "") + "";
									break;
								}
							} else {
								vlan = subInterface.getVlanId() != null ? subInterface.getVlanId() : "";
							}
							if (nodeName != null) {
								ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
										ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan,
										ipData.getIpStatus(), ipRangeService.loadById(ipData.getIpRange()),
										ipData.getDescription(), dumpsDescription, nodeType, ne));
							}
						} else {
							Hsrp hsrp = hsrpService.findByVersionIdAndHsrpId(versionId, ipData.getIpAddress());

							if (hsrp != null) {
								for (HsrpRecord hsrpRecord : hsrp.getHsrpRecords()) {
									String interfaceId = hsrpRecord.getNepInterfaceId();
									String parentInterfacId = hsrpRecord.getParentInterfaceId();

									if (interfaceId != null && !interfaceId.isEmpty()) {
										NodeInterfaceBean hsrpInterface = null;
										SubInterface s = null;

										if (parentInterfacId == null || parentInterfacId.isEmpty()) {
											hsrpInterface = versionService.getNodeInterfaceBean(versionId, interfaceId);
										} else {
											hsrpInterface = versionService.getNodeInterfaceBean(versionId,
													parentInterfacId);
											try {
												s = getSubInterfaceByIdAndInterfaceId(versionId, parentInterfacId,
														interfaceId);

											} catch (UcmdbException e) {
												e.printStackTrace();
											}
										}

										InvNode invNode = null;

										String hsrpType = hsrpRecord.getHsrpType() == null ? HsrpType.VRRP.toString()
												: hsrpRecord.getHsrpType().toString();
										if (hsrpInterface == null) {
											if (parentInterfacId == null || parentInterfacId.isEmpty()) {
												loopbackInterface = logicalInterfaceService
														.findByIdAndVersionId(interfaceId, versionId);
												if (null == loopbackInterface)
													continue;
											} else {
												loopbackInterface = logicalInterfaceService
														.findByIdAndVersionId(parentInterfacId, versionId);

												if (null == loopbackInterface)
													continue;
												try {
													s = getSubInterfaceByIdAndInterfaceId(versionId, parentInterfacId,
															interfaceId);
												} catch (UcmdbException e) {
													e.printStackTrace();
												}
											}

											invNode = versionService.findByVersionIdAndNodeId(versionId,
													loopbackInterface.getNodeId());
											nodeInterfaceName = hsrpType + "  " + loopbackInterface.getInterfaceName();
											dumpsDescription = loopbackInterface.getDescription() == null ? ""
													: loopbackInterface.getDescription();
										} else {
											invNode = hsrpInterface.getNode();
											dumpsDescription = hsrpInterface.getDescription() == null ? ""
													: hsrpInterface.getDescription();
											nodeInterfaceName = hsrpType + "  " + hsrpInterface.toString();
										}

										if (invNode == null)
											continue;

										if (s != null) {
											if (!s.isSecondaryIp()) {
												subInterfaceIndex = s.getIndex().toString();
												nodeInterfaceName = s.getName();
											} else
												subInterfaceIndex = "Secondary";
										}

										nodeName = invNode.getName();
										nodeType = invNode.getNodeType().toString();
										vlan = hsrpRecord.getVlanId() != null ? hsrpRecord.getVlanId().toString() : "";

										ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
												ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex,
												vrf, vlan, ipData.getIpStatus(),
												ipRangeService.loadById(ipData.getIpRange()), ipData.getDescription(),
												dumpsDescription, nodeType, invNode));
									}
								}
							} else {
								ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
										ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan,
										ipData.getIpStatus(), ipRangeService.loadById(ipData.getIpRange()),
										ipData.getDescription(), dumpsDescription, nodeType, null));
							}
						}
					}
				}
			}
		}
		return ipDataReport;
	}

	public SubInterface getSubInterfaceByIdAndInterfaceId(String versionId, String parentInterfaceId,
			String subInterfaceId) throws UcmdbException {
		if (parentInterfaceId == null || parentInterfaceId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.nodeId.notNull"));

		if (subInterfaceId == null || subInterfaceId.isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getText("exception.ipInterfaceProtocol.parentInterfaceId.notNull"));

		NodeInterfaceBean nodeInterface = versionService.getNodeInterfaceBean(versionId, parentInterfaceId);
		AbstractInterface abstractInterface = null;

		if (nodeInterface == null) {
			abstractInterface = logicalInterfaceService.findByIdAndVersionId(versionId, parentInterfaceId);
			if (abstractInterface == null)
				throw new UcmdbException(UcmdbI18nManager.getText("exception.interface.notFound"));
		} else
			abstractInterface = nodeInterface.getNodeInterface();

		for (SubInterface subI : abstractInterface.getSubInterfaces())
			if (subI.getId() != null && subI.getId().equals(subInterfaceId))
				return subI;

		throw new UcmdbException(UcmdbI18nManager.getText("exception.subInterface.notFound"));
	}

	private IpDataReport generateIpDataReport(String ipAddress, String mask, String gateway, String nodeName,
			String interfaceName, String interfaceIndex, String vrf, String vlan, IPStatus ipStatus, IPRange ipRange,
			String description, String dumpsDescription, String nodeType, InvNode ne) {

		IpDataReport ipDataReport = new IpDataReport();
		String ipRangeStr = "";
		if (ipRange != null)
			ipRangeStr = ipRange.getFromIP() + "-" + ipRange.getToIP();
		ipDataReport.setIpAddress(ipAddress);
		ipDataReport.setMask(mask == null || mask.isEmpty() ? "" : mask);
		ipDataReport.setGateway(gateway == null || gateway.isEmpty() ? "" : gateway);
		ipDataReport.setNodeName(nodeName == null || nodeName.isEmpty() ? "" : nodeName);
		ipDataReport.setNodeType(nodeType);
		if (interfaceIndex != null && !interfaceIndex.isEmpty() && interfaceIndex.equalsIgnoreCase("secondary"))
			ipDataReport.setInterfaceName(
					interfaceName == null || interfaceName.isEmpty() ? "" : interfaceName + "." + interfaceIndex);
		else
			ipDataReport.setInterfaceName(interfaceName == null || interfaceName.isEmpty() ? "" : interfaceName);
		ipDataReport.setInterfaceIndex(
				interfaceIndex == null || interfaceIndex.isEmpty() && !interfaceIndex.equalsIgnoreCase("secondary")
						? "--------"
						: interfaceIndex);
		ipDataReport.setVrf(vrf == null ? "" : vrf);
		ipDataReport.setVlan(vlan == null ? "" : vlan);
		ipDataReport.setDumpsDescription(dumpsDescription == null ? "" : dumpsDescription);
		ipDataReport.setIpStatus(ipStatus == null ? "" : ipStatus.toString());
		ipDataReport.setIpRangeStr(ipRangeStr == null ? "" : ipRangeStr);
		ipDataReport.setDescription(description == null ? "" : description);
//		ipDataReport.setNe(ne);
//		ipDataReport.setRouteDomain(routeDomain);
		return ipDataReport;
	}

	public void removeIpInSameRange(String versionId, String ipAddress) {
		IPData ipData = ipDataService.findByVersionIdAndIpAddress(versionId, ipAddress);

		if (ipData != null) {
			if (ipData.getMask() != null && ipData.getMask().equals("255.255.255.255")) {
//				getVersionRegistry().getIpInSameRangeMapListRepository().remove(versionId, ipData.getIpAddress());
				return;
			}
			IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(ipData.getIpAddress(), ipData.getMask());
			String networkIp = ipSubnetUtils.getInfo().getNetworkAddress();
			String mask = ipSubnetUtils.getInfo().getNetmask();
			String key = networkIp + "/" + mask;
//			if (getVersionRegistry().getIpInSameRangeMapListRepository().get(versionId, key) != null
//					&& getVersionRegistry().getIpInSameRangeMapListRepository().get(versionId, key).size() == 1)
//				getVersionRegistry().getIpInSameRangeMapListRepository().remove(versionId, key);
//			else if (getVersionRegistry().getIpInSameRangeMapListRepository().get(versionId, key) != null
//					&& getVersionRegistry().getIpInSameRangeMapListRepository().get(versionId, key).size() != 1)
//				getVersionRegistry().getIpInSameRangeMapListRepository().get(versionId, key)
//						.remove(ipData.getIpAddress());
		}
	}
}
