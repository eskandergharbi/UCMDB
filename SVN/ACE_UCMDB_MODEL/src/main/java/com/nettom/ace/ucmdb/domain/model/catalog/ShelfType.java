package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_PHYSICAL_CONFIGURATION_SHELF_TYPE_VIEW")
public class ShelfType {
	private String id;
	private String shelfTypeId;
	private String shelfTypeCode;
 	private String numberOfSlot;
 	private Integer slotStartingIndex;
 	private Integer sizeInRu;
 	private Integer maximumPerEquipment;
 	private String caption;
 	private Boolean vertical;
 	private String cabinetTypeShelfTypeId;
 	private String  cabinetTypeId;
 	private String  shelfTypeRuId;
 	private Boolean isDefault;
 	private Boolean isRemovable;
 	private Integer fromRu; 
 	private Integer toRu; 
 	private String childType;
 	
 	 @Id
	 @Column(name = "id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	 public String getShelfTypeId() {
		return shelfTypeId;
	}

	public void setShelfTypeId(String shelfTypeId) {
		this.shelfTypeId = shelfTypeId;
	}

	@Column(name = "shelftypecode")
	public String getShelfTypeCode() {
		return shelfTypeCode;
	}

	public void setShelfTypeCode(String shelftypecode) {
		this.shelfTypeCode = shelftypecode;
	}
	 @Column(name = "numberofslot")
	public String getNumberOfSlot() {
		return numberOfSlot;
	}

	public void setNumberOfSlot(String numberofslot) {
		this.numberOfSlot = numberofslot;
	}
	 @Column(name = "slotStartingIndex")
	public Integer getSlotStartingIndex() {
		return slotStartingIndex;
	}

	public void setSlotStartingIndex(Integer slotStartingIndex) {
		this.slotStartingIndex = slotStartingIndex;
	}
	 @Column(name = "sizeinru")
	public Integer getSizeInRu() {
		return sizeInRu;
	}

	public void setSizeInRu(Integer sizeinru) {
		this.sizeInRu = sizeinru;
	}
	 @Column(name = "maximumperequipment")
	public Integer getMaximumPerEquipment() {
		return maximumPerEquipment;
	}

	public void setMaximumPerEquipment(Integer maximumperequipment) {
		this.maximumPerEquipment = maximumperequipment;
	}
	 @Column(name = "caption")
	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}
	 @Column(name = "vertical")
	public Boolean isVertical() {
		return vertical;
	}

	public void setVertical(Boolean vertical) {
		this.vertical = vertical;
	}
	 @Column(name = "cabinetTypeShelfTypeId")
	public String getCabinetTypeShelfTypeId() {
		return cabinetTypeShelfTypeId;
	}

	public void setCabinetTypeShelfTypeId(String cabinettypeshelftypeid) {
		this.cabinetTypeShelfTypeId = cabinettypeshelftypeid;
	}
	 @Column(name = "cabinettypeid")
	public String getCabinetTypeId() {
		return cabinetTypeId;
	}

	public void setCabinetTypeId(String cabinettypeid) {
		this.cabinetTypeId = cabinettypeid;
	}
	 @Column(name = "shelftyperuid")
	public String getShelfTypeRuId() {
		return shelfTypeRuId;
	}

	public void setShelfTypeRuId(String shelftyperuid) {
		this.shelfTypeRuId = shelftyperuid;
	}
	 @Column(name = "isdefault")
	public Boolean isIsDefault() {
		return isDefault;
	}

	public void setIsDefault(Boolean isdefault) {
		this.isDefault = isdefault;
	}
	 @Column(name = "isremovable")
	public Boolean isIsRemovable() {
		return isRemovable;
	}

	public void setIsRemovable(Boolean isremovable) {
		this.isRemovable = isremovable;
	}
	 @Column(name = "fromru")
	public Integer getFromRu() {
		return fromRu;
	}

	public void setFromRu(Integer fromru) {
		this.fromRu = fromru;
	}
	 @Column(name = "toru")
	public Integer getToRu() {
		return toRu;
	}

	public void setToRu(Integer toru) {
		this.toRu = toru;
	}
	
	@Column(name = "childType")
	public String getChildType() {
		return childType;
	}

	public void setChildType(String childType) {
		this.childType = childType;
	}
	
	
}