package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "TRIBUTARIES_CONFIGURATION_VW")
public class InvTributariesConfiguration extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2752426248529971033L;
 	private String netStatusName;
	private String trafficName;
	private Long trafficType;
	private Long nbLanPort;
	private Long tributaryNumber;
	
	@Id
	@Column(name = "trlinkid")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	
	@PropertyUI(displayName = "Name",order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@PropertyUI(displayName = "Traffic Name",order = 1)
	public String getTrafficName() {
		return trafficName;
	}

	public void setTrafficName(String trafficName) {
		this.trafficName = trafficName;
	}

	@PropertyUI(displayName = "Traffic Type",order = 2)
	public Long getTrafficType() {
		return trafficType;
	}

	@PropertyUI(displayName = "Tributary",order = 3)
	public Long getTributaryNumber() {
		return tributaryNumber;
	}

	public void setTributaryNumber(Long tributaryNumber) {
		this.tributaryNumber = tributaryNumber;
	}

	
	public void setTrafficType(Long trafficType) {
		this.trafficType = trafficType;
	}

	@PropertyUI(displayName = "Port Type",order = 4)
	public Long getNbLanPort() {
		return nbLanPort;
	}

	public void setNbLanPort(Long nbLanPort) {
		this.nbLanPort = nbLanPort;
	}

	
	@Override
	@PropertyUI(displayName = "Inserted By", order = 5)
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	@Override
	@PropertyUI(displayName = "Changed By", order = 6)
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}
	@Override
	@PropertyUI(displayName = "Insert Date", order = 7)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		
		return super.getInsertdate();
	}
	
	@Override
	@PropertyUI(displayName = "Change Date", order = 8)
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@PropertyUI(displayName = "Status Name",order = 9)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}


}
