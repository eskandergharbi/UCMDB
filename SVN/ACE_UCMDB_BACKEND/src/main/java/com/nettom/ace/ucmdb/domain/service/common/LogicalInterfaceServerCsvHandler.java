package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementLoopbackInterface;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementPortChannel;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementTunnel;
import com.nettom.ace.ucmdb.domain.model.customer.data.element.ElementVlanInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.BDInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CPOSTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.EthernetTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.GlobalMpGroupInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.IPTrunkInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LagInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LoopBackInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.MpGroupInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortChannelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.RingInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SystemInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.TunnelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualEthernet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VlanInterface;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.vlan.QReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.service.IpAddressingService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class LogicalInterfaceServerCsvHandler extends ServerCsvHandler {
	
	protected static final Log log = LogFactory.getLog(LogicalInterfaceServerCsvHandler.class);
	protected Map<String, List<List<String>>> lineList = new HashMap<String, List<List<String>>>();
	protected Map<String, InvNetworkElement> telNodes = new HashMap<String, InvNetworkElement>();// group the interfaces data by telecom node
	
	protected LogicalInterfaceType logicalInterfaceType;
	
	protected boolean overrideReserved;
	
	protected Map<String/* nodeId */, Map<Integer, ReservedVlan>> vlanByNodeMap = new HashMap<String, Map<Integer, ReservedVlan>>();
	
	public LogicalInterfaceServerCsvHandler(Attribute[] attributes, String versionId ,
	       IpAddressingService ipAddressingService,
	        LogicalInterfaceType logicalInterfaceType) {
		super(attributes, versionId);
		this.logicalInterfaceType = logicalInterfaceType;
		fillVlanByNodeMap();
		
	}
	
	private void fillVlanByNodeMap() {
		List<ReservedVlan> reservedVlans = UcmdbServiceProvider.getInstance().getReservedVlanService().findAnyMatching(QReservedVlan.reservedVlan.versionId.eq(versionId));
		for (ReservedVlan reservedVlan : reservedVlans)
		{
			String nodeId = reservedVlan.getNodeId();
			
			Map<Integer, ReservedVlan> reservedVlanMap = vlanByNodeMap.get(nodeId);
			if(reservedVlanMap == null)
			{
				reservedVlanMap = new HashMap<Integer, ReservedVlan>();
				vlanByNodeMap.put(nodeId, reservedVlanMap);
			}
			
			reservedVlanMap.put( UcmdbServiceProvider.getInstance().getVlanService().loadById(reservedVlan.getVlan()).getVlanTag(), reservedVlan);
		}
	}
	
	@Override
	public void line(Object object, int lineNumber) {
		String[] cols = new String[0];
		if(object instanceof ElementPortChannel)
		{
			cols = buildValues((ElementPortChannel) object);
		}
		else if(object instanceof ElementVlanInterface)
		{
			cols = buildValues((ElementVlanInterface) object);
		}
		else if(object instanceof ElementTunnel)
		{
			cols = buildValues((ElementTunnel) object);
		}
		else if(object instanceof ElementLoopbackInterface)
		{
			cols = buildValues((ElementLoopbackInterface) object);
		}
		line(cols, lineNumber);
	}
	
	protected void buildValues(String[] cols, ElementLogicalInterface element) {
		
		cols[0] = strValue(element.getObjectId());
		cols[1] = strValue(element.getNodeType());
		cols[2] = strValue(element.getNodeInterfaceName());
		cols[3] = strValue(element.getIpAddress());
		cols[4] = strValue(element.getSubnetMask());
		cols[5] = strValue(element.getIpAddressV6());
		cols[6] = strValue(element.getPrefix());
		cols[7] = strValue(element.getLinkLocalAddress());
		cols[8] = strValue(element.getVrf());
		cols[9] = strValue(element.getDescription());
		cols[10] = strValue(element.getAdminStatus());
		cols[11] = strValue(element.getNodeState());
		
		if(attribute == null || attribute.length == 0)
		{
			attribute = new Attribute[cols.length];
			for (int i = 0; i < attribute.length; i++)
			{
				attribute[i] = new Attribute("");
				attribute[i].setCol(i);
			}
		}
		
	}
	
	protected String[] buildValues(ElementLoopbackInterface element) {
		String[] cols = new String[13];
		
		buildValues(cols, element);
		cols[12] = strValue(element.getPhysicalAddress());
		return cols;
	}
	
	protected String[] buildValues(ElementPortChannel element) {
		String[] cols = new String[15];
		
		buildValues(cols, element);
		cols[12] = strValue(element.getVlanId());
		cols[13] = strValue(element.getVlanTrunk());
		cols[14] = strValue(element.getPhysicalAddress());
		return cols;
	}
	
	protected String[] buildValues(ElementVlanInterface element) {
		String[] cols = new String[15];
		
		buildValues(cols, element);
		cols[12] = strValue(element.getVlanId());
		cols[13] = strValue(element.getVlanType());
		cols[14] = strValue(element.getPhysicalAddress());
		return cols;
	}
	
	protected String[] buildValues(ElementTunnel element) {
		String[] cols = new String[18];
		
		buildValues(cols, element);
		cols[12] = strValue(element.getProtocol());
		cols[13] = strValue(element.getDestination());
		cols[14] = strValue(element.getPath());
		cols[15] = strValue(element.getMetric());
		cols[16] = strValue(element.getTunnelInterfaceId());
		cols[17] = strValue(element.getPhysicalAddress());
		return cols;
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
				String nodeType = valueTab[1].trim();
				String nodeInterfaceName = valueTab[2].trim();
				String ipAddress = valueTab[3].trim();
				String subnetMask = valueTab[4].trim();
				String ipAddressV6 = valueTab[5].trim();
				Integer prefix =NptUtils.parseInt(valueTab[6].trim());
				String ipLinkLocal = valueTab[7].trim();
				String vrf = valueTab[8].trim();
				String description = valueTab[9].trim();
				String adminStatus = valueTab[10].trim();
				String nodeState = valueTab[11].trim();
				
				if(objectId.trim().isEmpty() && nodeType.trim().isEmpty() && nodeInterfaceName.trim().isEmpty() && ipAddress.trim().isEmpty() && subnetMask.trim().isEmpty())
					return;
				
				try
				{
					UcmdbServiceProvider.getInstance().getLogicalInterfaceService().testLogicalInterface(objectId, nodeType, nodeInterfaceName, ipAddress, subnetMask,ipAddressV6,prefix, ipLinkLocal, null, null);
				}
				catch(UcmdbException e)
				{
					isOk = false;
					message.append(e.getMessage());
				}
				
				InvNetworkElement telecomNode = null;
				if(objectId != null)
				{
					telecomNode = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
							.findNodeByVersionIdAndObjectId(versionId, objectId);
					if(telecomNode == null)
					{
						message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.nodeNotFound", objectId));
						isOk = false;
					}
				}
				
				result = isOk && test(ipAddress, subnetMask, message);
				
				if(result == false)
					 addError("ucmdb.exception.logicalInterface.importerror",
						_lineNumber, message.toString());
				else
				{
					List<String> additionalValues = fillAdditionalValues();
					if(additionalValues == null)
					{
						return;
					}
					
					telNodes.put(telecomNode.getId(), telecomNode);
					List<List<String>> lists = lineList.get(telecomNode.getId());
					if(lists == null)
					{
						lists = new ArrayList<List<String>>();
						lineList.put(telecomNode.getId(), lists);
					}
					
					List<String> ipDataVal = new ArrayList<String>();
					ipDataVal.add(0, nodeInterfaceName);
					ipDataVal.add(1, ipAddress);
					ipDataVal.add(2, subnetMask);
					ipDataVal.add(3, ipAddressV6);
					try{
						ipDataVal.add(4, String.valueOf(prefix));
					}
					
					catch(Exception e)
					{
						//
					}
					ipDataVal.add(5, ipLinkLocal);
					ipDataVal.add(6, vrf);
					ipDataVal.add(7, description);
					ipDataVal.add(8, adminStatus);
					ipDataVal.add(9, nodeState);
					
					for (int i = 0; i < additionalValues.size(); i++)
					{
						ipDataVal.add(10 + i, additionalValues.get(i));
					}
					
					lists.add(ipDataVal);
				}
			}
			catch(Exception e)
			{
				log.error(e);
			}
		}
		
	}
	
	protected List<String> fillAdditionalValues() {
		return new ArrayList<>();
	}
	
	@Override
	public void endDocument() {
		
	}
	protected LogicalInterface newInstance(LogicalInterface saved) {
		// TO be changed later
		if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.BDI))
			return new BDInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.TUNNEL))
			return new TunnelInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.LOOPBACK))
			return new LoopBackInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.L3_VLAN) || saved.getLogicalInterfaceType().equals(LogicalInterfaceType.L2_VLAN))
			return new VlanInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.PORTCHANNEL))
			return new PortChannelInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.ETHERNET_TRUNK))
			return new EthernetTrunkInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.IP_TRUNK))
			return new IPTrunkInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.MP_GROUP))
			return new MpGroupInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.BDI))
			return new BDInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.LAG))
			return new LagInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.SERVICE))
			return new ServiceInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.SYSTEM))
			return new SystemInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.VIRTUAL_ETHERNET))
			return new VirtualEthernet();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.RING))
			return new RingInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.CPOS_Trunk))
			return new CPOSTrunkInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.Global_MP_Group))
			return new GlobalMpGroupInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.SERVICE))
			return new ServiceInterface();
		else if(saved.getLogicalInterfaceType() != null && saved.getLogicalInterfaceType().equals(LogicalInterfaceType.PORTCHANNEL))
			return new PortChannelInterface();
		
		return new LogicalInterface();
	}
	
	public LogicalInterface copy(LogicalInterface saved,LogicalInterface logicalInterface) {
		if(logicalInterface == null)
			logicalInterface = newInstance(saved);
		logicalInterface.setId(saved.getId());
		logicalInterface.setNodeId(saved.getNodeId());
		logicalInterface.setNodeType(saved.getNodeType());
		logicalInterface.setVersionId(versionId);
		logicalInterface.setDescription(saved.getDescription());
		logicalInterface.setVrf(saved.getVrf());
		logicalInterface.setOspfType(saved.getOspfType());
		logicalInterface.setVlanId(saved.getVlanId());
		logicalInterface.setCVlanId(saved.getCVlanId());
		logicalInterface.setInterfaceName(saved.getInterfaceName());
		logicalInterface.setRealPortName(saved.getRealPortName());
		logicalInterface.setNodeState(saved.getNodeState());
		logicalInterface.setAdminStatus(saved.getAdminStatus());
		logicalInterface.setHasSubInterface(saved.getHasSubInterface());
		logicalInterface.setPortChannelIndex(saved.getPortChannelIndex());
		logicalInterface.setActualDemandsMbps(saved.getActualDemandsMbps());
		logicalInterface.setDumpsScript(saved.getDumpsScript());
		logicalInterface.setCommandLine(saved.getCommandLine());
		logicalInterface.setPhysicalAddress(saved.getPhysicalAddress());
		logicalInterface.setPortChannelId(saved.getPortChannelId());
		logicalInterface.setPortChannelMode(saved.getPortChannelMode());
		List<SubInterface> subInterfaces_ =UcmdbServiceProvider.getInstance().getSubInterfaceService()
				.findByNodeInterfaceIdAndVersionId(saved.getId(), versionId);
		if(subInterfaces_ != null)
		{
			Collection<SubInterface> subInterfaces = new ArrayList<SubInterface>();
			for (SubInterface subInterface : subInterfaces_)
			{
				subInterfaces.add(clone(subInterface));
			}
			logicalInterface.setSubInterfaces(subInterfaces);
		}
		if(saved.getRouteMap() != null)
		{
			 logicalInterface.setRouteMap(saved.getRouteMap());
		}
		if(saved.getIpData() != null)
		{
			logicalInterface.setIpData(saved.getIpData());
		}
		
		if(saved.getIpDataV6() != null)
		{
			logicalInterface.setIpDataV6(saved.getIpDataV6());
		}
		
		if(saved.getLinkLocalAddress() != null)
		{
			logicalInterface.setLinkLocalAddress(saved.getLinkLocalAddress());
		}
		
		
		logicalInterface.setLogicalInterfaceType(saved.getLogicalInterfaceType());
		logicalInterface.setVlanId(saved.getVlanId());
		logicalInterface.setVlanSetTrunk(saved.getVlanSetTrunk());
		logicalInterface.setDeviceManagement(saved.isDeviceManagement());
		logicalInterface.setProtocol(saved.getProtocol());
		logicalInterface.setDestination(saved.getDestination());
		logicalInterface.setPath(saved.getPath());
		logicalInterface.setMetric(saved.getMetric());
		logicalInterface.setInterfaceId(saved.getInterfaceId());
		logicalInterface.setEnableMplsConfiguration(saved.getEnableMplsConfiguration());
		logicalInterface.setEnableMplsLdp(saved.getEnableMplsLdp());
		logicalInterface.setDelay(saved.getDelay());
		logicalInterface.setEnableMtu(saved.getEnableMtu());
		logicalInterface.setMplsTsvpTe(saved.getMplsTsvpTe());
		logicalInterface.setAuthentication(saved.getAuthentication());
		logicalInterface.setAuthenticationKey(saved.getAuthenticationKey());
		logicalInterface.setKeychainName(saved.getKeychainName());
		logicalInterface.setEnableHello(saved.getEnableHello());
		logicalInterface.setEnableMplsTe(saved.getEnableMplsTe());
		logicalInterface.setMplsl2vcId(saved.getMplsl2vcId());
		logicalInterface.setMplsL2vcIp(saved.getMplsL2vcIp());
		if(saved instanceof TunnelInterface && logicalInterface instanceof TunnelInterface)
		{
			((TunnelInterface) logicalInterface).setMplsTeBypassTunnel(((TunnelInterface) saved).getMplsTeBypassTunnel());
    	    ((TunnelInterface) logicalInterface).setCommit(((TunnelInterface) saved).getCommit());
    	    ((TunnelInterface) logicalInterface).setBandwidth(((TunnelInterface) saved).getBandwidth());
    	    ((TunnelInterface) logicalInterface).setHoldTime(((TunnelInterface) saved).getHoldTime());
    	    ((TunnelInterface) logicalInterface).setMplsTeIgpMetric(((TunnelInterface) saved).getMplsTeIgpMetric());
    	    ((TunnelInterface) logicalInterface).setMplsTeIgpValue(((TunnelInterface) saved).getMplsTeIgpValue());
    	    ((TunnelInterface) logicalInterface).setMplsTeOrdinaryLspConstraint(((TunnelInterface) saved).getMplsTeOrdinaryLspConstraint());
    	    ((TunnelInterface) logicalInterface).setDynamicMplsTeOrdinaryLspConstraint(((TunnelInterface) saved).getDynamicMplsTeOrdinaryLspConstraint());
    	    ((TunnelInterface) logicalInterface).setLspAttribute(((TunnelInterface) saved).getLspAttribute());
    	    ((TunnelInterface) logicalInterface).setEnableMplsTePassiveTunnel(((TunnelInterface) saved).getEnableMplsTePassiveTunnel());
    	    ((TunnelInterface) logicalInterface).setPathname(((TunnelInterface) saved).getPathname());
    	    ((TunnelInterface) logicalInterface).setSecondaryPath(((TunnelInterface) saved).getSecondaryPath());
    	    ((TunnelInterface) logicalInterface).setPathMetric(((TunnelInterface) saved).getPathMetric());
    	    ((TunnelInterface) logicalInterface).setSetupPriority(((TunnelInterface) saved).getSetupPriority());
    	    ((TunnelInterface) logicalInterface).setHoldPriority(((TunnelInterface) saved).getHoldPriority());
    		((TunnelInterface) logicalInterface).setMplsProtectedInterface(((TunnelInterface) saved).getMplsProtectedInterface());
    		((TunnelInterface) logicalInterface).setLabel(((TunnelInterface) saved).getLabel());
    		((TunnelInterface) logicalInterface).setMplsSignalingProtocol(((TunnelInterface) saved).getMplsSignalingProtocol());
    		((TunnelInterface) logicalInterface).setTunnelId(((TunnelInterface) saved).getTunnelId());
    		((TunnelInterface) logicalInterface).setEnableStatistic(((TunnelInterface) saved).getEnableStatistic());
    		((TunnelInterface) logicalInterface).setTunnelProtocolMplsTe(((TunnelInterface) saved).getTunnelProtocolMplsTe());
		}
		
		if(saved instanceof RingInterface && logicalInterface instanceof RingInterface)
		{
			((RingInterface) logicalInterface).setLocalMacAddress(((RingInterface) saved).getLocalMacAddress());
			((RingInterface) logicalInterface).setEastNeighborMacAddress(((RingInterface) saved).getEastNeighborMacAddress());
			((RingInterface) logicalInterface).setWestNeighborMacAddress(((RingInterface) saved).getWestNeighborMacAddress());
			((RingInterface) logicalInterface).setRprTotalBW(((RingInterface) saved).getRprTotalBW());
			((RingInterface) logicalInterface).setEastRprFairnessA1BW(((RingInterface) saved).getEastRprFairnessA1BW());
			((RingInterface) logicalInterface).setWestRprFairnessA1BW(((RingInterface) saved).getWestRprFairnessA1BW());
			((RingInterface) logicalInterface).setEastRprFairnessAllocBW(((RingInterface) saved).getEastRprFairnessAllocBW());
			((RingInterface) logicalInterface).setWestRprFairnessAllocBW(((RingInterface) saved).getWestRprFairnessAllocBW());
			((RingInterface) logicalInterface).setEastRprFairnessWeight(((RingInterface) saved).getEastRprFairnessWeight());
			((RingInterface) logicalInterface).setWestRprFairnessWeight(((RingInterface) saved).getWestRprFairnessWeight());
			((RingInterface) logicalInterface).setEastRprFairnessReservedBW(((RingInterface) saved).getEastRprFairnessReservedBW());
			((RingInterface) logicalInterface).setEastNeighborMacAddress(((RingInterface) saved).getEastNeighborMacAddress());
			((RingInterface) logicalInterface).setWestRprFairnessReservedBW(((RingInterface) saved).getWestRprFairnessReservedBW());
		}
		return logicalInterface;
	}

	public static String getIdStatic() {
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}
	 public SubInterface clone(SubInterface subInter)
	{
		SubInterface subInterface = new SubInterface();
		subInterface.setId(subInter.getId());
		subInterface.setName(subInter.getName());
		subInterface.setVlanId(subInter.getVlanId());
		subInterface.setCVlanId(subInter.getCVlanId());
		subInterface.setIndex(subInter.getIndex());
		subInterface.setNodeInterfaceId(subInter.getNodeInterfaceId());
		subInterface.setDescription(subInter.getDescription());
		subInterface.setTimeSlot(subInter.getTimeSlot());
		subInterface.setLogicalInterfaceId(subInter.getLogicalInterfaceId());
		subInterface.setActualDemandsMbps(subInter.getActualDemandsMbps());
		subInterface.setPhysicalAddress(subInter.getPhysicalAddress());
		subInterface.setAdminStatus(subInter.getAdminStatus());
		subInterface.setNodeState(subInter.getNodeState());
		
		if(subInter.getRouteMap() != null)
		{
			 subInterface.setRouteMap(subInter.getRouteMap() );
		}
		if(subInter.getIpdata() != null)
		{
			subInterface.setIpdata(subInter.getIpdata());
		}
		
		if(subInter.getIpDataV6() != null)
		{
			subInterface.setIpDataV6(subInter.getIpDataV6() );
		}
		
		if(subInter.getLinkLocalAddress() != null)
		{
			 subInterface.setLinkLocalAddress(subInter.getLinkLocalAddress());
		}
		subInterface.setEnableMplsConfiguration(subInter.getEnableMplsConfiguration());
		subInterface.setEnableHello(subInter.getEnableHello());
		subInterface.setEnableMplsLdp(subInter.getEnableMplsLdp());
		subInterface.setDelay(subInter.getDelay());
		subInterface.setEnableMtu(subInter.getEnableMtu());
		subInterface.setMplsTsvpTe(subInter.getMplsTsvpTe());
		subInterface.setAuthentication(subInter.getAuthentication());
		subInterface.setAuthenticationKey(subInter.getAuthenticationKey());
		subInterface.setKeychainName(subInter.getKeychainName());
		subInterface.setEnableMplsTe(subInter.getEnableMplsTe());
		subInterface.setRealPortName(subInter.getRealPortName());
		subInterface.setSubInterfaceRole(subInter.getSubInterfaceRole());
		subInterface.setEncapsulationType(subInter.getEncapsulationType());
		return subInterface;
	}



}
