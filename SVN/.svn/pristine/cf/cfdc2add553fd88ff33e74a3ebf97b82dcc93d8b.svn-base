package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "UCMDB_RANBS_VW")
public class InvRanBsNode extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4678234823036785181L;
	// Attributes
	private String softwareVersion;
	private String additionalInformation;
	private String technologySupported;
	private String elementNodeId;
	
	private InvBts role2G;
	private InvNodeB role3G;
	private InvENodeB role4G;
	

	@Id
	@Column(name = "RANBSID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return objectId;
	}
	
	@PropertyUI(displayName = "SRAN-BS Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return this.name;
	}

	
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Override
 	@Column(name = "SITE_ID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "SRAN-BS Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}
	
	@PropertyUI(displayName = "Software Version", order = 4)
	@Column(name = "SOFTWAREVERSION")
	public String getSoftwareVersion() {
		return softwareVersion;
	}
	
	@PropertyUI(displayName = "Technology Supported", order = 5)
	@Column(name = "TECHNOLOGYSUPPORTED")
	public String getTechnologySupported() {
		return technologySupported;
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
	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	@Override
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return super.getSiteName();
	}
	

	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
 	public String getSiteObjectId() {
 		return siteObjectId;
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

	@Transient
	@Override
	public PossibleNodeType getNodeType() {
 		return PossibleNodeType.RanBs;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	
	public String getAdditionalInformation() {
		return additionalInformation;
	}

	public void setAdditionalInformation(String additionalInformation) {
		this.additionalInformation = additionalInformation;
	}

	

	public void setTechnologySupported(String technologySupported) {
		this.technologySupported = technologySupported;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "RANBSTYPEID")
	@Override
	public String getTypeId() {
 		return typeId;
	}
	@Transient
	public InvBsc getParentNode() {
		InvBsc parentNode = new InvBsc();
		parentNode.setId(getParentNodeId());
		parentNode.setObjectId(getParentNodeObjectId());
		return parentNode;
	}

	public void setParentNode(InvBsc invNode) {
		if(invNode!=null) {
			setParentNodeId(invNode.getId());
			setParentNodeObjectId(invNode.getObjectId());
		}
	}
	@Transient
	public InvBts getRole2G() {
		return role2G;
	}
	public void setRole2G(InvBts role2g) {
		role2G = role2g;
	}
	@Transient
	public InvNodeB getRole3G() {
		return role3G;
	}
	public void setRole3G(InvNodeB role3g) {
		role3G = role3g;
	}
	@Transient
	public InvENodeB getRole4G() {
		return role4G;
	}
	public void setRole4G(InvENodeB role4g) {
		role4G = role4g;
	}
	
	@Override
	@Column(name = "MANUFACTUER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
}
