package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlType;

@Entity
@Table(name = "splittertype")
public class SplitterType extends NodeType  {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4138688515359023797L;
	
	private String model;
	private Float depth; // Depth [mm]
	private Float weight;// Weight [kg]
	private Float height; // Height [mm]
	private Float width; // Width [mm]
	private String tempRange; // Temperature range
	private Boolean dirCoupler;//Directional Coupler : By default: false
	private Integer nmbOfports; // Number of ports : If it is a directional coupler this will be only 2
	private Float impedance; // Impedance [Ohm]
	private ConnectorType connectorType; // Type of connector
	
	//private Set<SplitterTypeBand> splitterBands = new HashSet<SplitterTypeBand>();
	
	
	public SplitterType() {
		super();
	}

	@Id
	@Column(name = "Splittertypeid", nullable = false)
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
	
	@Column(name = "connectorType")
	@Enumerated(EnumType.STRING)
	public ConnectorType getConnectorType() {
		return connectorType;
	}
	
	public void setConnectorType(ConnectorType connectorType) {
		this.connectorType = connectorType;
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
	
	@Column(name = "dirCoupler")
	public Boolean getDirCoupler() {
		return dirCoupler;
	}

	public void setDirCoupler(Boolean dirCoupler) {
		this.dirCoupler = dirCoupler;
	}
	
	@Column(name = "nmbOfports")
	public Integer getNmbOfports() {
		return nmbOfports;
	}

	public void setNmbOfports(Integer nmbOfports) {
		this.nmbOfports = nmbOfports;
	}
	
	@Column(name = "impedance")
	public Float getImpedance() {
		return impedance;
	}

	public void setImpedance(Float impedance) {
		this.impedance = impedance;
	}
	
	/*@OneToMany(fetch = FetchType.EAGER, mappedBy = "splitterType",orphanRemoval=true)
	@Cascade({CascadeType.ALL})
	public Set<SplitterTypeBand> getSplitterBands() {
		return splitterBands;
	}
	
	public void setSplitterBands(Set<SplitterTypeBand> splitterBands) {
		this.splitterBands = splitterBands;
	}*/
	
	@XmlType(namespace="splitter-connector-type")
	public enum ConnectorType {
		Male, Female
	}
	
	public void copyData(SplitterType clientType) {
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
		setDirCoupler(clientType.getDirCoupler());
		
		//setSplitterBands(clientType.getSplitterBands());
	}

}
