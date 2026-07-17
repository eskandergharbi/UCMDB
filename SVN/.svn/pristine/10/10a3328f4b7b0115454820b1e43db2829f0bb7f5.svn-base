package com.nettom.ace.ucmdb.domain.model.network.additionalInfo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */

@Entity
@Table(name = "ELEMENTADDITIONALDOCUMENT")
public class ElementAdditionalDocument extends Followed{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private byte[] documentData;
	private String versionId;
	
	// Constructors
	/** Default Constructor */
 	public ElementAdditionalDocument() {
 		super();
 	}
 	
 	/** Minimal Constructor */
 	public ElementAdditionalDocument(String id) {
 		this.id = id;
 	}
 	
 // Property accessors
 	 	
 	@Id
	@Column(name = "DocumentId", nullable = false)
	public String getId() {
		return this.id;
	}
		
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "documentData")
	@Lob
	public byte[] getDocumentData() {
		return documentData;
	}

	public void setDocumentData(byte[] document) {
		this.documentData = document;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
}
