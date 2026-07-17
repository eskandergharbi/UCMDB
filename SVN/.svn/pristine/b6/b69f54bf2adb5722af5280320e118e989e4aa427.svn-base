package com.nettom.ace.ucmdb.domain.model.catalog;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "SHELFTYPESLOT")
public class ShelfTypeSlot extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	// Fields
	private String catalogId;
	private String shelfTypeId;
	private Integer rearShelf;
	private int slot;
	private Integer indexOnSlot;
	private Float x;
	private Float y;
	private Float width;
	private Float height;
	
	/** Default Constructor */
	public ShelfTypeSlot() {
		super();
	}
	
	// Property accessories
	@Id
	@Column(name = "SHELFTYPESLOTID", nullable = false)
	public String getId() {
		return this.id;
	}
	

	@Column(name = "CATALOGID")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	
	
	@Column(name = "SHELFTYPEID", nullable=false)
	public String getShelfTypeId() {
		return shelfTypeId;
	}
	
	public void setShelfTypeId(String shelfTypeId) {
		this.shelfTypeId = shelfTypeId;
	}
	
	@Column(name = "slot")
	public int getSlot() {
		return slot;
	}
	
	public void setSlot(int slot) {
		this.slot = slot;
	}
	@Column(name = "indexonslot")
	public Integer getIndexOnSlot() {
		return indexOnSlot;
	}
	
	public void setIndexOnSlot(Integer indexOnSlot) {
		this.indexOnSlot = indexOnSlot;
	}
	@Column(name = "rearshelf")
	public Integer getRearShelf() {
		return rearShelf;
	}
	
	public void setRearShelf(Integer rearShelf) {
		this.rearShelf = rearShelf;
	}
	@Column(name = "XPercentage")
	public Float getXPercentage() {
		return x;
	}
	
	public void setXPercentage(Float x) {
		this.x = x;
	}
	
	@Column(name = "YPercentage")
	public Float getYPercentage() {
		return y;
	}
	
	public void setYPercentage(Float y) {
		this.y = y;
	}
	
	@Column(name = "widthPercentage")
	public Float getWidthPercentage() {
		return width;
	}
	
	public void setWidthPercentage(Float width) {
		this.width = width;
	}
	
	@Column(name = "heightPercentage")
	public Float getHeightPercentage() {
		return height;
	}
	
	public void setHeightPercentage(Float height) {
		this.height = height;
	}
	


	
}
