package com.nettom.ace.ucmdb.domain.model.catalog.transmission;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlList;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "LSDLINECATALOG")
public class LeasedLineCatalog extends Followed implements IElementWithAdditionalInfo, NptObjectEntry{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	//private NpsCatalog catalog;
	private String catalogId;
	private String name;
	private Set<LeasedLineOfferedCapacity> leasedLineOfferedCapacities = new HashSet<LeasedLineOfferedCapacity>();
	
	// Constructors
	
	/** default constructor */
	public LeasedLineCatalog() {
	}
	
	/** minimal constructor */
	public LeasedLineCatalog(String id) {
		this.id = id;
	}
	
	// Property accessors
	
	@Id
	@Column(name = "LLCatalogID", nullable = false)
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
	
	@Column(name = "CatalogID")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	
	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "LLCatalogID")
	@XmlIDREF
	@XmlElement(name = "LeasedLineOfferedCapacity")
	@XmlList
	public Set<LeasedLineOfferedCapacity> getLeasedLineOfferedCapacities() {
		return leasedLineOfferedCapacities;
	}
	
	public void setLeasedLineOfferedCapacities(Set<LeasedLineOfferedCapacity> leasedLineOfferedCapacities) {
		this.leasedLineOfferedCapacities = leasedLineOfferedCapacities;
	}
	
	public String toString() {
		return getName();
	}
	
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementName() {
		return getName();
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementId() {
		return getId();
	}
	@Transient
	@Override
	@XmlTransient
	public String getEntryName() {
		return getId();
	}
}