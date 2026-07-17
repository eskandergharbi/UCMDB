package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType;

@Entity
@Table(name = "SUBINTERFACE")
public class SubInterface extends Followed implements Comparable<SubInterface> {

	private static final long serialVersionUID = 1L;

	public static Integer INDEXMAX = 99999999;

	public enum SubInterfaceRole {
		SubInterface, SecondaryIp
	};

	private String vlanId;
	private String ipdata;
	private String ipDataV6;
	private String linkLocalAddress;
	private Integer index;
	private String nodeInterfaceId;
	private String name;
	private String routeMap;
	private String description;
	private String timeSlot;
	private String logicalInterfaceId;
	private Float actualDemandsMbps;

	// MPLS attribtues
	private Boolean enableMplsConfiguration;
	private Boolean enableMplsLdp;
	private Integer delay;
	private Integer enableMtu;
	private Boolean mplsTsvpTe;
	private AuthenticationType authentication;
	private String authenticationKey;
	private String keychainName;
	private Boolean enableHello;
	private Boolean enableMplsTe;
	protected String mplsL2vcIp;
	protected Integer mplsl2vcId;

	private String realPortName;

	private SubInterfaceRole subInterfaceRole;
	private String physicalAddress;
	private String cVlanId;
	private String encapsulationType;

	protected AdminStatus adminStatus = AdminStatus.NOSHUTDOWN;
	protected InterfaceState nodeState = InterfaceState.UP;

	public SubInterface() {
	}

	@Id
	@Column(name = "subinterfaceid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "vlanid")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanid) {
		this.vlanId = vlanid;
	}

	@Column(name = "ipdataid")
	public String getIpdata() {
		return ipdata;
	}

	public void setIpdata(String ipdata) {
		this.ipdata = ipdata;
	}

	@Column(name = "IPDATAV6ID")
	public String getIpDataV6() {
		return ipDataV6;
	}

	public void setIpDataV6(String ipDataV6) {
		this.ipDataV6 = ipDataV6;
	}

	@Column(name = "subinterfaceindex")
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	@Column(name = "nodeinterfaceid")
	public String getNodeInterfaceId() {
		return nodeInterfaceId;
	}

	public void setNodeInterfaceId(String nodeInterfaceId) {
		this.nodeInterfaceId = nodeInterfaceId;
	}

	@Override
	public String toString() {
		if (realPortName != null && !realPortName.isEmpty())
			return realPortName;
		else
			return name;
	}

	public String getName() {
		if (realPortName != null && !realPortName.isEmpty())
			return realPortName;
		else
			return name;
	}

	@Column(name = "name")
	public void setName(String name) {
		this.name = name;
	}

	public void setSubInterfaceName(String parentInterfaceName) {
		if (index == null)
			return;
		if (isSecondaryIp())
			this.name = "IP Secondary " + parentInterfaceName;
		else
			this.name = parentInterfaceName + "." + index;
	}

	@Column(name = "routemapid")
	public String getRouteMap() {
		return routeMap;
	}

	public void setRouteMap(String routeMap) {
		this.routeMap = routeMap;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "timeslot")
	public String getTimeSlot() {
		return timeSlot;
	}

	public void setTimeSlot(String timeSlot) {
		this.timeSlot = timeSlot;
	}

	@Column(name = "logicalInterfaceId")
	public String getLogicalInterfaceId() {
		return logicalInterfaceId;
	}

	public void setLogicalInterfaceId(String logicalInterfaceId) {
		this.logicalInterfaceId = logicalInterfaceId;
	}

	@Column(name = "ActualDemandsMbps")
	public Float getActualDemandsMbps() {
		return actualDemandsMbps;
	}

	public void setActualDemandsMbps(Float actualDemandsMbps) {
		this.actualDemandsMbps = actualDemandsMbps;
	}

	@Column
	public Boolean getEnableMplsConfiguration() {
		return enableMplsConfiguration;
	}

	public void setEnableMplsConfiguration(Boolean enableMplsConfiguration) {
		this.enableMplsConfiguration = enableMplsConfiguration;
	}

	@Column
	public Boolean getEnableMplsLdp() {
		return enableMplsLdp;
	}

	public void setEnableMplsLdp(Boolean enableMplsLdp) {
		this.enableMplsLdp = enableMplsLdp;
	}

	@Column
	public Integer getDelay() {
		return delay;
	}

	public void setDelay(Integer delay) {
		this.delay = delay;
	}

	@Column
	public Integer getEnableMtu() {
		return enableMtu;
	}

	public void setEnableMtu(Integer enableMtu) {
		this.enableMtu = enableMtu;
	}

	@Column
	public Boolean getMplsTsvpTe() {
		return mplsTsvpTe;
	}

	public void setMplsTsvpTe(Boolean mplsTsvpTe) {
		this.mplsTsvpTe = mplsTsvpTe;
	}

	@Column
	public AuthenticationType getAuthentication() {
		return authentication;
	}

	public void setAuthentication(AuthenticationType authentication) {
		this.authentication = authentication;
	}

	@Column
	public String getAuthenticationKey() {
		return authenticationKey;
	}

	public void setAuthenticationKey(String authenticationKey) {
		this.authenticationKey = authenticationKey;
	}

	@Column
	public String getKeychainName() {
		return keychainName;
	}

	public void setKeychainName(String keychainName) {
		this.keychainName = keychainName;
	}

	@Column
	public Boolean getEnableHello() {
		return enableHello;
	}

	public void setEnableHello(Boolean enableHello) {
		this.enableHello = enableHello;
	}

	@Column
	public Boolean getEnableMplsTe() {
		return enableMplsTe;
	}

	public void setEnableMplsTe(Boolean enableMplsTe) {
		this.enableMplsTe = enableMplsTe;
	}

	public void removeMplsConfiguration() {
		setEnableMplsConfiguration(false);
		setEnableHello(false);
		setEnableMplsLdp(false);
		setDelay(null);
		setEnableMtu(null);
		setMplsTsvpTe(false);
		setAuthentication(null);
		setAuthenticationKey(null);
		setKeychainName(null);
		setEnableMplsTe(false);
	}

	@Column(name = "RealPortName")
	public String getRealPortName() {
		return realPortName;
	}

	public void setRealPortName(String realPortName) {
		this.realPortName = realPortName;
	}

	@Override
	public int compareTo(SubInterface o) {
		return (this.index).compareTo(o.index);
	}

	@Column(name = "MplsL2vcIp")
	public String getMplsL2vcIp() {
		return mplsL2vcIp;
	}

	public void setMplsL2vcIp(String mplsL2vcIp) {
		this.mplsL2vcIp = mplsL2vcIp;
	}

	@Column(name = "Mplsl2vcId")
	public Integer getMplsl2vcId() {
		return mplsl2vcId;
	}

	public void setMplsl2vcId(Integer mplsl2vcId) {
		this.mplsl2vcId = mplsl2vcId;
	}

	@Column(name = "SubInterfaceRole")
	public SubInterfaceRole getSubInterfaceRole() {
		return subInterfaceRole;
	}

	public void setSubInterfaceRole(SubInterfaceRole subInterfaceRole) {
		this.subInterfaceRole = subInterfaceRole;
	}

	@Transient
	@XmlTransient
	public boolean isSecondaryIp() {
		return subInterfaceRole == SubInterfaceRole.SecondaryIp || index > INDEXMAX;
	}

	@Column(name = "physicaladdress")
	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	@Lob
	@Column(name = "CVlanid")
	public String getCVlanId() {
		return cVlanId;
	}

	public void setCVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}

	@Column(name = "LINK_LOCAL_ADDRESS")
	public String getLinkLocalAddress() {
		return linkLocalAddress;
	}

	public void setLinkLocalAddress(String linkLocalAddress) {
		this.linkLocalAddress = linkLocalAddress;

	}

	@Column(name = "ENCAPSULATION_TYPE")
	public String getEncapsulationType() {
		return encapsulationType;
	}

	public void setEncapsulationType(String encapsulationType) {
		this.encapsulationType = encapsulationType;
	}

	public AdminStatus getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}

	@Column(name = "nodestate")
	public InterfaceState getNodeState() {
		return nodeState;
	}

	public void setNodeState(UserTypes.InterfaceState nodeState) {
		this.nodeState = nodeState;
	}
}
