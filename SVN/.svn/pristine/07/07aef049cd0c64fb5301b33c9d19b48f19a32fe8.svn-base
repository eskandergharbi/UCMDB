package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;

@Entity
@Table(name = "UCMDB_MDFTYPE_VW")
public class CopperDistributionFrameType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1057980220666190019L;
	
	@Id
	@Column(name = "TYPE_ID")
	@Override
	public String getId() {
		return super.getId();
	}
	private boolean autoCreateBsw;
	@Override
	@Column(name = "CATEGORY")
	public String getTypeCategory() {
		return super.getTypeCategory();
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
	@Column(name = "AUTO_CREATE_BSW")
	public boolean isAutoCreateBsw() {
		return autoCreateBsw;
	}

	public void setAutoCreateBsw(boolean autoCreateBsw) {
		this.autoCreateBsw = autoCreateBsw;
	}	


	@Transient
	public CopperDistributionCategoryType getCopperDistributionCategoryType() {
	    return typeCategory == null ? null : CopperDistributionCategoryType.valueOf(typeCategory);
	}
	}

