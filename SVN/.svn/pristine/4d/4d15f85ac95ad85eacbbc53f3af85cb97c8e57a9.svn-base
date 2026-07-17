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
@Table(name = "HLR_VW")
public class InvHlr  extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4582192234118576936L;
	
	private String elementNodeId;
	private Integer maxNbSubscribers;
	
	private Set<InvNode> servedMssMsc =new HashSet<InvNode>();
	private Set<InvNode> servedSgsn =new HashSet<InvNode>();
	private Set<InvNode> servedGgsn =new HashSet<InvNode>();
 	
	
	@Id
	@Column(name = "HLRID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "HLR ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "HLR Name", order = 1)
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
	@PropertyUI(displayName = "HLR Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		// TODO Auto-generated method stub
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

	public Integer getMaxNbSubscribers() {
		return maxNbSubscribers;
	}

	public void setMaxNbSubscribers(Integer maxNbSubscribers) {
		this.maxNbSubscribers = maxNbSubscribers;
	}

	@Column(name = "MANUFACTURER_NAME")
	@Override
	public String getManufacturerName() {
 		return super.getManufacturerName();
	} 
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public Set<InvNode> getServedMssMsc() {
		return servedMssMsc;
	}

	public void setServedMssMsc(Set<InvNode> servedMssMsc) {
		this.servedMssMsc = servedMssMsc;
	}

	@Transient
	public Set<InvNode> getServedSgsn() {
		return servedSgsn;
	}

	public void setServedSgsn(Set<InvNode> servedSgsn) {
		this.servedSgsn = servedSgsn;
	}

	@Transient
	public Set<InvNode> getServedGgsn() {
		return servedGgsn;
	}

	public void setServedGgsn(Set<InvNode> servedGgsn) {
		this.servedGgsn = servedGgsn;
	}
	
	@Override
	@Column(name = "HLRTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
}
