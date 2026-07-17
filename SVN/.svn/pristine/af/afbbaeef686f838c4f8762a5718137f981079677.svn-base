package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "JUMPERTYPE")
public class JumperType extends NodeType {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String model;
	private Float length; // Length [m]
	private Float connectorAttenuation;//Connector Attenuation [dB]
	
	public JumperType() {
		super();
	}
	
	@Id
	@Column(name = "jumpertypeid", nullable = false)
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
	
	@Column(name = "length")
	public Float getLength() {
		return length;
	}
	public void setLength(Float length) {
		this.length = length;
	}
	
	
	@Column(name = "connectorAttenuation")
	public Float getConnectorAttenuation() {
		return connectorAttenuation;
	}

	public void setConnectorAttenuation(Float connectorAttenuation) {
		this.connectorAttenuation = connectorAttenuation;
	}

	public void copyData(JumperType clientType) {
		setName(clientType.getName());
		setModel(clientType.getModel());
		setLength(clientType.getLength());
		setConnectorAttenuation(clientType.getConnectorAttenuation());
		//setJumperBands(clientType.getJumperBands());
	}

}
