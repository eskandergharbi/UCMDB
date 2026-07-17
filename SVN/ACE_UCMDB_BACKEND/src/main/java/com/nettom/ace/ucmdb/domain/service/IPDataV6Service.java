package com.nettom.ace.ucmdb.domain.service;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.apache.commons.validator.routines.InetAddressValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.utils.IPAddressValidationUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.IPDataV6Repository;

@Service
@Transactional(readOnly = true)
public class IPDataV6Service extends FollowedEntityService<IPDataV6, String, IPDataV6Repository> {

	private static final int MAX_UNSIGNED_SHORT = 0xffff;
	private static final int BASE_16 = 16;
	private static final int IPV6_MAX_HEX_GROUPS = 8;
	private static final int IPV4_MAX_OCTET_VALUE = 255;
	private static final int IPV6_MAX_HEX_DIGITS_PER_GROUP = 4;
	private static final String IPV4_REGEX = "^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$";

	public void _validateIPdataV6Fields(IPDataV6 ipv6) throws UcmdbException {

		if (ipv6 == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.exist"));
		}

		if (ipv6.getIpAddress() == null || ipv6.getIpAddress().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.NotNull"));
		} else if (isValidInet6Address(ipv6.toString())) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.ipaddress.wrongFormat", ipv6.getIpAddress()));
		}

		if (ipv6.getPrefix() == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.prefix.NotNull"));
		}

		if (ipv6.getPrefix() != null || !ipv6.getPrefix().equals("")) {
			if (ipv6.getPrefix() > 128 && ipv6.getPrefix() < 0) {
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.prefix.wrongentry", ipv6.getPrefix()));
			}
		}

		if (ipv6.getGateway() != null) {
			if (!IPAddressValidationUtils.validateAddressFormat(ipv6.getGateway()))
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.gateway.wrongFormat", ipv6.getGateway()));
		}
		
//		if (ipv6.getNodeId() == null) {
//			throw new UcmdbException(
//					UcmdbI18nManager.getTextParam("ucmdb.exception.IPDataV6.nodeid.wrongFormat", ipv6.getNodeId()));
//		}

		if (isLinkLocalAddress(ipv6.toString())) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.linkLocalAddress.wrongFormat", ipv6.getIpAddress()));
		}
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

	public boolean isValidInet6Address(String inet6Address) {
		boolean containsCompressedZeroes = inet6Address.contains("::");
		if (containsCompressedZeroes && (inet6Address.indexOf("::") != inet6Address.lastIndexOf("::"))) {
			return false;
		}
		if ((inet6Address.startsWith(":") && !inet6Address.startsWith("::"))
				|| (inet6Address.endsWith(":") && !inet6Address.endsWith("::"))) {
			return false;
		}
		String[] octets = inet6Address.split(":");
		if (containsCompressedZeroes) {
			List<String> octetList = new ArrayList<String>(Arrays.asList(octets));
			if (inet6Address.endsWith("::")) {
				// String.split() drops ending empty segments
				octetList.add("");
			} else if (inet6Address.startsWith("::") && !octetList.isEmpty()) {
				octetList.remove(0);
			}
			octets = octetList.toArray(new String[octetList.size()]);
		}
		if (octets.length > IPV6_MAX_HEX_GROUPS) {
			return false;
		}
		int validOctets = 0;
		int emptyOctets = 0; // consecutive empty chunks
		for (int index = 0; index < octets.length; index++) {
			String octet = octets[index];
			if (octet.length() == 0) {
				emptyOctets++;
				if (emptyOctets > 1) {
					return false;
				}
			} else {
				emptyOctets = 0;
				if (index == octets.length - 1 && octet.contains(".")) {
					if (!isValidInet4Address(octet)) {
						return false;
					}
					validOctets += 2;
					continue;
				}
				if (octet.length() > IPV6_MAX_HEX_DIGITS_PER_GROUP) {
					return false;
				}
				int octetInt = 0;
				try {
					octetInt = Integer.parseInt(octet, BASE_16);
				} catch (NumberFormatException e) {
					return false;
				}
				if (octetInt < 0 || octetInt > MAX_UNSIGNED_SHORT) {
					return false;
				}
			}
			validOctets++;
		}
		if (validOctets > IPV6_MAX_HEX_GROUPS || (validOctets < IPV6_MAX_HEX_GROUPS && !containsCompressedZeroes)) {
			return false;
		}
		return true;
	}

	public boolean isValidInet4Address(String inet4Address) {
		if (!inet4Address.matches(IPV4_REGEX)) {
			return false;
		}

		String[] groups = inet4Address.split("\\.");

		for (String ipSegment : groups) {
			if (ipSegment == null || ipSegment.isEmpty()) {
				return false;
			}

			int iIpSegment;
			try {
				iIpSegment = Integer.parseInt(ipSegment);
			} catch (NumberFormatException e) {
				return false;
			}

			if (iIpSegment > IPV4_MAX_OCTET_VALUE) {
				return false;
			}

			if (ipSegment.length() > 1 && ipSegment.startsWith("0")) {
				return false;
			}
		}

		return true;
	}
	
	public List<IPDataV6> findByVersionIdAndId(String versionId,String id){
		return getRepository().findByVersionIdAndId(versionId,id);
	}
	
	public boolean alreadyUsedIPV6(String ipAddress, String versionId) {
		if(findByVersionIdAndId(versionId,ipAddress) != null)
			return true;
		else
			return false;
	}
	
	public IPDataV6 findByVersionIdAndIpAddress(String versionId,String ipAddress) {
		return getRepository().findByVersionIdAndIpAddress(versionId,ipAddress);
	}
	public  boolean validateAddressFormat(String strAddress) {
		return InetAddressValidator.getInstance().isValidInet6Address(strAddress);
	}
	

	@Transactional
	public String saveIPAddressingV6(InvNode ne, String nodeId, String selectedInterfaceName,
			String selectedInterfaceIndex, IPDataV6 ipAddress, String versionId, boolean isAutoImporter,
			boolean savingLinkLocal) throws UcmdbException {

		Category cat = null;
		String errorMessage = "";

		if (ipAddress == null || ipAddress.getIpAddress() == null || ipAddress.getIpAddress().isEmpty()) {

			errorMessage = UcmdbI18nManager.getText("exception.ipAddress.notNull") + "\n";
			cat = Category.MUST_BE_NOT_NULL;

		} else if (!validateAddressFormat(ipAddress.getIpAddress()))
			errorMessage += "\n"
					+ UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress.getIpAddress());

		if (ipAddress.getPrefix() == null) {
			errorMessage += UcmdbI18nManager.getText("exception.prefix.notNull") + "\n";
			cat = Category.MUST_BE_NOT_NULL;
		}

		if (ipAddress!=null && (ipAddress.getPrefix() != null)) {
			if (ipAddress.getPrefix() > 128 && ipAddress.getPrefix() < 0) {
				errorMessage += "\n"
						+ UcmdbI18nManager.getTextParam("exception.prefix.wrongentry", ipAddress.getPrefix());
			}
		}

		if (ipAddress.getGateway() != null) {
			if (!validateAddressFormat(ipAddress.getGateway()))
				errorMessage += "\n"
						+ UcmdbI18nManager.getTextParam("exception.gateway.wrongFormat", ipAddress.getGateway());
		}

		if (nodeId == null) {
			errorMessage += UcmdbI18nManager.getText("exception.node.notFound") + "\n";
			cat = Category.MUST_BE_NOT_NULL;
		}

		/** check alreadyUsed ip **/

		if (savingLinkLocal) {
			if (!isLinkLocalAddress(ipAddress.getIpAddress())) {
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.linkLocalAddress.wrongFormat",
						ipAddress.getIpAddress());
				cat = Category.INVALID_LINK_LOCAL_FORMAT;
			}
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		IPDataV6 ipData = null;
		IPDataV6 ipData2 = null;// used to set nodeid null and status free when current nodeid update his ip
		IPDataV6 usedIp = getIPDataByIpV6Identifier(versionId, ipAddress);// old IPData for IpAddress
		IPDataV6 oldNodeIp = savingLinkLocal ? getLinkLocalByNodeId(nodeId, versionId)
				: getNoneLinkLocalIpDataV6ByNodeId(nodeId, versionId); // old ip data for the current node
		boolean needingUpdate = oldNodeIp != null; // if needingUpdate == false => create new IPData
		// TODO take into consideration IP V6 RANGE IF NEEDED

		if (usedIp != null) {
			if (!nodeId.equals(usedIp.getNodeId()))
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ipv6.already.inuse",
						ipAddress.getIpAddress(), usedIp.getNetworkInterfaceName()));
			else
				needingUpdate = true;
		}

		/** creating/updating IPData **/
		if (needingUpdate) { // update oldIpData_nodeId of the current nodeId
			ipData = oldNodeIp;
			ipData.setIpAddress(ipAddress.getIpAddress());
			ipData.setPrefix(ipAddress.getPrefix());
			ipData.setGateway(ipAddress.getGateway());
//			ipData.setRouteDomain(ipAddress.getRouteDomain());
			ipData.setNetworkInterfaceName(selectedInterfaceName);
			ipData.setIndex(selectedInterfaceIndex);
			ipData.setIpStatus(IPStatus.UsedByNetwork);
		} else if (usedIp != null && usedIp.getIpStatus().equals(IPStatus.Free)) {
			ipData = usedIp;
			ipData.setIpAddress(ipAddress.getIpAddress());
			ipData.setPrefix(ipAddress.getPrefix());
			ipData.setGateway(ipAddress.getGateway());
//			ipData.setRouteDomain(ipAddress.getRouteDomain());
			ipData.setNetworkInterfaceName(selectedInterfaceName);
			ipData.setIndex(selectedInterfaceIndex);
			ipData.setIpStatus(IPStatus.UsedByNetwork);
			ipData.setNodeId(nodeId);
		}

		else {// create new ipData for the current node
			ipData = new IPDataV6(getIdStatic(), nodeId, ipAddress.getIpAddress(),
					ipAddress.getPrefix(), ipAddress.getGateway(), selectedInterfaceName, selectedInterfaceIndex,
					versionId);
			
//			ipData.setRouteDomain(ipAddress.getRouteDomain());
			ipData.setIpStatus(IPStatus.UsedByNetwork);
		}
		ipData.setSite(null);
		if (oldNodeIp != null && !oldNodeIp.getIpAddress().equals(ipAddress.getIpAddress()))
		// if(oldNodeIp != null)
		{
			ipData2 = oldNodeIp;
			ipData2.setNodeId(null);
			ipData2.setIpStatus(IPStatus.Free);
		}
		if (ipData2 != null)
			addToUsedIPV6s(ipData2, versionId);
		addToUsedIPV6s(ipData, versionId);
		save(ipData);
		return ipData.getId();
	}
	private IPDataV6 getLinkLocalByNodeId(String nodeId, String versionId) {
		Iterable<IPDataV6> ips = findByVersionIdAndNodeId(versionId, nodeId);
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

		Iterable<IPDataV6> ips = findByVersionIdAndNodeId(versionId, nodeId);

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
	private void addToUsedIPV6s(IPDataV6 ipData, String versionId) {
		IPDataV6 ipDataGetted = getIPDataByIpV6Identifier(versionId, ipData);

		if (ipDataGetted != null)
			delete(ipDataGetted);
//			getAddPersister().removeIpDataV6(ipDataGetted.getId());

		delete(ipData);
//		getAddPersister().addIpDataV6(ipData);
//		getVersionRegistry().getIPDataV6Repository().put(versionId, ipData.getIpAddress(), ipData);
	}
	private IPDataV6 getIPDataByIpV6Identifier(String versionId, IPDataV6 ipData) {
		 
		return findByVersionIdAndIpAddress(versionId, ipData.getIpAddress());
	}

	public void testIPDataV6(String nodeType, String nodeInterfaceName,
			String subInterfaceIndex, String ipAddressV6, Integer prefix, String gatewayV6, String ipStatus)
			throws UcmdbException {
		String message = UcmdbI18nManager.getTextParam("exception.ipData.missing.data", ipAddressV6) + ": ";
		boolean added = true;
		IPStatus status = null;
		if(ipStatus == null || ipStatus.isEmpty())
		{
			message += "Ip Status, ";
			added = false;
		}
		else
		{
			status = IPStatus.fromString(ipStatus);
		}
		
		if(status != null && status.equals(IPStatus.UsedByNetwork))
		{
			
			if(nodeType == null || nodeType.isEmpty())
			{
				message += "Node Type, ";
				added = false;
			}
			
			if(nodeInterfaceName == null || nodeInterfaceName.isEmpty())
			{
				message += "Interface Name, ";
				added = false;
			}
			
			if(subInterfaceIndex != null && !subInterfaceIndex.trim().isEmpty())
			{
				try
				{
					Integer.parseInt(subInterfaceIndex);
				}
				catch(NumberFormatException e)
				{
					message += UcmdbI18nManager.getText("exception.subInterfaceIndex.wrongFormat");
					
					added = false;
				}
			}
		}
		else if(status != null && !status.equals(IPStatus.UsedByNetwork))
		{
			message += " Object Id should not be filled for non UsedByNetwork Ips";
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			
			throw e;
		}
		
		
	}

	public List<IPDataV6> findByVersionIdAndNodeId(String versionId,String nodeId){
		return getRepository().findByVersionIdAndNodeId(versionId, nodeId);
	}
}
