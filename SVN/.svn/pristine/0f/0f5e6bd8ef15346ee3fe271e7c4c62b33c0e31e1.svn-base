
package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "UCMDB_ADSL_VW")
public class InvAdsl extends Followed {
	/**
	 * 
	 */
	private static final long serialVersionUID = 499348021851666603L;
	private Integer customerTelephoneNo;
	private String staticIP;
	private String bras;
	private String brasSubInterface;
	private String msanName;
	private String msanManagementIp;
	private String msanPort;
	private Integer serviceVlan;
	private Integer innerVlan;
	private String remark;
	private String msanIPAddress;
	private String staticIPAddress;
	private String staticIpPrefix;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Customer Telephone No", order = 0)
	@Column(name = "CUSTOMER_TELEPHONE_NO")
	public Integer getCustomerTelephoneNo() {
		return customerTelephoneNo;
	}
	public void setCustomerTelephoneNo(Integer customerTelephoneNo) {
		this.customerTelephoneNo = customerTelephoneNo;
	}

	@PropertyUI(displayName = "Static IP", order = 1)
	@Column(name = "STATIC_IP")
	public String getStaticIP() {
		return staticIP;
	}
	public void setStaticIP(String staticIP) {
		this.staticIP = staticIP;
	}

	@PropertyUI(displayName = "BRAS", order = 2)
	@Column(name = "BRAS")
	public String getBras() {
		return bras;
	}
	public void setBras(String bras) {
		this.bras = bras;
	}

	@PropertyUI(displayName = "BRAS Sub-Interface", order = 3)
	@Column(name = "BRAS_SUB_INTERFACES")
	public String getBrasSubInterface() {
		return brasSubInterface;
	}
	public void setBrasSubInterface(String brasSubInterface) {
		this.brasSubInterface = brasSubInterface;
	}

	@PropertyUI(displayName = "MSAN Name", order = 4)
	@Column(name = "MSAN_NAME")
	public String getMsanName() {
		return msanName;
	}
	public void setMsanName(String msanName) {
		this.msanName = msanName;
	}

	@PropertyUI(displayName = "MSAN Management IP", order = 5)
	@Column(name = "MSAN_MANAGEMENT_IP")
	public String getMsanManagementIp() {
		return msanManagementIp;
	}
	public void setMsanManagementIp(String msanManagementIp) {
		this.msanManagementIp = msanManagementIp;
	}

	@PropertyUI(displayName = "MSAN Port", order = 6)
	@Column(name = "MSAN_PORT")
	public String getMsanPort() {
		return msanPort;
	}
	public void setMsanPort(String msanPort) {
		this.msanPort = msanPort;
	}

	@PropertyUI(displayName = "Service VLAN", order = 7)
	@Column(name = "SERVICE_VLAN")
	public Integer getServiceVlan() {
		return serviceVlan;
	}
	public void setServiceVlan(Integer serviceVlan) {
		this.serviceVlan = serviceVlan;
	}

	@PropertyUI(displayName = "Inner VLAN", order = 8)
	@Column(name = "INNER_VLAN")
	public Integer getInnerVlan() {
		return innerVlan;
	}
	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
	}

	@PropertyUI(displayName = "REMARK", order = 9)
	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name = "MSANIPADDRESS")
	public String getMsanIPAddress() {
		return msanIPAddress;
	}

	public void setMsanIPAddress(String msanIPAddress) {
		this.msanIPAddress = msanIPAddress;
	}

	@Column(name = "STATICIPADDRESS")
	public String getStaticIPAddress() {
		return staticIPAddress;
	}

	public void setStaticIPAddress(String staticIPAddress) {
		this.staticIPAddress = staticIPAddress;
	}

	@Column(name = "STATICIPPREFIX")
	public String getStaticIpPrefix() {
		return staticIpPrefix;
	}

	public void setStaticIpPrefix(String staticIpPrefix) {
		this.staticIpPrefix = staticIpPrefix;
	}
	
	
}
