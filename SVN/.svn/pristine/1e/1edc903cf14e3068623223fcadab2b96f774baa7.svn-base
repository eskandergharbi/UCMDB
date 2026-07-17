package com.nettom.ace.ucmdb.domain.model.odf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity
@Table(name = "ODFMAGAZINE")
public class OdfMagazine extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	@XmlType(namespace = "com.mobinets.nps.model.odf.OdfMagazine", name = "MagazineType", propOrder = {
			"magazineType" })
	public enum MagazineType {

		Vertical, Horizontal
	}

	@XmlType(namespace = "com.mobinets.nps.model.odf.OdfMagazine", name = "ConnectorType", propOrder = {
			"connectorType" })
	public enum ConnectorType {

		FCPC, LCPC, SCPC, UNKNOWN;

		public String toString() {

			switch (this) {
			case FCPC:
				return "FCPC";
			case LCPC:
				return "LCPC";
			case SCPC:
				return "SCPC";
			default:
				return "unknown connector type!";
			}
		}

		public static ConnectorType valueOfConnector(String s) {

			if ("FCPC".equals(s))
				return FCPC;
			else if ("LCPC".equals(s))
				return LCPC;
			else if ("SCPC".equals(s))
				return SCPC;
			else
				throw new RuntimeException("Unknown connector type");
		}
	}

	private String name = "New Magazine";
	private MagazineType magazineType = MagazineType.Vertical;
	private NodeInterfaceType portType = NodeInterfaceType.E1;
	private ConnectorType connectorType = ConnectorType.LCPC;

	private int startRowIndex = 1;
	private int startColumnIndex = 1;
	private int rowSize;
	private int columnSize;
	private String cabinet;

	/** default constructor */
	public OdfMagazine() {
	}

	/** minimal constructor */
	public OdfMagazine(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "MagazineID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "magazineType")
	@Enumerated(EnumType.STRING)
	public MagazineType getMagazineType() {
		return magazineType;
	}

	public void setMagazineType(MagazineType magazineType) {
		this.magazineType = magazineType;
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
	public ConnectorType getConnectorType() {
		return connectorType;
	}

	public void setConnectorType(ConnectorType connectorType) {
		this.connectorType = connectorType;
	}

	@Column(name = "startRowIndex")
	public int getStartRowIndex() {
		return startRowIndex;
	}

	public void setStartRowIndex(int startRowIndex) {
		this.startRowIndex = startRowIndex;
	}

	@Column(name = "startColumnIndex")
	public int getStartColumnIndex() {
		return startColumnIndex;
	}

	public void setStartColumnIndex(int startColumnIndex) {
		this.startColumnIndex = startColumnIndex;
	}

	@Column(name = "rowSize")
	public int getRowSize() {
		return rowSize;
	}

	public void setRowSize(int rowSize) {
		this.rowSize = rowSize;
	}

	@Column(name = "columnSize")
	public int getColumnSize() {
		return columnSize;
	}

	public void setColumnSize(int columnSize) {
		this.columnSize = columnSize;
	}

	@Column(name = "cabinetId", updatable = true, insertable = true)
	@XmlTransient
	public String getCabinet() {
		return cabinet;
	}

	public void setCabinet(String cabinet) {
		this.cabinet = cabinet;
	}

	public String toString() {
		return getName();
	}
}
