package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;

@Entity
@Table(name = "VCSTATUS_VW")
public class InvTrLinkVCStatus implements PersistentEntity<String> {

	private String id;
	private String linkName;

	private String fromSite;
	private String toSite;
	private String fromZone;
	private String toZone;

	private String objectId;
	private String node1Name;
	private String node2Name;
	private String nodeInterface1Name;
	private String nodeInterface2Name;

	private String typeName;
	private String versionId;
	
	private Integer usedVc3;
	private Integer usedVc4;
	private Integer usedVc12;

	private Integer conf_vc3;
	private Integer conf_vc4;
	private Integer conf_vc12;

	private Long e1Capacity = 0L;

	@Id
	@Column(name = "TRLINKID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "LINKNAME", length = 200)
	@PropertyUI(displayName = "Link Name", order = 1)
	public String getName() {
		return this.linkName;
	}

	public void setName(String linkName) {
		this.linkName = linkName;
	}

	@Column(name = "OBJECTID", length = 200)
	@PropertyUI(displayName = "Link ID", order = 0)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "FROMSITE")
	@PropertyUI(displayName = "From Site", order = 2)
	public String getFromSite() {
		return fromSite;
	}

	public void setFromSite(String fromSite) {
		this.fromSite = fromSite;
	}

	@Column(name = "FROMZONE")
	@PropertyUI(displayName = "From Zone", order = 8)
	public String getFromZone() {
		return fromZone;
	}

	public void setFromZone(String fromZone) {
		this.fromZone = fromZone;
	}

	@Column(name = "TOZONE")
	@PropertyUI(displayName = "To Zone", order = 9)
	public String getToZone() {
		return toZone;
	}

	public void setToZone(String toZone) {
		this.toZone = toZone;
	}

	@Column(name = "TOSITE")
	@PropertyUI(displayName = "To Site", order = 3)
	public String getToSite() {
		return toSite;
	}

	public void setToSite(String toSite) {
		this.toSite = toSite;
	}

	@Column(name = "NODE1NAME")
	@PropertyUI(displayName = "Node 1", order = 4)
	public String getNode1Name() {
		return node1Name;
	}

	public void setNode1Name(String node1Name) {
		this.node1Name = node1Name;
	}

	@Column(name = "NODE2NAME")
	@PropertyUI(displayName = "Node 2", order = 5)
	public String getNode2Name() {
		return node2Name;
	}

	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}

	@Column(name = "INTERFACE1")
	@PropertyUI(displayName = "Interface 1", order = 6)
	public String getNodeInterface1Name() {
		return nodeInterface1Name;
	}

	public void setNodeInterface1Name(String nodeInterface1Name) {
		this.nodeInterface1Name = nodeInterface1Name;
	}

	@Column(name = "INTERFACE2")
	@PropertyUI(displayName = "Interface 2", order = 7)
	public String getNodeInterface2Name() {
		return nodeInterface2Name;
	}

	public void setNodeInterface2Name(String nodeInterface2Name) {
		this.nodeInterface2Name = nodeInterface2Name;
	}

	@Column(name = "TYPENAME")
	@PropertyUI(displayName = "Link type", order = 10)
	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	@Column(name = "E1CAPACITY")
	public Long getE1Capacity() {
		return e1Capacity;
	}

	public void setE1Capacity(Long e1Capacity) {
		this.e1Capacity = e1Capacity;
	}

	@Column(name = "MAXE1CAPACITY")
	@PropertyUI(displayName = "Capacity(STM1)", order = 11)
	public Long getMaxE1Capacity() {
		return getE1Capacity();
	}

	public void setMaxE1Capacity(Long maxE1Capacity) {
		setE1Capacity(maxE1Capacity);
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Total Vc3", order = 16)
	@Column(name = "CONFIGURED_VC3")
	public Integer getConf_vc3() {
		return conf_vc3;
	}

	public void setConf_vc3(Integer conf_vc3) {
		this.conf_vc3 = conf_vc3;
	}

	@PropertyUI(displayName = "Total Vc4", order = 12)
	@Column(name = "CONFIGURED_VC4")

	public Integer getConf_vc4() {
		return conf_vc4;
	}

	public void setConf_vc4(Integer conf_vc4) {
		this.conf_vc4 = conf_vc4;
	}

	@PropertyUI(displayName = "Total Vc12", order = 20)
	@Column(name = "CONFIGURED_VC12")
	public Integer getConf_vc12() {
		return conf_vc12;
	}

	public void setConf_vc12(Integer conf_vc12) {
		this.conf_vc12 = conf_vc12;
	}

	@PropertyUI(displayName = "Used Vc3", order = 17)
	@Column(name = "USEDVC3")
	public Integer getUsedVc3() {
		return usedVc3;
	}

	public void setUsedVc3(Integer usedVc3) {
		this.usedVc3 = usedVc3;
	}

	@PropertyUI(displayName = "Used Vc4", order = 13)
	@Column(name = "USEDVC4")
	public Integer getUsedVc4() {
		return usedVc4;
	}

	public void setUsedVc4(Integer usedVc4) {
		this.usedVc4 = usedVc4;
	}

	@PropertyUI(displayName = "Used Vc12", order = 21)
	@Column(name = "USEDVC12")
	public Integer getUsedVc12() {
		return usedVc12;
	}

	public void setUsedVc12(Integer usedVc12) {
		this.usedVc12 = usedVc12;
	}
	
	
}
