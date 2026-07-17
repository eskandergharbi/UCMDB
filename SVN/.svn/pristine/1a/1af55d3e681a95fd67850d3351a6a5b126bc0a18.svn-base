package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord.NeighboringStatus;

@Entity
@Table(name = "UCMDB_NEIGHBORRECORD_VW")
public class InvNeighbordRecord extends NepObject{


	private static final long serialVersionUID = -4093004993275479858L;
	private String nodeId;
	private String versionId;
	private String localPortCaption;
	private String localPortIP;
	private String farNodeId;
	private String neighBorName;
	private String farPortCaption;
	private String farPortIP;
	private NeighboringStatus neighboringStatus;
	private String holdTime;
	private String description;
	private String linkCost;
	
	
	@Id
	@Column(name = "NEIGHBORRECORDID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		// TODO Auto-generated method stub
		super.setId(id);
	}

	@PropertyUI(displayName = "Local Port", order = 0)
	@Column(name = "LOCALPORTCAPTION")
	public String getLocalPortCaption() {
		return localPortCaption;
	}

	public void setLocalPortCaption(String localPortCaption) {
		this.localPortCaption = localPortCaption;
	}
	
	@PropertyUI(displayName = "Local Port IP", order = 1)
	@Column(name = "LOCALPORTIP")
	public String getLocalPortIP() {
		return localPortIP;
	}

	public void setLocalPortIP(String localPortIP) {
		this.localPortIP = localPortIP;
	}
	
	@PropertyUI(displayName = "Neighbor Name", order = 2)
	@Column(name = "NEIGHBOR_NAME")
	public String getNeighBorName() {
		return neighBorName;
	}

	public void setNeighBorName(String neighBorName) {
		this.neighBorName = neighBorName;
	}
	
	@PropertyUI(displayName = "Far Port", order = 3)
	@Column(name = "FARPORTCAPTION")
	public String getFarPortCaption() {
		return farPortCaption;
	}

	public void setFarPortCaption(String farPortCaption) {
		this.farPortCaption = farPortCaption;
	}
	
	@PropertyUI(displayName = "Far Port IP", order = 4)
	@Column(name = "FARPORTIP")
	public String getFarPortIP() {
		return farPortIP;
	}

	public void setFarPortIP(String farPortIP) {
		this.farPortIP = farPortIP;
	}
	
	@PropertyUI(displayName = "Status", order = 5)
	@Enumerated
	@Column(name = "neighboringStatus")
	public NeighboringStatus getNeighboringStatus() {
		return neighboringStatus;
	}

	public void setNeighboringStatus(NeighboringStatus neighboringStatus) {
		this.neighboringStatus = neighboringStatus;
	}
	 
	@PropertyUI(displayName = "Hold Time", order = 6)
	@Column(name = "HOLDTIME")
	public String getHoldTime() {
		return holdTime;
	}

	public void setHoldTime(String holdTime) {
		this.holdTime = holdTime;
	}
	
	@PropertyUI(displayName = "Description", order = 7)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@PropertyUI(displayName = "Link Cost", order = 8)
	@Column(name = "LINKCOST")
	public String getLinkCost() {
		return linkCost;
	}

	public void setLinkCost(String linkCost) {
		this.linkCost = linkCost;
	}
	
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "FARNODEID")
	public String getFarNodeId() {
		return farNodeId;
	}
	
	public void setFarNodeId(String farNodeId) {
		this.farNodeId = farNodeId;
	}
}
