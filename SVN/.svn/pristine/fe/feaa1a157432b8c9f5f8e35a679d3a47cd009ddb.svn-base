package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;

@Entity
@Table(name = "UCMDB_ONT_TYPE_VW")
public class OntType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1028794805307472803L;
	private String category;
	
	@Column(name="CATEGORY")
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	@Transient
	public OntTypeCategory getOntTypeCategory() {
		return category!=null ? OntTypeCategory.valueOf(category) : null;
	}

	
}
