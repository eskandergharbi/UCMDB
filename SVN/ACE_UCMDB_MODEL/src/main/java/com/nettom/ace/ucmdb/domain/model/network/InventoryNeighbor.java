package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "INVENTORYNEIGHBOR")
public class InventoryNeighbor extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String cellId;
	private String neighborCellId;
	private String versionId;

	// Constructors
	/** default constructor */
	public InventoryNeighbor() {
	}

	/** minimal constructor */
	public InventoryNeighbor(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "InventoryNeighborId", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "CELLID")
	public String getCellId() {
		return cellId;
	}

	public void setCellId(String cellId) {
		this.cellId = cellId;
	}

	@Column(name = "NEIGHBORCELLID")
	public String getNeighborCellId() {
		return neighborCellId;
	}

	public void setNeighborCellId(String neighborCellId) {
		this.neighborCellId = neighborCellId;
	}

}
