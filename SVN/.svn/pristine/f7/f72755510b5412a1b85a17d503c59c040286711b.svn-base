package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "VSAT_SERVICE_VW")
public class InvVsat extends InvNode{  // extends InvNode should be removed

	private static final long serialVersionUID = -17432863988796064L;
	private String iduTypeId;
 	private String ipAddress;
	private String docketNo;
	private String satelliteCategoryName;
	private String farEndSite;
	
	@Id
	@Column(name = "iduid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Vsat Service Name", order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "site_objectid", length = 100)
	public String getSiteId() {
		// TODO Auto-generated method stub
		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "Vsat Service Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		// TODO Auto-generated method stub
		return super.getTypeName();
	}
	
	@PropertyUI(displayName = "Docket No", order = 4)
	@Column(name = "DOCKET_NO")
	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	@PropertyUI(displayName = "Satellite Category Name", order = 5)
	@Column(name = "SATELLITE_CATEGORY_NAME")
	public String getSatelliteCategoryName() {
		return satelliteCategoryName;
	}

	public void setSatelliteCategoryName(String satelliteCategoryName) {
		this.satelliteCategoryName = satelliteCategoryName;
	}

	@PropertyUI(displayName = "Far End Site", order = 6)
	@Column(name = "FAR_END_SITE")
	public String getFarEndSite() {
		return farEndSite;
	}

	public void setFarEndSite(String farEndSite) {
		this.farEndSite = farEndSite;
	}

	@PropertyUI(displayName = "Latitude", order = 7)
	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@PropertyUI(displayName = "Longtitude", order = 8)
	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@PropertyUI(displayName = "Inserted By", order = 9)
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@PropertyUI(displayName = "Changed By", order = 10)
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@PropertyUI(displayName = "Insert Date", order = 11)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@PropertyUI(displayName = "Change Date", order = 12)
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Net Status Name",order = 13)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	
	public String getIduTypeId() {
		return iduTypeId;
	}

	public void setIduTypeId(String iduTypeId) {
		this.iduTypeId = iduTypeId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	

}
