package com.nettom.ace.ucmdb.domain.model.view.warehouse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.warehouse.WarehouseType;

@Entity
@Table(name = "INV_WAREHOUSE_VW")
public class InvWarehouseView extends Followed {

	private static final long serialVersionUID = 8976783241816660344L;

	private String warehouseId;
	private String warehouseName;
	private Double latitude;
	private Double longitute;
	private String zoneId;
	private String status;
	private String address;
	private WarehouseType warehouseType;
	private String mainContact;
	private String phoneNumber;

	public InvWarehouseView() {

	}

	public InvWarehouseView(String warehouseId) {
		this(null, warehouseId, null, null, null, null, null, null, null, null, null);
	}

	public InvWarehouseView(String id, String warehouseId) {
		this(id, warehouseId, null, null, null, null, null, null, null, null, null);
	}

	public InvWarehouseView(String id, String warehouseId, String warehouseName, Double latitude, Double longitute,
			String zoneId, String status, String address, WarehouseType warehouseType, String mainContact,
			String phoneNumber) {
		this.id = id;
		this.warehouseId = warehouseId;
		this.warehouseName = warehouseName;
		this.latitude = latitude;
		this.longitute = longitute;
		this.zoneId = zoneId;
		this.status = status;
		this.address = address;
		this.warehouseType = warehouseType;
		this.mainContact = mainContact;
		this.phoneNumber = phoneNumber;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return this.id;
	}

	@Column(name = "WAREHOUSE_ID")
	public String getWarehouseId() {
		return this.warehouseId;
	}

	public void setWarehouseId(String warehouseId) {
		this.warehouseId = warehouseId;
	}

	@Column(name = "WAREHOUSE_NAME")
	public String getWarehouseName() {
		return this.warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

	@Column(name = "LATITUDE")
	public Double getLatitude() {
		return this.latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	@Column(name = "LONGITUTE")
	public Double getLongitute() {
		return this.longitute;
	}

	public void setLongitute(Double longitute) {
		this.longitute = longitute;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return this.zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	@Column(name = "STATUS")
	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Column(name = "ADDRESS")
	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "WAREHOUSE_TYPE")
	public WarehouseType getWarehouseType() {
		return this.warehouseType;
	}

	public void setWarehouseType(WarehouseType warehouseType) {
		this.warehouseType = warehouseType;
	}

	@Column(name = "MAIN_CONTACT")
	public String getMainContact() {
		return this.mainContact;
	}

	public void setMainContact(String mainContact) {
		this.mainContact = mainContact;
	}

	@Column(name = "PHONE_NUMBER")
	public String getPhoneNumber() {
		return this.phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	@Transient
	public static Map<String, InvWarehouseView> getGroupedWarehousesById(List<InvWarehouseView> warehouses) {
		Map<String, InvWarehouseView> res = new HashMap<>();
		if (warehouses != null && !warehouses.isEmpty()) {
			for (InvWarehouseView warehouse : warehouses) {
				if (warehouse.getId() != null) {
					res.put(warehouse.getId(), warehouse);
				}
			}
		}
		return res;
	}

	@Transient
	public static Map<String, InvWarehouseView> getWarehousesByUpperWarehouseId(List<InvWarehouseView> warehouses) {
		Map<String, InvWarehouseView> res = new HashMap<String, InvWarehouseView>();

		if (warehouses == null)
			return res;

		for (InvWarehouseView warehouse : warehouses) {
			if (warehouse.getWarehouseId() != null) {
				res.put(warehouse.getWarehouseId().toUpperCase(), warehouse);
			}
		}
		return res;
	}

}
