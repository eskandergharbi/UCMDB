package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_SGW_TYPE_VW")
public class SgwType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1241990066571868544L;
	private Double maxNbThroughput;
	
	@Id
	@Column(name = "TYPE_ID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "MAXNBTHROUGHPUT")
	public Double getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Double maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}
}
