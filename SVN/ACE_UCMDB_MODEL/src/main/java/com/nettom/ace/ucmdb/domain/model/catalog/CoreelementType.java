package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.CoreElementTypeCategory;

@Entity
@Table(name = "UCMDB_COREELEMENT_TYPE_VW")
public class CoreelementType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1979477954626589490L;

	@Column(name = "type_category")
	@Override
	public String getTypeCategory() {
 		return super.getTypeCategory();
	}
	

	@Transient
	public CoreElementTypeCategory getCoreElementTypeCategory() {
	    return typeCategory == null ? null : CoreElementTypeCategory.valueOf(typeCategory);
	}
}
