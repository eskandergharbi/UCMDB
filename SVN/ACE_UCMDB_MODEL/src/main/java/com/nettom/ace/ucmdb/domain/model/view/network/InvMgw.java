package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "MGW_VW")
public class InvMgw extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4067093120106961036L;
	private String softwareVersion;
 	// Dimensionning
	private Integer mgwBhca;// MGW BHCA
	private Integer simCallsMgw;// Simultaneous Calls per MGW
	private Float maxNbErlangs;// Max # Erlangs
	private String elementNodeId;
	private Set<InvNode> servingMss =new HashSet<InvNode>();
	private Set<InvNode> servingMgw =new HashSet<InvNode>();
	private Set<InvNode> servingBsc =new HashSet<InvNode>();
	private Set<InvNode> servingRnc =new HashSet<InvNode>();
	

	@Id
	@Column(name = "MGWID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@PropertyUI(displayName = "MGW ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	

	@PropertyUI(displayName = "MGW Name", order = 1)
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
	
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
 
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	@Override
	@PropertyUI(displayName = "MGW Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
 		return super.getTypeName();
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
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
 		return super.getNetStatusName();
	}
	
	@Column(name = "SoftwareVersion", length = 100)
	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	@Column(name = "MGWBHCA", length = 100)
	public Integer getMgwBhca() {
		return mgwBhca;
	}
	public void setMgwBhca(Integer mgwBhca) {
		this.mgwBhca = mgwBhca;
	}
	
	@Column(name = "SIMCALLSMGW", length = 100)
	public Integer getSimCallsMgw() {
		return simCallsMgw;
	}

	public void setSimCallsMgw(Integer simCallsMgw) {
		this.simCallsMgw = simCallsMgw;
	}
	
	@Column(name = "MAXNBERLANGS", length = 100)
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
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

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Transient
	@Override
	public PossibleNodeType getNodeType() {
 		return PossibleNodeType.MGW;
	}

	@Transient
	public Set<InvNode> getServingMss() {
		return servingMss;
	}

	public void setServingMss(Set<InvNode> servingMss) {
		this.servingMss = servingMss;
	}

	@Transient
	public Set<InvNode> getServingMgw() {
		return servingMgw;
	}

	public void setServingMgw(Set<InvNode> servingMgw) {
		this.servingMgw = servingMgw;
	}

	@Transient
	public Set<InvNode> getServingBsc() {
		return servingBsc;
	}

	public void setServingBsc(Set<InvNode> servingBsc) {
		this.servingBsc = servingBsc;
	}

	@Transient
	public Set<InvNode> getServingRnc() {
		return servingRnc;
	}
	@Override
	@Column(name = "MGWTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}

	public void setServingRnc(Set<InvNode> servingRnc) {
		this.servingRnc = servingRnc;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	
}
