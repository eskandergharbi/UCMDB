package com.nettom.ace.ucmdb.domain.model.view.dashboard;

public class NeByManufacturer {
	private String manufacturerId;
	private String manufacturer;
	private Long count;

	public NeByManufacturer() {

	}

	public String getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

}
