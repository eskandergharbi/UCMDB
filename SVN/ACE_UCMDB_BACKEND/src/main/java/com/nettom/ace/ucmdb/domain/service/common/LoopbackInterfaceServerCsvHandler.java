package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.vlan.QReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.utils.IPAddressV6Validation;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class LoopbackInterfaceServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(LoopbackInterfaceServerCsvHandler.class);
	Map<String, List<List<Object>>> dataByNodeId = new HashMap<String, List<List<Object>>>();// group the loopbackInterface information by telecom node.obejct id
	 
	private boolean isDeviceManagement;
	
	private Map<String/* nodeId */, Map<Integer, ReservedVlan>> vlanByNodeMap = new HashMap<String, Map<Integer, ReservedVlan>>();
	
	private boolean overrideReserved;
	
	public LoopbackInterfaceServerCsvHandler(Attribute[] attributes, String versionId,boolean isDeviceManagement,boolean overrideReserved) {
		super(attributes, versionId);
	 	this.isDeviceManagement = isDeviceManagement;
		 this.overrideReserved = overrideReserved;
		fillVlanByNodeMap();

	}
	
private void fillVlanByNodeMap() {
		
		for (ReservedVlan reservedVlan :UcmdbServiceProvider.getInstance().getReservedVlanService()
				.findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId)))
		{
			String nodeId = reservedVlan.getNodeId();
			
			Map<Integer, ReservedVlan> reservedVlanMap = vlanByNodeMap.get(nodeId);
			if(reservedVlanMap == null)
			{
				reservedVlanMap = new HashMap<Integer, ReservedVlan>();
				vlanByNodeMap.put(nodeId, reservedVlanMap);
			}
			
			reservedVlanMap.put(UcmdbServiceProvider.getInstance().getVlanService().loadById(reservedVlan.getVlan()).getVlanTag(), reservedVlan);
		}
	}
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				boolean result = true;
				boolean isOk = true;
				StringBuffer message = new StringBuffer();
				
				String objectId = valueTab[0].trim();
				String objectType = valueTab[1].trim();
				String nodeInterfaceName = valueTab[2].trim();
				String ipAddress = valueTab[3].trim();
				String mask = valueTab[4].trim();
				String gateway = valueTab[5].trim();
				String ipAddressV6 = valueTab[6].trim();
				Integer prefix = Integer.parseInt(valueTab[7].trim());
				String gatewayV6 = valueTab[8].trim();
				String ipLinkLocal = valueTab[9].trim();
				String vlan = valueTab[10].trim();
				String description = valueTab[11].trim();
				String adminStatus = valueTab[12].trim();
				String nodeState = valueTab[13].trim();
				
				if(objectId.trim().isEmpty() && objectType.trim().isEmpty() && nodeInterfaceName.trim().isEmpty() && ipAddress.trim().isEmpty() && mask.trim().isEmpty() && gateway.trim().isEmpty()
				        && vlan.trim().isEmpty() && description.trim().isEmpty())
					return;
				InvNetworkElement telNode = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByObjectIdAndNodeType(objectId,PossibleNodeType.valueOf(objectType),versionId); 
				if(telNode == null)
				{
					isOk = false;
					addError(UcmdbI18nManager.getTextParam("ucmdb.exception.nodeNotFound", objectId), Category.INVALID_NODE);
				}
				if(isDeviceManagement)
				{
				if(!LogicalInterface.OAM_IP.equals(nodeInterfaceName))
				{
					if(ipAddress.isEmpty() || ipAddress.equals("0.0.0.0"))
					{
						isOk = false;
						addError(UcmdbI18nManager.getTextParam("ucmdb.exception.ipAddress.notEmpty", nodeInterfaceName, objectId), Category.UNKNOWN_CATEGORY);
					}
					
					if(mask.isEmpty() || mask.equals("0.0.0.0"))
					{
						isOk = false;
						addError(UcmdbI18nManager.getTextParam("ucmdb.exception.mask.notEmpty", nodeInterfaceName, objectId), Category.UNKNOWN_CATEGORY);
					}
				}
				if(ipAddress != null && ipAddress.equals("0.0.0.0"))
					ipAddress = null;
				
				if(mask != null && mask.equals("0.0.0.0"))
					mask = null;
				
				if(gateway != null && gateway.equals("0.0.0.0"))
					gateway = null;
				
				
				}
				try
				{
					 testLoopbackInterface(objectId, objectType, nodeInterfaceName, ipAddress, mask, gateway,ipAddressV6,prefix,gatewayV6, ipLinkLocal, vlan, description);
				}
				catch(UcmdbException e)
				{
					isOk = false;
					addError(e.getMessage(), e.getCat());
				}
				
				
				result = isOk && testIdOnly(ipAddress, message);
				
				if(result == false)
					addError(message.toString(),Category.ERROR_CATEGORY,"");
				else
				{
					List<Object> loopbackData = new ArrayList<Object>();
					
					List<String> line = new ArrayList<String>();
					line.add(0, ipAddress);
					lineList.add(line);

					loopbackData.add(0, nodeInterfaceName);
					loopbackData.add(1, ipAddress);
					loopbackData.add(2, telNode);
					loopbackData.add(3, mask);
					loopbackData.add(4, gateway);
					loopbackData.add(5, ipAddressV6);
					loopbackData.add(6, prefix);
					loopbackData.add(7, gatewayV6);
					loopbackData.add(8, ipLinkLocal);
					loopbackData.add(9, vlan);
					loopbackData.add(10, description);
					loopbackData.add(11, adminStatus);
					loopbackData.add(12, nodeState);
					
					if(dataByNodeId.get(telNode.getId()) == null)
						dataByNodeId.put(telNode.getId(), new ArrayList<List<Object>>());
					
					dataByNodeId.get(telNode.getId()).add(loopbackData);
				}
			}
			catch(Exception e)
			{
				log.error(e);
			}
		}
		
	}
	
	@Override
	public void endDocument() {
		if(lineList.size() != 0)
		{
			try
			{
				for (String telNodeId : dataByNodeId.keySet())
				{
					InvNode telNode = (InvNode) dataByNodeId.get(telNodeId).get(0).get(2);
					for (List<Object> loopbackData : dataByNodeId.get(telNodeId))
					{

						try
						{
						LogicalInterface loopbackInterface = UcmdbServiceProvider.getInstance()
								.getLogicalInterfaceService().findByNodeIdAndVersionIdAndName(telNodeId, versionId, (String)loopbackData.get(0)).get(0);
						String loopbackInterfaceId = loopbackInterface == null ? null : loopbackInterface.getId();
						LogicalInterface logicalInterface = null;
						if(loopbackInterfaceId == null)
							logicalInterface = new LogicalInterface();
						else 
							logicalInterface = (LogicalInterface)loopbackInterface.clone();
						logicalInterface.setLogicalInterfaceType(LogicalInterfaceType.LOOPBACK);
						logicalInterface.setInterfaceName((String) loopbackData.get(0));
						String ipAddress = (String) loopbackData.get(1);
						String mask = (String) loopbackData.get(3);
						String gateway = (String) loopbackData.get(4);
						IPData ipData = new IPData();
						ipData.setIpAddress(ipAddress);
						ipData.setMask(mask);
						ipData.setGateway(gateway);
						ipData=UcmdbServiceProvider.getInstance().getIpDataService().save(ipData);
						
						logicalInterface.setIpData(ipData.getId());
						
						String ipAddressV6 = (String) loopbackData.get(5);
						Integer prefix = Integer.parseInt((String)loopbackData.get(6));
						String gatewayV6 = (String) loopbackData.get(7);
						IPDataV6 ipDataV6 = new IPDataV6();
						ipDataV6.setIpAddress(ipAddressV6);
						ipDataV6.setPrefix(prefix);
						ipDataV6.setGateway(gatewayV6);
						ipDataV6=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(ipDataV6);
						logicalInterface.setIpDataV6(ipDataV6.getId());
						
						String ipLinkLocal = (String) loopbackData.get(8);
						
						IPDataV6 linkLocal = new IPDataV6();
						linkLocal.setIpAddress(ipLinkLocal);
						linkLocal.setPrefix(10);
						linkLocal.setGateway(null);
						linkLocal=UcmdbServiceProvider.getInstance().getIpDataV6Service().save(linkLocal);
						logicalInterface.setLinkLocalAddress(linkLocal.getId());
						
						
						logicalInterface.setVlanSetTrunk((String) loopbackData.get(5));
						logicalInterface.setDescription((String) loopbackData.get(6));
						if(loopbackData.get(11)!=null && !"".equals(((String)loopbackData.get(11)).trim()))
							logicalInterface.setAdminStatus(AdminStatus.valueOf((String)loopbackData.get(11)));
						if(loopbackData.get(12)!=null && !"".equals(((String)loopbackData.get(12)).trim()))
						logicalInterface.setNodeState(InterfaceState.valueOf((String)loopbackData.get(12)));
						logicalInterface.setNodeId(telNodeId);
						logicalInterface.setNodeType(telNode.getNodeType());
						if(loopbackInterfaceId == null)
							UcmdbServiceProvider.getInstance().getLogicalInterfaceService().saveLogicalInterface(logicalInterface.toInvLogicalInterface(), null, null, versionId, false, false, true);
						else
						{
							/*String[] data = new String[12];
							data[0] = logicalInterface.getInterfaceName();
							data[1] = logicalInterface.getDescription();
							data[2] = logicalInterface.getNodeState().toString();
							data[3] = logicalInterface.getIpData().getIpAddress();
							data[4] = logicalInterface.getIpData().getMask();
							data[5] = null;// VRF
							data[6] = null;// ospfType
							data[7] = null;// routeMap id
							data[8] = logicalInterface.getIpData().getGateway();
							data[9] = null;
							data[10] = logicalInterface.getVlanSetTrunk();
							data[11] = null;
							data[12] = loopbackInterface.getPossibleLevel() == null ? PossibleIsisLevel.NONE.toString() : loopbackInterface.getPossibleLevel().toString();*/
							UcmdbServiceProvider.getInstance().getLogicalInterfaceService().updateLogicalInterface(logicalInterface, null, null, versionId, false, false, isDeviceManagement);
						}
						
					}
					catch(UcmdbException e)
					{
						if(Category.IP_ALREADY_USED.equals(e.getCat()) && loopbackData!=null && loopbackData.get(1)!=null && telNode!=null && telNode.getName()!=null)
							addError(e.getMessage(),Category.IP_ALREADY_USED,(String) loopbackData.get(1));
						if(Category.IP_ALREADY_USED.equals(e.getCat()) && loopbackData!=null && loopbackData.get(5)!=null && telNode!=null && telNode.getName()!=null)
							addError(e.getMessage(),Category.IP_ALREADY_USED,(String) loopbackData.get(5));
						
						if(Category.IP_ALREADY_USED.equals(e.getCat()) && loopbackData!=null && loopbackData.get(8)!=null && telNode!=null && telNode.getName()!=null)
							addError(e.getMessage(),Category.IP_ALREADY_USED,(String) loopbackData.get(8));
							
					}
				}
				
			}}
			catch(Exception e)
			{
				addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
			}
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
		
		
	}
	
	
	public void testLoopbackInterface(String objectId, String objectType, String nodeInterfaceName, 
			String ipAddress, String mask, String gateway, String ipAddressV6, Integer prefix, String gatewayV6,
			String linkLocalAddress, String vlan, String description) throws UcmdbException {
		String message = UcmdbI18nManager.getTextParam("ucmdb.exception.loopbackinterface.missing.data", nodeInterfaceName);
		boolean added = true;
		
		if(objectId == null || objectId.isEmpty())
		{
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.objectId.notNull");
			added = false;
		}
		else if(objectId.length() > 100)
		{
			message = "\n" + UcmdbI18nManager.getText("exception.objectId.less.characters");
			added = false;
		}
		
		if(objectType == null || objectType.isEmpty())
		{
			message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeType.notNull");
			added = false;
		}
		else if(objectType.length() > 100)
		{
			message = "\n" + UcmdbI18nManager.getText("ucmdb.exception.nodeType.less.characters");
			added = false;
		}
		else
		{
			PossibleNodeType type = PossibleNodeType.valueOfType(objectType);
			if(type == null)
			{
				message = "\n" + UcmdbI18nManager.getTextParam("ucmdb.exception.type.notFound.objectType", objectType);
				added = false;
			}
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
		
		try
		{
			IPAddressValidation.validateIpData(ipAddress, mask, gateway, true);
		}
		catch(Exception e)
		{
			message += "\n" + e.getMessage();
			added = false;
		}
		
		try
		{
			IPAddressV6Validation.validateIpDataV6(ipAddressV6, prefix, gatewayV6, true);
		}
		catch(Exception e)
		{
			message += "\n" + e.getMessage();
			added = false;
		}
		
		try
		{
			IPAddressV6Validation.validateIpDataV6(linkLocalAddress, 10, null, true);
			IPAddressV6Validation.isLinkLocalAddress(linkLocalAddress);
		}
		catch(Exception e)
		{
			message += "\n" + e.getMessage();
			added = false;
		}
		
		if(!added)
		{
			throw new UcmdbException(message);
		}
		
	}

}
