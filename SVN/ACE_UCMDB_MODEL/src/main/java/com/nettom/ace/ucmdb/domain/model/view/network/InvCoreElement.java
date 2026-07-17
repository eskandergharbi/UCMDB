package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;

@Entity
@Table(name = "COREELEMENT_VW")
public class InvCoreElement extends InvNode{

	private static final long serialVersionUID = 9018354136641845433L;
 	private String ipAddress;
	private String preCfg;
 	private String mss;
	private String pgw;
	private String sgsn;
	private String sgw;
	private String softSwitch;
	private String stp;
	private String ggsn;
	private String hlr;
	private String mgw;
	private String mme;
 	private Set<FunctionalRole> functionalRoles;
	@Id
	@Column(name = "COREELEMENTID")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	@PropertyUI(displayName = "Core Element ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	
	@PropertyUI(displayName = "Core Element Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
 		return super.getSiteId();
	}
	
	@Override
	@PropertyUI(displayName = "Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
 		return super.getTypeName();
	}
	
	@PropertyUI(displayName = "GGSN Role",order = 4)
	public String getGgsn() {
		return ggsn;
	}

	public void setGgsn(String ggsn) {
		this.ggsn = ggsn;
	}

	@PropertyUI(displayName = "HLR Role",order = 5)
	public String getHlr() {
		return hlr;
	}

	public void setHlr(String hlr) {
		this.hlr = hlr;
	}

	@PropertyUI(displayName = "MGW Role",order = 6)
	public String getMgw() {
		return mgw;
	}

	public void setMgw(String mgw) {
		this.mgw = mgw;
	}
	
	
	@PropertyUI(displayName = "MME Role",order = 7)
	public String getMme() {
		return mme;
	}

	@Column(name = "COREELEMENTTYPEID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
	}
	public void setMme(String mme) {
		this.mme = mme;
	}

	@PropertyUI(displayName = "MSS Role",order = 8)
	@Column(name = "MSS")
	public String getMss() {
		return mss;
	}
	
	@PropertyUI(displayName = "PGW Role",order = 9)
	@Column(name = "PGW")
	public String getPgw() {
		return pgw;
	}
	
	@PropertyUI(displayName = "SGSN Role",order = 10)
	@Column(name = "SGSN")
	public String getSgsn() {
		return sgsn;
	}


	@PropertyUI(displayName = "SGW Role",order = 11)
	@Column(name = "SGW")
	public String getSgw() {
		return sgw;
	}
	
	@PropertyUI(displayName = "Soft Switch Role",order = 12)
	@Column(name = "SOFTSWITCH")
	public String getSoftSwitch() {
		return softSwitch;
	}
	
	@PropertyUI(displayName = "STP Role",order = 13)
	@Column(name = "STP")
	public String getStp() {
		return stp;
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
	
	@Override
	@PropertyUI(displayName = "Status",order = 16)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
 		return super.getProvisionedDate();
	}
	

	@PropertyUI(displayName = "Type Category",order = 18)
	@Column(name = "TYPE_CATEGORIE")
	@Override
	public String getTypeCategory() {
 		return super.getTypeCategory();
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}
	 

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}
 
	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}	

	public void setMss(String mss) {
		this.mss = mss;
	}

	
	public void setPgw(String pgw) {
		this.pgw = pgw;
	}

	

	public void setSgsn(String sgsn) {
		this.sgsn = sgsn;
	}



	public void setSgw(String sgw) {
		this.sgw = sgw;
	}

	
	public void setSoftSwitch(String softSwitch) {
		this.softSwitch = softSwitch;
	}

	

	public void setStp(String stp) {
		this.stp = stp;
	}


	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}


	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}


	public String getVersionId() {
		return versionId;
	}


	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}


	public String getPreCfg() {
		return preCfg;
	}


	public void setPreCfg(String preCfg) {
		this.preCfg = preCfg;
	}

	@Column(name = "OPERATOR_NAME")
	public String getOperatorName() {
		return operatorName;
	}


	public void setOperatorName(String operatorName) {
		this.operatorName = operatorName;
	}
	@Transient
	public Set<FunctionalRole> getFunctionalRoles() {
		return functionalRoles;
	}

	public void setFunctionalRoles(Set<FunctionalRole> functionalRoles) {
		this.functionalRoles = functionalRoles;
	}
	
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	@Override
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	
}
