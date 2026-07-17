package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;

@Entity
public class LogicalInterface extends AbstractInterface {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static final String OAM_IP = "OAM";

	private String nodeId;
	private PossibleNodeType nodeType;
	private String versionId;
	private String vrf;// vpn id
	private OspfType ospfType;
	private Boolean isDeviceManagement = false;
	private String portChannelIndex;
	private LogicalInterfaceType logicalInterfaceType;

	// specific for huawei tunnel interface
	private String protocol;
	private String destination;
	private String path;
	private String metric;
	private String interfaceId;

	protected String policy;// This shall be filled only if the selected VPN is L2 VPN Martini

	public enum VlanState {
		ACTIVE(1), SUSPEND(2);

		int value;

		VlanState(int value) {
			this.value = value;
		}

		public int toInt() {
			return value;
		}
	}

	private VlanState vlanState;

	public LogicalInterface() {
		super();
	}

	public LogicalInterface(String id) {
		super();
		this.id = id;
	}

	public LogicalInterface(String id, String nodeId, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.nodeId = nodeId;
		this.nodeType = nodeType;
	}

	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "NodeType")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public boolean isLoopBack() {
		return false;
	}

	@Transient
	public boolean isSystemInterface() {
		return false;
	}

	@Column(name = "vrf")
	public String getVrf() {
		return vrf;
	}

	public void setVrf(String Vrf) {
		this.vrf = Vrf;
	}

	@Column(name = "ospfType")
	public UserTypes.OspfType getOspfType() {
		return ospfType;
	}

	public void setOspfType(UserTypes.OspfType ospfType) {
		this.ospfType = ospfType;
	}

	@Column(name = "isDeviceManagement")
	public boolean isDeviceManagement() {
		return isDeviceManagement;
	}

	public void setDeviceManagement(boolean isDeviceManagement) {
		this.isDeviceManagement = isDeviceManagement;
	}

	@Column(name = "portChannelIndex")
	public String getPortChannelIndex() {
		return portChannelIndex;
	}

	public void setPortChannelIndex(String portChannelIndex) {
		this.portChannelIndex = portChannelIndex;
	}

	@Column(name = "logicalInterfaceType")
	@Enumerated(EnumType.STRING)
	public LogicalInterfaceType getLogicalInterfaceType() {
		return logicalInterfaceType;
	}

	public void setLogicalInterfaceType(LogicalInterfaceType logicalInterfaceType) {
		this.logicalInterfaceType = logicalInterfaceType;
	}

	@Column(name = "vlanstate")
	@Enumerated(EnumType.STRING)
	public VlanState getVlanState() {
		return vlanState;
	}

	public void setVlanState(VlanState vlanState) {
		this.vlanState = vlanState;
	}

	@Column(name = "protocol")
	public String getProtocol() {
		return protocol;
	}

	public void setProtocol(String protocol) {
		this.protocol = protocol;
	}

	@Column(name = "destination")
	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	@Column(name = "path")
	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	@Column(name = "metric")
	public String getMetric() {
		return metric;
	}

	public void setMetric(String metric) {
		this.metric = metric;
	}

	@Column(name = "interfaceId")
	public String getInterfaceId() {
		return interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	@Column(name = "policy")
	public String getPolicy() {
		return policy;
	}

	public void setPolicy(String policy) {
		this.policy = policy;
	}

	public boolean checkIfOamInterface() {
		return OAM_IP.equals(getInterfaceName());
	}

	@Override
	@Transient
	public String getElementName() {
		return getInterfaceName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getId();
	}

	@Transient
	public String getElementAditionalInfoKey(TelecomNodeBean<?> node) {
		return (node.getNeType() != null ? node.getNeType().name() : "") + "_" + node.getObjectId() + "_"
				+ getInterfaceName();
	}

	@Transient
	public InvLogicalInterface toInvLogicalInterface() {
		InvLogicalInterface invLogicalInterface = new InvLogicalInterface();
		invLogicalInterface.setActualDemandsMbps(getActualDemandsMbps());
		invLogicalInterface.setAdminStatus(getAdminStatus().toString());
		invLogicalInterface.setCvlanId(getCVlanId());
		invLogicalInterface.setDescription(getDescription());
		invLogicalInterface.setDestination(getDestination());
		invLogicalInterface.setIsDeviceManagement(isDeviceManagement());
		invLogicalInterface.setId(getId());
		invLogicalInterface.setInterfaceId(getInterfaceId());
		invLogicalInterface.setInterfaceName(getInterfaceName());
		invLogicalInterface.setIpDataId(getIpData());
//		logicalInterface.setIpDataV6(getIpAddressV6());
		invLogicalInterface.setLinkLocalAddress(getLinkLocalAddress());
		invLogicalInterface.setLogicalInterfaceType(getLogicalInterfaceType());
		invLogicalInterface.setMetric(getMetric());
		invLogicalInterface.setNodeId(getNodeId());
		invLogicalInterface.setNodeState(getNodeState());
		invLogicalInterface.setNodeType(getNodeType().toString());
		invLogicalInterface.setPath(getPath());
		invLogicalInterface.setPhysicalAddress(getPhysicalAddress());
		invLogicalInterface.setProtocol(getProtocol());
		invLogicalInterface.setPortChannelMode(getPortChannelMode());
		invLogicalInterface.setRealPortName(getRealPortName());
		invLogicalInterface.setVersionId(getVersionId());
		invLogicalInterface.setVlanId(getVlanId());
		invLogicalInterface.setVlanSetTrunk(getVlanSetTrunk());
		invLogicalInterface.setVrf(getVrf());

		return invLogicalInterface;
	}
}
