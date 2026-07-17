package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;

@Entity
@Table(name = "UCMDB_LOCATIONAREA_VW")
public class InvLocationArea extends Followed {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String name;
	protected String objectId;
	protected String versionId;
	protected Float allowedPagingBlockingRate;
	protected Long maxNbPagingMessages;
	protected Float pagingLoadFactor;
	protected Double bhTraffic;
	protected Double bhNbSubscriber;
	protected Boolean inNRA;
	protected String dType;
	protected String lacId;
	protected PossibleNodeType nodeType;
	private String netStatusName;

	@Id
	@Column(name = "LACID")
	public String getId() {
		return lacId;
	}
	public void setId(String lacId) {
		this.lacId = lacId;
	}
 	@Column(name = "NAME", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

 	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ALLOWEDPAGINGBLOCKINGRATE")
	public Float getAllowedPagingBlockingRate() {
		if (allowedPagingBlockingRate == null)
			allowedPagingBlockingRate = 0F;

		return allowedPagingBlockingRate;
	}

	public void setAllowedPagingBlockingRate(Float allowedPagingBlockingRate) {
		this.allowedPagingBlockingRate = allowedPagingBlockingRate;
	}

	@Column(name = "MAXNBPAGINGMESSAGES")
	public Long getMaxNbPagingMessages() {
		if (maxNbPagingMessages == null)
			maxNbPagingMessages = 0L;
		return maxNbPagingMessages;
	}

	public void setMaxNbPagingMessages(Long maxNbPagingMessages) {
		this.maxNbPagingMessages = maxNbPagingMessages;
	}

	@Column(name = "PAGINGLOADFACTOR")
	public Float getPagingLoadFactor() {
		if (pagingLoadFactor == null)
			pagingLoadFactor = 100F;

		return pagingLoadFactor;

	}

	public void setPagingLoadFactor(Float pagingLoadFactor) {
		this.pagingLoadFactor = pagingLoadFactor;
	}

	@Column(name = "BHTRAFFIC")
	public Double getBhTraffic() {
		return bhTraffic;
	}

	public void setBhTraffic(Double bhTraffic) {
		this.bhTraffic = bhTraffic;
	}

	@Column(name = "BHNBSUBSCRIBER")
	public Double getBhNbSubscriber() {
		return bhNbSubscriber;
	}

	public void setBhNbSubscriber(Double bhNbSubscriber) {
		this.bhNbSubscriber = bhNbSubscriber;
	}

	@Column(name = "INNRA")
	public Boolean getInNRA() {
		return inNRA != null ? inNRA : false;
	}

	public void setInNRA(Boolean inNRA) {
		this.inNRA = inNRA;
	}

	@Column(name = "DTYPE")
	public String getDType() {
		return dType;
	}

	public void setDType(String dType) {
		this.dType = dType;
	}
	
	@Transient
	public PossibleNodeType getNodeType() {
		if (dType != null && dType.equals("GsmLocationArea"))
			return PossibleNodeType.GSM_LAC;
		else if (dType != null && dType.equals("ThreeGLocationArea"))
			return PossibleNodeType.UMTS_LAC;
		return null;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	public InvLocationArea(String tacId,
			String objectId, String name) {
		this.lacId= tacId;
		this.objectId = objectId;
		this.name = name;
 	}
	public InvLocationArea() {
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
	public GsmLocationArea toGsmLocationArea() {
		GsmLocationArea gsmLocationArea = new GsmLocationArea();
		gsmLocationArea.setId(getId());
		gsmLocationArea.setBhTraffic(getBhTraffic());
		gsmLocationArea.setBhNbSubscriber(getBhNbSubscriber());
		gsmLocationArea.setInNRA(getInNRA());
		gsmLocationArea.setName(getName());
		gsmLocationArea.setMaxNbPagingMessages(getMaxNbPagingMessages());
		gsmLocationArea.setSubNetStatus(getSubNetStatus());
		gsmLocationArea.setExternalCode(getExternalCode());
		gsmLocationArea.setNetStatus(getNetStatus());
		gsmLocationArea.setVersionId(getVersionId());
		gsmLocationArea.setObjectId(getObjectId());
		gsmLocationArea.setAllowedPagingBlockingRate(getAllowedPagingBlockingRate());
		gsmLocationArea.setPagingLoadFactor(getPagingLoadFactor());
		gsmLocationArea.setInsertBy(getInsertBy());
		gsmLocationArea.setChangedby(getChangedby());
		gsmLocationArea.setInsertdate(getInsertdate());
		gsmLocationArea.setChangedate(getChangedate());
		return gsmLocationArea;
	}
	
	@Transient
	public ThreeGLocationArea toThreeGLocationArea(){
		ThreeGLocationArea threeGLocationArea = new ThreeGLocationArea();
		threeGLocationArea.setId(getId());
		threeGLocationArea.setBhTraffic(getBhTraffic());
		threeGLocationArea.setBhNbSubscriber(getBhNbSubscriber());
		threeGLocationArea.setName(getName());
		threeGLocationArea.setInNRA(getInNRA());
		threeGLocationArea.setMaxNbPagingMessages(getMaxNbPagingMessages());
		threeGLocationArea.setSubNetStatus(getSubNetStatus());
		threeGLocationArea.setExternalCode(getExternalCode());
		threeGLocationArea.setNetStatus(getNetStatus());
		threeGLocationArea.setVersionId(getVersionId());
		threeGLocationArea.setObjectId(getObjectId());
		threeGLocationArea.setAllowedPagingBlockingRate(getAllowedPagingBlockingRate());
		threeGLocationArea.setPagingLoadFactor(getPagingLoadFactor());
		threeGLocationArea.setInsertBy(getInsertBy());
		threeGLocationArea.setChangedby(getChangedby());
		threeGLocationArea.setInsertdate(getInsertdate());
		threeGLocationArea.setChangedate(getChangedate());
		return threeGLocationArea;
	}
}
