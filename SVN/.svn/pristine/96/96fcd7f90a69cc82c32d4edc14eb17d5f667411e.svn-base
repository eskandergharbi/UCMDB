package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "PORT_CONNECTION")
public class PortConnection extends NepObject {

	private static final long serialVersionUID = 1L;

	// Object ID
	private String srcNeId;
	private PossibleNodeType srcNeType;
	private String srcPortKey;

	// Object ID
	private String farNeId;
	private PossibleNodeType farNeType;
	private String farPortKey;

	private PortConnectionType portConnectionType = PortConnectionType.Static_Connection;

	public enum PortConnectionType {
		Static_Connection, Description_Based;

		public String tostring() {
			switch (this) {
			case Static_Connection:
				return "Static";
			case Description_Based:
				return "Description Based";
			}
			return "Static";
		}
	}

	public PortConnection() {

	}

	public PortConnection(String srcNeId, PossibleNodeType srcNeType, String srcPortKey, String farNeId,
			PossibleNodeType farNeType, String farPortKey) {
		super();
		this.srcNeId = srcNeId;
		this.srcNeType = srcNeType;
		this.srcPortKey = srcPortKey;
		this.farNeId = farNeId;
		this.farNeType = farNeType;
		this.farPortKey = farPortKey;
	}

	public PortConnection(String srcNeId, PossibleNodeType srcNeType, String srcPortKey, String farNeId,
			PossibleNodeType farNeType, String farPortKey, PortConnectionType portConnectionType) {
		super();
		this.srcNeId = srcNeId;
		this.srcNeType = srcNeType;
		this.srcPortKey = srcPortKey;
		this.farNeId = farNeId;
		this.farNeType = farNeType;
		this.farPortKey = farPortKey;
		this.portConnectionType = portConnectionType;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SRC_NE_ID")
	@PropertyUI(displayName = "Source Node ID", order = 0)
	public String getSrcNeId() {
		return srcNeId;
	}

	public void setSrcNeId(String srcNeId) {
		this.srcNeId = srcNeId;
	}

	@Column(name = "SRC_NE_TYPE")
	@Enumerated(EnumType.STRING)
	@PropertyUI(displayName = "Source Node Type", order = 1)
	public PossibleNodeType getSrcNeType() {
		return srcNeType;
	}

	public void setSrcNeType(PossibleNodeType srcNeType) {
		this.srcNeType = srcNeType;
	}

	@Column(name = "SRC_PORT_KEY")
	@PropertyUI(displayName = "Source Port Key", order = 2)
	public String getSrcPortKey() {
		return srcPortKey;
	}

	public void setSrcPortKey(String srcPortKey) {
		this.srcPortKey = srcPortKey;
	}

	@Column(name = "FAR_NE_ID")
	@PropertyUI(displayName = "Far Node ID", order = 3)
	public String getFarNeId() {
		return farNeId;
	}

	public void setFarNeId(String farNeId) {
		this.farNeId = farNeId;
	}

	@Column(name = "FAR_NE_TYPE")
	@Enumerated(EnumType.STRING)
	@PropertyUI(displayName = "Far Node Type", order = 4)
	public PossibleNodeType getFarNeType() {
		return farNeType;
	}

	public void setFarNeType(PossibleNodeType farNeType) {
		this.farNeType = farNeType;
	}

	@Column(name = "FAR_PORT_KEY")
	@PropertyUI(displayName = "Far Port Key", order = 5)
	public String getFarPortKey() {
		return farPortKey;
	}

	public void setFarPortKey(String farPortKey) {
		this.farPortKey = farPortKey;
	}

	@Column(name = "PORT_CONNECTION_TYPE")
	@Enumerated(EnumType.STRING)
	@PropertyUI(displayName = "Port Connection Type", order = 6)
	public PortConnectionType getPortConnectionType() {
		return portConnectionType;
	}

	public void setPortConnectionType(PortConnectionType portConnectionType) {
		this.portConnectionType = portConnectionType;
	}

	@Transient
	public String getPortConnectionKey() {
		return srcNeId + "#" + srcNeType + "#" + srcPortKey + "#" + farNeId + "#" + farNeType + "#" + farPortKey;
	}

	@Transient
	public String getReversePortConnectionKey() {
		return farNeId + "#" + farNeType + "#" + farPortKey + "#" + srcNeId + "#" + srcNeType + "#" + srcPortKey;
	}

	@Transient
	public String getPort1Key() {
		return srcNeId + "#" + srcNeType + "#" + srcPortKey;
	}

	@Transient
	public String getPort2Key() {
		return farNeId + "#" + farNeType + "#" + farPortKey;
	}
}
