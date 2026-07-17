package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_GGSN_TYPE_VW")
public class GgsnType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 811001341367912856L;
	private Integer maxNbThroughput;
	
	@Id
	@Column(name = "type_id")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "MaxNbThroughput")
	public Integer getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Integer maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}
}
