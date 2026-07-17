package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name="FN_DEVICE")
public class NepDevice extends Followed{


	private static final long serialVersionUID = 5029904549943169749L;
	
	private String serialNumber;
	private String deviceType;
	private String itemCode;
	private String subscriber;
	private String vendor;
	private String login;
	private String installed;
	private String status;
	private Long fnWorkOrder;
	
	private String activatedBy;
	private String activationDate;
	private String changeReason;
	private String port;
	
	private String serviceInstanceId;
	private String locationId;
	
	private String stbSequence;
	private String stbGuid;

	public NepDevice() {
		super();
	}

	public NepDevice(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String serialNumber, String deviceType, String itemCode, String subscriber, String vendor, String login,
			String installed, String status, Long fnWorkOrder, String activatedBy, String activationDate,
			String changeReason, String port, String serviceInstanceId, String locationId, String stbSequence, String stbGuid) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.serialNumber = serialNumber;
		this.deviceType = deviceType;
		this.itemCode = itemCode;
		this.subscriber = subscriber;
		this.vendor = vendor;
		this.login = login;
		this.installed = installed;
		this.status = status;
		this.fnWorkOrder = fnWorkOrder;
		this.activatedBy = activatedBy;
		this.activationDate = activationDate;
		this.changeReason = changeReason;
		this.port = port;
		this.serviceInstanceId = serviceInstanceId;
		this.locationId = locationId;
		this.stbSequence = stbSequence;
		this.stbGuid = stbGuid;
	}
	
	@Id
	public String getId(){
		return id;
	}
	
	@Column(name = "DEVICE_TYPE")
	public String getDeviceType() {
		return deviceType;
	}


	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}

	@Column(name = "ITEM_CODE")
	public String getItemCode() {
		return itemCode;
	}


	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}


	@Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}


	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}


    @Column(name = "SUBSCRIBER_ID")
	public String getSubscriber() {
		return subscriber;
	}


	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	@Column(name = "VENDOR")
	public String getVendor() {
		return vendor;
	}


	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	@Column(name = "LOGIN")
	public String getLogin() {
		return login;
	}


	public void setLogin(String login) {
		this.login = login;
	}

	@Column(name = "INSTALLED")
	public String getInstalled() {
		return installed;
	}


	public void setInstalled(String installed) {
		this.installed = installed;
	}
	
	@Column(name = "STATUS")
	public String getStatus() {
		return status;
	}
	
	
	public void setStatus(String status) {
		this.status = status;
	}

    @Column(name = "WO_ID")
	public Long getFnWorkOrder() {
		return fnWorkOrder;
	}

	public void setFnWorkOrder(Long fnWorkOrder) {
		this.fnWorkOrder = fnWorkOrder;
	}

	@Column(name = "ACTIVATED_BY")
	public String getActivatedBy() {
		return activatedBy;
	}


	public void setActivatedBy(String activatedBy) {
		this.activatedBy = activatedBy;
	}


	@Column(name = "ACTIVATION_DATE")
	public String getActivationDate() {
		return activationDate;
	}


	public void setActivationDate(String activationDate) {
		this.activationDate = activationDate;
	}

	@Column(name = "CHANGE_REASON")
	public String getChangeReason() {
		return changeReason;
	}


	public void setChangeReason(String changeReason) {
		this.changeReason = changeReason;
	}

	@Column(name = "PORT")
	public String getPort() {
		return port;
	}


	public void setPort(String port) {
		this.port = port;
	}
	
	@Column(name = "SERVICE_INSTANCE_ID")
	public String getServiceInstanceId() {
		return serviceInstanceId;
	}


	public void setServiceInstanceId(String serviceInstanceId) {
		this.serviceInstanceId = serviceInstanceId;
	}


	@Column(name = "LOCATION_ID")
	public String getLocationId() {
		return locationId;
	}


	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	@Column(name = "STB_SEQ")
	public String getStbSequence() {
		return stbSequence;
	}

	public void setStbSequence(String stbSequence) {
		this.stbSequence = stbSequence;
	}

	@Column(name = "STB_GUID")
	public String getStbGuid() {
		return stbGuid;
	}

	public void setStbGuid(String stbGuid) {
		this.stbGuid = stbGuid;
	}
}
