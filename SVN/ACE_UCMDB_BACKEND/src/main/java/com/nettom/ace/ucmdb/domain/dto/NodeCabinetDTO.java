package com.nettom.ace.ucmdb.domain.dto;

import java.util.List;

public class NodeCabinetDTO {
	private String id;
	private String nodeCabinetId;
	private String model;
	private String description;
	private Integer cabinetIndex;
	private String cabinetTypeId;
	private String cabinetTypeCode;
	private String caption;
	private String norm;
	private Integer height;
	private Integer width;
	private Integer realheight;
	private Integer realwidth;
	private Integer depth;
	private Integer numberRU;
	private Integer space;
	private Integer spaceabove;
	private Integer StartRuIndex;
	private Integer cabinetVerticalOrientation;

    private List<CabinetTypeSpaceDTO> spaces;
	
	
	
	public NodeCabinetDTO() {
		super();
	}

	public NodeCabinetDTO(String nodeCabinetId, String model, String description, Integer cabinetIndex, String cabinetTypeId,
			String cabinetTypeCode, String caption, String norm, Integer height, Integer width, Integer realheight,
			Integer realwidth, Integer depth, Integer numberRU, Integer space, Integer spaceabove, Integer startRuIndex,
			Integer cabinetVerticalOrientation) {
		super();
		this.nodeCabinetId = nodeCabinetId;
		this.model = model;
		this.description = description;
		this.cabinetIndex = cabinetIndex;
		this.cabinetTypeId = cabinetTypeId;
		this.cabinetTypeCode = cabinetTypeCode;
		this.caption = caption;
		this.norm = norm;
		this.height = height;
		this.width = width;
		this.realheight = realheight;
		this.realwidth = realwidth;
		this.depth = depth;
		this.numberRU = numberRU;
		this.space = space;
		this.spaceabove = spaceabove;
		StartRuIndex = startRuIndex;
		this.cabinetVerticalOrientation = cabinetVerticalOrientation;
	}
	
	public String getNodeCabinetId() {
		return nodeCabinetId;
	}

	public void setNodeCabinetId(String nodeCabinetId) {
		this.nodeCabinetId = nodeCabinetId;
	}

	public Integer getCabinetIndex() {
		return cabinetIndex;
	}
	public void setCabinetIndex(Integer cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}
	
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCabinetTypeId() {
		return cabinetTypeId;
	}
	public void setCabinetTypeId(String cabinetTypeId) {
		this.cabinetTypeId = cabinetTypeId;
	}
	public String getCabinetTypeCode() {
		return cabinetTypeCode;
	}
	public void setCabinetTypeCode(String cabinetTypeCode) {
		this.cabinetTypeCode = cabinetTypeCode;
	}
	public String getCaption() {
		return caption;
	}
	public void setCaption(String caption) {
		this.caption = caption;
	}
	public String getNorm() {
		return norm;
	}
	public void setNorm(String norm) {
		this.norm = norm;
	}
	public Integer getHeight() {
		return height;
	}
	public void setHeight(Integer height) {
		this.height = height;
	}
	public Integer getWidth() {
		return width;
	}
	public void setWidth(Integer width) {
		this.width = width;
	}
	public Integer getRealheight() {
		return realheight;
	}
	public void setRealheight(Integer realheight) {
		this.realheight = realheight;
	}
	public Integer getRealwidth() {
		return realwidth;
	}
	public void setRealwidth(Integer realwidth) {
		this.realwidth = realwidth;
	}
	public Integer getDepth() {
		return depth;
	}
	public void setDepth(Integer depth) {
		this.depth = depth;
	}
	public Integer getNumberRU() {
		return numberRU;
	}
	public void setNumberRU(Integer numberRU) {
		this.numberRU = numberRU;
	}
	public Integer getSpace() {
		return space;
	}
	public void setSpace(Integer space) {
		this.space = space;
	}
	public Integer getSpaceabove() {
		return spaceabove;
	}
	public void setSpaceabove(Integer spaceabove) {
		this.spaceabove = spaceabove;
	}
	public Integer getStartRuIndex() {
		return StartRuIndex;
	}
	public void setStartRuIndex(Integer startRuIndex) {
		StartRuIndex = startRuIndex;
	}
	public Integer getCabinetVerticalOrientation() {
		return cabinetVerticalOrientation;
	}
	public void setCabinetVerticalOrientation(Integer cabinetVerticalOrientation) {
		this.cabinetVerticalOrientation = cabinetVerticalOrientation;
	}

	public List<CabinetTypeSpaceDTO> getSpaces() {
		return spaces;
	}

	public void setSpaces(List<CabinetTypeSpaceDTO> spaces) {
		this.spaces = spaces;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	
}
