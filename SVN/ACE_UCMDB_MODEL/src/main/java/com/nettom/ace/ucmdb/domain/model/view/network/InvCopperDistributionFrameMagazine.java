package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "COPPER_DISTRIBUTION_FRAME_MAGAZINE_VW")
public class InvCopperDistributionFrameMagazine extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5181717690792208746L;
	private Long columnSize;
	private String subscriber;
	private String impedance;
	private String magazineType;
	private String name;
	private String portType;
	private Long rowSize;
	private Long startColumnIndex;
	private String cabinetId;
	private PossibleNodeType nodeType;
	private String mdfCabinetName;
	private String mdfObjectId;
 	private Long startRowIndex;
	
	@Id
	@Override
	@Column(name = "MAGAZINEID")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Magazine Name", order = 0)
	public String getName() {
		return name;
	}

	@PropertyUI(displayName = "Cabinet Name", order = 1)
	@Column(name = "MDF_CABINET_NAME")
	public String getMdfCabinetName() {
		return mdfCabinetName;
	}
	
	@PropertyUI(displayName = "Copper Distribution Frame Id", order = 2)
	@Column(name = "MDF_OBJECTID")
	public String getMdfObjectId() {
		return mdfObjectId;
	}
	
	@PropertyUI(displayName = "Magazine Type", order = 3)
	public String getMagazineType() {
		return magazineType;
	}
	
	@PropertyUI(displayName = "Start Row", order = 4)
	public Long getStartRowIndex() {
		return startRowIndex;
	}

	@PropertyUI(displayName = "Start Column", order = 5)
	public Long getStartColumnIndex() {
		return startColumnIndex;
	}
	
	@PropertyUI(displayName = "Rows Size", order = 6)
	public Long getRowSize() {
		return rowSize;
	}
	
	@PropertyUI(displayName = "Columns Size", order = 7)
	public Long getColumnSize() {
		return columnSize;
	}
	
	@PropertyUI(displayName = "Impedance", order = 8)
	public String getImpedance() {
		return impedance;
	}

	
	public void setStartRowIndex(Long startRowIndex) {
		this.startRowIndex = startRowIndex;
	}


	public void setColumnSize(Long columnSize) {
		this.columnSize = columnSize;
	}


	public String getSubscriber() {
		return subscriber;
	}


	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}


	public void setImpedance(String impedance) {
		this.impedance = impedance;
	}


	public void setMagazineType(String magazineType) {
		this.magazineType = magazineType;
	}

	public void setName(String name) {
		this.name = name;
	}


	public String getPortType() {
		return portType;
	}


	public void setPortType(String portType) {
		this.portType = portType;
	}

	public void setRowSize(Long rowSize) {
		this.rowSize = rowSize;
	}


	public void setStartColumnIndex(Long startColumnIndex) {
		this.startColumnIndex = startColumnIndex;
	}


	public String getCabinetId() {
		return cabinetId;
	}


	public void setCabinetId(String cabinetId) {
		this.cabinetId = cabinetId;
	}


	public PossibleNodeType getNodeType() {
		return nodeType;
	}


	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}


	public void setMdfCabinetName(String mdfCabinetName) {
		this.mdfCabinetName = mdfCabinetName;
	}


	public void setMdfObjectId(String mdfObjectId) {
		this.mdfObjectId = mdfObjectId;
	}


	public String getVersionId() {
		return versionId;
	}


	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	

}
