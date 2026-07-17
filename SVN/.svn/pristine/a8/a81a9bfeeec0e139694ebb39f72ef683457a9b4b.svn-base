package com.nettom.ace.ucmdb.domain.model.catalog.transmission;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
public class NonLeasedLineLink extends TransmissionLinkType implements IElementWithAdditionalInfo, NptObjectEntry{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Float range = 1f;
	
	// Constructors
	
	/** default constructor */
	public NonLeasedLineLink() {
	}
	
	/** minimal constructor */
	public NonLeasedLineLink(String id) {
		this.id = id;
	}
	
	@Column(name = "DISTANCE")
	public Float getRange() {
		return range;
	}
	
//	@NEPEditable(captionKey = "Range", exportModules = {
//			@AnnotaionBundleEntry(module = NEPBundles.npt, order = 12) }, importModules = {
//					@AnnotaionBundleEntry(module = NEPBundles.npt, order = 12) })
	public void setRange(Float range) {
		this.range = range;
	}
	
	@Override
	@Transient
	public boolean isInternalLink() {
		return false;
	}
	
	@Override
	@Transient
	public boolean isLeasedLineLink() {
		return false;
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
	
	
}