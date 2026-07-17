package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "IT_MISC_TRAFFIC_VW")
public class InvMiscTraffic extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8027165617455001682L;
 	private Boolean isLocked;
	private String boardTypeId;
	private String model;

	
	@Id
	@Column(name = "trafficsourceid")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	
	@PropertyUI(displayName = "IT/Misc Traffic Name",order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	@PropertyUI(displayName = "IT/Misc Traffic ID",order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	@Override
	
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@Override
	public void setSiteId(String siteId) {
		super.setSiteId(siteId);
	}
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@Override
	@PropertyUI(displayName = "Site ID",order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	
	@Override
	public void setSiteObjectId(String siteObjectId) {
		super.setSiteObjectId(siteObjectId);
	}
	@PropertyUI(displayName = "Default board type",order = 3)
	public String getBoardTypeId() {
		return boardTypeId;
	}
	
	@PropertyUI(displayName = "Model",order = 4)
	public String getModel() {
		return model;
	}
	
	@Override
	@PropertyUI(displayName = "Insert Date", order = 5)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		
		return super.getInsertdate();
	}
	
	@Override
	@PropertyUI(displayName = "Update Date", order = 6)
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status",order = 7)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	@Override
	@PropertyUI(displayName = "Provisioned Date",order = 8)
	public LocalDateTime getProvisionedDate() {
		// TODO Auto-generated method stub
		return super.getProvisionedDate();
	}
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}
	 
	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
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
	
	
	public String getVersionId() {
		return versionId;
	}


	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}


	public Boolean getIsLocked() {
		return isLocked;
	}


	public void setIsLocked(Boolean isLocked) {
		this.isLocked = isLocked;
	}


	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}


	public void setModel(String model) {
		this.model = model;
	}
}

