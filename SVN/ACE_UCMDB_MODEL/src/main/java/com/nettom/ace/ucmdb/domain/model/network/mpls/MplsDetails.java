package com.nettom.ace.ucmdb.domain.model.network.mpls;

import java.time.LocalDateTime;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightCustomerExtended;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.MplsWoObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaCategory;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;

/**
 * 
 * @author nsamman
 *
 */
@Entity(name = "MPLS_DETAILS")
public class MplsDetails extends MplsWoObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6679510666226747271L;

	private String customer;
	private String subscriber;

	// ##############################################
	// GLOBAL DETAILS
	// ##############################################
	private String ceId;
	private String ceNeName;
	private PossibleNodeType ceNeType;
	private String serviceAccount;
	private String serviceDeliveryWoNo;
	private ConnectivityType connectivityType;
	private SlaCategory typeOfMaintenance;
	private String cePhysicalLocation;
	private TopologyType topologyType;
	private String subContractorConnectivityType;
	// ##############################################
	// CE DETAILS
	// ##############################################
	private String ceLoopBackIp;
	private String ceWanIp1;
	private String ceWanIp2;
	private String ceLanIp;
	private Double ceInterfaceSpeed;
	private SpeedUnit ceInterfaceSpeedUnit;
	private String ceEnable;
	// ##############################################
	// ACCESS TERMINATED
	// ##############################################
	private AccessDeviceType accessDeviceType;
	private PossibleNodeType accessNodeType;
	private String accessDeviceId;
	private String accessDeviceName;
	private String accessPortType;
	private String accessPortNo;
	private String accessTerminated;
	private String manageIp;
	// ##############################################
	// PE DETAILS
	// ##############################################
	private String peTerminatedDeviceId;
	private String peDeviceName;
	private PossibleNodeType peDeviceType;
	private String interfaceName;
	private NeInterfaceType peInterfaceKind;
	private String peInterfaceDesc;
	private Integer peInterfaceIndex;
	private String peInterfaceParentName;
	private String peIpAddress;
	private String vrfName;
	private String rdIdVpn;
	private String vlanId;
	private RoutingProtocolType routingProtocoltype;
	// ##############################################
	// Reference Configuration
	// ##############################################
	// Maintenance Contact Details
	private String outSourced;
	private String contactEmail;
	private String contactPerson;
	private String contactNo;
	private LocalDateTime atpDate;
	// ##############################################
	// I&R Details
	private String teamLeaderNameNo;
	private String technicianNameNo;
	private String managerNameNo;
	// ##############################################
	private String ceConfiguration;
	private String peConfiguration;
	private String notes;
	private String hqFlag;

	private String versionId;

	/**
	 * Default Constructor
	 */
	public MplsDetails() {

	}

	/**
	 * Minimal Constructor
	 * 
	 * @param id
	 */

	public MplsDetails(String subscriber, String accessDeviceName, String versionId) {
		this.subscriber = subscriber;
		this.accessDeviceName = accessDeviceName;
		this.versionId = versionId;

	}

	public MplsDetails(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate) {
		this.id = id;
		this.insertBy = insertBy;
		this.insertdate = insertdate;
		this.changedby = changedby;
		this.changedate = changedate;
	}

	public MplsDetails(String subscriber, PossibleNodeType accessNodeType, String accessDeviceId,
			String accessDeviceName, String accessPortType, String accessPortNo) {
		super();
		this.subscriber = subscriber;
		this.accessNodeType = accessNodeType;
		this.accessDeviceId = accessDeviceId;
		this.accessDeviceName = accessDeviceName;
		this.accessPortType = accessPortType;
		this.accessPortNo = accessPortNo;
	}

	public MplsDetails(String customer, String ceId, String ceNeName, PossibleNodeType ceNeType, String serviceAccount,
			String serviceDeliveryWoNo, ConnectivityType connectivityType, SlaCategory typeOfMaintenance,
			String cePhysicalLocation, TopologyType topologyType, String subContractorConnectivityType,
			String ceLoopBackIp, String ceWanIp1, String ceWanIp2, String ceLanIp, Double ceInterfaceSpeed,
			SpeedUnit ceInterfaceSpeedUnit, String ceEnable, AccessDeviceType accessDeviceType,
			PossibleNodeType accessNodeType, String accessDeviceId, String accessDeviceName, String accessPortType,
			String accessPortNo, String manageIp, String peTerminatedDeviceId, String peDeviceName,
			PossibleNodeType peDeviceType, String interfaceName, NeInterfaceType peInterfaceKind,
			String peInterfaceDesc, Integer peInterfaceIndex, String peInterfaceParentName, String peIpAddress,
			String vrfName, String rdIdVpn, String vlanId, RoutingProtocolType routingProtocoltype,
			String ceConfiguration, String peConfiguration, String notes, String versionId, String netStatus,
			String outSourced, String contactEmail, String contactPerson, String contactNo, LocalDateTime atpDate,
			String teamLeaderNameNo, String technicianNameNo, String managerNameNo) {
		super();
		this.customer = customer;
		this.ceId = ceId;
		this.ceNeName = ceNeName;
		this.ceNeType = ceNeType;
		this.serviceAccount = serviceAccount;
		this.serviceDeliveryWoNo = serviceDeliveryWoNo;
		this.connectivityType = connectivityType;
		this.typeOfMaintenance = typeOfMaintenance;
		this.cePhysicalLocation = cePhysicalLocation;
		this.topologyType = topologyType;
		this.subContractorConnectivityType = subContractorConnectivityType;
		this.ceLoopBackIp = ceLoopBackIp;
		this.ceWanIp1 = ceWanIp1;
		this.ceWanIp2 = ceWanIp2;
		this.ceLanIp = ceLanIp;
		this.ceInterfaceSpeed = ceInterfaceSpeed;
		this.ceInterfaceSpeedUnit = ceInterfaceSpeedUnit;
		this.ceEnable = ceEnable;
		this.accessDeviceType = accessDeviceType;
		this.accessNodeType = accessNodeType;
		this.accessDeviceId = accessDeviceId;
		this.accessDeviceName = accessDeviceName;
		this.accessPortType = accessPortType;
		this.accessPortNo = accessPortNo;
		this.manageIp = manageIp;
		this.peTerminatedDeviceId = peTerminatedDeviceId;
		this.peDeviceName = peDeviceName;
		this.peDeviceType = peDeviceType;
		this.interfaceName = interfaceName;
		this.peInterfaceKind = peInterfaceKind;
		this.peInterfaceDesc = peInterfaceDesc;
		this.peInterfaceIndex = peInterfaceIndex;
		this.peInterfaceParentName = peInterfaceParentName;
		this.peIpAddress = peIpAddress;
		this.vrfName = vrfName;
		this.rdIdVpn = rdIdVpn;
		this.vlanId = vlanId;
		this.routingProtocoltype = routingProtocoltype;
		this.ceConfiguration = ceConfiguration;
		this.peConfiguration = peConfiguration;
		this.notes = notes;
		this.versionId = versionId;
		this.netStatus = netStatus;
		this.outSourced = outSourced;
		this.contactEmail = contactEmail;
		this.contactPerson = contactPerson;
		this.contactNo = contactNo;
		this.atpDate = atpDate;
		this.teamLeaderNameNo = teamLeaderNameNo;
		this.technicianNameNo = technicianNameNo;
		this.managerNameNo = managerNameNo;
	}

	public MplsDetails(String customer, String subscriber, String ceId, String ceNeName, PossibleNodeType ceNeType,
			String serviceAccount, String serviceDeliveryWoNo, ConnectivityType connectivityType,
			SlaCategory typeOfMaintenance, String cePhysicalLocation, TopologyType topologyType,
			String subContractorConnectivityType, String ceLoopBackIp, String ceWanIp1, String ceWanIp2, String ceLanIp,
			Double ceInterfaceSpeed, SpeedUnit ceInterfaceSpeedUnit, String ceEnable, AccessDeviceType accessDeviceType,
			PossibleNodeType accessNodeType, String accessDeviceId, String accessDeviceName, String accessPortType,
			String accessPortNo, String manageIp, String peTerminatedDeviceId, String peDeviceName,
			PossibleNodeType peDeviceType, String interfaceName, NeInterfaceType peInterfaceKind,
			String peInterfaceDesc, Integer peInterfaceIndex, String peInterfaceParentName, String peIpAddress,
			String vrfName, String rdIdVpn, String vlanId, RoutingProtocolType routingProtocoltype,
			String ceConfiguration, String peConfiguration, String notes, String versionId, String netStatus,
			String outSourced, String contactEmail, String contactPerson, String contactNo, LocalDateTime atpDate,
			String teamLeaderNameNo, String technicianNameNo, String managerNameNo, String accessTerminated,
			String hqFlag) {
		super();
		this.customer = customer;
		this.subscriber = subscriber;
		this.ceId = ceId;
		this.ceNeName = ceNeName;
		this.ceNeType = ceNeType;
		this.serviceAccount = serviceAccount;
		this.serviceDeliveryWoNo = serviceDeliveryWoNo;
		this.connectivityType = connectivityType;
		this.typeOfMaintenance = typeOfMaintenance;
		this.cePhysicalLocation = cePhysicalLocation;
		this.topologyType = topologyType;
		this.subContractorConnectivityType = subContractorConnectivityType;
		this.ceLoopBackIp = ceLoopBackIp;
		this.ceWanIp1 = ceWanIp1;
		this.ceWanIp2 = ceWanIp2;
		this.ceLanIp = ceLanIp;
		this.ceInterfaceSpeed = ceInterfaceSpeed;
		this.ceInterfaceSpeedUnit = ceInterfaceSpeedUnit;
		this.ceEnable = ceEnable;
		this.accessDeviceType = accessDeviceType;
		this.accessNodeType = accessNodeType;
		this.accessDeviceId = accessDeviceId;
		this.accessDeviceName = accessDeviceName;
		this.accessPortType = accessPortType;
		this.accessPortNo = accessPortNo;
		this.manageIp = manageIp;
		this.peTerminatedDeviceId = peTerminatedDeviceId;
		this.peDeviceName = peDeviceName;
		this.peDeviceType = peDeviceType;
		this.interfaceName = interfaceName;
		this.peInterfaceKind = peInterfaceKind;
		this.peInterfaceDesc = peInterfaceDesc;
		this.peInterfaceIndex = peInterfaceIndex;
		this.peInterfaceParentName = peInterfaceParentName;
		this.peIpAddress = peIpAddress;
		this.vrfName = vrfName;
		this.rdIdVpn = rdIdVpn;
		this.vlanId = vlanId;
		this.routingProtocoltype = routingProtocoltype;
		this.ceConfiguration = ceConfiguration;
		this.peConfiguration = peConfiguration;
		this.notes = notes;
		this.versionId = versionId;
		this.netStatus = netStatus;
		this.outSourced = outSourced;
		this.contactEmail = contactEmail;
		this.contactPerson = contactPerson;
		this.contactNo = contactNo;
		this.atpDate = atpDate;
		this.teamLeaderNameNo = teamLeaderNameNo;
		this.technicianNameNo = technicianNameNo;
		this.managerNameNo = managerNameNo;
		this.accessTerminated = accessTerminated;
		this.hqFlag = hqFlag;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@Column(name = "SUBSCRIBER_ID")
	public String getSubscriber() {
		return subscriber;
	}

	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	@Column(name = "CE_ID")
	public String getCeId() {
		return ceId;
	}

	public void setCeId(String ceId) {
		this.ceId = ceId;
	}

	@Column(name = "CE_NE_NAME")
	public String getCeNeName() {
		return ceNeName;
	}

	public void setCeNeName(String ceNeName) {
		this.ceNeName = ceNeName;
	}

	@Column(name = "SERVICE_ACCOUNT_ID")
	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	@Column(name = "SLA_CATEGORY")
	@Enumerated(EnumType.STRING)
	public SlaCategory getTypeOfMaintenance() {
		return typeOfMaintenance;
	}

	public void setTypeOfMaintenance(SlaCategory typeOfMaintenance) {
		this.typeOfMaintenance = typeOfMaintenance;
	}

	@Column(name = "SERVICE_DELIVERY_NO")
	public String getServiceDeliveryWoNo() {
		return serviceDeliveryWoNo;
	}

	public void setServiceDeliveryWoNo(String serviceDeliveryWoNo) {
		this.serviceDeliveryWoNo = serviceDeliveryWoNo;
	}

	@Column(name = "CONNECTIVITY_TYPE")
	@Enumerated(EnumType.STRING)
	public ConnectivityType getConnectivityType() {
		return connectivityType;
	}

	public void setConnectivityType(ConnectivityType connectivityType) {
		this.connectivityType = connectivityType;
	}

	@Column(name = "CE_PHYSICAL_LOCATION")
	public String getCePhysicalLocation() {
		return cePhysicalLocation;
	}

	public void setCePhysicalLocation(String cePhysicalLocation) {
		this.cePhysicalLocation = cePhysicalLocation;
	}

	@Column(name = "TOPOLOGY_TYPE")
	@Enumerated(EnumType.STRING)
	public TopologyType getTopologyType() {
		return topologyType;
	}

	public void setTopologyType(TopologyType topologyType) {
		this.topologyType = topologyType;
	}

	@Column(name = "SUB_CONT_CONNECT_TYPE")
	public String getSubContractorConnectivityType() {
		return subContractorConnectivityType;
	}

	public void setSubContractorConnectivityType(String subContractorConnectivityType) {
		this.subContractorConnectivityType = subContractorConnectivityType;
	}

	@Column(name = "CE_LOOPBACK_IP")
	public String getCeLoopBackIp() {
		return ceLoopBackIp;
	}

	public void setCeLoopBackIp(String ceLoopBackIp) {
		this.ceLoopBackIp = ceLoopBackIp;
	}

	@Column(name = "CE_WAN_IP_1")
	public String getCeWanIp1() {
		return ceWanIp1;
	}

	public void setCeWanIp1(String ceWanIp1) {
		this.ceWanIp1 = ceWanIp1;
	}

	@Column(name = "CE_WAN_IP_2")
	public String getCeWanIp2() {
		return ceWanIp2;
	}

	public void setCeWanIp2(String ceWanIp2) {
		this.ceWanIp2 = ceWanIp2;
	}

	@Column(name = "CE_LAN_IP")
	public String getCeLanIp() {
		return ceLanIp;
	}

	public void setCeLanIp(String ceLanIp) {
		this.ceLanIp = ceLanIp;
	}

	@Column(name = "CE_INTERFACE_SPEED")
	public Double getCeInterfaceSpeed() {
		return ceInterfaceSpeed;
	}

	public void setCeInterfaceSpeed(Double ceInterfaceSpeed) {
		this.ceInterfaceSpeed = ceInterfaceSpeed;
	}

	@Column(name = "INTERFACE_SPEED_UNIT")
	@Enumerated(EnumType.STRING)
	public SpeedUnit getCeInterfaceSpeedUnit() {
		return ceInterfaceSpeedUnit;
	}

	public void setCeInterfaceSpeedUnit(SpeedUnit ceInterfaceSpeedUnit) {
		this.ceInterfaceSpeedUnit = ceInterfaceSpeedUnit;
	}

	@Column(name = "CE_ENABLE")
	public String getCeEnable() {
		return ceEnable;
	}

	public void setCeEnable(String ceEnable) {
		this.ceEnable = ceEnable;
	}

	@Column(name = "ACCESS_DEVICE_TYPE")
	@Enumerated(EnumType.STRING)
	public AccessDeviceType getAccessDeviceType() {
		return accessDeviceType;
	}

	public void setAccessDeviceType(AccessDeviceType accessDeviceType) {
		this.accessDeviceType = accessDeviceType;
	}

	@Column(name = "ACCESS_DEVICE_ID")
	public String getAccessDeviceId() {
		return accessDeviceId;
	}

	public void setAccessDeviceId(String accessDeviceId) {
		this.accessDeviceId = accessDeviceId;
	}

	@Column(name = "ACCESS_DEVICE_NAME")
	public String getAccessDeviceName() {
		return accessDeviceName;
	}

	public void setAccessDeviceName(String accessDeviceName) {
		this.accessDeviceName = accessDeviceName;
	}

	@Column(name = "ACCESS_PORT_TYPE")
	public String getAccessPortType() {
		return accessPortType;
	}

	public void setAccessPortType(String accessPortType) {
		this.accessPortType = accessPortType;
	}

	@Column(name = "ACCESS_PORT_NO")
	public String getAccessPortNo() {
		return accessPortNo;
	}

	public void setAccessPortNo(String accessPortNo) {
		this.accessPortNo = accessPortNo;
	}

	@Column(name = "ACCESS_TERMINATED")
	public String getAccessTerminated() {
		return accessTerminated;
	}

	public void setAccessTerminated(String accessTerminated) {
		this.accessTerminated = accessTerminated;
	}

	@Column(name = "MANAGE_IP")
	public String getManageIp() {
		return manageIp;
	}

	public void setManageIp(String manageIp) {
		this.manageIp = manageIp;
	}

	@Column(name = "PE_TERMINATED_DEVICE")
	public String getPeTerminatedDeviceId() {
		return peTerminatedDeviceId;
	}

	public void setPeTerminatedDeviceId(String peTerminatedDeviceId) {
		this.peTerminatedDeviceId = peTerminatedDeviceId;
	}

	@Column(name = "PE_DEVICE_NAME")
	public String getPeDeviceName() {
		return peDeviceName;
	}

	public void setPeDeviceName(String peDeviceName) {
		this.peDeviceName = peDeviceName;
	}

	@Column(name = "INTERFACE_NAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@Column(name = "PE_INTERFACE_KIND")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getPeInterfaceKind() {
		return peInterfaceKind;
	}

	public void setPeInterfaceKind(NeInterfaceType peInterfaceKind) {
		this.peInterfaceKind = peInterfaceKind;
	}

	@Column(name = "PE_INTERFACE_DESCRIPTION")
	public String getPeInterfaceDesc() {
		return peInterfaceDesc;
	}

	public void setPeInterfaceDesc(String peInterfaceDesc) {
		this.peInterfaceDesc = peInterfaceDesc;
	}

	@Column(name = "PE_INTERFACE_INDEX")
	public Integer getPeInterfaceIndex() {
		return peInterfaceIndex;
	}

	public void setPeInterfaceIndex(Integer peInterfaceIndex) {
		this.peInterfaceIndex = peInterfaceIndex;
	}

	@Column(name = "PE_INTERFACE_PARENT_NAME")
	public String getPeInterfaceParentName() {
		return peInterfaceParentName;
	}

	public void setPeInterfaceParentName(String peInterfaceParentName) {
		this.peInterfaceParentName = peInterfaceParentName;
	}

	@Column(name = "PE_IP_ADDRESS")
	public String getPeIpAddress() {
		return peIpAddress;
	}

	public void setPeIpAddress(String peIpAddress) {
		this.peIpAddress = peIpAddress;
	}

	@Column(name = "VRF_NAME")
	public String getVrfName() {
		return vrfName;
	}

	public void setVrfName(String vrfName) {
		this.vrfName = vrfName;
	}

	@Column(name = "RD_ID_VPN")
	public String getRdIdVpn() {
		return rdIdVpn;
	}

	public void setRdIdVpn(String rdIdVpn) {
		this.rdIdVpn = rdIdVpn;
	}

	@Column(name = "VLAN_ID")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "ROUTING_PROTOCOL_TYPE")
	public RoutingProtocolType getRoutingProtocoltype() {
		return routingProtocoltype;
	}

	public void setRoutingProtocoltype(RoutingProtocolType routingProtocoltype) {
		this.routingProtocoltype = routingProtocoltype;
	}

	@Column(name = "OUTSOURCED")
	public String getOutSourced() {
		return outSourced;
	}

	public void setOutSourced(String outSourced) {
		this.outSourced = outSourced;
	}

	@Column(name = "CONTACT_EMAIL")
	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	@Column(name = "CONTACT_PERSON")
	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	@Column(name = "CONTACT_NO")
	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	@Column(name = "ATP_DATE")
	public LocalDateTime getAtpDate() {
		return atpDate;
	}

	public void setAtpDate(LocalDateTime atpDate) {
		this.atpDate = atpDate;
	}

	@Column(name = "TEAM_LEADER_NAME_NO")
	public String getTeamLeaderNameNo() {
		return teamLeaderNameNo;
	}

	public void setTeamLeaderNameNo(String teamLeaderNameNo) {
		this.teamLeaderNameNo = teamLeaderNameNo;
	}

	@Column(name = "TECHNICIAN_NAME_NO")
	public String getTechnicianNameNo() {
		return technicianNameNo;
	}

	public void setTechnicianNameNo(String technicianNameNo) {
		this.technicianNameNo = technicianNameNo;
	}

	@Column(name = "MANAGER_NAME_NO")
	public String getManagerNameNo() {
		return managerNameNo;
	}

	public void setManagerNameNo(String managerNameNo) {
		this.managerNameNo = managerNameNo;
	}

	@Column(name = "CE_CONFIGURATION")
	public String getCeConfiguration() {
		return ceConfiguration;
	}

	public void setCeConfiguration(String ceConfiguration) {
		this.ceConfiguration = ceConfiguration;
	}

	@Column(name = "PE_CONFIGURATION")
	public String getPeConfiguration() {
		return peConfiguration;
	}

	public void setPeConfiguration(String peConfiguration) {
		this.peConfiguration = peConfiguration;
	}

	@Column(name = "NOTES")
	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "CE_NE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getCeNeType() {
		return ceNeType;
	}

	public void setCeNeType(PossibleNodeType ceNeType) {
		this.ceNeType = ceNeType;
	}

	@Column(name = "ACCESS_NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getAccessNodeType() {
		return accessNodeType;
	}

	public void setAccessNodeType(PossibleNodeType accessNodeType) {
		this.accessNodeType = accessNodeType;
	}

	@Column(name = "PE_DEVICE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getPeDeviceType() {
		return peDeviceType;
	}

	public void setPeDeviceType(PossibleNodeType peDeviceType) {
		this.peDeviceType = peDeviceType;
	}

	@Column(name = "HQ_FLAG")
	public String getHqFlag() {
		return hqFlag;
	}

	public void setHqFlag(String hqFlag) {
		this.hqFlag = hqFlag;
	}
	@Transient
	public TransferredMplsDetails convertToTransferredObject(LightCustomerExtended customer, LightSubscriber subscriber, CustomNeDetailsMPLS ceNe, Map<String,Map<String,String>> additionalInfo,CustomNeDetailsMPLS peNe, CustomNeDetailsMPLS accessDevice, LightServiceAccount serviceAccount,LightAbstractInterface accessLightInterface, LightAbstractInterface peLightInterface) {
		
		TransferredMplsDetails result = new TransferredMplsDetails(id,insertBy,insertdate,changedby,changedate);
		
		result.setVersionId(getVersionId());
		//result.setStatus(getNetStatus());
		result.setServiceDeliveryWoNo(getServiceDeliveryWoNo());
		result.setWoStatusDescription(getWoStatusDescription());
		
		result.setCustomer(customer);
		result.setSubscriber(subscriber);
		result.setServiceAccount(serviceAccount);
		result.setRequestId(getRequestId());
		result.setSubmitter(getSubmitter());

		result.setCeRouter(ceNe);
		if(peNe !=null)
			result.setPeDevice(peNe);
		if(accessDevice !=null)
			result.setAccessDevice(accessDevice);
		
		result.setTypeOfMaintenance(getTypeOfMaintenance());
		result.setConnectivityType(getConnectivityType());
		result.setCePhysicalLocation(getCePhysicalLocation());
		result.setTopologyType(getTopologyType());
		result.setSubContractorConnectivityType(getSubContractorConnectivityType());

		if(result.getCeRouter() != null)
		{
		
		result.getCeRouter().setCeLoopBackIp(getCeLoopBackIp());
		result.getCeRouter().setCeWanIp1(getCeWanIp1());
		result.getCeRouter().setCeWanIp2(getCeWanIp2());
		result.getCeRouter().setCeLanIp(getCeLanIp());
		result.getCeRouter().setCeInterfaceSpeed(getCeInterfaceSpeed());
		result.getCeRouter().setCeInterfaceSpeedUnit(getCeInterfaceSpeedUnit());
		result.getCeRouter().setEnable(getCeEnable());
		
		}
		
		if(result.getCeRouter() != null && additionalInfo!=null && !additionalInfo.isEmpty()){
			
			result.getCeRouter().setSiteMainContactName(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NAME).get(result.getCeRouter().getSiteId()));
			result.getCeRouter().setSiteMainContactNo(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NO).get(result.getCeRouter().getSiteId()));
			result.getCeRouter().setSiteAuxiliaryCont1Name(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NAME).get(result.getCeRouter().getSiteId()));
			result.getCeRouter().setSiteAuxiliaryCont1No(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NO).get(result.getCeRouter().getSiteId()));
			result.getCeRouter().setSiteAuxiliaryCont2Name(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NAME).get(result.getCeRouter().getSiteId()));
			result.getCeRouter().setSiteAuxiliaryCont2No(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NO).get(result.getCeRouter().getSiteId()));
			result.getCeRouter().setSiteContactEmail(additionalInfo.get(CustomizableAttributesConstants.NE_SITE_CONTACT_EMAIL).get(result.getCeRouter().getSiteId()));
		
		}

		if(result.getAccessDevice()!=null){
			result.getAccessDevice().setAccessDeviceType(getAccessDeviceType());		
			result.getAccessDevice().setManageIp(getManageIp());
			if( accessLightInterface!=null){
				result.getAccessDevice().setLightInterface(accessLightInterface);
				result.getAccessDevice().getLightInterface().setInterfaceType(getAccessPortType());
				result.getAccessDevice().getLightInterface().setCaption(getAccessPortNo());
			}

		}

		if(result.getPeDevice()!=null){
			result.getPeDevice().setPeIpAddress(getPeIpAddress());
			result.getPeDevice().setVlanId(getVlanId());
			result.getPeDevice().setRoutingProtocoltype(getRoutingProtocoltype());
			if(peLightInterface!=null){
				peLightInterface.setVrfName(getVrfName());
				peLightInterface.setRdIdVpn(getRdIdVpn());
				result.getPeDevice().setLightInterface(peLightInterface);				
			}
		}
		
		result.setCeConfiguration(getCeConfiguration());
		result.setPeConfiguration(getPeConfiguration());
		result.setNotes(getNotes());
		result.setOutSourced(getOutSourced());
		result.setContactEmail(getContactEmail());
		result.setContactPerson(getContactPerson());
		result.setContactNo(getContactNo());
		result.setAtpDate(getAtpDate());
		result.setTeamLeaderNameNo(getTeamLeaderNameNo());
		result.setTechnicianNameNo(getTechnicianNameNo());
		result.setManagerNameNo(getManagerNameNo());
		
		result.setHqFlag(getHqFlag());
		result.setAccessTerminated(getAccessTerminated());
		
		return result;
	}
}
