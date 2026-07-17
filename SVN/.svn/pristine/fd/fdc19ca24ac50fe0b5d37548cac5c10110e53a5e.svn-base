package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ONT;

@Entity
@Table(name = "UCMDB_ONT_VW")
public class InvOnt extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1670786670804322971L;
	private Boolean enablePw;
	private String excCode;
 	private String category;
	
	public InvOnt() {
		setNodeType(PossibleNodeType.ONT);
	}

	/** minimal constructor */
	public InvOnt(String id) {
		this();
		this.id = id;
	}
	
	public InvOnt(String id, String versionId, String ontType, String site, String name, String objectid) {
		this(id);
		this.typeName = ontType;
		this.versionId = versionId;
		this.siteId = site;
		this.name = name;
		this.objectId = objectid;
	}
	
	@Id
	@Override
	@Column(name = "id")
	public String getId() {
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Ont ID", order = 0)
	public String getObjectId() {
		return super.getObjectId();
	}

	@Override
	@PropertyUI(displayName = "Ont Name", order = 1)
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Transient
	public String getOntType() {
		return getTypeName();
	}

	@Override
	@PropertyUI(displayName = "Insert Date", order = 4)
	public LocalDateTime getInsertdate() {
		// TODO Auto-generated method stub
		return super.getInsertdate();
	}

	@Override
	@PropertyUI(displayName = "Update Date", order = 5)
	public LocalDateTime getChangedate() {
		// TODO Auto-generated method stub
		return super.getChangedate();
	}

	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Override
	@PropertyUI(displayName = "Provisioned Date", order = 7)
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@PropertyUI(displayName = "Ont Category", order = 8)
	public String getCategory() {
		return category;
	}

	@PropertyUI(displayName = "Exchange Code", order = 9)
	@Column(name = "EXC_CODE")
	public String getExcCode() {
		return excCode;
	}

	@Override
	@Column(name = "ONT_TYPE_ID")
	public String getTypeId() {
		return typeId;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Transient
	public String getOntTypeId() {
		return getTypeId();
	}
	
	@Override
	@Column(name = "TYPE_NAME")
	@PropertyUI(displayName = "Ont Type", order = 3)
	public String getTypeName() {
		return super.getTypeName();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public Boolean getEnablePw() {
		return enablePw;
	}

	public void setEnablePw(Boolean enablePw) {
		this.enablePw = enablePw;
	}

	public void setExcCode(String excCode) {
		this.excCode = excCode;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}
	
	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return this.siteLat;
	}

	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return this.siteLong;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	public ONT toONT() {
		ONT ont = new ONT();
		ont.setId(getId());
		ont.setVersionId(getVersionId());
		ont.setChangedate(getChangedate());
		ont.setChangedby(getChangedby());
//		ont.setEnablePW(getEnablePw());
		ont.setExternalCode(getExternalCode());
		ont.setExchangeCode(getExcCode());
		ont.setInsertBy(getInsertBy());
		ont.setInsertdate(getInsertdate());
		ont.setName(getName());
		ont.setNetStatus(getNetStatus());
		ont.setObjectId(getObjectId());
		ont.setOperator(getOperator());
		ont.setProvisionedDate(getProvisionedDate());
		ont.setSubNetStatus(getSubNetStatus());
		ont.setType(getTypeId());
		ont.setSite(getSiteId());
		return ont;
	}
}
