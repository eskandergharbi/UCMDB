package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_ADM_TYPE_VW")
public class AdmType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6621145135168979390L;
	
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
