package com.nettom.ace.ucmdb.domain.model.dto.ipprotocol;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class HsrpRecordDto {

	public enum HsrpType {
		HSRP, VRRP, LACP;
	}

	private String objectId;
	private Integer index;
	private String interfaceName;
	private Integer hsrpGroup;
	private Integer hsrpPriority;
	private String hsrpId;
	private boolean hasDefaultGroup;
	private boolean hasDefaultPriority;
	private HsrpType hsrpType = HsrpType.VRRP;
	private String track;
	private Integer reduction;
	private String authentication;
	private Long vlanId;
	private String ipAddress;
	private String mask;
	private String gateway;
	private String netStatus;
	private PossibleNodeType nodeType;

	public HsrpRecordDto(String objectId, String interfaceName, Integer index, String ipAddress, String mask, String gateway, Integer hsrpGroup,
			Integer hsrpPriority, Long vlanId, String netStatus, HsrpType hsrpType, String track, Integer reduction,
			String authentication) {
		super();
		this.objectId = objectId;
		this.interfaceName = interfaceName;
		this.index = index;
		this.ipAddress = ipAddress;
		this.mask = mask;
		this.gateway = gateway;
		this.hsrpGroup = hsrpGroup;
		this.hsrpPriority = hsrpPriority;
		this.vlanId = vlanId;
		this.netStatus = netStatus;
		this.hsrpType = hsrpType;
		this.track = track;
		this.reduction = reduction;
		this.authentication = authentication;
	}
	
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Integer getHsrpGroup() {
		return hsrpGroup;
	}

	public void setHsrpGroup(Integer hsrpGroup) {
		this.hsrpGroup = hsrpGroup;
	}

	public Integer getHsrpPriority() {
		return hsrpPriority;
	}

	public void setHsrpPriority(Integer hsrpPriority) {
		this.hsrpPriority = hsrpPriority;
	}

	public String getHsrpId() {
		return hsrpId;
	}

	public void setHsrpId(String hsrpId) {
		this.hsrpId = hsrpId;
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

	public Long getVlanId() {
		return vlanId;
	}

	public void setVlanId(Long vlanId) {
		this.vlanId = vlanId;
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

	public String getGateway() {
		return gateway;
	}

	public void setGateway(String gateway) {
		this.gateway = gateway;
	}

	public String getNetStatus() {
		return netStatus;
	}

	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

//public void computeImportableId() {
//	String generatedId="";
//	if(hsrpId!=null){
//		generatedId+=hsrpId+"_";
//	}
//	if(authentication!=null){
//		generatedId+=authentication+"_";
//	}
//	if(hsrpGroup!=null){
//		generatedId+=hsrpGroup+"_";
//	}
//	if(hsrpPriority!=null){
//		generatedId+=hsrpPriority+"_";
//	}
//	if(indexOnSlot!=null){
//		generatedId+=indexOnSlot+"_";
//	}
//	if(logicalInterfacename!=null){
//		generatedId+=logicalInterfacename+"_";
//	}
//	if(nodeId!=null){
//		generatedId+=nodeId+"_";
//	}
//	if(portIndex!=null){
//		generatedId+=portIndex+"_";
//	}
//	setId(generatedId);
}
