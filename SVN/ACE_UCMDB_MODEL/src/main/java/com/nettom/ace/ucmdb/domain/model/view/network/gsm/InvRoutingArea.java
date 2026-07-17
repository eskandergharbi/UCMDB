package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;

@Entity
@Table(name = "UCMDB_ROUTINGAREA_VW")
public class InvRoutingArea extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String name;
	protected String objectId;
	protected Float allowedPagingBlockingRate;
	protected Long maxNbPagingMessages;
	protected Float pagingLoadFactor;
	protected String dType;
	private String versionId ;
	private String netStatusName;
	@Id
	@Column(name = "RACID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "NAME")
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "OBJECTID")
	public String getObjectId() {
		return this.objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name= "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "ALLOWEDPAGINGBLOCKINGRATE")
	public Float getAllowedPagingBlockingRate() {
		return allowedPagingBlockingRate;
	}
	
	public void setAllowedPagingBlockingRate(Float allowedPagingBlockingRate) {
		this.allowedPagingBlockingRate = allowedPagingBlockingRate;
	}

	@Column(name = "MAXNBPAGINGMESSAGES")
	public Long getMaxNbPagingMessages() {
		return maxNbPagingMessages;
	}

	public void setMaxNbPagingMessages(Long maxNbPagingMessages) {
		this.maxNbPagingMessages = maxNbPagingMessages;
	}
	@Column(name = "PAGINGLOADFACTOR")
	public Float getPagingLoadFactor() {
		return pagingLoadFactor;
	}
	
	public void setPagingLoadFactor(Float pagingLoadFactor) {
		this.pagingLoadFactor = pagingLoadFactor;
	}
	
	@Column(name = "DTYPE")
	public String getDType() {
		return dType;
	}

	public void setDType(String dType) {
		this.dType = dType;
	}
 	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
 	@Override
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
 	
	@Column(name = "STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}
	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}

	@Transient
	public GsmRoutingArea toGsmRoutingArea() {
		GsmRoutingArea gsmRoutingArea = new GsmRoutingArea();
		gsmRoutingArea.setId(getId());
		gsmRoutingArea.setName(getName());
		gsmRoutingArea.setMaxNbPagingMessages(getMaxNbPagingMessages());
		gsmRoutingArea.setSubNetStatus(getSubNetStatus());
		gsmRoutingArea.setExternalCode(getExternalCode());
		gsmRoutingArea.setNetStatus(getNetStatus());
		gsmRoutingArea.setVersionId(getVersionId());
		gsmRoutingArea.setObjectId(getObjectId());
		gsmRoutingArea.setAllowedPagingBlockingRate(getAllowedPagingBlockingRate());
		gsmRoutingArea.setPagingLoadFactor(getPagingLoadFactor());
		gsmRoutingArea.setInsertBy(getInsertBy());
		gsmRoutingArea.setChangedby(getChangedby());
		gsmRoutingArea.setInsertdate(getInsertdate());
		gsmRoutingArea.setChangedate(getChangedate());
		return gsmRoutingArea;
	}
	
	@Transient
	public ThreeGRoutingArea toThreeGRoutingArea(){
		ThreeGRoutingArea threeGRoutingArea = new ThreeGRoutingArea();
		threeGRoutingArea.setId(getId());
		threeGRoutingArea.setName(getName());
		threeGRoutingArea.setMaxNbPagingMessages(getMaxNbPagingMessages());
		threeGRoutingArea.setSubNetStatus(getSubNetStatus());
		threeGRoutingArea.setExternalCode(getExternalCode());
		threeGRoutingArea.setNetStatus(getNetStatus());
		threeGRoutingArea.setVersionId(getVersionId());
		threeGRoutingArea.setObjectId(getObjectId());
		threeGRoutingArea.setAllowedPagingBlockingRate(getAllowedPagingBlockingRate());
		threeGRoutingArea.setPagingLoadFactor(getPagingLoadFactor());
		threeGRoutingArea.setInsertBy(getInsertBy());
		threeGRoutingArea.setChangedby(getChangedby());
		threeGRoutingArea.setInsertdate(getInsertdate());
		threeGRoutingArea.setChangedate(getChangedate());
		return threeGRoutingArea;
	}
}

