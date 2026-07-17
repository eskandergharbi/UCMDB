package com.nettom.ace.ucmdb.domain.model.ddf;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity
public class DdfMagazine extends Magazine {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public enum MagazineType {
		
		Vertical, Horizontal
	}
	
	public enum E1ConnectorType {
		
		OHM75, OHM120_LSA, OHM120_RJ48;
		
		public String toString() {
			
			switch (this)
			{
				case OHM75:
					return "75 OHM";
				case OHM120_LSA:
					return "120 OHM LSA";
				case OHM120_RJ48:
					return "120 OHM RJ48";
				default:
					return "unknown connector type!";
			}
		}
		
		public static E1ConnectorType valueOfE1Connector(String s) {
			
			if("75 OHM".equals(s))
				return OHM75;
			else if("120 OHM LSA".equals(s))
				return OHM120_LSA;
			else if("120 OHM RJ48".equals(s))
				return OHM120_RJ48;
			else
				throw new RuntimeException("Unknown connector type");
		}
	}
	
	private NodeInterfaceType portType = NodeInterfaceType.E1;
	private E1ConnectorType connectorType = E1ConnectorType.OHM75;
	
	private List<DdfPort> ports = new ArrayList<DdfPort>();

	/** default constructor */
	public DdfMagazine() {
	}
	
	/** minimal constructor */
	public DdfMagazine(String id) {
		this.id = id;
	}
	
	@Column(name = "portType")
	@Enumerated(EnumType.STRING)
	public NodeInterfaceType getPortType() {
		return portType;
	}
	
	public void setPortType(NodeInterfaceType portType) {
		this.portType = portType;
	}
	
	@Column(name = "connectorType")
	@Enumerated(EnumType.STRING)
	public E1ConnectorType getConnectorType() {
		return connectorType;
	}
	
	public void setConnectorType(E1ConnectorType connectorType) {
		this.connectorType = connectorType;
	}
	
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "magazineId", insertable = false, updatable = false)
	public List<DdfPort> getPorts() {
		return ports;
	}
	
	public void setPorts(List<DdfPort> ports) {
		this.ports = ports;
	}
}