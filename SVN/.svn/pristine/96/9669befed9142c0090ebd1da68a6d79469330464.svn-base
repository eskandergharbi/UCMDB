package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;

@Entity
@Table(name = "accessories_feedertype")
public class FeederType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1140170989627633421L;

	private String model;
	private Float diameter; // Diameter [mm]
	
	//private Set<FeederTypeBand> feederBands = new HashSet<FeederTypeBand>();
	
	public FeederType() {
		super();
	}
	
	@Id
	@Column(name = "feedertypeid", nullable = false)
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
	
	@Column(name = "model")
	public String getModel() {
		return model;
	}


	public void setModel(String model) {
		this.model = model;
	}

	@Column(name = "diameter")
	public Float getDiameter() {
		return diameter;
	}


	public void setDiameter(Float diameter) {
		this.diameter = diameter;
	}
	
	/*@OneToMany(fetch = FetchType.EAGER, mappedBy = "feederType",orphanRemoval=true)
	@Cascade({CascadeType.ALL})
	public Set<FeederTypeBand> getFeederBands() {
		return feederBands;
	}
	
	public void setFeederBands(Set<FeederTypeBand> feederBands) {
		this.feederBands = feederBands;
	}*/
	
	
	public void copyData(FeederType clientType) {
		setName(clientType.getName());
		setModel(clientType.getModel());
		setDiameter(clientType.getDiameter());
		//setFeederBands(clientType.getFeederBands());
	}

}
