package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "IPINTERFACEPROTOCOL")
public abstract class IpInterfaceProtocol extends Followed /**play the double role CacheEntity and PersistentEntity*/ {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	protected String nepInterfaceId;//NEP InterfaceId can NodeInterface or SubInterface id
	private Long vlanId;
	private String versionId;
	private String parentInterfaceId; //is the parent interface of the subInterface (if the protocol is associated to a subIntreface) 
	
	
	protected String nodeId;
	protected String logicalInterfacename;
	protected String slotIndex;
	protected String indexOnSlot;
	protected String portIndex;
	protected String subInterfaceIndex;
	
	public IpInterfaceProtocol() {
		super();
	} 

	public IpInterfaceProtocol(String generateId) {
		setId(generateId);
	}

	@Id
	@Column(name="IpInterfaceProtocolId")
	public String getId() {	    
	    return super.getId();
	}
	
	public void setId(String id) {
	    
	    super.setId(id);
	}
	
	@Column(name = "nepinterfaceid") 
	public String getNepInterfaceId() {
		return nepInterfaceId;
	}
	
	public void setNepInterfaceId(String nepInterfaceId) {
		this.nepInterfaceId = nepInterfaceId;
	}
	
	public Long getVlanId() {
		return vlanId;
	}
	
	public void setVlanId(Long vlanId) {
		this.vlanId = vlanId;
	}
	
	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name="ParentInterfaceId")
	public String getParentInterfaceId() {
		return parentInterfaceId;
	}

	public void setParentInterfaceId(String parentInterfaceId) {
		this.parentInterfaceId = parentInterfaceId;
	}
	
	
	@Transient
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Transient
	public String getLogicalInterfacename() {
		return logicalInterfacename;
	}

	public void setLogicalInterfacename(String logicalInterfacename) {
		this.logicalInterfacename = logicalInterfacename;
	}

	@Transient
	public String getSlotIndex() {
		return slotIndex;
	}

	public void setSlotIndex(String slotIndex) {
		this.slotIndex = slotIndex;
	}

	@Transient
	public String getIndexOnSlot() {
		return indexOnSlot;
	}

	public void setIndexOnSlot(String indexOnSlot) {
		this.indexOnSlot = indexOnSlot;
	}

	@Transient
	public String getPortIndex() {
		return portIndex;
	}

	public void setPortIndex(String portIndex) {
		this.portIndex = portIndex;
	}

	@Transient
	public String getSubInterfaceIndex() {
		return subInterfaceIndex;
	}

	public void setSubInterfaceIndex(String subInterfaceIndex) {
		this.subInterfaceIndex = subInterfaceIndex;
	}
	
}
