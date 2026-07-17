package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "AUTO_DEDUCED_RING_VW")
public class InvAutoDeducedRing extends InvNode{ // extends Followed , InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = -4652779783055966290L;
 	private String lanCapacity;
	private String transmissionLink;
	private String node1;
	private String node2;
	private String e1Capacity;
	private String trlinkId;
	private Long trafficType;
	private String trafficId;
	private String trafficName;
	

	@Id
	@Column(name = "AUTODEDUCEDRINGID")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	@PropertyUI(displayName = "Auto Deduced Ring Name",order = 0)
	@Column(name = "RING_NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@Override
	@PropertyUI(displayName = "Inserted By", order = 1)
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	@Override
	@PropertyUI(displayName = "Changed By", order = 2)
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}
	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		
		return super.getInsertdate();
	}
	

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}


	@PropertyUI(displayName = "Status",order = 3)
	@Column(name = "NET_STATUS")
	@Override
	public String getNetStatus() {
		// TODO Auto-generated method stub
		return super.getNetStatus();
	}
	
	@Column(name = "LANCAPACITY")
	public String getLanCapacity() {
		return lanCapacity;
	}

	public void setLanCapacity(String lanCapacity) {
		this.lanCapacity = lanCapacity;
	}

	@PropertyUI(displayName = "Transmission Link",order = 4)
	@Column(name = "TRANSMISSION_LINK")
	public String getTransmissionLink() {
		return transmissionLink;
	}

	public void setTransmissionLink(String transmissionLink) {
		this.transmissionLink = transmissionLink;
	}

	@PropertyUI(displayName = "Node 1",order = 5)
	@Column(name = "NODE1")
	public String getNode1() {
		return node1;
	}

	public void setNode1(String node1) {
		this.node1 = node1;
	}

	@PropertyUI(displayName = "Node 2",order = 6)
	@Column(name = "NODE2")
	public String getNode2() {
		return node2;
	}

	public void setNode2(String node2) {
		this.node2 = node2;
	}

	@PropertyUI(displayName = "E1 Capacity",order = 7)
	@Column(name = "E1CAPACITY")
	public String getE1Capacity() {
		return e1Capacity;
	}

	public void setE1Capacity(String e1Capacity) {
		this.e1Capacity = e1Capacity;
	}

	@Column(name = "TRLINKID")
	public String getTrlinkId() {
		return trlinkId;
	}

	public void setTrlinkId(String trlinkId) {
		this.trlinkId = trlinkId;
	}

	@PropertyUI(displayName = "Traffic Type",order = 8)
	@Column(name = "TRAFFICTYPE")
	public Long getTrafficType() {
		return trafficType;
	}

	public void setTrafficType(Long trafficType) {
		this.trafficType = trafficType;
	}

	@Column(name = "TRAFFICID")
	public String getTrafficId() {
		return trafficId;
	}

	public void setTrafficId(String trafficId) {
		this.trafficId = trafficId;
	}

	@PropertyUI(displayName = "Traffic Name",order = 9)
	@Column(name = "TRAFFICNAME")
	public String getTrafficName() {
		return trafficName;
	}

	public void setTrafficName(String trafficName) {
		this.trafficName = trafficName;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}


	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
}
