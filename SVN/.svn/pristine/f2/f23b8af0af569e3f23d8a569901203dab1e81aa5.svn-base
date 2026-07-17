package com.nettom.ace.ucmdb.domain.model.npt.ipinterfaceprotocol;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord.HsrpType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf.OspfMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;

public class IpInterfaceProtocolInformation implements Serializable, Cloneable {
	private static final long serialVersionUID = 1L;
	
	private String protocolType;// NptCOnstants Hsrp, Ospf or VRf
	private AbstractInterface abstractInterface;
	private SubInterface subInterface;
	private Vpn vpn;
	private Integer group;
	private Integer priority;
	private OspfType ospfType;
	private Long vlanId;
	private IPData hsrpIpData;
	private boolean hasDefaultGroup;
	private boolean hasDefaultPriority;
	private RouteMap routeMap;
	private LogicalInterface portChannelInterface;
	private PortChannelMode portChannelMode;
	private HsrpType hsrpType;
	private String track;
	private Integer reduction;
	private String authentication;
	private String policy;
	private OspfMode ospfMode;
	private String ospfTextType;
	private Integer ospfkeyId;
	private String ospfKeychainName;
	private Integer osfpCost;
	private Boolean ospfIdpSync;
	private Integer ospfTimerLdpSync;
	private Integer ospfTimerHello;
	private Integer ospfTimerDead;
	
	/** Isis interface configuration attributes*/
	private Integer isisProcess;
	private String circuitType;
	private PossibleIsisLevel isisLevel;
	private String authenticationMode;
	private Integer isisCost;
	private String timerHello;
	private String timerHoldingMultiplier;
	private String timerLdpCost;
	private String isisComment;
	/*******************************************/
	
	public Long getVlanId() {
		return vlanId;
	}
	
	public void setVlanId(Long vlanId) {
		this.vlanId = vlanId;
	}
	
	public IpInterfaceProtocolInformation(String protocolType, AbstractInterface abstractInterface, SubInterface subInterface, Long vlanId) {
		this.protocolType = protocolType;
		this.abstractInterface = abstractInterface;
		this.subInterface = subInterface;
		this.vlanId = vlanId;
	}
	
	public IpInterfaceProtocolInformation(String protocolType, AbstractInterface abstractInterface, SubInterface subInterface) {
		this.protocolType = protocolType;
		this.abstractInterface = abstractInterface;
		this.subInterface = subInterface;
	}
	
	public String getProtocolType() {
		return protocolType;
	}
	
	public void setProtocolType(String protocolType) {
		this.protocolType = protocolType;
	}
	
	public Vpn getVpn() {
		return vpn;
	}
	
	public void setVpn(Vpn vpn) {
		this.vpn = vpn;
	}
	
	public Integer getGroup() {
		return group;
	}
	
	public void setGroup(Integer group) {
		this.group = group;
	}
	
	public Integer getPriority() {
		return priority;
	}
	
	public void setPriority(Integer priority) {
		this.priority = priority;
	}
	
	public OspfType getOspfType() {
		return ospfType;
	}
	
	public void setOspfType(OspfType ospfType) {
		this.ospfType = ospfType;
	}
	
	public AbstractInterface getNodeInterface() {
		return abstractInterface;
	}
	
	public void setNodeInterface(AbstractInterface abstractInterface) {
		this.abstractInterface = abstractInterface;
	}
	
	public SubInterface getSubInterface() {
		return subInterface;
	}
	
	public void setSubInterface(SubInterface subInterface) {
		this.subInterface = subInterface;
	}
	
	public IPData getHsrpIpData() {
		return hsrpIpData;
	}
	
	public void setHsrpIpData(IPData hsrpIpData) {
		this.hsrpIpData = hsrpIpData;
	}
	
	public boolean isHasDefaultGroup() {
		return hasDefaultGroup;
	}
	
	public void setHasDefaultGroup(boolean hasDefaultGroup) {
		this.hasDefaultGroup = hasDefaultGroup;
	}
	
	public boolean isHasDefaultPriority() {
		return hasDefaultPriority;
	}
	
	public void setHasDefaultPriority(boolean hasDefaultPriority) {
		this.hasDefaultPriority = hasDefaultPriority;
	}
	
	public RouteMap getRouteMap() {
		return routeMap;
	}
	
	public void setRouteMap(RouteMap routeMap) {
		this.routeMap = routeMap;
	}
	
	public LogicalInterface getPortChannelInterface() {
		return portChannelInterface;
	}
	
	public void setPortChannelInterface(LogicalInterface portChannelInterface) {
		this.portChannelInterface = portChannelInterface;
	}
	
	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}
	
	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}
	
	@Override
	public Object clone() {
		
		try
		{
			return super.clone();
		}
		catch(CloneNotSupportedException e)
		{
			return null;
		}
	}

	public HsrpType getHsrpType() {
	    return hsrpType;
    }

	public void setHsrpType(HsrpType hsrpType) {
	    this.hsrpType = hsrpType;
    }
	
	public String getTrack() {
	    return track;
    }

	public void setTrack(String track) {
	    this.track = track;
    }

	public Integer getReduction() {
	    return reduction;
    }

	public void setReduction(Integer reduction) {
	    this.reduction = reduction;
    }

	public String getAuthentication() {
	    return authentication;
    }

	public void setAuthentication(String authentication) {
	    this.authentication = authentication;
    }

	public String getPolicy() {
		return policy;
	}

	public void setPolicy(String policy) {
		this.policy = policy;
	}

	public OspfMode getOspfMode() {
	    return ospfMode;
    }

	public void setOspfMode(OspfMode ospfMode) {
	    this.ospfMode = ospfMode;
    }

	public String getOspfTextType() {
	    return ospfTextType;
    }

	public void setOspfTextType(String ospfTextType) {
	    this.ospfTextType = ospfTextType;
    }

	public Integer getOspfkeyId() {
	    return ospfkeyId;
    }

	public void setOspfkeyId(Integer ospfkeyId) {
	    this.ospfkeyId = ospfkeyId;
    }

	public String getOspfKeychainName() {
	    return ospfKeychainName;
    }

	public void setOspfKeychainName(String ospfKeychainName) {
	    this.ospfKeychainName = ospfKeychainName;
    }

	public Integer getOspfCost() {
	    return osfpCost;
    }

	public void setOspfCost(Integer osfpCost) {
	    this.osfpCost = osfpCost;
    }

	public Boolean getOspfIdpSync() {
	    return ospfIdpSync;
    }

	public void setOspfIdpSync(Boolean ospfIdpSync) {
	    this.ospfIdpSync = ospfIdpSync;
    }

	public Integer getOspfTimerLdpSync() {
	    return ospfTimerLdpSync;
    }

	public void setOspfTimerLdpSync(Integer timerLdpSync) {
	    this.ospfTimerLdpSync = timerLdpSync;
    }
	
	public Integer getIsisProcess() {
	    return isisProcess;
    }

	public void setProcess(Integer isisProcess) {
	    this.isisProcess = isisProcess;
    }

	public PossibleIsisLevel getIsisLevel() {
	    return isisLevel;
    }

	public void setIsisLevel(PossibleIsisLevel isisLevel) {
	    this.isisLevel = isisLevel;
    }

	public String getCircuitType() {
	    return circuitType;
    }

	public void setCircuitType(String circuitType) {
	    this.circuitType = circuitType;
    }

	public String getAuthenticationMode() {
	    return authenticationMode;
    }

	public void setAuthenticationMode(String authenticationMode) {
	    this.authenticationMode = authenticationMode;
    }

	public Integer getIsisCost() {
	    return isisCost;
    }

	public void setIsisCost(Integer isisCost) {
	    this.isisCost = isisCost;
    }

	public String getTimerHello() {
	    return timerHello;
    }

	public void setTimerHello(String timerHello) {
	    this.timerHello = timerHello;
    }

	public String getTimerHoldingMultiplier() {
	    return timerHoldingMultiplier;
    }

	public void setTimerHoldingMultiplier(String timerHoldingMultiplier) {
	    this.timerHoldingMultiplier = timerHoldingMultiplier;
    }

	public String getTimerLdpCost() {
	    return timerLdpCost;
    }

	public void setTimerLdpCost(String timerLdpCost) {
	    this.timerLdpCost = timerLdpCost;
    }

	public String getIsisComment() {
	    return isisComment;
    }

	public void setIsisComment(String isisComment) {
	    this.isisComment = isisComment;
    }
	public Integer getOspfTimerHello() {
	    return ospfTimerHello;
    }

	public void setOspfTimerHello(Integer ospfTimerHello) {
	    this.ospfTimerHello = ospfTimerHello;
    }
	
	public Integer getOspfTimerDead() {
	    return ospfTimerDead;
    }

	public void setOspfTimerDead(Integer ospfTimerDead) {
	    this.ospfTimerDead = ospfTimerDead;
    }

}