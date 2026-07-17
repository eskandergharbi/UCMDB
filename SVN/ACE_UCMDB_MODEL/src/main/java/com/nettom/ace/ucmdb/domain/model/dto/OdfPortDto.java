package com.nettom.ace.ucmdb.domain.model.dto;

public class OdfPortDto {
	private String name;
	private int rowIndex;
	private int columnIndex;
	private String color;
	private String atbName;
	private String atbLongitude;
	private String atbLatitude;
	private String atbSize;
	
	private String magazineName;
	private String cabinetName;
	private String odfName;
	
	private String description;
	
	
	public OdfPortDto(String name, int rowIndex, int columnIndex, String color, String atbName, String atbLongitude,
			String atbLatitude, String atbSize, String magazineName, String cabinetName, String odfName,
			String description) {
		super();
		this.name = name;
		this.rowIndex = rowIndex;
		this.columnIndex = columnIndex;
		this.color = color;
		this.atbName = atbName;
		this.atbLongitude = atbLongitude;
		this.atbLatitude = atbLatitude;
		this.atbSize = atbSize;
		this.magazineName = magazineName;
		this.cabinetName = cabinetName;
		this.odfName = odfName;
		this.description = description;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRowIndex() {
		return rowIndex;
	}
	public void setRowIndex(int rowIndex) {
		this.rowIndex = rowIndex;
	}
	public int getColumnIndex() {
		return columnIndex;
	}
	public void setColumnIndex(int columnIndex) {
		this.columnIndex = columnIndex;
	}
	public String getMagazineName() {
		return magazineName;
	}
	public void setMagazineName(String magazineName) {
		this.magazineName = magazineName;
	}
	public String getCabinetName() {
		return cabinetName;
	}
	public void setCabinetName(String cabinetName) {
		this.cabinetName = cabinetName;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getAtbName() {
		return atbName;
	}

	public void setAtbName(String atbName) {
		this.atbName = atbName;
	}

	public String getAtbLongitude() {
		return atbLongitude;
	}

	public void setAtbLongitude(String atbLongitude) {
		this.atbLongitude = atbLongitude;
	}

	public String getAtbLatitude() {
		return atbLatitude;
	}

	public void setAtbLatitude(String atbLatitude) {
		this.atbLatitude = atbLatitude;
	}

	public String getAtbSize() {
		return atbSize;
	}

	public void setAtbSize(String atbSize) {
		this.atbSize = atbSize;
	}

	public String getOdfName() {
		return odfName;
	}

	public void setOdfName(String odfName) {
		this.odfName = odfName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
	
}
