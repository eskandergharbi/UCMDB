package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "UCMDB_MANUFACTURER_VW")
public class InvManufacturer extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected String name;
	protected String catalogId;
	protected boolean isDefault;
	private String shortName;
	private String address;
	private String email;
	private String phone;
	private String vendorTypeId;
	private ActivationStatus activationStatus;
	// Constructors

	/** default constructor */
	public InvManufacturer() {
	}

	public InvManufacturer(String name, boolean isDefault, String shortName, String address, String email, String phone,
			String vendorTypeId, ActivationStatus activationStatus) {
		this.name = name;
		this.isDefault = isDefault;
		this.shortName = shortName;
		this.address = address;
		this.email = email;
		this.phone = phone;
		this.vendorTypeId = vendorTypeId;
		this.activationStatus = activationStatus;
	}

	/** minimal constructor */
	public InvManufacturer(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "ManufacturerID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

//		@ManyToOne(fetch = FetchType.LAZY)
//		@JoinColumn(name = "CatalogID")
//		@XmlIDREF
//		public NpsCatalog getCatalog() {
//			return this.catalog;
//		}
	//
//		public void setCatalog(NpsCatalog catalog) {
//			this.catalog = catalog;
//		}

	@Column(name = "CatalogID")
	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}

	@Column(name = "isDefault")
	public boolean isDefault() {
		return isDefault;
	}

	public void setDefault(boolean isDefault) {
		this.isDefault = isDefault;
	}

	@Column(name = "SHORT_NAME")
	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	@Column(name = "ADDRESS")
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Column(name = "EMAIL")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Column(name = "VENDOR_TYPE_ID")
	public String getVendorTypeId() {
		return vendorTypeId;
	}

	public void setVendorTypeId(String vendorTypeId) {
		this.vendorTypeId = vendorTypeId;
	}

	@Column(name = "PHONE")
	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Column(name = "ACTIVATION_STATUS")
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	public String toString() {
		return getName();
	}

}
