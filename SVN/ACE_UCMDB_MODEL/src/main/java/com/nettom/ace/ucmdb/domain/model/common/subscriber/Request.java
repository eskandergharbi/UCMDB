package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name="REQUEST")
public class Request extends Followed{

	
	private static final long serialVersionUID = -5827077442529903475L;
	
	private String requestNo;
	private String requestType;
	private String tag;
	private String buildingName;
	private String buildingNo;
	private	String floorNo;
	private	String flatNo;
	private	String packages;
	private String handsetSerialNo;
	private String wifiPassword; 
	private String networkType;

	private String serviceType;
	private String swatWoNo;//swat work order number
	private String swatSoStatus; // swat service order status
	private String swatSoNo;//swat service order number

	private String dType;
	
	private String iptv;
	private String pendAreaClass;
	private Integer scn;
	private String ports;
	private Date relsDate;
	private String relsRemarks;
	private String relsBy;
	private Integer numCount;
	
	private String obcTag;
	
	private String errorCode;
	private String remarks;
	
	private String olt;
	private String fdh;
	private String ap;
	private String apSplitterInfo;
	private String ftp;
	private String atb;
	
	private String ontSerialNo;
	private String handsetMake;
	private String ontMake;
	
	private String customerType;
	
	private String deviceId;
	private String ontId;
	private String portVal;
	private Boolean validatedWithIlink;
	
	private String preconnectNo;
	
	private Boolean migratedRequest = false ;
	
	public Request() {
		super();
	}

	public Request(String requestNo,String requestType) {
		super();
		this.requestNo = requestNo;
		this.requestType = requestType;
	}
	
	public Request(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate, String requestNo,String requestType) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.requestNo = requestNo;
		this.requestType = requestType;
	}
	
	public Request(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate, String requestNo,
			String requestType, String tag, String buildingName, String buildingNo, String floorNo, String flatNo,
			String packages, String handsetSerialNo, String wifiPassword, String serviceType, String swatWoNo,
			String swatSoStatus, String swatSoNo, String dType, String pendAreaClass, Integer scn, String ports, String iptv, Integer numCount, String obcTag,
			String errorCode, String remarks, String networkType,String customerType) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.requestNo = requestNo;
		this.requestType = requestType;
		this.tag = tag;
		this.buildingName = buildingName;
		this.buildingNo = buildingNo;
		this.floorNo = floorNo;
		this.flatNo = flatNo;
		this.packages = packages;
		this.handsetSerialNo = handsetSerialNo;
		this.wifiPassword = wifiPassword;
		this.serviceType = serviceType;
		this.swatWoNo = swatWoNo;
		this.swatSoStatus = swatSoStatus;
		this.swatSoNo = swatSoNo;
		this.dType = dType;
		this.pendAreaClass = pendAreaClass;
		this.scn = scn;
		this.ports = ports;
		this.iptv = iptv;
		this.numCount = numCount;
		this.obcTag = obcTag;
		this.errorCode = errorCode;
		this.remarks = remarks;
		this.networkType = networkType;
		this.customerType = customerType;
	}

	@Id
	@Column(name="ID")
	public String getId() {
		return id;
	}
	
	@Column(name="REQUEST_NO")
	public String getRequestNo() {
		return requestNo;
	}

	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}

	@Column(name="REQUEST_TYPE")
	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	@Column(name="TAG")
	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	@Column(name="BUILDING_NAME")
	public String getBuildingName() {
		return buildingName;
	}

	public void setBuildingName(String buildingName) {
		this.buildingName = buildingName;
	}

	@Column(name="BUILDING_NO")
	public String getBuildingNo() {
		return buildingNo;
	}

	public void setBuildingNo(String buildingNo) {
		this.buildingNo = buildingNo;
	}

	@Column(name="FLOOR_NO")
	public String getFloorNo() {
		return floorNo;
	}

	public void setFloorNo(String floorNo) {
		this.floorNo = floorNo;
	}

	@Column(name="FLAT_NO")
	public String getFlatNo() {
		return flatNo;
	}

	public void setFlatNo(String flatNo) {
		this.flatNo = flatNo;
	}
	@Column(name="PACKAGE")
	public String getPackages() {
		return packages;
	}

	public void setPackages(String packages) {
		this.packages = packages;
	}
	@Column(name="HANDSET_SERIAL_NO")
	public String getHandsetSerialNo() {
		return handsetSerialNo;
	}

	public void setHandsetSerialNo(String handsetSerialNo) {
		this.handsetSerialNo = handsetSerialNo;
	}

	
	@Column(name="WIFI_PASSWORD")
	public String getWifiPassword() {
		return wifiPassword;
	}

	public void setWifiPassword(String wifiPassword) {
		this.wifiPassword = wifiPassword;
	}
	
	@Column(name = "SERVICE_TYPE")
	public String getServiceType() {
		return serviceType;
	}
	
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	
	@Column(name = "SWATWONO")
	public String getSwatWoNo() {
		return swatWoNo;
	}
	
	public void setSwatWoNo(String swatWoNo) {
		this.swatWoNo = swatWoNo;
	}
	
	@Column(name = "SWATSONO")
	public String getSwatSoNo() {
		return swatSoNo;
	}
	
	public void setSwatSoNo(String swatSoNo) {
		this.swatSoNo = swatSoNo;
	}
	
	@Column(name = "SWATSOSTAT")
	public String getSwatSoStatus() {
		return swatSoStatus;
	}
	
	public void setSwatSoStatus(String swatSoStatus) {
		this.swatSoStatus = swatSoStatus;
	}
	
	

	@Column(name = "IPTV")
	public String getIptv() {
		return iptv;
	}

	public void setIptv(String iptv) {
		this.iptv = iptv;
	}

	@Column(name = "PEND_AREACLASS")
	public String getPendAreaClass() {
		return pendAreaClass;
	}

	public void setPendAreaClass(String pendAreaClass) {
		this.pendAreaClass = pendAreaClass;
	}

	@Column(name = "SCN")
	public Integer getScn() {
		return scn;
	}

	public void setScn(Integer scn) {
		this.scn = scn;
	}

	@Column(name = "PORTS")
	public String getPorts() {
		return ports;
	}

	public void setPorts(String ports) {
		this.ports = ports;
	}

	@Column(name = "RELS_DATE")
	public Date getRelsDate() {
		return relsDate;
	}

	public void setRelsDate(Date relsDate) {
		this.relsDate = relsDate;
	}

	@Column(name = "RELS_REMARKS")
	public String getRelsRemarks() {
		return relsRemarks;
	}

	public void setRelsRemarks(String relsRemarks) {
		this.relsRemarks = relsRemarks;
	}

	@Column(name = "RELS_BY")
	public String getRelsBy() {
		return relsBy;
	}

	public void setRelsBy(String relsBy) {
		this.relsBy = relsBy;
	}

	@Column(name = "NUM_COUNT")
	public Integer getNumCount() {
		return numCount;
	}

	public void setNumCount(Integer numCount) {
		this.numCount = numCount;
	}
	
	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "OBCTAG")
	public String getObcTag() {
		return obcTag;
	}

	public void setObcTag(String obcTag) {
		this.obcTag = obcTag;
	}

	@Column(name="ERROR_CODE")
	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	@Column(name="REMARKS")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	@Column(name = "NETWORK_TYPE")
	public String getNetworkType() {
		return networkType;
	}

	public void setNetworkType(String networkType) {
		this.networkType = networkType;
	}
	
	@Column(name = "ONT_SERIAL_NO")
	public String getOntSerialNo() {
		return ontSerialNo;
	}
	
	public void setOntSerialNo(String ontSerialNo) {
		this.ontSerialNo = ontSerialNo;
	}
	
	@Column(name = "OLT")
	public String getOlt() {
		return olt;
	}
	
	public void setOlt(String olt) {
		this.olt = olt;
	}
	
	@Column(name = "FDH")
	public String getFdh() {
		return fdh;
	}
	
	public void setFdh(String fDH) {
		fdh = fDH;
	}
	
	@Column(name = "AP")
	public String getAp() {
		return ap;
	}
	
	public void setAp(String aP) {
		ap = aP;
	}
	
	@Column(name = "AP_SPLITTER_INFO")
	public String getApSplitterInfo() {
		return apSplitterInfo;
	}
	
	public void setApSplitterInfo(String apSplitterInfo) {
		this.apSplitterInfo = apSplitterInfo;
	}
	
	@Column(name = "FTP")
	public String getFtp() {
		return ftp;
	}
	
	public void setFtp(String ftp) {
		this.ftp = ftp;
	}
	
	@Column(name = "ATB")
	public String getAtb() {
		return atb;
	}
	
	public void setAtb(String atb) {
		this.atb = atb;
	}
	
	@Column(name = "HANDSET_MAKE")
	public String getHandsetMake() {
		return handsetMake;
	}
	
	public void setHandsetMake(String handsetMake) {
		this.handsetMake = handsetMake;
	}
	
	@Column(name = "ONT_MAKE")
	public String getOntMake() {
		return ontMake;
	}
	
	public void setOntMake(String ontMake) {
		this.ontMake = ontMake;
	}
	
	@Column(name = "CUSTOMER_TYPE")
	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}	
	
	@Column(name = "DEVICE_ID")
	public String getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

	@Column(name = "ONT_ID")
	public String getOntId() {
		return ontId;
	}

	public void setOntId(String ontId) {
		this.ontId = ontId;
	}

	@Column(name = "PORT_VAL")
	public String getPortVal() {
		return portVal;
	}

	public void setPortVal(String portVal) {
		this.portVal = portVal;
	}

	@Column(name = "ILINK_VALIDATION")
	public Boolean getValidatedWithIlink() {
		return validatedWithIlink;
	}

	public void setValidatedWithIlink(Boolean validatedWithIlink) {
		this.validatedWithIlink = validatedWithIlink;
	}	
	
	@Column(name = "PRECONNECT_NO")
	public String getPreconnectNo() {
		return preconnectNo;
	}

	public void setPreconnectNo(String preconnectNo) {
		this.preconnectNo = preconnectNo;
	}

	@Column(name="MIGRATED_REQUEST")
	public Boolean isMigratedRequest() {
		return migratedRequest;
	}

	public void setMigratedRequest(Boolean migratedRequest) {
		this.migratedRequest = migratedRequest;
	}
}
