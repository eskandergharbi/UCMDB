package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;

@Entity
@Table(name = "tmbtype")
public class TmbType extends NodeType {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3459524340316466310L;
	
	private String model;
	private Float gain; // Gain [dB]
	private Float bypassLoss; // Bypass Loss [dB]
	private Float returnLoss; // Return Loss [dB]
	
	public TmbType() {
		super();
	}

	@Id
	@Column(name = "tmbtypeid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "name", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}

	@Column(name = "model")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}
	
	@Column(name = "gain")
	public Float getGain() {
		return gain;
	}

	public void setGain(Float gain) {
		this.gain = gain;
	}
	
	@Column(name = "bypassLoss")
	public Float getBypassLoss() {
		return bypassLoss;
	}

	public void setBypassLoss(Float bypassLoss) {
		this.bypassLoss = bypassLoss;
	}
	
	@Column(name = "returnLoss")
	public Float getReturnLoss() {
		return returnLoss;
	}

	public void setReturnLoss(Float returnLoss) {
		this.returnLoss = returnLoss;
	}
	
	public void copyData(TmbType clientType) {
		setName(clientType.getName());
		setModel(clientType.getModel());
		setGain(clientType.getGain());
		setBypassLoss(clientType.getBypassLoss());
		setReturnLoss(clientType.getReturnLoss());
	}
	

}
