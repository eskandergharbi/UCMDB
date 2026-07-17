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
@Table(name = "HSS_VW")
public class InvHss extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3422229672726130314L;
	private String elementNodeId;

	// Dimensioning
	private Integer maxNbSubscribers;
 	private String manufacturerName;

	private Set<InvNode> servedMssMsc =new HashSet<InvNode>();
	private Set<InvNode> servedSgsn =new HashSet<InvNode>();
	private Set<InvNode> servedGgsn =new HashSet<InvNode>();
	private Set<InvNode> servedMme =new HashSet<InvNode>();

	@Id
	@Column(name = "hssid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "HSS ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	
	@PropertyUI(displayName = "HSS Name", order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@PropertyUI(displayName = "HSS Type", order = 2)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 3)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	
	@Column(name = "SITE_NAME", length = 100)
	@Override
	public String getSiteName() {
		return super.getSiteName();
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
	
	@PropertyUI(displayName = "Max # Subscribers", order = 7)
	public Integer getMaxNbSubscribers() {
		return maxNbSubscribers;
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

	

	public void setMaxNbSubscribers(Integer maxNbSubscribers) {
		this.maxNbSubscribers = maxNbSubscribers;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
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

	@Transient
	public Set<InvNode> getServedMme() {
		return servedMme;
	}

	public void setServedMme(Set<InvNode> servedMme) {
		this.servedMme = servedMme;
	}
	
	@Override
	@Column(name = "HSSTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
}
