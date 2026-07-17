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
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;

@Entity
@Table(name = "SGW_VW")
public class InvSgw extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5118264097544682878L;
	
	private VCMapping ethVCMapping;

	private String elementNodeId;
	// Dimensioning
	private Double maxNbThroughput;
 	private String ipAddress;
	private String manufacturerName;
	
	private Set<InvNode> servedENodeB =new HashSet<InvNode>();
	private Set<InvNode> servingMme =new HashSet<InvNode>();
	private Set<InvNode> connectedSgsn =new HashSet<InvNode>();
	private Set<InvNode> servingPgw =new HashSet<InvNode>();

	@Id
	@Column(name = "sgwid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "SGW ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "SGW Name", order = 1)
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

	@PropertyUI(displayName = "SGW Type", order = 2)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 3)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
 		return super.getSiteId();
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
 		return insertdate;
	}

	@Override
	public LocalDateTime getChangedate() {
		return changedate;
	}
	@Override
	@PropertyUI(displayName = "Status", order = 7)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}
	
	@Override
	@PropertyUI(displayName = "Site Name", order = 8)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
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

	
	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public Double getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Double maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	@Override
	@Column(name = "SGWTYPEID")
	public String getTypeId() {
		return super.getTypeId();
	}

	@Transient
	public Set<InvNode> getServedENodeB() {
		return servedENodeB;
	}

	public void setServedENodeB(Set<InvNode> servedENodeB) {
		this.servedENodeB = servedENodeB;
	}

	@Transient
	public Set<InvNode> getServingMme() {
		return servingMme;
	}

	public void setServingMme(Set<InvNode> servingMme) {
		this.servingMme = servingMme;
	}

	@Transient
	public Set<InvNode> getConnectedSgsn() {
		return connectedSgsn;
	}

	public void setConnectedSgsn(Set<InvNode> connectedSgsn) {
		this.connectedSgsn = connectedSgsn;
	}

	@Transient
	public Set<InvNode> getServingPgw() {
		return servingPgw;
	}

	public void setServingPgw(Set<InvNode> servingPgw) {
		this.servingPgw = servingPgw;
	}
	
	
}
