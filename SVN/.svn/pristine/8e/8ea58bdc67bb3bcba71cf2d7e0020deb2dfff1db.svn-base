package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;

@Entity
@Table(name = "UCMDB_ODFTYPE_VW")
public class OdfType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2540383271670423974L;
	
	@Id
	@Column(name = "TYPE_ID")
	@Override
	public String getId() {
		return super.getId();
	}

	
	@Override
	public void setTypeCategory(String typeCategory) {
		super.setTypeCategory(typeCategory);
	}
	@Override
	public String getName() {
		return super.getName();
	}
	
	@Override
	public void setName(String name) {
		super.setName(name);
	}
		

	@Column(name = "CATEGORY")
	@Override
	public String getTypeCategory() {
 		return typeCategory;
	}
	
	@Transient
	public FiberDistributionCategoryType getODFTypeCategory() {
		return typeCategory != null ? FiberDistributionCategoryType.valueOf(typeCategory) : null;
	}
	
}
