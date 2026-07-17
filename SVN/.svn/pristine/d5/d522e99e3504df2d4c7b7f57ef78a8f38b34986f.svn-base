package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "CSSERVICE")
public class CsService extends Service {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Boolean availableWith3G = false;
	private Boolean availableWithGsm = false;
	private String id;
	private String name;
	
	// Constructors
	
	/** Default Constructor */
	public CsService() {
		super();
	}
	
	/** Minimal Constructor */
	public CsService(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "CsServiceID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//	
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "AvailableWith3G")
	public Boolean isAvailableWith3G() {
		return availableWith3G;
	}
	
	public void setAvailableWith3G(Boolean availableWith3G) {
		this.availableWith3G = availableWith3G;
	}
	
	@Column(name = "AvailableWithGsm")
	public Boolean isAvailableWithGsm() {
		return availableWithGsm;
	}
	
	public void setAvailableWithGsm(Boolean availableWithGsm) {
		this.availableWithGsm = availableWithGsm;
	}
	
}