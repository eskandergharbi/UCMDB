package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;

@Entity
@Table(name="UCMDB_IDU_TYPE_VW")
public class IduType extends NodeType{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Column(name = "TYPE_CATEGORY")
	@Override
	public String getTypeCategory() {
		return typeCategory;
	}

	@Transient
	public IduTypeCategory getIduTypeCategory() {
		return typeCategory!=null ? IduTypeCategory.valueOf(typeCategory): null;
	}


}
