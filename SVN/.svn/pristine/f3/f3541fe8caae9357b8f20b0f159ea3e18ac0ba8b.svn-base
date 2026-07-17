package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType;

@Entity
@Table(name = "UCMDB_SERVICEINSTANCEINTERFACE_VW")
public class InvServiceInstanceInterface extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6391653947722529975L;
	
	private String nodeName;
	private ServiceInstanceType serviceInstanceType;
	private String bridgeDomain;
	private String vid;
	private String interfaceName;
	private InterfaceState state = InterfaceState.UP;
	private String objectId;
	private String nodeType;
	private Integer encapsulation;

	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "NODE_OBJECT_ID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@PropertyUI(displayName = "Node Type", order = 1)
	@Column(name = "NE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	@PropertyUI(displayName = "Physical interface", order = 2)
	@Column(name = "INTERFACENAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	
	@PropertyUI(displayName = "Service instance", order = 3)
	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
	@PropertyUI(displayName = "Type", order = 4)
	@Column(name = "SERVICEINSTANCETYPE")
	public ServiceInstanceType getServiceInstanceType() {
		return serviceInstanceType;
	}

	public void setServiceInstanceType(ServiceInstanceType serviceInstanceType) {
		this.serviceInstanceType = serviceInstanceType;
	}
	
	@PropertyUI(displayName = "Bridge domain", order = 5)
	@Column(name = "BRIDGEDOMAIN")
	public String getBridgeDomain() {
		return bridgeDomain;
	}

	public void setBridgeDomain(String bridgeDomain) {
		this.bridgeDomain = bridgeDomain;
	}
	
	@PropertyUI(displayName = "Encapsulation", order = 6)
	@Column(name = "ENCAPSULATION")
	public Integer getEncapsulation() {
		return encapsulation;
	}

	public void setEncapsulation(Integer encapsulation) {
		this.encapsulation = encapsulation;
	}
	
	@PropertyUI(displayName = "VID", order = 7)
	@Column(name = "VID")
	public String getVid() {
		return vid;
	}

	public void setVid(String vid) {
		this.vid = vid;
	}

	@PropertyUI(displayName = "State", order = 8)
	@Column(name = "STATE")
	public InterfaceState getState() {
		return state;
	}

	public void setState(InterfaceState state) {
		this.state = state;
	}

	
}
