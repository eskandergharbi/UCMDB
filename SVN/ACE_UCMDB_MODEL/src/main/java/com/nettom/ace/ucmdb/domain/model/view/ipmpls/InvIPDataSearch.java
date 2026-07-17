package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import java.time.LocalDateTime;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;

public class InvIPDataSearch{
	
	private String ipAddress;
	private String mask;
	private String typeCategory;
	private IPStatus ipStatus;
	
    private String gateway;
    private String dumpsDescription;
    private String objectId;
    private String name;
	private String interfaceName;
	private String resultSubInterfaceIndex;
	private String vpnName;
	private Integer vlanId;
	private String description;
	private String range;
	private String requester;
	private String assignedBy;
	private String zoneName;
	private PossibleNodeType nodeType;
	private LocalDateTime ipDate;
	private String siteName;
	
    public InvIPDataSearch(String ipAddress, String mask, IPStatus ipStatus) {
    	String tmask;
    	try {
			Integer.parseInt(mask);
			tmask = IPSubnetUtils.getInterfaceSubnetByDigit(mask);
			mask = tmask;
		} catch (NumberFormatException e) {
		}

        this.ipAddress = ipAddress;
        this.mask = mask;
        this.ipStatus = ipStatus;
    }
    
	public InvIPDataSearch(String ipAddress, String mask, IPStatus ipStatus, String gateway,String dumpsDescription, String objectId,
			String name, PossibleNodeType nodeType, String typeCategory, String interfaceName,String interfaceIndex, String vrf, Integer svlan,
			String ipamdesc, String requester, String assignedBy, String zone, LocalDateTime date, String site) {
		
		String tmask;
		try {
			Integer.parseInt(mask);
			tmask = IPSubnetUtils.getInterfaceSubnetByDigit(mask);
			mask = tmask;
		} catch (NumberFormatException e) {
		}

		this.ipAddress = ipAddress;
		this.mask = mask;
		this.gateway = gateway;
		this.dumpsDescription=dumpsDescription;
		this.ipStatus = ipStatus;
		this.typeCategory = typeCategory;
		this.objectId = objectId;
		this.name = name;
		this.nodeType = nodeType;
		this.interfaceName = interfaceName;
		this.resultSubInterfaceIndex = interfaceIndex;
		this.vpnName = vrf;
		this.vlanId = svlan;
		this.description = ipamdesc;
		this.requester = requester;
		this.assignedBy = assignedBy;
		this.zoneName = zone;
		this.ipDate = date;
		this.siteName = site;
	}

    
    
	
	public InvIPDataSearch(){
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}


	@Enumerated(EnumType.STRING)
	public IPStatus getIpStatus() {
		return ipStatus;
	}

	public void setIpStatus(IPStatus ipStatus) {
		this.ipStatus = ipStatus;
	}
	
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}
	
	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}
	
	public String getDumpsDescription() {
		return dumpsDescription;
	}

	public void setDumpsDescription(String dumpsDescription) {
		this.dumpsDescription = dumpsDescription;
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	public String getResultSubInterfaceIndex() {
		return resultSubInterfaceIndex;
	}

	public void setResultSubInterfaceIndex(String resultSubInterfaceIndex) {
		this.resultSubInterfaceIndex = resultSubInterfaceIndex;
	}
	
	public String getVpnName() {
		return vpnName;
	}

	public void setVpnName(String vpnName) {
		this.vpnName = vpnName;
	}
	
	public Integer getSVlan() {
		return vlanId;
	}

	public void setSVlan(Integer vlanId) {
		this.vlanId = vlanId;
	}

	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getRange() {
		return range;
	}

	public void setRange(String range) {
		this.range = range;
	}
	
//	@Column(name = "DUMPSDESCRIPTION")
//	public String getDumpsDescription() {
//		return dumpsDescription;
//	}
//
//	public void setDumpsDescription(String dumpsDescription) {
//		this.dumpsDescription = dumpsDescription;
//	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public LocalDateTime getIpDate() {
		return ipDate;
	}

	public void setIpDate(LocalDateTime ipDate) {
		this.ipDate = ipDate;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
}
