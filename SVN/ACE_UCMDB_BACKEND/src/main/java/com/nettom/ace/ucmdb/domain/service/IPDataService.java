package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord.HsrpType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.neighboring.QNeighborRecord;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.npt.ipinterfaceprotocol.IpInterfaceProtocolInformation;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.service.model.IpDataReport;
import com.nettom.ace.ucmdb.domain.model.utils.IPAddressValidationUtils;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.IPDataRepository;
import com.nettom.ace.ucmdb.domain.utils.VersionUtil;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IPDataService extends FollowedEntityService<IPData, String, IPDataRepository> {

	@Autowired
	private IPRangeService iPRangeService;
	
	public void _validateIPdataFields(IPData ipdata) throws UcmdbException {
		if (ipdata == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPData.exist"));
		}

		if (ipdata.getRequester() == null || ipdata.getRequester().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.IPData.missing.mandatory", " Requester "));
		}

		if (ipdata.getAssignedBy() == null || ipdata.getAssignedBy().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.IPData.missing.mandatory", " AssignedBy "));
		}

		if (ipdata.getIpStatus() == null) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.IPData.missing.mandatory", " Status "));
		}

		if (ipdata.getIpAddress() == null || ipdata.getIpAddress().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.IPData.missing.mandatory", " IP Address "));
		}

		if (ipdata.getMask() == null || ipdata.getMask().isEmpty()) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.IPData.missing.mandatory", " Mask "));
		}

		if (!ipdata.getMask().isEmpty() && ipdata.getMask() != null) {
			try {
				validateIpAndMask(true, ipdata.getIpAddress(), ipdata.getMask(), true, true);
			} catch (Exception ex) {
				throw new UcmdbException("IP " + ipdata.getIpAddress() + " has a wrong format: " + ex.getMessage());
			}
		}
	}

	public static boolean validateIpAndMask(boolean validateIPRange, String ipAddress, String subNetMask,
			boolean isVirtualInterface, boolean isIpam) throws Exception {
		if ((ipAddress == null || ipAddress.trim().isEmpty()) && (subNetMask == null || subNetMask.trim().isEmpty())) {
			return true;
		}

		if (ipAddress != null && ipAddress.equals("0.0.0.0") && subNetMask != null && subNetMask.equals("0.0.0.0")) {
			return true;
		}

		StringBuilder errorMessage = new StringBuilder();

		if (ipAddress == null || ipAddress.trim().isEmpty()) {
			errorMessage.append(UcmdbI18nManager.getText("ucmdb.exception.subnetmask.wrongentry"));
		} else {
			if (!IPAddressValidationUtils.validateAddressFormat(ipAddress)) {
				errorMessage.append("\n")
						.append(UcmdbI18nManager.getTextParam("ucmdb.exception.ipaddress.wrongFormat", ipAddress));
				throw new RuntimeException(errorMessage.toString());
			} else if (ipAddress.equals("127.0.0.1")) {
				errorMessage.append("\n").append(UcmdbI18nManager.getText("ucmdb.exception.couldnt.beused"));
				throw new RuntimeException(errorMessage.toString());
			}
		}

		if (subNetMask == null || subNetMask.trim().isEmpty()) {
			errorMessage.append("\n").append(UcmdbI18nManager.getText("ucmdb.exception.subnetmask.wrongentry"));
			throw new RuntimeException(errorMessage.toString());
		} else {
			if (!IPAddressValidationUtils.validateAddressFormat(subNetMask)) {
				errorMessage.append("\n")
						.append(UcmdbI18nManager.getTextParam("ucmdb.exception.subnetMask.wrongFormat", subNetMask));
				throw new RuntimeException(errorMessage.toString());
			}

			if (subNetMask.equalsIgnoreCase("255.255.255.255") && !isVirtualInterface) {
				errorMessage.append("\n").append(UcmdbI18nManager.getText("ucmdb.exception.subnetmask.available"));
				throw new RuntimeException(errorMessage.toString());
			}

			if (subNetMask.equalsIgnoreCase("0.0.0.0")) {
				errorMessage.append("\n").append(UcmdbI18nManager.getText("ucmdb.exception.lowest.subnetmask"));
				throw new RuntimeException(errorMessage.toString());
			}

		}

		if (errorMessage.length() == 0) {
			return true;
		} else {
			throw new RuntimeException(errorMessage.toString());
		}
	}

	public String saveIPAddressing(InvNode telNode, String id, String string, Object object, String ipAddress,
			String subnetMask, String gateway, String versionId, Boolean isAutoImporter) {
		// TODO Auto-generated method stub
		return null;
	}
	public String saveIPAddressing(InvNode ne, String nodeId, String selectedInterfaceName,
			String selectedInterfaceIndex, IPData newIpData, String versionId, boolean isAutoImporter,
			InterfaceState interfaceState) throws UcmdbException {

		// validate the new IP fields
		validateIpData(newIpData, nodeId);

		if (nodeId == null) {
			return null;
		}

		IPData oldNodeIp = getIpDataByNodeId(nodeId, versionId);
		Object oldInterface = (nodeId == null) ? null : getIpDataOwner(nodeId, versionId);

		if (newIpData == null) {
			if (oldNodeIp != null && oldInterface != null)
				freeIpDataFromNodes(oldNodeIp, oldInterface, versionId);
			return null;
		}

		// fetch existing IPs and interfaces
		IPData usedIp = findByVersionIdAndIpAddress(versionId, newIpData.getIpAddress());
		Object usedInterface = (usedIp == null) ? null : getIpDataOwner(usedIp.getNodeId(), versionId);

		IPData resultIpData = null;

		// check reserved range if IP is new
		if (usedIp == null && !isAutoImporter) {
//			log.info("Start reserved IP range check for: " + newIpData.getIpAddress());
			IPRange smallerRange =iPRangeService.getSmallerIPRangeForIPAddress(newIpData.getIpAddress(), versionId);

			if (smallerRange != null && !IPStatus.Free.equals(smallerRange.getRangeStatus())) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.ipdata.belongs.to.reservedIPRange",
								newIpData.getIpAddress(), smallerRange.getFromIP(), smallerRange.getToIP()));
				e.setCat(Category.RESERVED_IP_RANGE);
				e.setNepType(NeTypes.IPDATA);
//				e.setErrorType(ErrorAlarm.NETWORK_WARN);
				throw e;
			}
//			log.info("End reserved IP range check for: " + newIpData.getIpAddress());
		}

		boolean updateOldIp = false, deleteOldIp = false, deleteUsedIp = false, createNewIp = false;

		if (usedIp == oldNodeIp && usedIp != null && oldNodeIp != null)
			updateOldIp = true;
		else {
			deleteOldIp = oldInterface != null;
			deleteUsedIp = usedInterface != null && UcmdbServiceProvider.getInstance().getHsrpService().IsDownInterface(usedInterface, versionId);
			createNewIp = usedInterface == null || UcmdbServiceProvider.getInstance().getHsrpService().IsDownInterface(usedInterface, versionId);
		}

		// case 1: old = new â†’ nothing should be changed
		if (updateOldIp) {
//			log.info("Old IP equals used IP -> nothing to do for IP: " + newIpData.getIpAddress());

//			getVersionRegistry().getIPDataRepository().remove(versionId, oldNodeIp.getId());

			oldNodeIp.setMask(newIpData.getMask());
			oldNodeIp.setGateway(newIpData.getGateway());

			save(oldNodeIp);
//			getAddPersister().addIpData(oldNodeIp);
//			getVersionRegistry().getIPDataRepository().put(versionId, oldNodeIp.getId(), oldNodeIp);
//			VersionUpdateManager.getInstance().addIpInSameRange(versionId, oldNodeIp);

			return oldNodeIp.getId();
		}

		// delete old ip
		if (deleteOldIp)
			freeIpDataFromNodes(oldNodeIp, oldInterface, versionId);

		if (deleteUsedIp)
			freeIpDataFromNodes(usedIp, usedInterface, versionId);

		if (createNewIp) {
			resultIpData = createIpData(nodeId, selectedInterfaceName, selectedInterfaceIndex, versionId, newIpData);

			if (isAutoImporter) {
//				ErrorHandler.getInstance().addImportAddedInfo(resultIpData.getIpAddress() + " is successfully added",
//						NeTypes.IPDATA, resultIpData.getId(), Category.SUCCESSFULLY_ADDED, resultIpData.getIpAddress());
			}

			return resultIpData.getId();
		}

		if (!createNewIp && !updateOldIp)
			throw UcmdbServiceProvider.getInstance().getHsrpService().ipAlreadyUsedException(ne, selectedInterfaceName, newIpData, usedIp, versionId, nodeId);

		return resultIpData != null ? resultIpData.getId() : null;
	}

	public Vector<IPData> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}

	public IPData findByVersionIdAndIpAddress(String versionId, String ipAddress) {
		return getRepository().findByVersionIdAndIpAddress(versionId, ipAddress);
	}

	public IPData getIpDataByNodeId(String nodeId, String versionId) {
		Collection<IPData> ips = findByNodeIdAndVersionId(nodeId, versionId);

		if (ips == null || ips.isEmpty())
			return null;

		return ips.iterator().next();
	}
	public IPData findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id).orElse(null);
	}

	private boolean alreadyUsedIP(String ipAddress, String versionId) {
		if (findByNodeIdAndVersionId(versionId, ipAddress) != null)
			return true;
		else
			return false;
	}

	public void deleteIPAdressAndALLRelatedInfo(String ipId, String ipAddress, String versionId) {
		if (ipAddress == null || !alreadyUsedIP(ipAddress, versionId))
			return;
		IPData ipData = versionService.getIpData(versionId, ipId);
		if (ipData != null) {
			deleteById(ipData.getIpAddress());
			ipData.setIpStatus(IPStatus.Free);
			ipData.setNodeId(null);
			ipData.setNetworkInterfaceName(null);
			ipData.setIndex(null);

			// List<NeighborRecord> records =
			// neighborRecordService.findByVersionIdAndIpAddress(versionId,
			// ipData.getIpAddress());
			// records.forEach( n ->neighborRecordService.delete(n));
			/*
			 * records.forEach(n -> decomissionedItemService.considerDeleteNode(n,
			 * n.getVersionId())); to be complete later
			 * deleteService.considerDeleteNeighborRecords(records);
			 */
		}
	}

	public void testIpData(InvIPData ipData1, InvIPData ipData2, String versionId) throws UcmdbException {
		if (ipData1 != null) {
			IPData data = versionService.getIpData(versionId, ipData1.getIpAddress());
			if (data != null && !data.getIpStatus().equals(IPStatus.Free)) {
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ip.alreadyUsed.tryAgain",
						ipData1.getIpAddress(), data.getIpStatus()));
			}
		}
		if (ipData2 != null) {
			IPData data = versionService.getIpData(versionId, ipData2.getIpAddress());
			if (data != null && !data.getIpStatus().equals(IPStatus.Free))
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ip.alreadyUsed.tryAgain",
						ipData2.getIpAddress(), data.getIpStatus()));
		}

	}

	public void testIPData(String nodeType, String nodeInterfaceName, String subInterfaceIndex, String ipAddress,
			String subnetMask, String gateway, String ipStatus) throws UcmdbException {

		String message = UcmdbI18nManager.getTextParam("ucmdb.exception.ip-data.missing.data", ipAddress) + ": ";
		boolean added = true;
		IPStatus status = null;
		if (ipStatus == null || ipStatus.isEmpty()) {
			message += "Ip Status, ";
			added = false;
		} else {
			status = IPStatus.fromString(ipStatus);
		}

		if (status != null && status.equals(IPStatus.UsedByNetwork)) {

			if (nodeType == null || nodeType.isEmpty()) {
				message += "Node Type, ";
				added = false;
			}

			if (nodeInterfaceName == null || nodeInterfaceName.isEmpty()) {
				message += "Interface Name, ";
				added = false;
			}

			if (subInterfaceIndex != null && !subInterfaceIndex.trim().isEmpty()) {
				try {
					Integer.parseInt(subInterfaceIndex);
				} catch (NumberFormatException e) {
					message += UcmdbI18nManager.getText("ucmdb.exception.subInterfaceIndex.wrongFormat");

					added = false;
				}
			}
		} else if (status != null && !status.equals(IPStatus.UsedByNetwork)) {
			message += " Object Id should not be filled for non UsedByNetwork Ips";
			added = false;
		}
		if (!added) {
			UcmdbException e = new UcmdbException(message);

			throw e;
		}

	}

	// check if the provided ip address exists in DB
	public boolean doesIpExit(String ipAddress, String versionId) {
		return getRepository()
				.exists(QIPData.iPData.ipAddress.eq(ipAddress).and(QIPData.iPData.versionId.eq(versionId)));
	}

	public IPData getIpDataByNepInterface(InvNode node, NepObject nepInterface, String parentInterfaceName)
			throws UcmdbException {
		String ip = null;
		String errorMessage = "";

		if (nepInterface instanceof SubInterface) {
			ip = ((SubInterface) nepInterface).getIpdata();
			String name = ((SubInterface) nepInterface).getIndex() + "";
			if (ip == null)
				errorMessage = UcmdbI18nManager.getTextParam("exception.subInterface.ipDataNull", parentInterfaceName,
						name);
		} else if (nepInterface instanceof NodeInterface) {
			ip = ((NodeInterface) nepInterface).getIpData();
			if (ip == null)
				errorMessage = UcmdbI18nManager.getTextParam("exception.nepInterface.ipDataNull", node.getName(),
						parentInterfaceName);
		} else if (nepInterface instanceof LogicalInterface) {
			ip = ((LogicalInterface) nepInterface).getIpData();
			if (ip == null)
				errorMessage = UcmdbI18nManager.getTextParam("exception.nepInterface.ipDataNull", node.getName(),
						parentInterfaceName);
		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);

		IPData ipData = null;

		if (ip != null)
			ipData = loadById(ip);

		return ipData;
	}

	public IPData createIpData(String nodeId, String selectedInterfaceName, String selectedInterfaceIndex,
			String versionId, IPData newIpData) {
		IPData result = new IPData(getIdStatic(), nodeId, newIpData.getIpAddress(), newIpData.getMask(),
				newIpData.getGateway(), selectedInterfaceName, selectedInterfaceIndex, versionId);
//	    result.setId(nodeId); // set the generated id to the node id regarding the matching of node id and id
		result.setRouteDomain(newIpData.getRouteDomain());
		result.setIpStatus(IPStatus.UsedByNetwork);
		result.setSite(null);

//		getAddPersister().addIpData(result);
//		getVersionRegistry().getIPDataRepository().put(versionId, result.getId(), result);
//		VersionUpdateManager.getInstance().addIpInSameRange(versionId, result);

		save(result);

		return result;
	}

	public boolean freeIpDataFromNodes(IPData ipData, Object ipNodeOwner, String versionId) throws UcmdbException {
		if (ipData == null || ipNodeOwner == null)
			return false;

		// Case 1: IP directly on the node interface
		if (ipNodeOwner instanceof AbstractInterface) {
			AbstractInterface nodeInterface = (AbstractInterface) ipNodeOwner;

			deleteIpData(versionId, ipData);
			nodeInterface.setIpData(null);
//			getAddPersister().addNodeInterface(nodeInterface);

		} else if (ipNodeOwner instanceof NodeInterface) {
			NodeInterface nodeInterface = (NodeInterface) ipNodeOwner;

			deleteIpData(versionId, ipData);
			nodeInterface.setIpData(null);
			UcmdbServiceProvider.getInstance().getNodeInterfaceService().save(nodeInterface);
//			getAddPersister().addNodeInterface(nodeInterface.getNodeInterface());

		} else if (ipNodeOwner instanceof SubInterface) {
			SubInterface subInterface = (SubInterface) ipNodeOwner;

			deleteIpData(versionId, ipData);
			subInterface.setIpdata(null);
//			getAddPersister().addSubInterface(subInterface);
			UcmdbServiceProvider.getInstance().getSubInterfaceService().save(subInterface);

		} else if (ipNodeOwner instanceof Hsrp) {
			Hsrp hsrp = (Hsrp) ipNodeOwner;

			deleteIpData(versionId, ipData);
			hsrp.setHsrpIp(null);
			UcmdbServiceProvider.getInstance().getHsrpService().save(hsrp);
//			getAddPersister().addHsrp(hsrp);
		}

		return true;
	}

	private void deleteIpData(String versionId, IPData ipData) throws UcmdbException {
		if (ipData == null)
			return;

		List<NeighborRecord> records = getNeighborRecordsByIp(versionId, ipData.getIpAddress());

		if (records != null && !records.isEmpty()) {
			records.forEach(r -> UcmdbServiceProvider.getInstance().getNeighborRecordService().delete(r));
			considerDeleteNeighborRecords(records);
		}

		delete(ipData);
//		getVersionRegistry().getIPDataRepository().remove(versionId, ipData.getId());
//		getAddPersister().removeIpData(ipData.getId());
//		getDeletePersister().addIpData(ipData);
	}

	public Object getIpDataOwner(String ipOwnerId, String versionId) {
		Object result = null;

		result = UcmdbServiceProvider.getInstance().getNodeInterfaceService().findByVersionIdAndId(versionId,
				ipOwnerId);

		if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().findByVersionIdAndId(versionId, ipOwnerId)
				.isEmpty())
			result = null;

		if (result == null)
			result = UcmdbServiceProvider.getInstance().getSubInterfaceService().findByIdAndVersionId(ipOwnerId,
					versionId);
		if (result == null)
			result = UcmdbServiceProvider.getInstance().getHsrpService().findByVersionIdAndHsrpId(versionId, ipOwnerId);

		if (result == null)
			result = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().findByIdAndVersionId(ipOwnerId,
					versionId);
		if (result == null)
			result = UcmdbServiceProvider.getInstance().getVirtualInterfaceService().findByIdAndVersionId(ipOwnerId,
					versionId);

		return result;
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

	public List<NeighborRecord> getNeighborRecordsByIp(String versionId, String ipAddress) {
		List<NeighborRecord> results = new ArrayList<>();

		if (ipAddress == null)
			return results;

		for (NeighborRecord record : UcmdbServiceProvider.getInstance().getNeighborRecordService()
				.findAnyMatching(QNeighborRecord.neighborRecord.versionId.eq(versionId)))
			if (record.getRealLocalPortIp().equals(ipAddress) || record.getRealFarPortIp().equals(ipAddress))
				results.add(record);

		return results;
	}

	public List<IpDataReport> getIpDataReport(Collection<IPData> ips, String versionId) {
		List<IpDataReport> ipDataReport = new ArrayList<IpDataReport>();
		Map<String, SubInterface> subInterfacesMap = VersionUtil
				.toSubInterfaceMap(UcmdbServiceProvider.getInstance().getSubInterfaceService().findAnyMatching());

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

			if (nodeInterfaceBean != null && nodeInterfaceBean.getNodeId() != null) {
				nodeName = nodeInterfaceBean.getNode().getName();
				nodeType = nodeInterfaceBean.getNode().getNodeType().toString();
				nodeInterfaceName = nodeInterfaceBean.toString();
				dumpsDescription = nodeInterfaceBean.getDescription() == null ? "" : nodeInterfaceBean.getDescription();

				Collection<Vrf> vrfs = UcmdbServiceProvider.getInstance().getVrfService()
						.findByVersionIdAndVrfId(versionId, nodeInterfaceBean.getId());

				if (vrfs != null && vrfs.size() > 0) {
					for (Vrf vrf2 : vrfs) {
						if (vrf2.getVpn() != null) {
							Vpn vpn = UcmdbServiceProvider.getInstance().getVpnService()
									.findByVersionIdAndVpnId(versionId, vrf2.getVpn());
							vrf = vpn.getName() + "";
						}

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

				IPRange ipRange = null;

				if (ipData.getIpRange() != null)
					ipRange = UcmdbServiceProvider.getInstance().getIpRangeService().loadById(ipData.getIpRange());

				if (ipRange != null) {
					if (nodeName != null) {
						ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
								ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan,
								ipData.getIpStatus(), ipRange, ipData.getDescription(), dumpsDescription, nodeType,
								nodeInterfaceBean.getNode(), ipData.getRouteDomain()));

					}
				} else {
					if (ipData.getNodeId() != null)
						virtualInterface = UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
								.findByNodeIdAndVersionId(ipData.getNodeId(), versionId).stream()
								.collect(Collectors.toList()).get(0);

					if (virtualInterface != null) {
						InvNode telecomNode = versionService.findByVersionIdAndNodeId(versionId,
								virtualInterface.getNodeId());
						if (telecomNode == null)
							continue;

						nodeName = telecomNode.getName();
						nodeType = telecomNode.getNodeType().toString();

						nodeInterfaceName = virtualInterface.getInterfaceName();

						ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
								ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan,
								ipData.getIpStatus(), ipRange, ipData.getDescription(), dumpsDescription, nodeType,
								telecomNode, ipData.getRouteDomain()));

					} else {
						if (ipData.getNodeId() != null)
							loopbackInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
									.findByIdAndVersionId(ipData.getNodeId(), versionId);
						if (loopbackInterface != null) {
							InvNode telecomNode = versionService.findByVersionIdAndNodeId(versionId,
									loopbackInterface.getNodeId());
							if (telecomNode != null) {
								nodeName = telecomNode.getName();
								nodeType = telecomNode.getNodeType().toString();
							}
							nodeInterfaceName = loopbackInterface.getInterfaceName();
							dumpsDescription = loopbackInterface.getDescription() == null ? ""
									: loopbackInterface.getDescription();

							Vpn vrfBean = UcmdbServiceProvider.getInstance().getVpnService()
									.findByVersionIdAndVpnId(versionId, loopbackInterface.getVrf());
							vrf = "";

							if (vrfBean != null)
								vrf = vrfBean.getName();

							if (loopbackInterface.getVlanId() != null)
								vlan = loopbackInterface.getVlanId();

							if (nodeName != null) {
								ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
										ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf, vlan,
										ipData.getIpStatus(), ipRange, ipData.getDescription(), dumpsDescription,
										nodeType, telecomNode, ipData.getRouteDomain()));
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
									LogicalInterface loopBackInterface2 = UcmdbServiceProvider.getInstance()
											.getLogicalInterfaceService()
											.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);
									if (loopBackInterface2 != null) {
										InvNode nodeBean = versionService.findByVersionIdAndNodeId(versionId,
												loopBackInterface2.getNodeId());
										nodeName = nodeBean.getName();
										nodeType = nodeBean.getNodeType().toString();
										nodeInterfaceName = loopBackInterface2.toString();
										dumpsDescription = loopBackInterface2.getDescription() == null ? ""
												: loopBackInterface2.getDescription();
										ne = nodeBean;
									}
								}
								subInterfaceIndex = subInterface.getIndex() + "";

								if (subInterface.isSecondaryIp())
									subInterfaceIndex = "Secondary";
								else
									nodeInterfaceName = subInterface.getName();
								Collection<Vrf> vrfs_ = UcmdbServiceProvider.getInstance().getVrfService()
										.findByVersionIdAndVrfId(versionId, subInterface.getId());
								if (vrfs_ != null && vrfs_.size() > 0) {
									for (Vrf vrf2 : vrfs_) {

										if (vrf2.getVpn() != null) {
											Vpn vpn = UcmdbServiceProvider.getInstance().getVpnService()
													.loadById(vrf2.getVpn());

											if (vpn != null)
												vrf = vpn.getName() + "";
										}

										vlan = (vrf2.getVlanId() != null ? vrf2.getVlanId().toString() : "") + "";
										break;
									}
								} else {
									vlan = subInterface.getVlanId() != null ? subInterface.getVlanId() : "";
								}
								if (nodeName != null) {
									ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
											ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf,
											vlan, ipData.getIpStatus(), ipRange, ipData.getDescription(),
											dumpsDescription, nodeType, ne, ipData.getRouteDomain()));
								}
							} else {
								Hsrp hsrp = UcmdbServiceProvider.getInstance().getHsrpService()
										.findByVersionIdAndHsrpId(versionId, ipData.getIpAddress());

								if (hsrp != null) {
									for (HsrpRecord hsrpRecord : hsrp.getHsrpRecords()) {
										String interfaceId = hsrpRecord.getNepInterfaceId();
										String parentInterfacId = hsrpRecord.getParentInterfaceId();

										if (interfaceId != null && !interfaceId.isEmpty()) {
											NodeInterfaceBean hsrpInterface = null;
											SubInterface s = null;

											if (parentInterfacId == null || parentInterfacId.isEmpty()) {
												hsrpInterface = versionService.getNodeInterfaceBean(versionId,
														interfaceId);
											} else {
												hsrpInterface = versionService.getNodeInterfaceBean(versionId,
														parentInterfacId);
												try {
													s = versionService.getSubInterfaceByIdAndInterfaceId(versionId,
															parentInterfacId, interfaceId);

												} catch (UcmdbException e) {
													e.printStackTrace();
												}
											}

											InvNode node = null;

											String hsrpType = hsrpRecord.getHsrpType() == null
													? HsrpType.VRRP.toString()
													: hsrpRecord.getHsrpType().toString();
											if (hsrpInterface == null) {
												if (parentInterfacId == null || parentInterfacId.isEmpty()) {
													loopbackInterface = UcmdbServiceProvider.getInstance()
															.getLogicalInterfaceService()
															.findByIdAndVersionId(interfaceId, versionId);
													if (null == loopbackInterface)
														continue;
												} else {
													loopbackInterface = UcmdbServiceProvider.getInstance()
															.getLogicalInterfaceService()
															.findByIdAndVersionId(parentInterfacId, versionId);
													if (null == loopbackInterface)
														continue;
													try {
														s = versionService.getSubInterfaceByIdAndInterfaceId(versionId,
																parentInterfacId, interfaceId);
													} catch (UcmdbException e) {
														e.printStackTrace();
													}
												}

												node = versionService.findByVersionIdAndNodeId(versionId,
														loopbackInterface.getNodeId());
												nodeInterfaceName = hsrpType + "  "
														+ loopbackInterface.getInterfaceName();
												dumpsDescription = loopbackInterface.getDescription() == null ? ""
														: loopbackInterface.getDescription();
											} else {
												node = hsrpInterface.getNode();
												dumpsDescription = hsrpInterface.getDescription() == null ? ""
														: hsrpInterface.getDescription();
												nodeInterfaceName = hsrpType + "  " + hsrpInterface.toString();
											}

											if (node == null)
												continue;

											if (s != null) {
												if (!s.isSecondaryIp()) {
													subInterfaceIndex = s.getIndex().toString();
													nodeInterfaceName = s.getName();
												} else
													subInterfaceIndex = "Secondary";
											}

											nodeName = node.getName();
											nodeType = node.getNodeType().toString();
											vlan = hsrpRecord.getVlanId() != null ? hsrpRecord.getVlanId().toString()
													: "";

											ipDataReport.add(generateIpDataReport(ipData.getIpAddress(),
													ipData.getMask(), ipData.getGateway(), nodeName, nodeInterfaceName,
													subInterfaceIndex, vrf, vlan, ipData.getIpStatus(), ipRange,
													ipData.getDescription(), dumpsDescription, nodeType, node,
													ipData.getRouteDomain()));
										}
									}
								} else {
									ipDataReport.add(generateIpDataReport(ipData.getIpAddress(), ipData.getMask(),
											ipData.getGateway(), nodeName, nodeInterfaceName, subInterfaceIndex, vrf,
											vlan, ipData.getIpStatus(), ipRange, ipData.getDescription(),
											dumpsDescription, nodeType, null, ipData.getRouteDomain()));
								}
							}
						}
					}
				}
			}
		}
		return ipDataReport;
	}

	private IpDataReport generateIpDataReport(String ipAddress, String mask, String gateway, String nodeName,
			String interfaceName, String interfaceIndex, String vrf, String vlan, IPStatus ipStatus, IPRange ipRange,
			String description, String dumpsDescription, String nodeType, InvNode ne, String routeDomain) {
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
		ipDataReport.setNe(ne);
		ipDataReport.setRouteDomain(routeDomain);
		return ipDataReport;
	}

	public void validateIpData(String interfaceName, InvNode node, IPData ipAddress, String logicalInterfaceId,
			Collection<IpInterfaceProtocolInformation> hsrps, String versionId, InterfaceState interfaceState)
			throws UcmdbException {
		// ip & mask validation
		String errorMessage = "";
		boolean ipIsValid = true, maskIsValid = true;
		Category cat = null;

		if (ipAddress == null || ipAddress.getIpAddress() == null || ipAddress.getIpAddress().isEmpty())
			ipIsValid = false;

		else if (!IPAddressValidation.validateAddressFormat(ipAddress.getIpAddress())) {
			errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress);
			ipIsValid = false;
		}

		if (ipAddress == null || ipAddress.getMask() == null || ipAddress.getMask().isEmpty())
			maskIsValid = false;
		else if (!IPAddressValidation.validateAddressFormat(ipAddress.getMask())) {
			errorMessage += "\n"
					+ UcmdbI18nManager.getTextParam("exception.subnetMask.wrongFormat", ipAddress.getMask());
			maskIsValid = false;
		}

		if (ipIsValid) {
			try {
				checkUsedIpByNodeId(interfaceName, node, ipAddress, logicalInterfaceId, versionId, interfaceState);
			} catch (UcmdbException e) {
				errorMessage += e.getMessage();
				cat = e.getCat();
				ipIsValid = false;
			}
		}

		if (ipIsValid && maskIsValid && ipAddress.getGateway() != null && !ipAddress.getGateway().isEmpty()
				&& !ipAddress.getGateway().equals("0.0.0.0")) {
			try {
				IPAddressValidation.validateIpData(ipAddress.getIpAddress(), ipAddress.getMask(),
						ipAddress.getGateway(), true, false);
			} catch (UcmdbException e) {
				errorMessage += "\n" + e.getMessage();
				cat = e.getCat();
			} catch (Exception e) {
				errorMessage += "\n" + e.getMessage();
			}
		}

		if (ipIsValid && maskIsValid && hsrps != null && hsrps.size() > 0) {
			for (IpInterfaceProtocolInformation protocol : hsrps) {
				IPData hsrpIp = protocol.getHsrpIpData();
				IPData interfaceIp = new IPData();
				interfaceIp.setIpAddress(ipAddress.getIpAddress());
				interfaceIp.setMask(ipAddress.getMask());
				interfaceIp.setRouteDomain(ipAddress.getRouteDomain());
				hsrpIp.setMask(ipAddress.getMask());

				try {
					versionService.validateHsrpIp(interfaceIp, hsrpIp, versionId, null);
					Hsrp hsrp = UcmdbServiceProvider.getInstance().getHsrpService().getHsrpByIp(versionId,
							hsrpIp.getIpAddress());
					String ipNodeId = null;
					if (hsrp != null)
						ipNodeId = hsrp.getId();

					checkUsedIpByNodeId(interfaceName, node, hsrpIp, ipNodeId, versionId, interfaceState);
				} catch (UcmdbException e) {
					errorMessage += e.getMessage();
					cat = e.getCat();
				}
			}
		}

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage, NeTypes.IPDATA, cat);
	}

	public void checkUsedIpByNodeId(String interfaceName, InvNode ne, IPData ipAddress, String nodeId, String versionId,
			InterfaceState interfaceState) throws UcmdbException {
		IPData ip = findByVersionIdAndIpAddress(versionId, ipAddress.getIpAddress());
		if (ip != null && !ip.getIpStatus().equals(IPStatus.Free) && !ip.getIpStatus().equals(IPStatus.UsedByCustomer)
				&& (nodeId == null || (ip.getNodeId() != null && !ip.getNodeId().equals(nodeId)))) {
			IPData ipForChecking = new IPData();
			ipForChecking.setIpAddress(ipAddress.getIpAddress());
			ipForChecking.setNodeId(nodeId);
			List<IpDataReport> ipDataReport = getIpDataReport(Arrays.asList(ip, ipForChecking), versionId);
			IpDataReport usedReport = new IpDataReport();
			if (ipDataReport.size() > 0)
				usedReport = ipDataReport.get(0);

			boolean freeUpIPV4 = false;

			if (!freeUpIPV4) {
				if (ipAddress.getRouteDomain() != null)
					if (usedReport.getVrf().equals(ipAddress.getRouteDomain()))
						throw new UcmdbException(
								ImporterErrorTemplate.getIpAlreadyUsedeMessage(ne.getNodeType().toString(),
										ne.getName(), interfaceName, ipAddress.getIpAddress(), usedReport.getNodeType(),
										usedReport.getNodeName(), usedReport.getInterfaceName()),
								NeTypes.IPDATA, Category.IP_ALREADY_USED);
			}
		}
	}

	public void validateIpData(IPData ipAddress, String nodeId) throws UcmdbException {
		StringBuilder errorMessage = new StringBuilder();
		Category cat = null;

		if (ipAddress == null || ipAddress.getIpAddress() == null || ipAddress.getIpAddress().isEmpty()) {
			errorMessage.append(UcmdbI18nManager.getText("exception.ipAddress.notNull")).append("\n");
			cat = Category.MUST_BE_NOT_NULL;
		} else if (!IPAddressValidation.validateAddressFormat(ipAddress.getIpAddress())) {
			errorMessage
					.append(UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress.getIpAddress()))
					.append("\n");
		} else if (ipAddress.getIpAddress().length() > 255) {
			errorMessage.append(UcmdbI18nManager.getText("exception.ipAddress.less255.characters")).append("\n");
			cat = Category.LESS_CHARACTTERS;
		}

		if (ipAddress == null || ipAddress.getMask() == null || ipAddress.getMask().isEmpty()) {
			errorMessage.append(UcmdbI18nManager.getText("ucmdb.exception.mask.notNull")).append("\n");
			cat = Category.MUST_BE_NOT_NULL;
		} else if (!IPAddressValidation.validateAddressFormat(ipAddress.getMask())) {
			errorMessage.append(UcmdbI18nManager.getTextParam("exception.subnetMask.wrongFormat", ipAddress.getMask()))
					.append("\n");
		} else if (ipAddress.getMask().length() > 255) {
			errorMessage.append(UcmdbI18nManager.getText("exception.mask.less255.characters")).append("\n");
			cat = Category.LESS_CHARACTTERS;
		}

		if (ipAddress != null && ipAddress.getGateway() != null && ipAddress.getGateway().length() > 255) {
			errorMessage.append(UcmdbI18nManager.getText("exception.ipAddress.less255.characters")).append("\n");
			cat = Category.LESS_CHARACTTERS;
		}

		if (nodeId == null) {
			errorMessage.append(UcmdbI18nManager.getText("exception.node.notFound")).append("\n");
			cat = Category.MUST_BE_NOT_NULL;
		}

		if (errorMessage.length() > 0) {
			UcmdbException e = new UcmdbException(errorMessage.toString());
			e.setCat(cat);
			throw e;
		}
	}
}
