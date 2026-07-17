package com.nettom.ace.ucmdb.domain.model.odf;

import java.awt.Color;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;

@Entity
@Table(name = "ODFPORT")
public class OdfPort extends OspConnectionElement implements Comparable<OdfPort> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String portName;
	private String color;

	private int rowIndex;
	private int columnIndex;

	private String nodeId;
	private String nodeType;

	private String magazine;

	private String subscriberNo;
	private String subscriberType;
	private String exchange;
	private String description;
	private String msanPort;

	private String frontEndPortName;
	private String backEndPortName;

	private String atbName;
	private String atbLongitude;
	private String atbLatitude;
	private String atbSize;

	/** default constructor */
	public OdfPort() {
	}

	/** minimal constructor */
	public OdfPort(String id) {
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

	@Column(name = "magazineId", insertable = true, updatable = true)
	@XmlTransient
	public String getMagazine() {
		return magazine;
	}

	public void setMagazine(String magazine) {
		this.magazine = magazine;
	}

	@Column(name = "color")
	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	/*
	 * @Column(name = "subscriberNo") public String getSubscriberNo() { return
	 * subscriberNo; }
	 * 
	 * public void setSubscriberNo(String subscriberNo) { this.subscriberNo =
	 * subscriberNo; }
	 * 
	 * @Column(name = "subscriberType") public String getSubscriberType() { return
	 * subscriberType; }
	 * 
	 * public void setSubscriberType(String subscriberType) { this.subscriberType =
	 * subscriberType; }
	 * 
	 * @Column(name = "exchange") public String getExchange() { return exchange; }
	 * 
	 * public void setExchange(String exchange) { this.exchange = exchange; }
	 */
	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	/*
	 * @Column(name="MSAN_PORT") public String getMsanPort() { return msanPort; }
	 * 
	 * public void setMsanPort(String msanPort) { this.msanPort = msanPort; }
	 */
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
	public int compareTo(OdfPort o) {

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
		return "DdfPort [rowIndex=" + rowIndex + ", columnIndex=" + columnIndex + ", nodeType=" + nodeType + "]";
	}

	@Transient
	public OspConnectionNodeType getConnectionNodeType() {
		return OspConnectionNodeType.OdfPort;
	}

	@Override
	@Transient
	public String getConnectionDescription() {
		return getKey();
	}

	@Column(name = "FRONT_PORT_NAME")
	public String getFrontEndPortName() {
		return frontEndPortName;
	}

	public void setFrontEndPortName(String frontEndPortName) {
		this.frontEndPortName = frontEndPortName;
	}

	@Column(name = "BACK_PORT_NAME")
	public String getBackEndPortName() {
		return backEndPortName;
	}

	public void setBackEndPortName(String backEndPortName) {
		this.backEndPortName = backEndPortName;
	}

	@Column(name = "ATB_NAME")
	public String getAtbName() {
		return atbName;
	}

	public void setAtbName(String atbName) {
		this.atbName = atbName;
	}

	@Column(name = "ATB_LONGITUDE")
	public String getAtbLongitude() {
		return atbLongitude;
	}

	public void setAtbLongitude(String atbLongitude) {
		this.atbLongitude = atbLongitude;
	}

	@Column(name = "ATB_LATITUDE")
	public String getAtbLatitude() {
		return atbLatitude;
	}

	public void setAtbLatitude(String atbLatitude) {
		this.atbLatitude = atbLatitude;
	}

	@Column(name = "ATB_SIZE")
	public String getAtbSize() {
		return atbSize;
	}

	public void setAtbSize(String atbSize) {
		this.atbSize = atbSize;
	}

}
