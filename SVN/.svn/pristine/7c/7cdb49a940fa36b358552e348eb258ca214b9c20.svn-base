package com.nettom.ace.ucmdb.domain.dto;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;

public class MdfTypeDto {
	private String id;
	private	 String name;
	private String manufacturerId;
	private String manufacturerName;
	private String eqModelfamily;
	private String typeCategory;
	private String typeModel;
	private BoardType  defaultBoardType;
	private boolean autoCreateBsw;
	private Set<BoardTypePortDTO> ports = new TreeSet<BoardTypePortDTO>();
	private Set<MotherBoardTypeBoardTypeDTO> motherBoardTypeBoardTypes = new HashSet<MotherBoardTypeBoardTypeDTO>();
	private Set<MotherBoardTypeSlotDTO> motherBoardTypeSlots = new HashSet<MotherBoardTypeSlotDTO>();
	private Set<BoardTypeEquipmentProtectionDTO> boardTypeEquipmentProtections = new HashSet<BoardTypeEquipmentProtectionDTO>();
	public MdfTypeDto(String id, String name, String manufacturerId, String manufacturerName, String eqModelfamily,
			String typeCategory, String typeModel, boolean autoCreateBsw) {
		super();
		this.id = id;
		this.name = name;
		this.manufacturerId = manufacturerId;
		this.manufacturerName = manufacturerName;
		this.eqModelfamily = eqModelfamily;
		this.typeCategory = typeCategory;
		this.typeModel = typeModel;
		this.autoCreateBsw = autoCreateBsw;
	}
	public MdfTypeDto() {
	   }

	public MdfTypeDto(String id) {
		super();
		this.id = id;
	}

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	 
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	 
	public String getManufacturerId() {
		return manufacturerId;
	}
	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}
	
	 
	public String getManufacturerName() {
		return manufacturerName;
	}
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	 
	public String getEqModelfamily() {
		return eqModelfamily;
	}
	public void setEqModelfamily(String eqModelfamily) {
		this.eqModelfamily = eqModelfamily;
	}
	 
	public String getTypeCategory() {
		return typeCategory;
	}
	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	
	 
	public String getTypeModel() {
		return typeModel;
	}
	public void setTypeModel(String model) {
		this.typeModel = model;
	}
	
	
	 
	public BoardType getDefaultBoardType() {
		return defaultBoardType;
	}
	
	public void setDefaultBoardType(BoardType defaultBoardType) {
		this.defaultBoardType = defaultBoardType;
	}
	 
	public String toString() {
 		return name;
	}
	public boolean isAutoCreateBsw() {
		return autoCreateBsw;
	}

	public void setAutoCreateBsw(boolean autoCreateBsw) {
		this.autoCreateBsw = autoCreateBsw;
	}
	public Set<BoardTypePortDTO> getPorts() {
		return ports;
	}
	public void setPorts(Set<BoardTypePortDTO> ports) {
		this.ports = ports;
	}
	public Set<MotherBoardTypeBoardTypeDTO> getMotherBoardTypeBoardTypes() {
		return motherBoardTypeBoardTypes;
	}
	public void setMotherBoardTypeBoardTypes(Set<MotherBoardTypeBoardTypeDTO> motherBoardTypeBoardTypes) {
		this.motherBoardTypeBoardTypes = motherBoardTypeBoardTypes;
	}
	public Set<MotherBoardTypeSlotDTO> getMotherBoardTypeSlots() {
		return motherBoardTypeSlots;
	}
	public void setMotherBoardTypeSlots(Set<MotherBoardTypeSlotDTO> motherBoardTypeSlots) {
		this.motherBoardTypeSlots = motherBoardTypeSlots;
	}
	public Set<BoardTypeEquipmentProtectionDTO> getBoardTypeEquipmentProtections() {
		return boardTypeEquipmentProtections;
	}
	public void setBoardTypeEquipmentProtections(Set<BoardTypeEquipmentProtectionDTO> boardTypeEquipmentProtections) {
		this.boardTypeEquipmentProtections = boardTypeEquipmentProtections;
	}
	
	
	
}
