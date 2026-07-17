package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;

@Entity
@Table(name = "NODEINTERFACE")

public abstract class AbstractInterface extends OspConnectionElement implements IElementWithAdditionalInfo {
	
	private static final long serialVersionUID = 1L;
	
	protected String interfaceName;
	protected String ipData;
	protected String ipDataV6;
	protected String linkLocalAddress;
	protected InterfaceState nodeState = InterfaceState.UP;
	protected String description;
	protected String routeMap;
	protected Boolean hasSubInterface;
	protected Collection<SubInterface> subInterfaces = new HashSet<SubInterface>();
	protected String vlanId;
	protected String cVlanId;
	protected String vlanSetTrunk;
	protected PossibleIsisLevel possibleLevel;
	protected Float actualDemandsMbps;
	protected String  realPortName;
	
	// MPLS attribtues
	protected Boolean enableMplsConfiguration;
	protected Boolean enableMplsLdp;
	protected Integer delay;
	protected Integer enableMtu;
	protected Boolean mplsTsvpTe;
	protected AuthenticationType authentication;
	protected String authenticationKey;
	protected String keychainName;
	protected Boolean enableHello;
	protected Boolean enableMplsTe;
	protected String mplsL2vcIp;
	protected Integer mplsl2vcId;

	private String dumpsScript;
	private String commandLine;
	protected CPOSChannelType cposChannelType;
	protected String physicalAddress;//MAC
	
	protected String portChannelId; // reference for portChannelInterface
	protected PortChannelMode portChannelMode;
	protected String versionId;
	protected AdminStatus adminStatus = AdminStatus.NOSHUTDOWN;
	
	public AbstractInterface() {
		super();
	}
	
	@Id
	@Column(name = "nodeinterfaceid", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "interfacename")
	public String getInterfaceName() {
		return interfaceName;
	}
	
	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	
	@Column(name = "IPDATAID")
	public String getIpData() {
		return ipData;
	}
	
	public void setIpData(String ipData) {
		this.ipData = ipData;
	}
	
	@Column(name = "IPDATAV6ID")
	public String getIpDataV6(){
		return ipDataV6;
	}
	
	public void setIpDataV6(String ipDataV6) {
		this.ipDataV6 = ipDataV6;
	}
	
	@Column(name = "nodestate")
	public InterfaceState getNodeState() {
		return nodeState;
	}
	
	public void setNodeState(UserTypes.InterfaceState nodeState) {
		this.nodeState = nodeState;
	}
	
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		if( (description != null) && (description.length() > 4000))
			description = description.substring(0, 3995) + " ...";		
		this.description = description;
	}
	
	@Transient
	public abstract boolean isLoopBack();
	
	@Override
	public String toString() {
		return interfaceName;
	}
	
	@Column(name = "routemapid")
	public String getRouteMap() {
		return routeMap;
	}
	
	public void setRouteMap(String routeMap) {
		this.routeMap = routeMap;
	}
	
	@Column(name = "hassubinterface")
	public Boolean getHasSubInterface() {
		return hasSubInterface;
	}
	
	public void setHasSubInterface(Boolean hasSubInterface) {
		this.hasSubInterface = hasSubInterface;
	}
	
	@Transient
	public Collection<SubInterface> getSubInterfaces() {
		return subInterfaces;
	}
	
	public void setSubInterfaces(Collection<SubInterface> subInterfaces) {
		this.subInterfaces = subInterfaces;
	}

	@Column(name = "vlanid")
	public String getVlanId() {
		return vlanId;
	}
	
	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}
	
	@Lob
	@Column(name = "CVlanid")
	public String getCVlanId() {
		return cVlanId;
	}
	
	public void setCVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}
	
	@Column(name = "VLANSETTRUNK")
	@Lob
	public String getVlanSetTrunk() {
		return vlanSetTrunk;
	}
	
	public void setVlanSetTrunk(String vlanSetTrunk) {
		this.vlanSetTrunk = vlanSetTrunk;
	}
	
	@Column(name = "POSSIBLELEVEL")
	public UserTypes.PossibleIsisLevel getPossibleLevel() {
		return possibleLevel;
	}
	
	public void setPossibleLevel(UserTypes.PossibleIsisLevel possibleLevel) {
		this.possibleLevel = possibleLevel;
	}
	
	@Transient
	public OspConnectionNodeType getConnectionNodeType() {
		return OspConnectionNodeType.NodeInterface;
	}
	
	@Override
	@Transient
	public String getConnectionDescription() {
		return interfaceName;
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
	
	public void removeMplsConfiguration(){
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
		setMplsl2vcId(null);
		setMplsL2vcIp(null);
	}

	@Column(name = "RealPortName")
	public String getRealPortName() {
		return realPortName;
	}

	public void setRealPortName(String realPortName) {
		this.realPortName = realPortName;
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
	
	@Column(name="DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}
	
	@Column(name="COMMAND_LINE")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

	@Transient
	public TreeSet<Integer> getInterfaceVlans() {
		
		return VlanUtils.getInterfacesVlans(getVlanId(), getVlanSetTrunk());
	}
	
	@Transient 
	public Set<String> getAllInterfacesIds(){
		Set<String> interfaceIds = new HashSet<String>(); 
		if(this.getId()!=null)
			interfaceIds.add(this.getId());
		if(this.getSubInterfaces()!=null){
			for (SubInterface  subInterface : this.getSubInterfaces()) {
				if(subInterface.getId()!=null)
					interfaceIds.add(subInterface.getId());
			}
		}
		return interfaceIds;
	}
		
	@Transient
	private Integer getInt(String s) {
		try
		{
			return Integer.parseInt(s);
		}
		catch(NumberFormatException e)
		{
			return null;
		}
	}
	
	public enum RingInterfaceConfiguration{
		East, West;
		
		public static RingInterfaceConfiguration[] getValues()
		{
			return new RingInterfaceConfiguration[]{East, West};
		}
	}
	
	@Column(name = "CPOS_CHANNEL_TYPE")
	@Enumerated(EnumType.STRING)
	public CPOSChannelType getCposChannelType() {
		return cposChannelType;
	}
	public void setCposChannelType(CPOSChannelType cposChannelType) {
		this.cposChannelType = cposChannelType;
	}
	
	@Transient
	public AbstractInterface getNptView() {
		return this;
	}
	
	@Column(name = "physicaladdress")
	public String getPhysicalAddress() {
		return physicalAddress;
	}
	
	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	@Column(name = "LINK_LOCAL_ADDRESS")
	public String getLinkLocalAddress(){
		return linkLocalAddress;
	}
	
	public void setLinkLocalAddress(String linkLocalAddress){
		this.linkLocalAddress = linkLocalAddress;
		
	}
	

	@Column(name = "PORT_CHANNEL_ID")
	public String getPortChannelId() {
		return portChannelId;
	}
	
	public void setPortChannelId(String portChannelId) {
		this.portChannelId = portChannelId;
	}
	
	@Column(name = "PORT_CHANNEL_MODE")
	@Enumerated(EnumType.STRING)
	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}
	
	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}
	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "adminstatus")
	public AdminStatus getAdminStatus() {
		return adminStatus;
	}
	
	public void setAdminStatus(UserTypes.AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}
}