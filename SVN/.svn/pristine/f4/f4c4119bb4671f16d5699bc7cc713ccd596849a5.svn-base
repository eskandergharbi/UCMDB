package com.nettom.ace.ucmdb.domain.model.possibleroute;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TunnelType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.service.model.LightTransmissionLink;

public class PossibleRouteSession implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String sourceNodeId;
	private boolean isLegacy = false;
	private PossibleNodeType nodeType;
	private TransmissionMode transmissionMode = null;
	private boolean isEthernet;
	private boolean isVoice;
	private String header;
	private boolean isMPLS;
	private String lbl;
	private String voiceLabel;
	private String pieceToDropId;
	private String nonVoiceLabel;
	private String destinationNodeId;
	private int timelimit;
	private int maxNbHops;
	private List<String> cutSites;
	private List<String> includedSites;
	private String cutLink;
	private List<TransmissionLink> trLinksForPath;
	private String versionId;
	private int routingLimit;
	private boolean checkPortType;
	private boolean allowDxx;
	private boolean allowDropInsert;
	private List<LightTransmissionLink> trLinks;
	private List<TransmissionLink> excludedTrLinks;
	private boolean isLambdaRoute;
	private boolean isLoadBalancer;
	private boolean isMaximizeCharge;
	private boolean isWdmNature;
	private boolean isPdhSdhNature;
	private boolean isEthernetNature;
	private boolean isEnd2EndSingleService;
	private String pieceId;
	private UserDemandsTrafficTypes nodeBTrafficType;
	private boolean isProtectRoute = false;
	private Map<String, TransmissionLink> fakeTrLinks = new HashMap<String, TransmissionLink>();
	private List<NetStatus> siteStatus;
	private Set<String> intrusLinks;
	private Set<String> intrusServices;
	private boolean isEnableE1Cable = true;
	private boolean isEnableStmAndEth = true;
	private TunnelType tunnelType = null;
	private boolean considerTunnel = true;
	private boolean considerLogicalServices = true;
	private List<TunnelType> includedTunnelTypes = new ArrayList<TunnelType>(TunnelType.getListOfValues());
	private boolean mainProtectionValidation = true;
	private boolean ishomogeneousTechnology = false;
	private TransmissionTechnology homogeneousTechnology;
	private boolean checkTunnelNode = false;
	private List<PossibleNodeType> acceptedNodeTypes = new ArrayList<PossibleNodeType>(PossibleNodeType.getTransmissionNodeTypes());
	private boolean orSites = true; 
	private boolean filterUsedServices = false;
	private boolean emptyServiceHop = false;
	private boolean isEnableTransmissionlink = true;
	private boolean considerCopperCable = false;
	private boolean considerFOCable = false;
	private boolean useTransmissionLink = true;
	
	public PossibleRouteSession(String sourceNodeId) {
		this.sourceNodeId = sourceNodeId;
	}
	
	public boolean isLegacy() {
		return isLegacy;
	}
	
	public void setLegacy(boolean isLegacy) {
		this.isLegacy = isLegacy;
	}
	
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType trafficNode) {
		this.nodeType = trafficNode;
	}
	
	public boolean isEthernet() {
		return isEthernet;
	}
	
	public void setEthernet(boolean isEthernet) {
		this.isEthernet = isEthernet;
	}
	
	public boolean isVoice() {
		return isVoice;
	}
	
	public void setVoice(boolean isVoice) {
		this.isVoice = isVoice;
	}
	
	public String getHeader() {
		return header;
	}
	
	public void setHeader(String header) {
		this.header = header;
	}
	
	public boolean isMPLS() {
		return isMPLS;
	}
	
	public void setMPLS(boolean isMPLS) {
		this.isMPLS = isMPLS;
	}
	
	public String getLbl() {
		return lbl;
	}
	
	public void setLbl(String lbl) {
		this.lbl = lbl;
	}
	
	public String getSourceNodeId() {
		return sourceNodeId;
	}
	
	public String getVoiceLabel() {
		return voiceLabel;
	}
	
	public void setVoiceLabel(String voiceLabel) {
		this.voiceLabel = voiceLabel;
	}
	
	public String getPieceToDropId() {
		return pieceToDropId;
	}
	
	public void setPieceToDropId(String pieceToDropId) {
		this.pieceToDropId = pieceToDropId;
	}
	
	public String getNonVoiceLabel() {
		return nonVoiceLabel;
	}
	
	public void setNonVoiceLabel(String nonVoiceLabel) {
		this.nonVoiceLabel = nonVoiceLabel;
	}
	
	public String getDestinationNodeId() {
		return destinationNodeId;
	}
	
	public void setDestinationNodeId(String destinationNodeId) {
		this.destinationNodeId = destinationNodeId;
	}
	
	public int getTimelimit() {
		return timelimit;
	}
	
	public void setTimelimit(int timelimit) {
		this.timelimit = timelimit;
	}
	
	public int getMaxNbHops() {
		return maxNbHops;
	}
	
	public void setMaxNbHops(int maxNbHops) {
		this.maxNbHops = maxNbHops;
	}
	
	public List<String> getCutSites() {
		return cutSites;
	}
	
	public void setCutSites(List<String> cutSites) {
		this.cutSites = cutSites;
	}
	
	public String getCutLink() {
		return cutLink;
	}
	
	public void setCutLink(String cutLink) {
		this.cutLink = cutLink;
	}
	
	public List<TransmissionLink> getTrLinksForPath() {
		return trLinksForPath;
	}
	
	public void setTrLinksForPath(List<TransmissionLink> trLinksForPath) {
		this.trLinksForPath = trLinksForPath;
	}
	
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	public int getRoutingLimit() {
		return routingLimit;
	}
	
	public void setRoutingLimit(int routingLimit) {
		this.routingLimit = routingLimit;
	}
	
	public void setSourceNodeId(String sourceNodeId) {
		this.sourceNodeId = sourceNodeId;
	}
	
	public boolean isCheckPortType() {
		return checkPortType;
	}
	
	public void setCheckPortType(boolean checkPortType) {
		this.checkPortType = checkPortType;
	}
	
	public boolean isAllowDxx() {
		return allowDxx;
	}
	
	public void setAllowDxx(boolean allowDxx) {
		this.allowDxx = allowDxx;
	}
	
	public boolean isAllowDropInsert() {
		return allowDropInsert;
	}
	
	public void setAllowDropInsert(boolean allowDropInsert) {
		this.allowDropInsert = allowDropInsert;
	}
	
	public List<String> getIncludedSites() {
		return includedSites;
	}
	
	public void setIncludedSites(List<String> includedSites) {
		this.includedSites = includedSites;
	}
	
	public List<LightTransmissionLink> getTrLinks() {
		return trLinks;
	}
	
	public void setTrLinks(List<LightTransmissionLink> trLinks) {
		this.trLinks = trLinks;
	}
	
	public List<TransmissionLink> getExcludedTrLinks() {
		return excludedTrLinks;
	}
	
	public void setExcludedTrLinks(List<TransmissionLink> excludedTrLinks) {
		this.excludedTrLinks = excludedTrLinks;
	}
	
	public boolean isLambdaRoute() {
		return isLambdaRoute;
	}
	
	public void setLambdaRoute(boolean isLambdaRoute) {
		this.isLambdaRoute = isLambdaRoute;
	}
	
	public boolean isLoadBalancer() {
		return isLoadBalancer;
	}
	
	public void setLoadBalancer(boolean isLoadBalancer) {
		this.isLoadBalancer = isLoadBalancer;
	}
	
	public boolean isMaximizeCharge() {
		return isMaximizeCharge;
	}
	
	public void setMaximizeCharge(boolean isMaximizeCharge) {
		this.isMaximizeCharge = isMaximizeCharge;
	}
	
	public boolean isWdmNature() {
		return isWdmNature;
	}
	
	public void setWdmNature(boolean isWdmNature) {
		this.isWdmNature = isWdmNature;
	}
	
	public boolean isPdhSdhNature() {
		return isPdhSdhNature;
	}
	
	public void setPdhSdhNature(boolean isPdhSdhNature) {
		this.isPdhSdhNature = isPdhSdhNature;
	}
	
	public boolean isEthernetNature() {
		return isEthernetNature;
	}
	
	public void setEthernetNature(boolean isEthernetNature) {
		this.isEthernetNature = isEthernetNature;
	}
	
	public boolean isEnd2EndSingleService() {
		return isEnd2EndSingleService;
	}
	
	public void setEnd2EndSingleService(boolean isEnd2EndSingleService) {
		this.isEnd2EndSingleService = isEnd2EndSingleService;
	}
	
	public String getPieceId() {
		return pieceId;
	}
	
	public void setPieceId(String pieceId) {
		this.pieceId = pieceId;
	}
	
	public UserDemandsTrafficTypes getNodeBTrafficType() {
		return nodeBTrafficType;
	}
	
	public void setNodeBTrafficType(UserDemandsTrafficTypes nodeBTrafficType) {
		this.nodeBTrafficType = nodeBTrafficType;
	}
	
	public boolean isProtectRoute() {
		return isProtectRoute;
	}
	
	public void setProtectRoute(boolean isProtectRoute) {
		this.isProtectRoute = isProtectRoute;
	}
	
	public Map<String, TransmissionLink> getFakeTrLinks() {
		return fakeTrLinks;
	}
	
	public void setFakeTrLinks(Map<String, TransmissionLink> fackingTrLinks) {
		this.fakeTrLinks = fackingTrLinks;
	}

	public List<NetStatus> getNepStatus() {
	    return siteStatus;
    }

	public void setNepStatus(List<NetStatus> siteStatus) {
	    this.siteStatus = siteStatus;
    }

	public Set<String> getIntrusLinks() {
    	return intrusLinks;
    }

	public void setIntrusLinks(Set<String> intrusLinks) {
    	this.intrusLinks = intrusLinks;
    }

	public Set<String> getIntrusServices() {
    	return intrusServices;
    }

	public void setIntrusServices(Set<String> intrusServices) {
    	this.intrusServices = intrusServices;
    }

	public boolean isEnableE1Cable() {
	    return isEnableE1Cable;
    }

	public void setEnableE1Cable(boolean isEnableE1Cable) {
	    this.isEnableE1Cable = isEnableE1Cable;
    }

	public boolean isEnableStmAndEth() {
	    return isEnableStmAndEth;
    }

	public void setEnableStmAndEth(boolean isEnableStmAndEth) {
	    this.isEnableStmAndEth = isEnableStmAndEth;
    }

	public TunnelType getTunnelType() {
	    return tunnelType;
    }

	public void setTunnelType(TunnelType tunnelType) {
	    this.tunnelType = tunnelType;
    }
	
	public List<TunnelType> getIncludedTunnelTypes() {
	    return includedTunnelTypes;
    }

	public void setIncludedTunnelTypes(List<TunnelType> includedTunnelTypes) {
	    this.includedTunnelTypes = includedTunnelTypes;
    }

	public TransmissionMode getTransmissionMode() {
	    return transmissionMode;
    }

	public void setTransmissionMode(TransmissionMode transmissionMode) {
	    this.transmissionMode = transmissionMode;
    }

	public boolean isMainProtectionValidation() {
	    return mainProtectionValidation;
    }

	public void setMainProtectionValidation(boolean mainProtectionValidation) {
	    this.mainProtectionValidation = mainProtectionValidation;
    }

	public boolean isHomogeneousTechnology() {
	    return ishomogeneousTechnology;
    }

	public void setIsHomogeneousTechnology(boolean homogenousTechnology) {
	    this.ishomogeneousTechnology = homogenousTechnology;
    }

	public TransmissionTechnology getHomogeneousTechnology() {
		return homogeneousTechnology;
	}

	public void setHomogeneousTechnology(TransmissionTechnology homogeneousTechnology) {
		this.homogeneousTechnology = homogeneousTechnology;
	}

	public boolean isCheckTunnelNode() {
	    return checkTunnelNode;
    }

	public void setCheckTunnelNode(boolean checkTunnelNode) {
	    this.checkTunnelNode = checkTunnelNode;
    }

	public List<PossibleNodeType> getAcceptedNodeTypes() {
	    return acceptedNodeTypes;
    }

	public void setAcceptedNodeTypes(List<PossibleNodeType> ignoredNodeTypes) {
	    this.acceptedNodeTypes = ignoredNodeTypes;
    }

	public boolean isOrSites() {
	    return orSites;
    }

	public void setOrSites(boolean orSites) {
	    this.orSites = orSites;
    }

	public boolean isFilterUsedServices() {
	    return filterUsedServices;
    }

	public void setFilterUsedServices(boolean filterUsedServices) {
	    this.filterUsedServices = filterUsedServices;
    }

	public boolean isConsiderTunnel() {
	    return considerTunnel;
    }

	public void setConsiderTunnel(boolean considerTunnel) {
	    this.considerTunnel = considerTunnel;
    }

	public boolean isConsiderLogicalServices() {
	    return considerLogicalServices;
    }

	public void setConsiderLogicalServices(boolean considerService) {
	    this.considerLogicalServices = considerService;
    }

	public boolean isEmptyServiceHop() {
	    return emptyServiceHop;
    }

	public void setEmptyServiceHop(boolean emptyServiceHop) {
	    this.emptyServiceHop = emptyServiceHop;
    }

	public boolean isEnableTransmissionlink() {
	    return isEnableTransmissionlink;
    }

	public void setEnableTransmissionlink(boolean isEnableTransmissionlink) {
	    this.isEnableTransmissionlink = isEnableTransmissionlink;
    }

	public boolean isConsiderCopperCable() {
		return considerCopperCable;
	}

	public void setConsiderCopperCable(boolean isCopperCable) {
		this.considerCopperCable = isCopperCable;
	}

	public boolean isConsiderFOCable() {
		return considerFOCable;
	}

	public void setConsiderFOCable(boolean isFOCable) {
		this.considerFOCable = isFOCable;
	}

	public boolean isUseTransmissionLink() {
		return useTransmissionLink;
	}

	public void setUseTransmissionLink(boolean useTransmissionLink) {
		this.useTransmissionLink = useTransmissionLink;
	}
}
