package com.nettom.ace.ucmdb.domain.model.catalog;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;

@Entity
@Table(name = "UCMDB_MULTITECHNOLOGYACCESS_TYPE_VW")
public class MultiTechnologyAccessType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3474324104551757738L;
	
	@Column(name = "type_category")
	@Override
	public String getTypeCategory() {
 		return super.getTypeCategory();
	}
	

	@Transient
	public MTATypeCategory getMTATypeCategory() {
	    return typeCategory == null ? null : MTATypeCategory.valueOf(typeCategory);
	}

	
}
