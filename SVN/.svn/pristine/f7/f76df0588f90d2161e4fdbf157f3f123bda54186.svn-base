package com.nettom.ace.ucmdb.domain.model.ddf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "MAGAZINE")
public class Magazine extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public enum MagazineType {
		
		Vertical, Horizontal
	}
	
	protected String name = "New Magazine";
	protected MagazineType magazineType = MagazineType.Vertical;
	
	protected int startRowIndex = 1;
	protected int startColumnIndex = 1;
	protected int rowSize;
	protected int columnSize;
	
	protected String ddfCabinet;
	
	/** default constructor */
	public Magazine() {
	}
	
	/** minimal constructor */
	public Magazine(String id) {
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
	public String getCabinet() {
		return ddfCabinet;
	}
	
	public void setCabinet(String cabinet) {
		this.ddfCabinet = cabinet;
	}
	
	@Override
	public String toString() {
		return getName();
	}
	
}
