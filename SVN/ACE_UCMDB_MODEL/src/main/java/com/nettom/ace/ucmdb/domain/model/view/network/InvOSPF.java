package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf.OspfMode;

@Entity
@Table(name = "UCMDB_IPINTERFACEPROTOCOL_VW")
@Where(clause = "DTYPE = 'Ospf'")
public class InvOSPF extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2842931745801898937L;
	
	private String nodeName;
	private String versionId;
	private String objectId;
	private String nodeType;
	private String siteName;
	private OspfType ospfType; 
	private OspfMode ospfMode;
	private String ospfTextType;
	private Integer ospfKeyId; 
	private String ospfkeyChainName;
	private Integer ospfCost;
	private Boolean ospfIdpSync;
	private Integer ospfTimerLdpSync;
	private Integer ospfTimerHello;
	private Integer ospfTimerDead;
	private Integer processId;
	
	@Id
	@Column(name = "IPINTERFACEPROTOCOLID")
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

	@PropertyUI(displayName = "Name", order = 1)
	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}
	
	@PropertyUI(displayName = "Node Type", order = 2)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Site", order = 3)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@PropertyUI(displayName = "OSPF Type", order = 4)
	@Column(name = "OSPFTYPE")
	public OspfType getOspfType() {
		return ospfType;
	}

	public void setOspfType(OspfType ospfType) {
		this.ospfType = ospfType;
	}
	
	@PropertyUI(displayName = "Authentication Mode", order = 5)
	@Enumerated(EnumType.STRING)
	@Column(name = "OSPFMODE")
	public OspfMode getOspfMode() {
		return ospfMode;
	}

	public void setOspfMode(OspfMode ospfMode) {
		this.ospfMode = ospfMode;
	}

	@PropertyUI(displayName = "Authentication text type", order = 6)
	@Column(name = "OSPFTEXTTYPE")
	public String getOspfTextType() {
		return ospfTextType;
	}

	public void setOspfTextType(String ospfTextType) {
		this.ospfTextType = ospfTextType;
	}

	@PropertyUI(displayName = "Authentication key-Id", order = 7)
	@Column(name = "OSPFKEYID")
	public Integer getOspfKeyId() {
		return ospfKeyId;
	}

	public void setOspfKeyId(Integer ospfKeyId) {
		this.ospfKeyId = ospfKeyId;
	}

	@PropertyUI(displayName = "Authentication KeyChain-name", order = 8)
	@Column(name = "OSPFKEYCHAINNAME")
	public String getOspfkeyChainName() {
		return ospfkeyChainName;
	}

	public void setOspfkeyChainName(String ospfkeyChainName) {
		this.ospfkeyChainName = ospfkeyChainName;
	}

	@PropertyUI(displayName = "Cost", order = 9)
	@Column(name = "OSPFCOST")
	public Integer getOspfCost() {
		return ospfCost;
	}

	public void setOspfCost(Integer ospfCost) {
		this.ospfCost = ospfCost;
	}

	@PropertyUI(displayName = "Idp-Sync", order = 10)
	@Column(name = "OSPFIDPSYNC")
	public Boolean getOspfIdpSync() {
		return ospfIdpSync;
	}

	public void setOspfIdpSync(Boolean ospfIdpSync) {
		this.ospfIdpSync = ospfIdpSync;
	}

	@PropertyUI(displayName = "Timer-Ldp-Sync", order = 11)
	@Column(name = "OSPFTIMERLDPSYNC")
	public Integer getOspfTimerLdpSync() {
		return ospfTimerLdpSync;
	}

	public void setOspfTimerLdpSync(Integer ospfTimerLdpSync) {
		this.ospfTimerLdpSync = ospfTimerLdpSync;
	}

	@PropertyUI(displayName = "OSPF Timer Hello", order = 12)
	@Column(name = "ospfTimerHello")
	public Integer getOspfTimerHello() {
		return ospfTimerHello;
	}

	public void setOspfTimerHello(Integer ospfTimerHello) {
		this.ospfTimerHello = ospfTimerHello;
	}

	@PropertyUI(displayName = "OSPF Timer Dead", order = 13)
	@Column(name = "OSPFTIMERDEAD")
	public Integer getOspfTimerDead() {
		return ospfTimerDead;
	}

	public void setOspfTimerDead(Integer ospfTimerDead) {
		this.ospfTimerDead = ospfTimerDead;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "PROCESSID")
	public Integer getProcessId() {
		return processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}
	
	
	

}
