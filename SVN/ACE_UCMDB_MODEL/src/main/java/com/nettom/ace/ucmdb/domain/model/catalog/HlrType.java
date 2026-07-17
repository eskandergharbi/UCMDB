package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_HLR_TYPE_VW")
public class HlrType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1474540286660623798L;
	private Integer maxNbSubscribers;
	
	@Id
	@Column(name = "type_id")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "MAXNBSUBSCRIBERS")
	public Integer getMaxNbSubscribers() {
		return maxNbSubscribers;
	}

	public void setMaxNbSubscribers(Integer maxNbSubscribers) {
		this.maxNbSubscribers = maxNbSubscribers;
	}
}
