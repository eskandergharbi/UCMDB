package com.nettom.ace.ucmdb.domain.service.view;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPDataSearch;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPData;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdsl;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDhcpIp;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIll;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIpPrefix;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNgooss;
import com.nettom.ace.ucmdb.domain.repository.view.InvIPDataRepository;
import com.nettom.ace.ucmdb.domain.service.IPDataService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.VirtualInterfaceService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.Expressions;

@Service
@Transactional(readOnly = true)
public class InvIPDataService extends UcmdbGenericEntityService<InvIPData, String, InvIPDataRepository> {
	@Autowired
	private IPDataService ipDataService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private VirtualInterfaceService virtualInterfaceService;
	
	@Override
	@Transactional
	public InvIPData save(InvIPData entity) {
		IPData ipdata = new IPData();
		if (entity.getId() != null) {
			ipdata = ipDataService.loadById(entity.getId());
		} else {
			String id = getIdStatic();
			ipdata.setId(id);
			entity.setId(id);
		}
		ipdata.setIpAddress(entity.getIpAddress());
		ipdata.setIpStatus(entity.getIpStatus());
		ipdata.setMask(entity.getMask());
		ipdata.setDescription(entity.getDescription());
		ipdata.setRequester(entity.getRequester());
		ipdata.setAssignedBy(entity.getAssignedBy());
		ipdata.setZoneId(entity.getZoneId());	
		ipdata.setSite(entity.getSiteId());
		ipdata.setDate(entity.getIpDate());
		ipdata.setRole(entity.getRole());
		ipdata.setVersionId(entity.getVersionId());
		ipdata.setGateway(entity.getGateway());
		ipdata.setNetworkInterfaceName(entity.getInterfaceName());
		ipdata.setIndex(entity.getResultSubInterfaceIndex());
		ipdata.setNodeId(entity.getNodeId());
	
		try {
			ipDataService._validateIPdataFields(ipdata);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		ipdata.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		ipDataService.save(ipdata);
		
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvIPData entity) {
		ipDataService.deleteById(entity.getId());
	}
	
	public InvIPData findByIpAddressAndVersionId(String ipAddress, String versionId) {
	    return getRepository().findByIpAddressAndVersionId(ipAddress, versionId);
	}
	
//	public String findByIpAndVersion(String ipAddress, String versionId) {
//	    return getRepository().findByIpAndVersion(ipAddress, versionId);
//	}
	
	public Collection<InvIPData> findByNodeId(String nodeId) {
	    return getRepository().findByNodeId(nodeId);
	}
	
	@Transactional
	public List<InvIPDataSearch> findIPDataByAddresses(List<String> ipList, String versionId) {
	    Logger logger = LoggerFactory.getLogger(InvIPDataService.class);

	    QIPData iPData = QIPData.iPData;
//	    QInvIPData iPData = QInvIPData.invIPData;
	    QInvNgooss nGOOSSIPManagement = QInvNgooss.invNgooss;
	    QInvAdsl aDSL = QInvAdsl.invAdsl;
	    QInvIll iLL = QInvIll.invIll;
	    QInvIpPrefix publicIPPrefix = QInvIpPrefix.invIpPrefix;
	    QInvDhcpIp dhcpIP = QInvDhcpIp.invDhcpIp;

	    logger.info("Starting IP search for addresses: {}", ipList);

	    // Query from IPDATA table
	    List<InvIPDataSearch> ipDataList = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    iPData.ipAddress.as("ipAddress"),
	                    iPData.mask,
	                    iPData.ipStatus
	            ))
	            .from(iPData)
	            .where(iPData.ipAddress.in(ipList).and(iPData.versionId.eq(versionId)))
	            .fetch();
	    logger.info("IP Data results: {}", ipDataList);

	    // Query from NGOOSS IP Management
	    List<InvIPDataSearch> ngoossIPManagementList = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    nGOOSSIPManagement.omanTelPrefix.as("ipAddress"),
	                    Expressions.constant("255.255.255.255"),
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(nGOOSSIPManagement)
	            .where(nGOOSSIPManagement.omanTelPrefix.in(ipList))
	            .fetch();
	    logger.info("NGOOSS IP Management results: {}", ngoossIPManagementList);

	    // Query from ADSL
	    List<InvIPDataSearch> adslList1 = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	            		aDSL.msanIPAddress,
	                    Expressions.constant("255.255.255.255"),
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(aDSL)
	            .where(aDSL.msanIPAddress.in(ipList))
	            .fetch();
	    logger.info("ADSL from MSAN results before processing: {}", adslList1);
	    
	    List<InvIPDataSearch> adslList2 = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	            		aDSL.staticIPAddress,
	            		aDSL.staticIpPrefix,
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(aDSL)
	            .where(aDSL.staticIPAddress.in(ipList))
	            .fetch();
	    logger.info("ADSL from StaticIP results before processing: {}", adslList2);

	    // Query from ILL
	    List<InvIPDataSearch> illOmantelIpList = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    iLL.omanTelIPAddress.as("ipAddress"),
	                    iLL.omanTelIPPrefix,
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(iLL)
	            .where(iLL.omanTelIPAddress.in(ipList))
	            .fetch();
	    
	    List<InvIPDataSearch> illCustomerIpList = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    iLL.customerIpAddress.as("ipAddress"),
	                    iLL.customerIpPrefix,
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(iLL)
	            .where(iLL.customerIpAddress.in(ipList))
	            .fetch();
	    
	    logger.info("ILL results: {}", illOmantelIpList," ", illCustomerIpList);

	    // Query from Public IP Prefix
	    List<InvIPDataSearch> publicIpPrefixList = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    publicIPPrefix.ipAddress.as("ipAddress"),
	                    publicIPPrefix.ipPrefix,
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(publicIPPrefix)
	            .where(publicIPPrefix.ipAddress.in(ipList))
	            .fetch();
	    logger.info("Public IP Prefix results: {}", publicIpPrefixList);

	    // Query from DHCP IP Block 1
	    List<InvIPDataSearch> dhcpIpList = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    dhcpIP.ipAggAddress1.as("ipAddress"),
	                    dhcpIP.ipAggPrefix1,
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(dhcpIP)
	            .where(dhcpIP.ipAggAddress1.isNotNull()
	                    .and(dhcpIP.ipAggAddress1.in(ipList)))
	            .fetch();
	    logger.info("DHCP IP Block 1 results: {}", dhcpIpList);

	    // Query from DHCP IP Block 2
	    List<InvIPDataSearch> dhcpIpListBlock2 = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    dhcpIP.ipAggAddress2.as("ipAddress"),
	                    dhcpIP.ipAggPrefix2,
	                    Expressions.constant(IPStatus.UsedByCustomer)
	            ))
	            .from(dhcpIP)
	            .where(dhcpIP.ipAggAddress2.isNotNull()
	                    .and(dhcpIP.ipAggAddress2.in(ipList)))
	            .fetch();
	    logger.info("DHCP IP Block 2 results: {}", dhcpIpListBlock2);

	    // Combine all results
	    List<InvIPDataSearch> combinedResults = new ArrayList<>();
	    combinedResults.addAll(ipDataList);
	    combinedResults.addAll(ngoossIPManagementList);
	    combinedResults.addAll(adslList1);
	    combinedResults.addAll(adslList2);
	    combinedResults.addAll(illOmantelIpList);
	    combinedResults.addAll(illCustomerIpList);
	    combinedResults.addAll(publicIpPrefixList);
	    combinedResults.addAll(dhcpIpList);
	    combinedResults.addAll(dhcpIpListBlock2);

	    logger.info("Combined IP search results: {}", combinedResults);

	    return combinedResults;
	}
	
	
	
	@Transactional
	public InvIPDataSearch findIPAddressInfo(String ip, String versionId) {
	    Logger logger = LoggerFactory.getLogger(InvIPDataService.class);

	    QInvIPData iPData = QInvIPData.invIPData;

	    logger.info("Searching for IP address: {}", ip);

	    InvIPDataSearch ipDataSearch = getJPAQueryFactory()
	            .select(Projections.constructor(InvIPDataSearch.class,
	                    iPData.ipAddress.as("ipAddress"),
	                    iPData.mask,
	                    iPData.ipStatus,
	                    iPData.gateway.as("gateway"),
	                    iPData.dumpsDescription.as("dumpsDescription"),
	                    iPData.objectId.as("objectId"),
	                    iPData.name.as("name"),
	                    iPData.nodeType.as("nodeType"),
	                    iPData.typeCategory.as("typeCategory"),
	                    iPData.interfaceName.as("interfaceName"),
	                    iPData.resultSubInterfaceIndex.as("interfaceIndex"),
	                    iPData.vpnName.as("vrf"),
	                    iPData.vlanId.as("svlan"),
	                    iPData.description.as("ipamDesc"),
	                    iPData.requester.as("requester"),
	                    iPData.assignedBy.as("assignedBy"),
	                    iPData.zoneName.as("zone"),
	                    iPData.ipDate.as("date"),
	                    iPData.siteName.as("site")
	            ))
	            .from(iPData)
	            .where(iPData.ipAddress.eq(ip).and(iPData.versionId.eq(versionId)))
	            .fetchOne();

	    return ipDataSearch;
	}
	
	public List<InvIPData> findByNodeIdAndVersionId(String nodeId, String versionId){
		QInvIPData invIPData = QInvIPData.invIPData;
		return findAnyMatching(invIPData.nodeId.eq(nodeId).and(invIPData.versionId.eq(versionId)));
	}
	
	// NOTE: the functions works assuming the passing interface in params exists
	// beforehand in db
	@Transactional
	public AbstractInterface saveIpsForInterface(InvIPData ip, AbstractInterface abstractInterface, AbstractInterface oldInterface) {
		ip = save(ip);
		abstractInterface.setIpData(ip.getId());
		
		// clear those refs from the old interface
		if(oldInterface != null) {
			oldInterface.setIpData(null);
			if (oldInterface instanceof NodeInterface) {
				NodeInterface nodeInterface = (NodeInterface) oldInterface;
				nodeInterfaceService.saveInterface(nodeInterface);
			} else if (oldInterface instanceof VirtualInterface) {
				VirtualInterface virtualInterface = (VirtualInterface) oldInterface;
				virtualInterfaceService.saveInterface(virtualInterface);
			}
			// then it is a logical interface
			LogicalInterface logicalInterface = (LogicalInterface) oldInterface;
			logicalInterfaceService.saveInterface(logicalInterface);
		}

		// save new
		if (abstractInterface instanceof NodeInterface) {
			NodeInterface nodeInterface = (NodeInterface) abstractInterface;
			return nodeInterfaceService.saveInterface(nodeInterface);
		} else if (abstractInterface instanceof VirtualInterface) {
			VirtualInterface virtualInterface = (VirtualInterface) abstractInterface;
			return virtualInterfaceService.saveInterface(virtualInterface);
		}
		// then it is a logical interface
		LogicalInterface logicalInterface = (LogicalInterface) abstractInterface;
		return logicalInterfaceService.saveInterface(logicalInterface);
	}
}
