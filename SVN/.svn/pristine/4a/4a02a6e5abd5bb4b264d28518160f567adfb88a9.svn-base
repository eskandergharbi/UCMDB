package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MOTHERBOARDTYPESLOT")
public class MotherBoardTypeSlot {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String id;
	private String boardTypeId;
	private Integer indexOnSlot;
	private Float xPercentage;
	private Float yPercentage;
	private Float widthPercentage;
	private Float heightPercentage;
		
	@Id
	@Column(name = "MOTHERBOARDTYPESLOTID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	
	public void setId(String id) {
		this.id = id;
	}


	@Column(name = "BoardTypeId", nullable = false)
	public String getBoardTypeId() {
		return boardTypeId;
	}
	
	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}
	
	@Column(name = "indexonslot")
	public Integer getIndexOnSlot() {
		return indexOnSlot;
	}
	
	public void setIndexOnSlot(Integer indexOnSlot) {
		this.indexOnSlot = indexOnSlot;
	}
	@Column(name = "XPercentage")
	public Float getXPercentage() {
		return xPercentage;
	}
	
	public void setXPercentage(Float x) {
		this.xPercentage = x;
	}
	
	@Column(name = "YPercentage")
	public Float getYPercentage() {
		return yPercentage;
	}
	
	public void setYPercentage(Float y) {
		this.yPercentage = y;
	}
	
	@Column(name = "widthPercentage")
	public Float getWidthPercentage() {
		return widthPercentage;
	}
	
	public void setWidthPercentage(Float width) {
		this.widthPercentage = width;
	}
	
	@Column(name = "heightPercentage")
	public Float getHeightPercentage() {
		return heightPercentage;
	}
	
	public void setHeightPercentage(Float height) {
		this.heightPercentage = height;
	}
}
