package com.nettom.ace.ucmdb.domain.model.ddf;

import java.awt.Color;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "DDFPORT")
public class DdfPort extends Followed implements Comparable<DdfPort> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static String NEW_JUMPERING = "new jumper";

	private String portName;
	private String color;

	private int rowIndex;
	private int columnIndex;

	private String nodeId;
	private String nodeType;
	private String nodeInterface;

	// private DdfPort connectedPort;

	private String newInternalConnection; // this attribute is used for creating new internal transmission link from DDF
											// mapping GUI( no need to be persisted!)

	private String magazine;

	/** default constructor */
	public DdfPort() {
	}

	/** minimal constructor */
	public DdfPort(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "portid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "portName")
	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	@Column(name = "rowIndex")
	public int getRowIndex() {
		return rowIndex;
	}

	public void setRowIndex(int rowIndex) {
		this.rowIndex = rowIndex;
	}

	@Column(name = "columnIndex")
	public int getColumnIndex() {
		return columnIndex;
	}

	public void setColumnIndex(int columnIndex) {
		this.columnIndex = columnIndex;
	}

	@Column(name = "nodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "nodeType")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	// @ManyToOne
	// @JoinColumn(name = "connectedPortId", insertable = false, updatable = false)
	// public DdfPort getConnectedPort() {
	// return connectedPort;
	// }
	//
	// public void setConnectedPort(DdfPort connectedPort) {
	// this.connectedPort = connectedPort;
	// }

	@Column(name = "magazineId", insertable = true, updatable = true)
	public String getMagazine() {
		return magazine;
	}

	public void setMagazine(String magazine) {
		this.magazine = magazine;
	}

	@Column(name = "nodeInterface")
	public String getNodeInterface() {
		return nodeInterface;
	}

	public void setNodeInterface(String nodeInterface) {
		this.nodeInterface = nodeInterface;
	}

	@Column(name = "color")
	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	@Transient
	public String getNewInternalConnection() {
		return newInternalConnection;
	}

	public void setNewInternalConnection(String newInternalConnection) {
		this.newInternalConnection = newInternalConnection;
	}

	public static Color valueOf(String input) {

		java.util.regex.Pattern c = Pattern.compile("rgb *\\( *([0-9]+)- *([0-9]+)- *([0-9]+) *\\)");
		java.util.regex.Matcher m = c.matcher(input);

		if (m.matches()) {
			return new Color(Integer.valueOf(m.group(1)), // r
					Integer.valueOf(m.group(2)), // g
					Integer.valueOf(m.group(3))); // b
		}

		return null;
	}

	public static String valueOf(Color color) {

		if (color == null)
			return null;

		return String.format("rgb(%d-%d-%d)", color.getRed(), color.getGreen(), color.getBlue());
	}

	@Transient
	public String getKey() {
		return rowIndex + "-" + columnIndex;
	}

	@Override
	public int compareTo(DdfPort o) {

		if (o != null) {
			if (rowIndex < o.getRowIndex())
				return -1;
			else if (rowIndex > o.getRowIndex())
				return 1;
			else {
				if (columnIndex < o.getColumnIndex())
					return -1;
				else if (columnIndex > o.getColumnIndex())
					return 1;
				else
					return 0;
			}
		}
		return -1;
	}

	@Override
	public String toString() {
		return "DdfPort [rowIndex=" + rowIndex + ", columnIndex=" + columnIndex + ", nodeType=" + nodeType
				+ ", nodeInterface=" + nodeInterface + "]";
	}

}