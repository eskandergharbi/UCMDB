package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "DDF_CONFIGURATION_VW")
public class InvDdfConfiguration extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4104004013665931212L;
 	private String cabinetName;
	private Long cabinetRowSize;
	private Long columnSize;
	private String magazineName;
	private String magazineType;
	private Long magazineRowSize;
	private String portType;
	private Long startColumnIndex;
	private Long startRowIndex;
	private String portId;
	private String magazineId;
	private Long columnIndex;
	private String nodeId;
	private PossibleNodeType nodeType;
	private String portName;
	private Long rowIndex;
	private String connectedPortId;
	private String nodeInterface;
	private String color;
	private String magazineColumnSize;
	private String connectorType;
	private String neObjectId;
	private String neNodeType;


	@Id
	@Column(name = "DFDID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "DDF", order = 0)
	@Column(name = "DDF_NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Cabinet", order = 1)
	@Column(name = "CABINET_NAME")
	public String getCabinetName() {
		return cabinetName;
	}

	@PropertyUI(displayName = "Cabinet Row Size", order = 2)
	@Column(name = "CABINET_ROWSIZE")
	public Long getCabinetRowSize() {
		return cabinetRowSize;
	}
	
	@PropertyUI(displayName = "Cabinet Column Size", order = 3)
	public Long getColumnSize() {
		return columnSize;
	}
	
	@PropertyUI(displayName = "Cabinet Type",order = 4)
	@Column(name = "CABINET_TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}
	
	@PropertyUI(displayName = "Magazine",order = 5)
	@Column(name = "MAGAZINE_NAME")
	public String getMagazineName() {
		return magazineName;
	}
	
	@PropertyUI(displayName = "Magazine Type",order = 6)
	@Column(name = "MAGAZINE_TYPE")
	public String getMagazineType() {
		return magazineType;
	}

	@PropertyUI(displayName = "Magazine Row Index",order = 7)
	public Long getStartRowIndex() {
		return startRowIndex;
	}

	@PropertyUI(displayName = "Magazine Column Index",order = 8)
	public Long getStartColumnIndex() {
		return startColumnIndex;
	}

	@PropertyUI(displayName = "Magazine Row Size",order = 9)
	@Column(name = "MAGAZINE_ROWSIZE")
	public Long getMagazineRowSize() {
		return magazineRowSize;
	}

	
	@PropertyUI(displayName = "Magazine Column Size",order = 10)
	@Column(name = "MAGAZINE_COLUMN_SIZE")
	public String getMagazineColumnSize() {
		return magazineColumnSize;
	}

	@PropertyUI(displayName = "Port Type",order = 11)
	public String getPortType() {
		return portType;
	}
	
	@PropertyUI(displayName = "Connector Type",order = 12)
	public String getConnectorType() {
		return connectorType;
	}

	public void setConnectorType(String connectorType) {
		this.connectorType = connectorType;
	}

	@PropertyUI(displayName = "Port Row Index",order = 13)
	public Long getRowIndex() {
		return rowIndex;
	}
	
	@PropertyUI(displayName = "Port Column Index",order = 14)
	public Long getColumnIndex() {
		return columnIndex;
	}
	
	@PropertyUI(displayName = "Port Name",order = 15)
	public String getPortName() {
		return portName;
	}
	
	@PropertyUI(displayName = "Port Color",order = 16)
	public String getColor() {
		return color;
	}
	
	@PropertyUI(displayName = "Connected Node",order = 17)
	@Column(name = "NE_OBJECTID")
	public String getNeObjectId() {
		return neObjectId;
	}

	@PropertyUI(displayName = "Connected Node Type",order = 18)
	@Column(name = "NE_NODE_TYPE")
	public String getNeNodeType() {
		return neNodeType;
	}

	@PropertyUI(displayName = "Connected Port",order = 19)
	public String getNodeInterface() {
		return nodeInterface;
	}

	public void setNeNodeType(String neNodeType) {
		this.neNodeType = neNodeType;
	}

	public void setNeObjectId(String neObjectId) {
		this.neObjectId = neObjectId;
	}

	public void setMagazineColumnSize(String magazineColumnSize) {
		this.magazineColumnSize = magazineColumnSize;
	}

	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	
	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
	public void setCabinetName(String cabinetName) {
		this.cabinetName = cabinetName;
	}
	
	

	public void setCabinetRowSize(Long cabinetRowSize) {
		this.cabinetRowSize = cabinetRowSize;
	}
	
	

	public void setColumnSize(Long columnSize) {
		this.columnSize = columnSize;
	}


	public void setMagazineName(String magazineName) {
		this.magazineName = magazineName;
	}

	

	public void setMagazineType(String magazineType) {
		this.magazineType = magazineType;
	}

	
	public void setMagazineRowSize(Long magazineRowSize) {
		this.magazineRowSize = magazineRowSize;
	}


	public void setPortType(String portType) {
		this.portType = portType;
	}
	
	
	public void setStartColumnIndex(Long startColumnIndex) {
		this.startColumnIndex = startColumnIndex;
	}

	
	public void setStartRowIndex(Long startRowIndex) {
		this.startRowIndex = startRowIndex;
	}

	public String getPortId() {
		return portId;
	}

	public void setPortId(String portId) {
		this.portId = portId;
	}

	
	public String getMagazineId() {
		return magazineId;
	}

	public void setMagazineId(String magazineId) {
		this.magazineId = magazineId;
	}

	

	public void setColumnIndex(Long columnIndex) {
		this.columnIndex = columnIndex;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Override
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	

	public void setPortName(String portName) {
		this.portName = portName;
	}
	

	public void setRowIndex(Long rowIndex) {
		this.rowIndex = rowIndex;
	}

	public String getConnectedPortId() {
		return connectedPortId;
	}

	public void setConnectedPortId(String connectedPortId) {
		this.connectedPortId = connectedPortId;
	}

	
	public void setNodeInterface(String nodeInterface) {
		this.nodeInterface = nodeInterface;
	}


	public void setColor(String color) {
		this.color = color;
	}
	

}
