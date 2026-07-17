package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "UCMDB_VERTEX_VW")
public class InvPassiveElement extends Followed {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private String name;
	private String siteName;
	private String siteObjectId;
	private Double siteLat;
	private Double siteLong;
	private String siteId;
	private String categoryName;
	private String categoryId;
	private String versionId;
	private String passiveElementStatus;
	private String passiveElementStatusName;
	private String dtype;
	private String parentName;
	private String vertexParent;
	private String manufacturerName;
	private String manufacturerId;
	
	private Set<PassiveElementAttributeTypeValue> attributes=new HashSet<PassiveElementAttributeTypeValue>();
	
	@Id
	@Column(name = "VERTEXID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name = "SITE")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String site) {
		this.siteId = site;
	}

	@PropertyUI(displayName = "Category", order = 1)
	@Column(name = "TYPE_NAME")
	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String typeName) {
		this.categoryName = typeName;
	}

	@Column(name = "VERTEXTYPE")
	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Column(name = "SITE_LAT")
	public Double getSiteLat() {
		return this.siteLat;
	}

	@Column(name = "SITE_LONG")
	public Double getSiteLong() {
		return this.siteLong;
	}

	public void setSiteLat(Double siteLat) {
		this.siteLat = siteLat;
	}

	public void setSiteLong(Double siteLong) {
		this.siteLong = siteLong;
	}

	@Transient
	public InvSite getInvSite() {
		if(getSiteId()!=null) {
		InvSite invSite = new InvSite();
		invSite.setId(getSiteId());
		invSite.setObjectId(getSiteObjectId());
		invSite.setName(getSiteName());
		return invSite;
		}
		return null;
	}

	public void setInvSite(InvSite invSite) {
		if (invSite != null) {
			setSiteId(invSite.getId());
			setSiteObjectId(invSite.getObjectId());
			setSiteName(invSite.getName());
			setSiteLong(invSite.getLongitude());
			setSiteLat(invSite.getLatitude());
		}
	}

	@Transient
	public PassiveElementStatus getInvNetStatus() {
		if(getPassiveElementStatus()!=null) {
			PassiveElementStatus netStatus = new PassiveElementStatus();

			netStatus.setId(getPassiveElementStatus());
			netStatus.setName(getPassiveElementStatusName());
			return netStatus;
		}
		return null;
	}

	public void setInvNetStatus(PassiveElementStatus netStatus) {
		if (netStatus != null) {
			setPassiveElementStatus(netStatus.getId());
			setPassiveElementStatusName(netStatus.getName());
		}
	}

	@Column(name = "PE_STATUS_ID", nullable = true, insertable = true, updatable = true)
	public String getPassiveElementStatus() {
		return passiveElementStatus;
	}

	public void setPassiveElementStatus(String passiveElementStatus) {
		this.passiveElementStatus = passiveElementStatus;
	}

	@Column(name = "STATUS_NAME", nullable = true, insertable = true, updatable = true)
	public String getPassiveElementStatusName() {
		return passiveElementStatusName;
	}

	public void setPassiveElementStatusName(String passiveElementStatus) {
		this.passiveElementStatusName = passiveElementStatus;
	}

	@Column(name = "DTYPE", insertable = false, updatable = false)
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}

	@Column(name = "PARENT_NAME")
	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	@Column(name = "VERTEXPARENT")
	public String getVertexParent() {
		return vertexParent;
	}

	public void setVertexParent(String vertexParent) {
		this.vertexParent = vertexParent;
	}

	@Column(name = "MANUFACTURER")
	public String getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Transient
	public InvPassiveElement getVertexParentNode() {
		if(getVertexParent()!=null) {
			InvPassiveElement parent = new InvPassiveElement();
			parent.setName(getParentName());
			parent.setVertexParent(getVertexParent());
			return parent;
		}
		return null;
	}

	public void setVertexParentNode(InvPassiveElement vertexParent) {
		if (vertexParent != null) {
			setParentName(vertexParent.getName());
			setVertexParent(vertexParent.getId());
		}
	}

	@Transient
	public InvPassiveCategory getInvVertexType() {



		if(getCategoryId()!=null) {

			InvPassiveCategory type = new InvPassiveCategory();
			type.setId(getCategoryId());
			type.setName(getCategoryName());
			return type;
		}
		return null;
	}

	public void setInvVertexType(InvPassiveCategory type) {
		if (type != null) {
			setCategoryName(type.getName());
			setCategoryId(type.getId());
		}
	}

	@Transient
	public InvManufacturer getInvManufacturer() {
		InvManufacturer type = new InvManufacturer();
		type.setName(getManufacturerName());
		type.setId(getManufacturerId());
		return type;
	}

	public void setInvManufacturer(InvManufacturer manuf) {
		if (manuf != null) {
			setManufacturerId(manuf.getId());
			setManufacturerName(manuf.getName());
		}
	}
	@Transient
	public Set<PassiveElementAttributeTypeValue> getAttributes() {
		return attributes;
	}
	public void setAttributes(Set<PassiveElementAttributeTypeValue> attributes) {
		this.attributes = attributes;
	}
}
