package com.nettom.ace.ucmdb.domain.model.catalog.transmission;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
public class LeasedLineOfferedCapacity extends TransmissionLinkType {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private LeasedLineCatalog leasedLineCatalog;
	
	// Constructors
	
	/** default constructor */
	public LeasedLineOfferedCapacity() {
	}
	
	/** minimal constructor */
	public LeasedLineOfferedCapacity(String id) {
		super(id);
	}
	
	// Property accessors
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LLCatalogID")
	@XmlIDREF
	public LeasedLineCatalog getLeasedLineCatalog() {
		return leasedLineCatalog;
	}
	
//	@NEPEditable(captionKey = "Leased Line Catalog", exportModules = { @AnnotaionBundleEntry(module = NEPBundles.npt, order = 12) }, importModules = {
//	        @AnnotaionBundleEntry(module = NEPBundles.npt, order = 12) })
	public void setLeasedLineCatalog(LeasedLineCatalog leasedLineCatalog) {
		this.leasedLineCatalog = leasedLineCatalog;
	}
	
	
	@Override
	@Transient
	public boolean isInternalLink() {
		return false;
	}
	
	@Override
	@Transient
	public boolean isLeasedLineLink() {
		return true;
	}
	
}
