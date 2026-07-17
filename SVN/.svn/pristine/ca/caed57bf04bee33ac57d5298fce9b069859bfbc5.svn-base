package com.nettom.ace.ucmdb.domain.model.view;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Formula;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZoneCategory;

@Entity
@Table(name = "UCMDB_ZONE_VW")
public class InvZone extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8153461974876625539L;

	private String displayName;
	private String boundaryType;
	private String category;
	private String zoneTypeName;
	private Double area;
	private String areaId;
	private String backGrougColor;
	private String borderColor;
	private LocalDateTime changeDate;
	private String changedBy;
	private Boolean defaultZone;
	private String externalCode;
	private LocalDateTime insertDate;
	private String insertedBy;
	private String name;
	private String netStatus;
	private String statusName;
	private String networkId;
	private String objectId;
	private String parentZone;
	private String subnetStatus;
	private String zoneCategory;
	private String zoneTypeId;

	@Id
	@Column(name = "ZONE_ID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@Transient
	public String getFormatedDisplayName() {
		if (getDisplayName() != null && !getDisplayName().isEmpty())
			return getDisplayName();
		else
			return getName();
	}

	@Column(name = "DISPLAY_NAME")
	@PropertyUI(displayName = "Name", order = 0, searchPath = "invZone.name")
	public String getDisplayName() {
		return (displayName != null && !displayName.trim().isEmpty()) ? displayName : getName();
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	@PropertyUI(displayName = "Boundary Type", order = 1)
	@Column(name = "BOUNDARY_TYPE")
	public String getBoundaryType() {
		return boundaryType;
	}

	public void setBoundaryType(String boundaryType) {
		this.boundaryType = boundaryType;
	}

	@PropertyUI(displayName = "Category", order = 2)
	@Column(name = "CATEGORY")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@PropertyUI(displayName = "Type", order = 3)
	@Column(name = "ZONE_TYPE")
	public String getZoneTypeName() {
		return zoneTypeName;
	}

	public void setZoneTypeName(String zoneTypeName) {
		this.zoneTypeName = zoneTypeName;
	}

	@Transient
	public ZoneType getZoneType() {
		ZoneType zoneType = new ZoneType();
		zoneType.setId(getZoneTypeId());
		zoneType.setName(getZoneTypeName());
		return zoneType;
	}

	public void setZoneType(ZoneType zoneType) {
		if (zoneType != null) {
			setZoneTypeId(zoneType.getId());
			setZoneTypeName(zoneType.getName());
		}

	}

	@Column(name = "AREA")
	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	@Column(name = "AREA_ID")
	public String getAreaId() {
		return areaId;
	}

	public void setAreaId(String areaId) {
		this.areaId = areaId;
	}

	@Column(name = "BACKGROUGCOLOR")
	public String getBackGrougColor() {
		return backGrougColor;
	}

	public void setBackGrougColor(String backGrougColor) {
		this.backGrougColor = backGrougColor;
	}

	@Column(name = "BORDERCOLOR")
	public String getBorderColor() {
		return borderColor;
	}

	public void setBorderColor(String borderColor) {
		this.borderColor = borderColor;
	}

	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

	@Column(name = "CHANGEDBY")
	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	@Column(name = "DEFAULTZONE")
	public Boolean getDefaultZone() {
		return defaultZone;
	}

	public void setDefaultZone(Boolean defaultZone) {
		this.defaultZone = defaultZone;
	}

	@Column(name = "EXTERNAL_CODE")
	public String getExternalCode() {
		return externalCode;
	}

	public void setExternalCode(String externalCode) {
		this.externalCode = externalCode;
	}

	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "NET_STATUS")
	public String getNetStatus() {
		return netStatus;
	}

	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}

	@Column(name = "STATUS_NAME")
	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	@Column(name = "NETWORK_ID")
	public String getNetworkId() {
		return networkId;
	}

	public void setNetworkId(String networkId) {
		this.networkId = networkId;
	}

	@Column(name = "OBJECT_ID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "PARENT_ZONE")
	public String getParentZone() {
		return parentZone;
	}

	public void setParentZone(String parentZone) {
		this.parentZone = parentZone;
	}

	@Column(name = "SUBNETSTATUS")
	public String getSubnetStatus() {
		return subnetStatus;
	}

	public void setSubnetStatus(String subnetStatus) {
		this.subnetStatus = subnetStatus;
	}

	@Column(name = "ZONE_CATEGORY")
	public String getZoneCategory() {
		return zoneCategory;
	}

	public void setZoneCategory(String zoneCategory) {
		this.zoneCategory = zoneCategory;
	}

	@Column(name = "ZONETYPEID")
	public String getZoneTypeId() {
		return zoneTypeId;
	}

	public void setZoneTypeId(String zoneTypeId) {
		this.zoneTypeId = zoneTypeId;
	}

	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setStatusName(netStatus.getName());
		}
	}

	public NpsZone toZone() {
		NpsZone zone = new NpsZone();
		zone.setId(getId());
		zone.setChangedate(getChangeDate());
		zone.setChangedby(getChangedBy());
		zone.setInsertBy(getInsertedBy());
		zone.setInsertdate(getInsertDate());
		zone.setNetStatus(getNetStatus());
		zone.setSubNetStatus(getSubnetStatus());
		zone.setName(getName());
		zone.setDisplayName(getDisplayName());
		zone.setObjectId(getObjectId());
		zone.setParentZone(getParentZone());
		zone.setZoneType(getZoneTypeId());
		zone.setCategory(getCategory());
		zone.setBorderColor(getBorderColor());
		zone.setArea(getAreaId());
		zone.setAreaM(getArea());
		zone.setBackGroudColor(getBackGrougColor());
		zone.setExternalCode(getExternalCode());
		zone.setNetworkId(getNetworkId());
		if (getZoneCategory() != null)
			zone.setZoneCategory(ZoneCategory.fromString(getZoneCategory()));
//		zone.setVersionId(getVersionId());
//		zone.setProvisionedDate(getProvisionedDate());
//		zone.setBoundaryType(getBoundaryType());
//		zone.setZonePoints((LinkedHashSet<ZonePoint>) .getZonePoints());
//		zone.setBackGroundColorReal(getBackGroundColorReal());
//		zone.setBorderColorReal(getBorderColorReal());
//		zone.setBoundaryType(getBoundaryType());
//		zone.setZoneCategory(getZoneCategory());
		return zone;
	}
}
