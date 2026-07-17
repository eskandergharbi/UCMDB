package com.nettom.ace.ucmdb.domain.model;

import java.util.Map;

import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.AccessConfiguration;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
public class CustomNeDetailsMPLS extends CustomNeDetails{

	private static final long serialVersionUID = -4256779452419395767L;

	private String siteId;
	private String siteName;
	private String zoneName;
	private String modelType;
	private String userName;
	private String enable;
	private String password;

	private Double ceInterfaceSpeed;
	private SpeedUnit ceInterfaceSpeedUnit;

	private AccessDeviceType accessDeviceType;

	private String ceLoopBackIp;
	private String ceWanIp1;
	private String ceWanIp2;
	private String ceLanIp;
	private String manageIp;
	private String peIpAddress;

	private LightAbstractInterface lightInterface;

	private String vlanId;
	private RoutingProtocolType routingProtocoltype;

	// Additional Info
	private String serialNumber;
	private String snmpRead;
	private String snmpWrite;
	private String snmpVersion;
	private String swVersion;

	private String siteMainContactName;
	private String siteMainContactNo;
	private String siteAuxiliaryCont1Name;
	private String siteAuxiliaryCont1No;
	private String siteAuxiliaryCont2Name;
	private String siteAuxiliaryCont2No;
	private String siteContactEmail;

	public CustomNeDetailsMPLS(){
		super();
	}

	public CustomNeDetailsMPLS(String name){
		super(name);
	}
	
	public CustomNeDetailsMPLS(String siteId, String siteName, String zoneName, String modelType, String userName,
			String enable, String password, String ceLoopBackIp, String ceWanIp1, String ceWanIp2,String ceLanIp,
			Double ceInterfaceSpeed, SpeedUnit ceInterfaceSpeedUnit, AccessDeviceType accessDeviceType,
			String accessPortType, String accessPortNo, String manageIp, String peIpAddress,
			LightAbstractInterface lightInterface, String vlanId, RoutingProtocolType routingProtocoltype,
			String serialNumber, String snmpRead, String snmpWrite, String snmpVersion, String swVersion,
			String siteMainContactName, String siteMainContactNo, String siteAuxiliaryCont1Name,
			String siteAuxiliaryCont1No, String siteAuxiliaryCont2Name, String siteAuxiliaryCont2No,
			String siteContactEmail) {
		super();
		this.siteId = siteId;
		this.siteName=siteName;
		this.zoneName=zoneName;
		this.modelType = modelType;
		this.userName = userName;
		this.enable = enable;
		this.password = password;
		this.ceLoopBackIp = ceLoopBackIp;
		this.ceWanIp1 = ceWanIp1;
		this.ceWanIp2 = ceWanIp2;
		this.ceLanIp = ceLanIp;
		this.ceInterfaceSpeed = ceInterfaceSpeed;
		this.ceInterfaceSpeedUnit = ceInterfaceSpeedUnit;
		this.accessDeviceType = accessDeviceType;
		this.manageIp = manageIp;
		this.peIpAddress = peIpAddress;
		this.lightInterface = lightInterface;
		this.vlanId = vlanId;
		this.routingProtocoltype = routingProtocoltype;
		this.serialNumber = serialNumber;
		this.snmpRead = snmpRead;
		this.snmpWrite = snmpWrite;
		this.snmpVersion = snmpVersion;
		this.swVersion = swVersion;
		this.siteMainContactName = siteMainContactName;
		this.siteMainContactNo = siteMainContactNo;
		this.siteAuxiliaryCont1Name = siteAuxiliaryCont1Name;
		this.siteAuxiliaryCont1No = siteAuxiliaryCont1No;
		this.siteAuxiliaryCont2Name = siteAuxiliaryCont2Name;
		this.siteAuxiliaryCont2No = siteAuxiliaryCont2No;
		this.siteContactEmail = siteContactEmail;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public String getModelType() {
		return modelType;
	}
	public void setModelType(String modelType) {
		this.modelType = modelType;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEnable() {
		return enable;
	}
	public void setEnable(String enable) {
		this.enable = enable;
	}
		
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getSnmpRead() {
		return snmpRead;
	}

	public void setSnmpRead(String snmpRead) {
		this.snmpRead = snmpRead;
	}

	public String getSnmpWrite() {
		return snmpWrite;
	}

	public void setSnmpWrite(String snmpWrite) {
		this.snmpWrite = snmpWrite;
	}

	public String getSnmpVersion() {
		return snmpVersion;
	}

	public void setSnmpVersion(String snmpVersion) {
		this.snmpVersion = snmpVersion;
	}

	public String getSwVersion() {
		return swVersion;
	}

	public void setSwVersion(String swVersion) {
		this.swVersion = swVersion;
	}

	public String getSiteMainContactName() {
		return siteMainContactName;
	}

	public void setSiteMainContactName(String siteMainContactName) {
		this.siteMainContactName = siteMainContactName;
	}

	public String getSiteMainContactNo() {
		return siteMainContactNo;
	}

	public void setSiteMainContactNo(String siteMainContactNo) {
		this.siteMainContactNo = siteMainContactNo;
	}

	public String getSiteAuxiliaryCont1Name() {
		return siteAuxiliaryCont1Name;
	}

	public void setSiteAuxiliaryCont1Name(String siteAuxiliaryCont1Name) {
		this.siteAuxiliaryCont1Name = siteAuxiliaryCont1Name;
	}

	public String getSiteAuxiliaryCont1No() {
		return siteAuxiliaryCont1No;
	}

	public void setSiteAuxiliaryCont1No(String siteAuxiliaryCont1No) {
		this.siteAuxiliaryCont1No = siteAuxiliaryCont1No;
	}

	public String getSiteAuxiliaryCont2Name() {
		return siteAuxiliaryCont2Name;
	}

	public void setSiteAuxiliaryCont2Name(String siteAuxiliaryCont2Name) {
		this.siteAuxiliaryCont2Name = siteAuxiliaryCont2Name;
	}

	public String getSiteAuxiliaryCont2No() {
		return siteAuxiliaryCont2No;
	}

	public void setSiteAuxiliaryCont2No(String siteAuxiliaryCont2No) {
		this.siteAuxiliaryCont2No = siteAuxiliaryCont2No;
	}

	public String getSiteContactEmail() {
		return siteContactEmail;
	}

	public void setSiteContactEmail(String siteContactEmail) {
		this.siteContactEmail = siteContactEmail;
	}
	

	public String getCeLoopBackIp() {
		return ceLoopBackIp;
	}

	public void setCeLoopBackIp(String ceLoopBackIp) {
		this.ceLoopBackIp = ceLoopBackIp;
	}

	public String getCeWanIp1() {
		return ceWanIp1;
	}

	public void setCeWanIp1(String ceWanIp1) {
		this.ceWanIp1 = ceWanIp1;
	}

	public String getCeWanIp2() {
		return ceWanIp2;
	}

	public void setCeWanIp2(String ceWanIp2) {
		this.ceWanIp2 = ceWanIp2;
	}

	public String getCeLanIp() {
		return ceLanIp;
	}

	public void setCeLanIp(String ceLanIp) {
		this.ceLanIp = ceLanIp;
	}

	public Double getCeInterfaceSpeed() {
		return ceInterfaceSpeed;
	}

	public void setCeInterfaceSpeed(Double ceInterfaceSpeed) {
		this.ceInterfaceSpeed = ceInterfaceSpeed;
	}

	public SpeedUnit getCeInterfaceSpeedUnit() {
		return ceInterfaceSpeedUnit;
	}

	public void setCeInterfaceSpeedUnit(SpeedUnit ceInterfaceSpeedUnit) {
		this.ceInterfaceSpeedUnit = ceInterfaceSpeedUnit;
	}

	public LightAbstractInterface getLightInterface() {
		return lightInterface;
	}

	public void setLightInterface(LightAbstractInterface lightInterface) {
		this.lightInterface = lightInterface;
	}

	public AccessDeviceType getAccessDeviceType() {
		return accessDeviceType;
	}

	public void setAccessDeviceType(AccessDeviceType accessDeviceType) {
		this.accessDeviceType = accessDeviceType;
	}

	public String getManageIp() {
		return manageIp;
	}

	public void setManageIp(String manageIp) {
		this.manageIp = manageIp;
	}
	
	public String getPeIpAddress() {
		return peIpAddress;
	}

	public void setPeIpAddress(String peIpAddress) {
		this.peIpAddress = peIpAddress;
	}

	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	public RoutingProtocolType getRoutingProtocoltype() {
		return routingProtocoltype;
	}

	public void setRoutingProtocoltype(RoutingProtocolType routingProtocoltype) {
		this.routingProtocoltype = routingProtocoltype;
	}

	public static CustomNeDetailsMPLS convertToCustomNeDetailsMPLS(InvNetworkElement node, AccessConfiguration accessConfiguration,NodeType nodeType) {
		CustomNeDetailsMPLS result = new CustomNeDetailsMPLS();
		result.setName(node.getNodeName());
		result.setId(node.getId());
		result.setObjectId(node.getObjectId());

		if(node.getTypeId() != null)
		{
			result.setModelType(node.getTypeName());
		}
		result.setType(node.getNodeType());
		result.setSiteId(node.getSiteId());
		//result.setSiteName(node.getSite().getName());
		//result.setZoneName(node.getSite().getZoneName());

		if(accessConfiguration != null)
		{
			result.setUserName(accessConfiguration.getUserName());
			result.setPassword(accessConfiguration.getNePassword());
		}
		return result;

	}	
	public static CustomNeDetailsMPLS convertToCustomNeDetailsMPLS(InvNetworkElement node, NodeType nodeType,AccessConfiguration accessConfiguration,Map<String,Map<String,String>> addtionalInfoMap){
		CustomNeDetailsMPLS neDetailsMpls=CustomNeDetailsMPLS.convertToCustomNeDetailsMPLS(node,accessConfiguration,nodeType);
		if(addtionalInfoMap!=null && !addtionalInfoMap.isEmpty()){
			neDetailsMpls.setMonitored(NptUtils.parseBoolean(addtionalInfoMap.get(CustomizableAttributesConstants.NE_ATTIBUTE_MONITORED).get(node.getId())));
			neDetailsMpls.setSerialNumber(addtionalInfoMap.get(CustomizableAttributesConstants.SERIAL_NUMBER).get(node.getId()));
			neDetailsMpls.setSnmpRead(addtionalInfoMap.get(CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_READ_COMMUNITY).get(node.getId()));
			neDetailsMpls.setSnmpWrite(addtionalInfoMap.get(CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_WRITE_COMMUNITY).get(node.getId()));
			neDetailsMpls.setSnmpVersion(addtionalInfoMap.get(CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_VERSION).get(node.getId()));
			neDetailsMpls.setSwVersion(addtionalInfoMap.get(CustomizableAttributesConstants.SOFTWARE_VERSION).get(node.getId()));
		}
		return neDetailsMpls;

	}
	
	public static CustomNeDetailsMPLS convertToCustomNeDetailsMPLS(InvNetworkElement node, AccessConfiguration accessConfiguration) {
		CustomNeDetailsMPLS result = new CustomNeDetailsMPLS();
		result.setName(node.getNodeName());
		result.setId(node.getId());
		result.setObjectId(node.getObjectId());
		result.setVendor(node.getManufacturer());
		result.setModelType(node.getModel());
		

		result.setType(node.getNodeType());
		result.setSiteId(node.getSiteId());
		result.setSiteName(node.getSiteName());
		result.setZoneName(node.getZoneName());

		if(accessConfiguration != null)
		{
			result.setUserName(accessConfiguration.getUserName());
			result.setPassword(accessConfiguration.getNePassword());
		}
		return result;

	}	


}
