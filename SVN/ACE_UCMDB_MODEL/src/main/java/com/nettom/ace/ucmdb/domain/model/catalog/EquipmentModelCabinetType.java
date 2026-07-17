package com.nettom.ace.ucmdb.domain.model.catalog;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_PHYSICAL_CONFIGURATION_EQUIPMENT_MODEL_CABINET_TYPE_VIEW")
public class EquipmentModelCabinetType {
    private String id;
   
    private String catalogId;

    
    private String equipmentModelId;

   
    private String cabinetTypeId;

    private String cabinetTypeCode;

  
    private String caption;

   
    private String norm;

    
    private Integer height;

    
    private Integer width;

  
    private Integer realHeight;

    
    private Integer realWidth;

    
    private Integer depth;

   
    private Integer numberRU;

    
    private Integer space;

    
    private Integer spaceAbove;

    
    private Integer startRuIndex;

   
    private Integer cabinetVerticalOrientation;

    
    private String nodeType;

    
    private Boolean isEnabled;

    
    private String displayName;
    private Integer nbCabinet;
    private String status;
    private Integer cabinetStartingIndex;
    private String partNumber;
    private String manufacturer;

 
	
	  
	public EquipmentModelCabinetType( String id, String cabinetTypeCode,
			String caption,            
			    Integer height, 
			    Integer width,   
			    Integer numberRU,               
			    Integer spaceAbove,         
			    Integer startRuIndex,   
			    Integer realHeight,            
			    Integer realWidth,         
			    Integer cabinetVerticalOrientation, 
			    Float cabinetTypeSpaceXPercentage,
			    Float cabinetTypeSpaceYPercentage,
			    Integer cabinetTypeSpaceWidthPercentage,
			    Integer cabinetTypeSpaceHeightPercentage, 
			    Integer cabinetTypeSpaceFromRu,    
			    Integer cabinetTypeSpaceToRu, 
			    Integer  space     ) {
		this.id=id;
		this.cabinetTypeCode=cabinetTypeCode;
		this.caption=caption;
		this.height=height;
		this.width=width;
		this.numberRU=numberRU;
		this.spaceAbove=spaceAbove;
		this.startRuIndex= startRuIndex;   
		this.realHeight=    realHeight;          
		this.realWidth=     realWidth;        
		  this.cabinetVerticalOrientation=   cabinetVerticalOrientation;
		      this.space=space;    
	}
	
	 public EquipmentModelCabinetType() {
		// TODO Auto-generated constructor stub
	}

	@Id
	 @Column(name = "id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	 @Column(name = "catalogid")
	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	@Column(name = "equipmentmodelid")
	public String getEquipmentModelId() {
		return equipmentModelId;
	}

	public void setEquipmentModelId(String equipmentModelId) {
		this.equipmentModelId = equipmentModelId;
	}
	 @Column(name = "cabinettypeid")
	public String getCabinetTypeId() {
		return cabinetTypeId;
	}

	public void setCabinetTypeId(String cabinetTypeId) {
		this.cabinetTypeId = cabinetTypeId;
	}

    @Column(name = "cabinettypecode")
	public String getCabinetTypeCode() {
		return cabinetTypeCode;
	}

	public void setCabinetTypeCode(String cabinetTypeCode) {
		this.cabinetTypeCode = cabinetTypeCode;
	}
	  @Column(name = "caption")
	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}
	 @Column(name = "norm")
	public String getNorm() {
		return norm;
	}

	public void setNorm(String norm) {
		this.norm = norm;
	}
	@Column(name = "height")
	public Integer getHeight() {
		return height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}
	@Column(name = "width")
	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}
	  @Column(name = "real_height")
	public Integer getRealHeight() {
		return realHeight;
	}

	public void setRealHeight(Integer realHeight) {
		this.realHeight = realHeight;
	}
	@Column(name = "real_width")
	public Integer getRealWidth() {
		return realWidth;
	}

	public void setRealWidth(Integer realWidth) {
		this.realWidth = realWidth;
	}
	@Column(name = "depth")
	public Integer getDepth() {
		return depth;
	}

	public void setDepth(Integer depth) {
		this.depth = depth;
	}
	 @Column(name = "numberRU")
	public Integer getNumberRU() {
		return numberRU;
	}

	public void setNumberRU(Integer numberRU) {
		this.numberRU = numberRU;
	}
	@Column(name = "space")
	public Integer getSpace() {
		return space;
	}

	public void setSpace(Integer space) {
		this.space = space;
	}
	@Column(name = "spaceabove")
	public Integer getSpaceAbove() {
		return spaceAbove;
	}

	public void setSpaceAbove(Integer spaceAbove) {
		this.spaceAbove = spaceAbove;
	}
	@Column(name = "StartRuIndex")
	public Integer getStartRuIndex() {
		return startRuIndex;
	}

	public void setStartRuIndex(Integer startRuIndex) {
		this.startRuIndex = startRuIndex;
	}
	 @Column(name = "cabinetVerticalOrientation")
	public Integer getCabinetVerticalOrientation() {
		return cabinetVerticalOrientation;
	}

	public void setCabinetVerticalOrientation(Integer cabinetVerticalOrientation) {
		this.cabinetVerticalOrientation = cabinetVerticalOrientation;
	}
	@Column(name = "nodeType")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	@Column(name = "isEnabled")
	public Boolean getIsEnabled() {
		return isEnabled;
	}

	public void setIsEnabled(Boolean isEnabled) {
		this.isEnabled = isEnabled;
	}
	@Column(name = "displayName")
	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	@Column(name = "nbCabinet")
	public Integer getNbCabinet() {
		return nbCabinet;
	}

	public void setNbCabinet(Integer nbCabinet) {
		this.nbCabinet = nbCabinet;
	}
	  @Column(name = "status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

    @Column(name = "cabinetStartingIndex")
	public Integer getCabinetStartingIndex() {
		return cabinetStartingIndex;
	}

	public void setCabinetStartingIndex(Integer cabinetStartingIndex) {
		this.cabinetStartingIndex = cabinetStartingIndex;
	}
	@Column(name = "PART_NUMBER")
	public String getPartNumber() {
		return partNumber;
	}
	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}
	@Column(name = "manufacturerid")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
    
}
