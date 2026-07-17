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
@Table(name = "UCMDB_CREATE_E_LINE_HISTORY_VW")
public class InvELineHistory extends Followed implements PersistentEntity<String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3136019996520746082L;
	private String identifier;
	private String versionId;
	private String startNodeType;
	private String name;
	private String description;
	private String inInterface;
	private String outInterface;
	private String inCVlan;
	private String inSVlan;
	private String outCVlan;
	private String outSVlan;
	private String siteComment;
	private String startNode;
	private String endNode;
	private String serviceType;
	

	
	@Override
	@Id
	@Column(name = "LOGICALCIRCUITID")
	public String getId() {
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		super.setId(id);
	}


	@PropertyUI(displayName = "Service name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Service Id", order = 1)
	@Column(name = "identifier")
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}
	
	
	@PropertyUI(displayName = "Description", order = 2)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Start In Interface", order = 3)
	@Column(name = "ININTERFACE")
	public String getInInterface() {
		return inInterface;
	}

	public void setInInterface(String inInterface) {
		this.inInterface = inInterface;
	}

	@PropertyUI(displayName = "End Out Interface", order = 4)
	@Column(name = "OUTINTERFACE")
	public String getOutInterface() {
		return outInterface;
	}

	public void setOutInterface(String outInterface) {
		this.outInterface = outInterface;
	}
	@PropertyUI(displayName = "In C-Vlan", order = 5)
	@Column(name = "INCVLAN")
	public String getInCVlan() {
		return inCVlan;
	}

	public void setInCVlan(String inCVlan) {
		this.inCVlan = inCVlan;
	}

	@PropertyUI(displayName = "In S-Vlan", order = 6)
	@Column(name = "INSVLAN")
	public String getInSVlan() {
		return inSVlan;
	}

	public void setInSVlan(String inSVlan) {
		this.inSVlan = inSVlan;
	}

	@PropertyUI(displayName = "Out C-Vlan", order = 7)
	@Column(name = "OUTCVLAN")
	public String getOutCVlan() {
		return outCVlan;
	}

	public void setOutCVlan(String outCVlan) {
		this.outCVlan = outCVlan;
	}

	@PropertyUI(displayName = "Out S-Vlan", order = 8)
	@Column(name = "OUTSVLAN")
	public String getOutSVlan() {
		return outSVlan;
	}

	public void setOutSVlan(String outSVlan) {
		this.outSVlan = outSVlan;
	}

	@PropertyUI(displayName = "Site Comment", order = 9)
	@Column(name = "SITE_COMMENT")
	public String getSiteComment() {
		return siteComment;
	}

	public void setSiteComment(String siteComment) {
		this.siteComment = siteComment;
	}

	@PropertyUI(displayName = "Star tNode", order = 10)
	@Column(name = "START_NODE_NAME")
	public String getStartNode() {
		return startNode;
	}

	public void setStartNode(String startNode) {
		this.startNode = startNode;
	}

	@PropertyUI(displayName = "End Node", order = 11)
	@Column(name = "END_NODE_NAME")
	public String getEndNode() {
		return endNode;
	}

	public void setEndNode(String endNode) {
		this.endNode = endNode;
	}

	@PropertyUI(displayName = "Service Type", order = 12)
	@Column(name = "START_NODE_TYPE")
	public String getStartNodeType() {
		return startNodeType;
	}

	public void setStartNodeType(String startNodeType) {
		this.startNodeType = startNodeType;
	}
	

	@PropertyUI(displayName = "Net Status", order = 13)
	@Column(name = "NETSTATUS")
	public String getNetStatus() {
		return netStatus;
	}

	@PropertyUI(displayName = "Insert Date", order = 14)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return insertdate;
	}
	@PropertyUI(displayName = "Insert By", order = 15)
	@Column(name = "INSERTBY")
	public String getInsertBy() {
		return insertBy;
	}
	
	@PropertyUI(displayName = "Change Date", order = 16)
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return changedate;
	}
	
	@PropertyUI(displayName = "Changed By", order = 17)
	@Column(name = "changedby")
	public String getChangedby() {
		return changedby;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
