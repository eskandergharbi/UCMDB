package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_WDM_TYPE_VW")
public class WdmType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8307083259866865915L;

	private Boolean aggregationCapability = false;
	
	@Column(name = "AggregationCapability")
	public Boolean getAggregationCapability() {
		if(aggregationCapability == null)
			return false;
		return aggregationCapability;
	}
	
	public void setAggregationCapability(Boolean aggregationCapability) {
		this.aggregationCapability = aggregationCapability;
	}

}
