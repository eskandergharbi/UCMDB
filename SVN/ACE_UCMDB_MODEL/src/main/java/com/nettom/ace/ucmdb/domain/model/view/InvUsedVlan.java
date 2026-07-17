package com.nettom.ace.ucmdb.domain.model.view;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "USED_VLAN_VIEW")
public class InvUsedVlan implements PersistentEntity<String> {

	private String id;
	private String interfaceName;
	private String versionId;
	private String siteName;
	private String vlanId;
	private String usedStatus;
	private PossibleNodeType nodeType;

	public InvUsedVlan() {
		
	}
	
	public InvUsedVlan(String interfaceName, String versionId) {
		super();
		this.interfaceName = interfaceName;
		this.versionId = versionId;
	}

	@Id
	@Column(name = "NODE_ID")
	@Override
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	@PropertyUI(displayName = "Vland Level", order = 2)
	@Column(name = "interfacename")	
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@Column(name = "versionId")	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@PropertyUI(displayName = "Site", order = 3)
	@Column(name = "site_name")	
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@PropertyUI(displayName = "VlanId", order = 0)
	@Column(name = "vlan_id")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}
	
	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Used Status", order = 1)
	@Column(name = "USED_VLAN")
	public String getUsedStatus() {
		return usedStatus;
	}

	public void setUsedStatus(String usedStatus) {
		this.usedStatus = usedStatus;
	}
}
