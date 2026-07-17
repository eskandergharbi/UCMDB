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

@Entity
@Table(name = "GGSN_VW")
public class InvGgsn extends InvNode{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6572799545116534398L;
	
	private Long nbSimActiveGprsUsers100;
	private Long nbSimActiveGprsUsers95;
	private Long nbSimActiveGprsUsers98;
	private Float gprsDlTrputSimulation100;
	private Float gprsDlTrputSimulation95;
	private Float gprsDlTrputSimulation98;

	private Long nbSimUmtsPsUsers100;
	private Long nbSimUmtsPsUsers95;
	private Long nbSimUmtsPsUsers98;
	private Float psDlTrput100;
	private Float psDlTrput95;
	private Float psDlTrput98;
	private Long nbSimHsdpaUsers100;
	private Long nbSimHsdpaUsers95;
	private Long nbSimHsdpaUsers98;
	private String elementNodeId;

	private Integer maxNbThroughput;
	private String manufacturerName;
	private String dType;
 
	private Set<InvNode> servedHlrHss = new HashSet<InvNode>();
	private Set<InvNode> servedSgsn = new HashSet<InvNode>();
	
	@Id
	@Column(name = "GGSNID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "GGSN ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "GGSN Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}


	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@PropertyUI(displayName = "GGSN Type", order = 2)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@PropertyUI(displayName = "Site ID", order = 3)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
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
	
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
 
	public void setSiteName(String siteName) {
		this.siteName = siteName;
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

	
	public Long getNbSimActiveGprsUsers100() {
		return nbSimActiveGprsUsers100;
	}

	public void setNbSimActiveGprsUsers100(Long nbSimActiveGprsUsers100) {
		this.nbSimActiveGprsUsers100 = nbSimActiveGprsUsers100;
	}

	public Long getNbSimActiveGprsUsers95() {
		return nbSimActiveGprsUsers95;
	}

	public void setNbSimActiveGprsUsers95(Long nbSimActiveGprsUsers95) {
		this.nbSimActiveGprsUsers95 = nbSimActiveGprsUsers95;
	}

	public Long getNbSimActiveGprsUsers98() {
		return nbSimActiveGprsUsers98;
	}

	public void setNbSimActiveGprsUsers98(Long nbSimActiveGprsUsers98) {
		this.nbSimActiveGprsUsers98 = nbSimActiveGprsUsers98;
	}

	public Float getGprsDlTrputSimulation100() {
		return gprsDlTrputSimulation100;
	}

	public void setGprsDlTrputSimulation100(Float gprsDlTrputSimulation100) {
		this.gprsDlTrputSimulation100 = gprsDlTrputSimulation100;
	}

	public Float getGprsDlTrputSimulation95() {
		return gprsDlTrputSimulation95;
	}

	public void setGprsDlTrputSimulation95(Float gprsDlTrputSimulation95) {
		this.gprsDlTrputSimulation95 = gprsDlTrputSimulation95;
	}

	public Float getGprsDlTrputSimulation98() {
		return gprsDlTrputSimulation98;
	}

	public void setGprsDlTrputSimulation98(Float gprsDlTrputSimulation98) {
		this.gprsDlTrputSimulation98 = gprsDlTrputSimulation98;
	}

	public Long getNbSimUmtsPsUsers100() {
		return nbSimUmtsPsUsers100;
	}

	public void setNbSimUmtsPsUsers100(Long nbSimUmtsPsUsers100) {
		this.nbSimUmtsPsUsers100 = nbSimUmtsPsUsers100;
	}

	public Long getNbSimUmtsPsUsers95() {
		return nbSimUmtsPsUsers95;
	}

	public void setNbSimUmtsPsUsers95(Long nbSimUmtsPsUsers95) {
		this.nbSimUmtsPsUsers95 = nbSimUmtsPsUsers95;
	}

	public Long getNbSimUmtsPsUsers98() {
		return nbSimUmtsPsUsers98;
	}

	public void setNbSimUmtsPsUsers98(Long nbSimUmtsPsUsers98) {
		this.nbSimUmtsPsUsers98 = nbSimUmtsPsUsers98;
	}

	public Float getPsDlTrput100() {
		return psDlTrput100;
	}

	public void setPsDlTrput100(Float psDlTrput100) {
		this.psDlTrput100 = psDlTrput100;
	}

	public Float getPsDlTrput95() {
		return psDlTrput95;
	}

	public void setPsDlTrput95(Float psDlTrput95) {
		this.psDlTrput95 = psDlTrput95;
	}

	public Float getPsDlTrput98() {
		return psDlTrput98;
	}

	public void setPsDlTrput98(Float psDlTrput98) {
		this.psDlTrput98 = psDlTrput98;
	}

	public Long getNbSimHsdpaUsers100() {
		return nbSimHsdpaUsers100;
	}

	public void setNbSimHsdpaUsers100(Long nbSimHsdpaUsers100) {
		this.nbSimHsdpaUsers100 = nbSimHsdpaUsers100;
	}

	public Long getNbSimHsdpaUsers95() {
		return nbSimHsdpaUsers95;
	}

	public void setNbSimHsdpaUsers95(Long nbSimHsdpaUsers95) {
		this.nbSimHsdpaUsers95 = nbSimHsdpaUsers95;
	}

	public Long getNbSimHsdpaUsers98() {
		return nbSimHsdpaUsers98;
	}

	public void setNbSimHsdpaUsers98(Long nbSimHsdpaUsers98) {
		this.nbSimHsdpaUsers98 = nbSimHsdpaUsers98;
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "MAXNBTHROUGHPUT")
	public Integer getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Integer maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}

	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public Set<InvNode> getServedHlrHss() {
		return servedHlrHss;
	}

	public void setServedHlrHss(Set<InvNode> servedHlrHss) {
		this.servedHlrHss = servedHlrHss;
	}

	@Transient
	public Set<InvNode> getServedSgsn() {
		return servedSgsn;
	}

	public void setServedSgsn(Set<InvNode> servedSgsn) {
		this.servedSgsn = servedSgsn;
	}

	@Override
	@Column(name = "GGSNTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
	
}
