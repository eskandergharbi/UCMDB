package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlType;

@Entity
@Table(name = "combinertype")
public class CombinerType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8025564697585527030L;
	
	private String model;
	private Float depth; // Depth [mm]
	private Float weight;// Weight [kg]
	private Float height; // Height [mm]
	private Float width; // Width [mm]
	private String tempRange; // Temperature range
	private ConnectorType connectorType; // Type of connector
	private Float impedance; // Impedance [Ohm]
	private Integer nmbOfports; // Number of ports
	private Float maxInputPower;// Max input power [dB]
	private Float isolation;// Isolation [dB]
	private Float bandSeperation;//Band separation [MHz]
	
	//private Set<CombinerTypeBand> combinerBands = new HashSet<CombinerTypeBand>();
	
	public CombinerType() {
		super();
	}

	@Id
	@Column(name = "combinertypeid", nullable = false)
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
	
	@Column(name = "depth")
	public Float getDepth() {
		return depth;
	}

	public void setDepth(Float depth) {
		this.depth = depth;
	}
	
	@Column(name = "weight")
	public Float getWeight() {
		return weight;
	}

	public void setWeight(Float weight) {
		this.weight = weight;
	}
	
	@Column(name = "height")
	public Float getHeight() {
		return height;
	}

	public void setHeight(Float height) {
		this.height = height;
	}
	
	@Column(name = "width")
	public Float getWidth() {
		return width;
	}

	public void setWidth(Float width) {
		this.width = width;
	}
	
	@Column(name = "tempRange")
	public String getTempRange() {
		return tempRange;
	}

	public void setTempRange(String tempRange) {
		this.tempRange = tempRange;
	}
	
	@Column(name = "connectorType")
	public ConnectorType getConnectorType() {
		return connectorType;
	}

	public void setConnectorType(ConnectorType connectorType) {
		this.connectorType = connectorType;
	}
	
	@Column(name = "impedance")
	public Float getImpedance() {
		return impedance;
	}

	public void setImpedance(Float impedance) {
		this.impedance = impedance;
	}
	
	@Column(name = "nmbOfports")
	public Integer getNmbOfports() {
		return nmbOfports;
	}
	
	public void setNmbOfports(Integer nmbOfports) {
		this.nmbOfports = nmbOfports;
	}
	
	@Column(name = "maxInputPower")
	public Float getMaxInputPower() {
		return maxInputPower;
	}
	
	public void setMaxInputPower(Float maxInputPower) {
		this.maxInputPower = maxInputPower;
	}
	
	@Column(name = "isolation")
	public Float getIsolation() {
		return isolation;
	}

	public void setIsolation(Float isolation) {
		this.isolation = isolation;
	}
	
	@Column(name = "bandSeperation")
	public Float getBandSeperation() {
		return bandSeperation;
	}

	public void setBandSeperation(Float bandSeperation) {
		this.bandSeperation = bandSeperation;
	}
	
	/*@OneToMany(fetch = FetchType.EAGER, mappedBy = "combinerType",orphanRemoval=true)
	@Cascade({CascadeType.ALL})
	public Set<CombinerTypeBand> getCombinerBands() {
		return combinerBands;
	}
	
	public void setCombinerBands(Set<CombinerTypeBand> combinerBands) {
		this.combinerBands = combinerBands;
	}*/
	
	@XmlType(namespace="combiner-connector-type")
	public enum ConnectorType {
		Male, Female
	}
	
	public void copyData(CombinerType clientType) {
		setName(clientType.getName());
		setModel(clientType.getModel());
		setHeight(clientType.getHeight());
		setWeight(clientType.getWeight());
		setWidth(clientType.getWidth());
		setDepth(clientType.getDepth());
		setTempRange(clientType.getTempRange());
		setConnectorType(clientType.getConnectorType());
		setNmbOfports(clientType.getNmbOfports());
		setImpedance(clientType.getImpedance());
		setMaxInputPower(clientType.getMaxInputPower());
		setBandSeperation(clientType.getBandSeperation());
		setIsolation(clientType.getIsolation());
		
		//setCombinerBands(clientType.getCombinerBands());
	}

}
