package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;

@Entity
@Table(name = "UCMDB_IPINTERFACEPROTOCOL_VW")
@Where(clause = "Dtype = 'IsisInterfaceConfiguration'")
public class InvISIS extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6051672666850590486L;
	
	private String objectId;
	private String nodeName;
	private String versionId;
	private String nodeType;
	private String siteName;
	private Integer processId;
	private String circuitType;
	private PossibleIsisLevel isisLevel;
	private Integer cost;
	private String timerHello;
	private String timerHoldingMultiplier;
	private String timerLdpCost;
	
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
	
	@PropertyUI(displayName = "Process ID", order = 4)
	@Column(name = "PROCESSID")
	public Integer getProcessId() {
		return processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}
	
	@PropertyUI(displayName = "Circuit Type", order = 5)
	@Column(name = "CIRCUITTYPE")
	public String getCircuitType() {
		return circuitType;
	}

	public void setCircuitType(String circuitType) {
		this.circuitType = circuitType;
	}
	
	@PropertyUI(displayName = "Level", order = 6)
	@Column(name = "ISISLEVEL")
	public PossibleIsisLevel getIsisLevel() {
	    return isisLevel;
    }

	public void setIsisLevel(PossibleIsisLevel isisLevel) {
	    this.isisLevel = isisLevel;
    }
	
	@PropertyUI(displayName = "Cost", order = 7)
	@Column(name = "COST")
	public Integer getCost() {
		return cost;
	}

	public void setCost(Integer cost) {
		this.cost = cost;
	}

	@PropertyUI(displayName = "Timer Hello", order = 8)
	@Column(name = "TIMERHELLO")
	public String getTimerHello() {
		return timerHello;
	}

	public void setTimerHello(String timerHello) {
		this.timerHello = timerHello;
	}

	@PropertyUI(displayName = "Timer Holding Multiplier", order = 9)
	@Column(name = "TIMERHOLDINGMULTIPLIER")
	public String getTimerHoldingMultiplier() {
		return timerHoldingMultiplier;
	}

	public void setTimerHoldingMultiplier(String timerHoldingMultiplier) {
		this.timerHoldingMultiplier = timerHoldingMultiplier;
	}

	@PropertyUI(displayName = "Timer Ldp Cost", order = 10)
	@Column(name = "TIMERLDPCOST")
	public String getTimerLdpCost() {
		return timerLdpCost;
	}

	public void setTimerLdpCost(String timerLdpCost) {
		this.timerLdpCost = timerLdpCost;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
	

}
