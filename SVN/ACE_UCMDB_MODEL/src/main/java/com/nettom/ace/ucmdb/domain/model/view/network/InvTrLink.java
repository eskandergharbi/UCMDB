package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "UCMDB_TRANSMISSIONLINK_VW")
public class InvTrLink extends Followed implements PersistentEntity<String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8274923966510307838L;
	
	private String id;
	private String name;
	private String objectId;
	private String versionId;
	private String fromSite;
	private String toSite;
	private String node1Name;
	private String node2Name;
	private String board1Caption;
	private String board2Caption;
	private String nodeInterface1Name;
	private String nodeInterface2Name;
	private String requester;
	private String nepstatusName;
	private Float capacity = 0f;
	private Long e1Capacity = 0L;
	private String typename;
	
	@Override
	@Id
	@Column(name = "TRLINKID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		this.provisionedDate = provisionedDate;
	}

	@PropertyUI(displayName = "Modified Date", order = 0)
	public LocalDateTime getChangeDate() {
		return changedate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changedate = changeDate;
	}

	@PropertyUI(displayName = "Username", order = 1)
	public String getChangedBy() {
		return changedby;
	}

	public void setChangedBy(String changedBy) {
		this.changedby = changedBy;
	}

	@Column(name = "OBJECTID", length = 200)
	@PropertyUI(displayName = "Link ID", order = 2)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	@Column(name = "NAME", length = 200)
	@PropertyUI(displayName = "Link Name", order = 3)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "TOSITE")
	@PropertyUI(displayName = "Site 1 name", order = 4)
	public String getToSite() {
		return toSite;
	}

	public void setToSite(String toSite) {
		this.toSite = toSite;
	}

	@Column(name = "FROMSITE")
	@PropertyUI(displayName = "Site 2 name", order = 5)
	public String getFromSite() {
		return fromSite;
	}

	public void setFromSite(String fromSite) {
		this.fromSite = fromSite;
	}
	
	@PropertyUI(displayName = "Node 1 name", order = 6)
	@Column(name = "NODE1NAME")
	public String getNode1Name() {
		return node1Name;
	}

	public void setNode1Name(String node1Name) {
		this.node1Name = node1Name;
	}

	@PropertyUI(displayName = "Node 2 name", order = 7)
	@Column(name = "NODE2NAME")
	public String getNode2Name() {
		return node2Name;
	}

	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}

	@PropertyUI(displayName = "Board 1", order = 8)
	@Column(name = "BOARD1_CAPTION")
	public String getBoard1Caption() {
		return board1Caption;
	}

	public void setBoard1Caption(String board1Caption) {
		this.board1Caption = board1Caption;
	}
	
	@PropertyUI(displayName = "Board 2", order = 9)
	@Column(name = "BOARD2_CAPTION")
	public String getBoard2Caption() {
		return board2Caption;
	}

	public void setBoard2Caption(String board2Caption) {
		this.board2Caption = board2Caption;
	}
	
	@PropertyUI(displayName = "NE 1 port caption", order = 10)
	@Column(name = "NODEINTERFACE1NAME")
	public String getNodeInterface1Name() {
		return nodeInterface1Name;
	}

	public void setNodeInterface1Name(String nodeInterface1Name) {
		this.nodeInterface1Name = nodeInterface1Name;
	}

	@PropertyUI(displayName = "NE 2 port caption", order = 11)
	@Column(name = "NODEINTERFACE2NAME")
	public String getNodeInterface2Name() {
		return nodeInterface2Name;
	}

	public void setNodeInterface2Name(String nodeInterface2Name) {
		this.nodeInterface2Name = nodeInterface2Name;
	}
	
	@PropertyUI(displayName = "Requester", order = 12)
	@Column(name = "REQUESTER")
	public String getRequester() {
		return requester;
	}
	
	public void setRequester(String requester) {
		this.requester = requester;
	}

	@PropertyUI(displayName = "Status", order = 13)
	@Column(name = "NEPSTATUS_NAME")
	public String getNepstatusName() {
		return nepstatusName;
	}

	public void setNepstatusName(String nepstatusName) {
		this.nepstatusName = nepstatusName;
	}

	@PropertyUI(displayName = "Capacity", order = 14)
	@Column(name = "CAPACITY")
	public Float getCapacity() {
		return capacity;
	}

	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}

	@Column(name = "MAXE1CAPACITY")
	@PropertyUI(displayName = "Max E1 Capacity", order = 15)
	public Long getE1Capacity() {
		return e1Capacity;
	}

	public void setE1Capacity(Long e1Capacity) {
		this.e1Capacity = e1Capacity;
	}

	@Column(name = "TYPENAME")
	@PropertyUI(displayName = "Transmission Link Type", order = 16)
	public String getTypename() {
		return typename;
	}

	public void setTypename(String typename) {
		this.typename = typename;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
