package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;

@Entity
@Table(name = "UCMDB_ROUTER_TYPE_VW")
public class RouterType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1764279465706118735L;
	
	@Column(name = "type_category")
	@Override
	public String getTypeCategory() {
 		return super.getTypeCategory();
	}
	

	@Transient
	public RouterTypeCategory getRouterTypeCategory() {
	    return typeCategory == null ? null : RouterTypeCategory.valueOf(typeCategory);
	}


}
