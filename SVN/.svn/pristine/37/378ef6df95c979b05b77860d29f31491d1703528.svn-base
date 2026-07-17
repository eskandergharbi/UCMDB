package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "UCMDB_HSS_TYPE_VW")
public class HssType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -513015491884800069L;
	
	private String hssModel;
	private String transmissionStandard;
	
	//Dimensioning
	private Integer maxNbSubscribers;
	
	/** Default Constructor */
	public HssType() {
		super();
	}

	/** minimal constructor */
	
	@Id
	@Column(name = "HSSTYPEID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "MODEL")
	public String getHssModel() {
		return hssModel;
	}
	
	@Transient
	public String getModel() {	
		return getHssModel();
	}
	
	public void setHssModel(String hlrModel) {
		this.hssModel = hlrModel;
	}

	@Column(name = "MAXNBSUBSCRIBERS")
	public Integer getMaxNbSubscribers() {
		return maxNbSubscribers;
	}

	public void setMaxNbSubscribers(Integer maxNbSubscribers) {
		this.maxNbSubscribers = maxNbSubscribers;
	}
	
	@Column(name = "TRANSMISSIONSTANDARD")
	public String getTransmissionStandard() {
		return transmissionStandard;
	}
	
	public void setTransmissionStandard(String transmissionStandard) {
		this.transmissionStandard = transmissionStandard;
	}

}
