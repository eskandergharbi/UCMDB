package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.TunnelInterface;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.IpAddressingService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;



public class TunnelInterfaceServerCsvHandler extends LogicalInterfaceServerCsvHandler {
	
	protected static final Log log = LogFactory.getLog(TunnelInterfaceServerCsvHandler.class);
	
	public TunnelInterfaceServerCsvHandler(Attribute[] attributes, String versionId, IpAddressingService ipAddressingService,
	        LogicalInterfaceType logicalInterfaceType, boolean overrideReserved) {
		super(attributes, versionId, ipAddressingService, logicalInterfaceType
		        );
	}
	
	@Override
	protected List<String> fillAdditionalValues() {
		if(valueTab != null)
		{
			try
			{
				String protocol = valueTab[12].trim();
				String destination = valueTab[13].trim();
				String path = valueTab[14].trim();
				String metric = valueTab[15].trim();
				String tunnelInterfaceId = valueTab[16].trim();
				String mac = valueTab[17].trim();
				
				List<String> ipDataVal = new ArrayList<String>();
				ipDataVal.add(protocol);
				ipDataVal.add(destination);
				ipDataVal.add(path);
				ipDataVal.add(metric);
				ipDataVal.add(tunnelInterfaceId);
				ipDataVal.add(mac);
				return ipDataVal;
			}
			catch(Exception e)
			{
				log.error(e);
			}
		}
		return null;
	}
	
	@Override
	public void endDocument() {
		if(lineList.size() != 0)
		{
			try
			{
				for (String telnodeId : lineList.keySet())
				{
					InvNetworkElement nodeBean =UcmdbServiceProvider.getInstance().getInvNetworkElementService()
							.loadById( telnodeId);
					if(nodeBean == null)
					{
						throw new UcmdbException("Node with ID "+telnodeId+" not found");
					}
					
					List<List<String>> lists = lineList.get(telnodeId);
					for (List<String> list : lists)
					{
						String nodeInterfaceName = list.get(0);
						String ipAddress = list.get(1);
						String subnetMask = list.get(2);
						String ipAddressV6 = list.get(3);
						Integer prefix = NptUtils.parseInt(list.get(4));
						String ipLinkLocal = list.get(5);
						String vrf = list.get(6);
						String description = list.get(7);						
						String protocol = list.get(8);
						String destination = list.get(9);
						String path = list.get(10);
						String metric = list.get(11);
						String tunnelInterfaceId = list.get(12);
						String mac = list.get(13);
						String adminStatus = list.get(14);
						String nodeState = list.get(15);
						
						String vpnId = null;
						
						Vpn vpn = null;
						
						if(vrf != null)
						{
							vpn =  UcmdbServiceProvider.getInstance().getVpnService()
									.findByVersionIdAndName(versionId,vrf);
						}
						
						if(vpn != null)
							vpnId = vpn.getId();
						try
						{
							LogicalInterface logicalInterfaceSaved = versionService.getLogicalInterfaceByNodeAndName(versionId, telnodeId, nodeInterfaceName);
							if(logicalInterfaceSaved == null)
							{
								LogicalInterface logicalInterface = new TunnelInterface();
								
								logicalInterface.setNodeId(telnodeId);
								logicalInterface.setInterfaceName(nodeInterfaceName);
								logicalInterface.setDescription(description);
								logicalInterface.setAdminStatus(AdminStatus.valueOf(adminStatus));
								logicalInterface.setNodeState(InterfaceState.valueOf(nodeState));
								logicalInterface.setVrf(vpnId);
								if(ipAddress!=null && !"".equals(ipAddress.trim())) {
									IPData ipData = new IPData();
									ipData.setId(getIdStatic());
									ipData.setIpAddress(ipAddress);
									ipData.setMask(subnetMask);
								
									ipData=UcmdbServiceProvider.getInstance().getIpDataService().save(ipData);
									logicalInterface.setIpData(ipData.getId());
									}
									if(ipAddressV6!=null && !"".equals(ipAddressV6.trim())) {
									 IPDataV6 ipDataV6 = new IPDataV6();
									ipDataV6.setId(getIdStatic());
									ipDataV6.setIpAddress(ipAddressV6);
									ipDataV6.setPrefix(prefix);
									ipDataV6=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(ipDataV6);
									logicalInterface.setIpDataV6(ipDataV6.getId());
									}
									if(ipLinkLocal!=null && !"".equals(ipLinkLocal.trim())) {
									IPDataV6 linkLocal = new IPDataV6();
									linkLocal.setId(getIdStatic());
									linkLocal.setIpAddress(ipLinkLocal);
									linkLocal.setPrefix(10);
									linkLocal=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(linkLocal);
									logicalInterface.setLinkLocalAddress(linkLocal.getId());
									}
								logicalInterface.setLogicalInterfaceType(logicalInterfaceType);
								logicalInterface.setProtocol(protocol);
								logicalInterface.setDestination(destination);
								logicalInterface.setPath(path);
								logicalInterface.setMetric(metric);
								logicalInterface.setInterfaceId(tunnelInterfaceId);
								logicalInterface.setPhysicalAddress(mac);
								logicalInterface.setNodeType(nodeBean.getNodeType());
try {
								UcmdbServiceProvider.getInstance().getLogicalInterfaceService().saveLogicalInterface(logicalInterface.toInvLogicalInterface(), null, vlanByNodeMap.get(telnodeId), versionId, false, overrideReserved, false);
							}catch(UcmdbWarning e) {
								
							}
							}
							else
							{
								logicalInterfaceSaved = copy(logicalInterfaceSaved,null);
								
								if(logicalInterfaceSaved.getLogicalInterfaceType() != logicalInterfaceType)
									throw new UcmdbException("Cannot import " + logicalInterfaceType.toString() + " " + nodeInterfaceName + "; "
									        + logicalInterfaceSaved.getLogicalInterfaceType().toString() + " interface already exists with same name");
								
								logicalInterfaceSaved.setInterfaceName(nodeInterfaceName);
								logicalInterfaceSaved.setDescription(description);
								if(adminStatus!=null && !"".equals(adminStatus.trim())) {
								logicalInterfaceSaved.setAdminStatus(AdminStatus.valueOf(adminStatus));
								}
								if(nodeState!=null && !"".equals(nodeState.trim())) {
								logicalInterfaceSaved.setNodeState(InterfaceState.valueOf(nodeState));
								}
								IPData ipData = null;
								if(ipAddress != null && !"".equals(ipAddress.trim()))
								{
									ipData = new IPData();
									ipData.setIpAddress(ipAddress);
									ipData.setMask(subnetMask);
									ipData.setId(getIdStatic());
									ipData=UcmdbServiceProvider.getInstance().getIpDataService().save(ipData);
								logicalInterfaceSaved.setIpData(ipData.getId());
								}
								IPDataV6 ipDataV6 = null;
								if(ipAddressV6 != null && !"".equals(ipAddressV6.trim()))
								{
									ipDataV6 = new IPDataV6();
									ipDataV6.setIpAddress(ipAddressV6);
									ipDataV6.setPrefix(prefix);
									ipDataV6.setId(getIdStatic());
									ipDataV6=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(ipDataV6);
								
								logicalInterfaceSaved.setIpDataV6(ipDataV6.getId());
								}
								IPDataV6 linkLocal = null;
								if(ipLinkLocal != null && !"".equals(ipLinkLocal.trim()))
								{
									linkLocal = new IPDataV6();
									linkLocal.setIpAddress(ipLinkLocal);
									linkLocal.setPrefix(10);
									linkLocal.setId(getIdStatic());
									linkLocal=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(linkLocal);
									logicalInterfaceSaved.setLinkLocalAddress(linkLocal.getId());
									
								}
								logicalInterfaceSaved.setVrf(vpnId);
								logicalInterfaceSaved.setPossibleLevel(logicalInterfaceSaved.getPossibleLevel() == null ? PossibleIsisLevel.NONE : logicalInterfaceSaved.getPossibleLevel());
								logicalInterfaceSaved.setProtocol(protocol);
								logicalInterfaceSaved.setDestination(destination);
								logicalInterfaceSaved.setPath(path);
								logicalInterfaceSaved.setMetric(metric);
								logicalInterfaceSaved.setInterfaceId(tunnelInterfaceId);
								logicalInterfaceSaved.setPhysicalAddress(mac);
								try {
								UcmdbServiceProvider.getInstance().getLogicalInterfaceService().updateLogicalInterface(logicalInterfaceSaved, null, vlanByNodeMap.get(telnodeId), versionId, false, overrideReserved, false);
}catch(UcmdbWarning e) {
									
								}
								}
						}
						catch(UcmdbException e)
						{
							 addError(e.getMessage(), NeTypes.IPDATA, e.getCat());
								if(Category.IP_ALREADY_USED.equals(e.getCat()) && telNodes!=null && telNodes.containsKey(telnodeId) &&telNodes.get(telnodeId)!=null&& telNodes.get(telnodeId).getNodeName()!=null)
								addError(ipAddress, Category.IP_ALREADY_USED,telNodes.get(telnodeId)!=null?telNodes.get(telnodeId).getNodeName():null);
								addError(e.getMessage(), NeTypes.IPDATAV6, e.getCat());
								if(Category.IP_ALREADY_USED.equals(e.getCat()) && telNodes!=null && telNodes.containsKey(telnodeId) &&telNodes.get(telnodeId)!=null&& telNodes.get(telnodeId).getNodeName()!=null)
									addError(ipAddressV6, Category.IP_ALREADY_USED,telNodes.get(telnodeId)!=null?telNodes.get(telnodeId).getNodeName():null);
							 
						}
					}
				}
			} catch (UcmdbException e) {
				addError(e.getMessage(), e.getCat());
			}
			}
			if (getErrorList().size() > 0)
				ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
