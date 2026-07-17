package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_PGW_TYPE_VW")
public class PgwType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3157535341281115670L;
	private String pgwModel;
	private String transmissionStandard;
	
	//Dimensioning
	private Integer maxNbThroughput;
	
	/** Default Constructor */
	public PgwType() {
		super();
	}
	
	
	@Id
	@Column(name = "type_id", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "type_name", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
//	@Column(name = "type_model")
//	public String getPgwModel() {
//		return pgwModel;
//	}
//	
//	
//	public void setPgwModel(String pgwModel) {
//		this.pgwModel = pgwModel;
//	}

	@Column(name = "maxNbThroughput")
	public Integer getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Integer maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}
	
	@Column(name = "TransmissionStandard")
	public String getTransmissionStandard() {
		return transmissionStandard;
	}
	
	public void setTransmissionStandard(String transmissionStandard) {
		this.transmissionStandard = transmissionStandard;
	}

}
