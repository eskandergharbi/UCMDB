package com.nettom.ace.ucmdb.domain.warehouse.tracking;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "WAREHOUSE_ASSET_TRACKER")
public class WarehouseAssetTracker extends Followed {

	private static final long serialVersionUID = -5812286225051285439L;

	private String serialNumber;
	private String tag;
	private String rfid;
	private String assetType;
	private String modelNumber;
	private Boolean isBulkType;
	private Integer quantity;
	private WareHouseAssetTrackerStatus wareHouseAssetTrackerStatus;
	private LocalDateTime trackerDate;
	private String warehouseSourceId;
	private String warehouseSourceName;
	private String warehouseDestinationId;
	private String warehouseDestinationName;

	public WarehouseAssetTracker() {
		super();
	}

	public WarehouseAssetTracker(String serialNumber, String tag, String rfid, String assetType, String modelNumber,
			Boolean isBulkType, Integer quantity, WareHouseAssetTrackerStatus wareHouseAssetTrackerStatus,
			LocalDateTime trackerDate, String warehouseSourceId, String warehouseSourceName,
			String warehouseDestinationId, String warehouseDestinationName) {
		super();
		this.serialNumber = serialNumber;
		this.tag = tag;
		this.rfid = rfid;
		this.assetType = assetType;
		this.modelNumber = modelNumber;
		this.isBulkType = isBulkType;
		this.quantity = quantity;
		this.wareHouseAssetTrackerStatus = wareHouseAssetTrackerStatus;
		this.trackerDate = trackerDate;
		this.warehouseSourceId = warehouseSourceId;
		this.warehouseSourceName = warehouseSourceName;
		this.warehouseDestinationId = warehouseDestinationId;
		this.warehouseDestinationName = warehouseDestinationName;
	}

	public WarehouseAssetTracker(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, String serialNumber, String tag, String rfid, String assetType,
			String modelNumber, Boolean isBulkType, Integer quantity,
			WareHouseAssetTrackerStatus wareHouseAssetTrackerStatus, LocalDateTime trackerDate,
			String warehouseSourceId, String warehouseSourceName, String warehouseDestinationId,
			String warehouseDestinationName) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.serialNumber = serialNumber;
		this.tag = tag;
		this.rfid = rfid;
		this.assetType = assetType;
		this.modelNumber = modelNumber;
		this.isBulkType = isBulkType;
		this.quantity = quantity;
		this.wareHouseAssetTrackerStatus = wareHouseAssetTrackerStatus;
		this.trackerDate = trackerDate;
		this.warehouseSourceId = warehouseSourceId;
		this.warehouseSourceName = warehouseSourceName;
		this.warehouseDestinationId = warehouseDestinationId;
		this.warehouseDestinationName = warehouseDestinationName;
	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@Column(name = "TAG")
	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	@Column(name = "RFID")
	public String getRfid() {
		return rfid;
	}

	public void setRfid(String rfid) {
		this.rfid = rfid;
	}

	@Column(name = "ASSET_TYPE")
	public String getAssetType() {
		return assetType;
	}

	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}

	@Column(name = "MODEL_NUMBER")
	public String getModelNumber() {
		return modelNumber;
	}

	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}

	@Column(name = "IS_BULK_TYPE")
	public Boolean getIsBulkType() {
		return isBulkType;
	}

	public void setIsBulkType(Boolean isBulkType) {
		this.isBulkType = isBulkType;
	}

	@Column(name = "QUANTITY")
	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "WAREHOUSE_ASSET_TRACKER_STATUS")
	public WareHouseAssetTrackerStatus getWareHouseAssetTrackerStatus() {
		return wareHouseAssetTrackerStatus;
	}

	public void setWareHouseAssetTrackerStatus(WareHouseAssetTrackerStatus wareHouseAssetTrackerStatus) {
		this.wareHouseAssetTrackerStatus = wareHouseAssetTrackerStatus;
	}

	@Column(name = "TRACKER_DATE")
	public LocalDateTime getTrackerDate() {
		return trackerDate;
	}

	public void setTrackerDate(LocalDateTime trackerDate) {
		this.trackerDate = trackerDate;
	}

	@Column(name = "WAREHOUSE_SOURCE_ID")
	public String getWarehouseSourceId() {
		return warehouseSourceId;
	}

	public void setWarehouseSourceId(String warehouseSourceId) {
		this.warehouseSourceId = warehouseSourceId;
	}

	@Column(name = "WAREHOUSE_SOURCE_NAME")
	public String getWarehouseSourceName() {
		return warehouseSourceName;
	}

	public void setWarehouseSourceName(String warehouseSourceName) {
		this.warehouseSourceName = warehouseSourceName;
	}

	@Column(name = "WAREHOUSE_DESTINATION_ID")
	public String getWarehouseDestinationId() {
		return warehouseDestinationId;
	}

	public void setWarehouseDestinationId(String warehouseDestinationId) {
		this.warehouseDestinationId = warehouseDestinationId;
	}

	@Column(name = "WAREHOUSE_DESTINATION_NAME")
	public String getWarehouseDestinationName() {
		return warehouseDestinationName;
	}

	public void setWarehouseDestinationName(String warehouseDestinationName) {
		this.warehouseDestinationName = warehouseDestinationName;
	}

}
