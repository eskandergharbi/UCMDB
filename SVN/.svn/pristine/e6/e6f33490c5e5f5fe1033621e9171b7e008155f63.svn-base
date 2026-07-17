package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;

@Entity
@Table(name = "UCMDB_THREEGCELL_VW")
public class InvThreeGCell extends Followed{

	private static final long serialVersionUID = -7863343247692587716L;

	private String cellName;
	private String objectId;
	private CellTechnology cellTechnology;
	private String nodeId;
	private String racId;
	private String lacId;
	private String nodebId;
	private String versionId;
	private String elementNodeId;
	private InvNodeB nodeB;
	
	@Id
	@Column(name = "CELLID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "CELLNAME")
	public String getCellName() {
		return cellName;
	}

	public void setCellName(String cellName) {
		this.cellName = cellName;
	}

	@Column(name = "OBJECTID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "CELLTECHNOLOGY")
	public CellTechnology getCellTechnology() {
		return cellTechnology;
	}

	public void setCellTechnology(CellTechnology cellTechnology) {
		this.cellTechnology = cellTechnology;
	}

	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "INSERTEDBY")
	@Override
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	@Column(name = "INSERTDATE")
	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}
	
	@Column(name = "CHANGEDATE")
	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Column(name = "SUBNETSTATUS")
	@Override
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}
	
	@Column(name = "NET_STATUS")
	@Override
	public String getNetStatus() {
		return super.getNetStatus();
	}
	
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	@Column(name = "EXTERNAL_CODE")
	@Override
	public String getExternalCode() {
		return super.getExternalCode();
	}

	@Column(name = "RACID")
	public String getRacId() {
		return racId;
	}

	public void setRacId(String racId) {
		this.racId = racId;
	}

	@Column(name = "LACID")
	public String getLacId() {
		return lacId;
	}

	public void setLacId(String lacId) {
		this.lacId = lacId;
	}
	
	@Column(name = "NODEBID")
	public String getNodebId() {
		return nodebId;
	}
	public void setNodebId(String nodebId) {
		this.nodebId = nodebId;
	}
	
	@Transient
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	@Transient
	public InvNodeB getParent() {
		return nodeB ;
	}
	public void setParent(InvNodeB nodeB){
		this.nodeB=nodeB ;
	}
}
