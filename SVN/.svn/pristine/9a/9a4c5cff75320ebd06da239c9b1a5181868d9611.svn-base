package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.RingInterface;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.service.IpAddressingService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class RingInterfaceServerCsvHandler extends LogicalInterfaceServerCsvHandler {
	
	protected static final Log log = LogFactory.getLog(RingInterfaceServerCsvHandler.class);
	
	protected Map<String/* nodeId */, Map<Integer, ReservedVlan>> vlanByNodeMap = new HashMap<String, Map<Integer, ReservedVlan>>();
	
	public RingInterfaceServerCsvHandler(Attribute[] attributes, String versionId, IpAddressingService ipAddressingService,
	        LogicalInterfaceType logicalInterfaceType, boolean overrideReserved) {
		super(attributes, versionId,   ipAddressingService, logicalInterfaceType
		        );
	}
		
	protected List<String> fillAdditionalValues()
	{
		if(valueTab != null)
		{
			try
			{
				boolean result = true;
				StringBuffer message = new StringBuffer();
				String rprTotalBW = null, eastrprFairnessA1BW = null, westrprFairnessA1BW = null, eastrprFairnessAllocBW = null, westrprFairnessAllocBW = null, eastrprFairnessWeight = null,
				        westrprFairnessWeight = null, eastrprFairnessReservedBW = null, westrprFairnessReservedBW = null, localMacAddress = null, eastNeighborMacAddress = null,
				        westNeighborMacAddress = null;
				
				rprTotalBW = valueTab[12].trim();
				eastrprFairnessA1BW = valueTab[13].trim();
				westrprFairnessA1BW = valueTab[14].trim();
				eastrprFairnessAllocBW = valueTab[15].trim();
				westrprFairnessAllocBW = valueTab[16].trim();
				eastrprFairnessWeight = valueTab[17].trim();
				westrprFairnessWeight = valueTab[18].trim();
				eastrprFairnessReservedBW = valueTab[19].trim();
				westrprFairnessReservedBW = valueTab[20].trim();
				localMacAddress = valueTab[21].trim();
				eastNeighborMacAddress = valueTab[22].trim();
				westNeighborMacAddress = valueTab[23].trim();
				String mac = valueTab[24].trim();
				try
				{
					if(rprTotalBW != null && !rprTotalBW.isEmpty())
						Integer.parseInt(rprTotalBW);
					else
						rprTotalBW = null;
					
					if(eastrprFairnessA1BW != null && !eastrprFairnessA1BW.isEmpty())
						Integer.parseInt(eastrprFairnessA1BW);
					else
						eastrprFairnessA1BW = null;
					
					if(westrprFairnessA1BW != null && !westrprFairnessA1BW.isEmpty())
						Integer.parseInt(westrprFairnessA1BW);
					else
						westrprFairnessA1BW = null;
					
					if(eastrprFairnessAllocBW != null && !eastrprFairnessAllocBW.isEmpty())
						Integer.parseInt(eastrprFairnessAllocBW);
					else 
						eastrprFairnessAllocBW = null;
					
					if(westrprFairnessAllocBW != null && !westrprFairnessAllocBW.isEmpty())
						Integer.parseInt(westrprFairnessAllocBW);
					else
						westrprFairnessAllocBW = null;
					
					if(eastrprFairnessWeight != null && !eastrprFairnessWeight.isEmpty())
						Integer.parseInt(eastrprFairnessWeight);
					else
						eastrprFairnessWeight = null;
					
					if(westrprFairnessWeight != null && !westrprFairnessWeight.isEmpty())
						Integer.parseInt(westrprFairnessWeight);
					else
						westrprFairnessWeight = null;
					
					if(eastrprFairnessReservedBW != null && !eastrprFairnessReservedBW.isEmpty())
						Integer.parseInt(eastrprFairnessReservedBW);
					else
						eastrprFairnessReservedBW = null;
					
					if(westrprFairnessReservedBW != null && !westrprFairnessReservedBW.isEmpty())
						Integer.parseInt(westrprFairnessReservedBW);
					else
						westrprFairnessReservedBW = null;
				}
				catch(Exception ex)
				{
					message.append("Invalid number");
					result = false;
				}
				
				if(result == false)
					addError("ucmdb.exception.LogicalInterface.importerror",Category.ERROR_CATEGORY,message.toString());
				else
				{
					List<String> ipDataVal = new ArrayList<String>();
					ipDataVal.add(rprTotalBW);
					ipDataVal.add(eastrprFairnessA1BW);
					ipDataVal.add(westrprFairnessA1BW);
					ipDataVal.add(eastrprFairnessAllocBW);
					ipDataVal.add(westrprFairnessAllocBW);
					ipDataVal.add(eastrprFairnessWeight);
					ipDataVal.add(westrprFairnessWeight);
					ipDataVal.add(eastrprFairnessReservedBW);
					ipDataVal.add(westrprFairnessReservedBW);
					ipDataVal.add(localMacAddress);
					ipDataVal.add(eastNeighborMacAddress);
					ipDataVal.add(westNeighborMacAddress);
					ipDataVal.add(mac);
					return ipDataVal;
				}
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
					InvNetworkElement nodeBean = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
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
						String adminStatus = list.get(8);
						String nodeState = list.get(9);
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
								RingInterface nodeInterface = new RingInterface();
								nodeInterface.setRprTotalBW((list.get(8) == null ||"".equals(list.get(8).trim())) ? null : Integer.parseInt(list.get(8)));
								nodeInterface.setEastRprFairnessA1BW((list.get(9) == null||"".equals(list.get(9).trim()))  ? null : Integer.parseInt(list.get(9)));
								nodeInterface.setWestRprFairnessA1BW((list.get(10) == null ||"".equals(list.get(10).trim())) ? null : Integer.parseInt(list.get(10)));
								nodeInterface.setEastRprFairnessAllocBW((list.get(11) == null||"".equals(list.get(11).trim()))  ? null : Integer.parseInt(list.get(11)));
								nodeInterface.setWestRprFairnessAllocBW((list.get(12) == null||"".equals(list.get(12).trim()))  ? null : Integer.parseInt(list.get(12)));
								nodeInterface.setEastRprFairnessWeight((list.get(13) == null||"".equals(list.get(13).trim()))  ? null : Integer.parseInt(list.get(13)));
								nodeInterface.setWestRprFairnessWeight((list.get(14) == null||"".equals(list.get(14).trim()))  ? null : Integer.parseInt(list.get(14)));
								nodeInterface.setEastRprFairnessReservedBW((list.get(15) == null||"".equals(list.get(15).trim()))  ? null : Integer.parseInt(list.get(15)));
								nodeInterface.setWestRprFairnessReservedBW((list.get(16) == null||"".equals(list.get(16).trim()))  ? null : Integer.parseInt(list.get(16)));
								nodeInterface.setLocalMacAddress(list.get(17));
								nodeInterface.setEastNeighborMacAddress(list.get(18));
								nodeInterface.setWestNeighborMacAddress(list.get(19));
								nodeInterface.setNodeId(telnodeId);
								nodeInterface.setInterfaceName(nodeInterfaceName);
								nodeInterface.setDescription(description);
								if(adminStatus!=null && !"".equals(adminStatus.trim()))
								nodeInterface.setAdminStatus(AdminStatus.valueOf(adminStatus));
								if(nodeState!=null && !"".equals(nodeState.trim()))
								nodeInterface.setNodeState(InterfaceState.valueOf(nodeState));
								nodeInterface.setVrf(vpnId);
								if(ipAddress!=null && !"".equals(ipAddress.trim())) {
									IPData ipData = new IPData();
									ipData.setId(getIdStatic());
									ipData.setIpAddress(ipAddress);
									ipData.setMask(subnetMask);
								
									ipData=UcmdbServiceProvider.getInstance().getIpDataService().save(ipData);
									nodeInterface.setIpData(ipData.getId());
									}
									if(ipAddressV6!=null && !"".equals(ipAddressV6.trim())) {
									 IPDataV6 ipDataV6 = new IPDataV6();
									ipDataV6.setId(getIdStatic());
									ipDataV6.setIpAddress(ipAddressV6);
									ipDataV6.setPrefix(prefix);
									ipDataV6=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(ipDataV6);
									nodeInterface.setIpDataV6(ipDataV6.getId());
									}
									if(ipLinkLocal!=null && !"".equals(ipLinkLocal.trim())) {
									IPDataV6 linkLocal = new IPDataV6();
									linkLocal.setId(getIdStatic());
									linkLocal.setIpAddress(ipLinkLocal);
									linkLocal.setPrefix(10);
									linkLocal=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(linkLocal);
									nodeInterface.setLinkLocalAddress(linkLocal.getId());
									}
								
								nodeInterface.setLogicalInterfaceType(logicalInterfaceType);
								nodeInterface.setPhysicalAddress(list.get(20));
								nodeInterface.setNodeType(nodeBean.getNodeType());
								try {
									UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
									.saveLogicalInterface(nodeInterface.toInvLogicalInterface(), null, vlanByNodeMap.get(telnodeId), versionId, false, overrideReserved, false);
	}catch(UcmdbWarning e) {
									
								}
								}
							else
							{
								logicalInterfaceSaved = copy(logicalInterfaceSaved,null);
								
								RingInterface nodeInterface = (RingInterface)logicalInterfaceSaved;
								
								if(logicalInterfaceSaved.getLogicalInterfaceType() != logicalInterfaceType)
									throw new UcmdbException("Cannot import " + logicalInterfaceType.toString() + " " + nodeInterfaceName + "; "
									        + logicalInterfaceSaved.getLogicalInterfaceType().toString() + " interface already exists with same name");
								
								nodeInterface.setInterfaceName(nodeInterfaceName);
								nodeInterface.setDescription(description);
								nodeInterface.setAdminStatus(AdminStatus.valueOf(adminStatus));
								nodeInterface.setNodeState(InterfaceState.valueOf(nodeState));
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
								
								nodeInterface.setVrf(vpnId);								
								nodeInterface.setPossibleLevel(logicalInterfaceSaved.getPossibleLevel() == null ? PossibleIsisLevel.NONE : logicalInterfaceSaved.getPossibleLevel());																
								nodeInterface.setRprTotalBW(list.get(12) == null ? null : Integer.parseInt(list.get(12)));
								nodeInterface.setEastRprFairnessA1BW(list.get(13) == null ? null : Integer.parseInt(list.get(13)));
								nodeInterface.setWestRprFairnessA1BW(list.get(14) == null ? null : Integer.parseInt(list.get(14)));
								nodeInterface.setEastRprFairnessAllocBW(list.get(15) == null ? null : Integer.parseInt(list.get(15)));
								nodeInterface.setWestRprFairnessAllocBW(list.get(16) == null ? null : Integer.parseInt(list.get(16)));
								nodeInterface.setEastRprFairnessWeight(list.get(17) == null ? null : Integer.parseInt(list.get(17)));
								nodeInterface.setWestRprFairnessWeight(list.get(18) == null ? null : Integer.parseInt(list.get(18)));
								nodeInterface.setEastRprFairnessReservedBW(list.get(19) == null ? null : Integer.parseInt(list.get(19)));
								nodeInterface.setWestRprFairnessReservedBW(list.get(20) == null ? null : Integer.parseInt(list.get(20)));
								nodeInterface.setLocalMacAddress(list.get(21));
								nodeInterface.setEastNeighborMacAddress(list.get(22));
								nodeInterface.setWestNeighborMacAddress(list.get(23));
								nodeInterface.setLogicalInterfaceType(logicalInterfaceType);
								nodeInterface.setPhysicalAddress(list.get(24));
								
								try {
									UcmdbServiceProvider.getInstance().getLogicalInterfaceService().updateLogicalInterface(nodeInterface, null, vlanByNodeMap.get(telnodeId), versionId, false, overrideReserved, false);
								}catch(UcmdbWarning e)
								{
									
									
								}
						}}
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
