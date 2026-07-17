package com.nettom.ace.ucmdb.domain.model.ipManagement;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ADSL")
public class Adsl extends Followed {

	private static final long serialVersionUID = -3301675939157026144L;

	private Integer customerTelephoneNo;
	private String staticIP;
	private String bras;
	private String brasSubInterfaces;
	private String msanName;
	private String msanManagementIP;
	private String msanPort;
	private Integer serviceVlan;
	private Integer innerVlan;
	private String remark;

	public Adsl() {
		super();
	}

	public Adsl(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			Integer customerTelephoneNo, String staticIP, String bras, String brasSubInterfaces, String msanName,
			String msanManagementIP, String msanPort, Integer serviceVlan, Integer innerVlan, String remark) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.customerTelephoneNo = customerTelephoneNo;
		this.staticIP = staticIP;
		this.bras = bras;
		this.brasSubInterfaces = brasSubInterfaces;
		this.msanName = msanName;
		this.msanManagementIP = msanManagementIP;
		this.msanPort = msanPort;
		this.serviceVlan = serviceVlan;
		this.innerVlan = innerVlan;
		this.remark = remark;
	}

	@Id
	public String getId() {
		return id;
	}

	@Transient
	public String getKey() {
		return "" + bras + "<___>" + brasSubInterfaces;
	}

	@Column(name = "CUSTOMER_TELEPHONE_NO")
	public Integer getCustomerTelephoneNo() {
		return customerTelephoneNo;
	}

	public void setCustomerTelephoneNo(Integer customerTelephoneNo) {
		this.customerTelephoneNo = customerTelephoneNo;
	}

	@Column(name = "STATIC_IP")
	public String getStaticIP() {
		return staticIP;
	}

	public void setStaticIP(String staticIP) {
		this.staticIP = staticIP;
	}

	@Column(name = "BRAS")
	public String getBras() {
		return bras;
	}

	public void setBras(String bras) {
		this.bras = bras;
	}

	@Column(name = "BRAS_SUB_INTERFACES")
	public String getBrasSubInterfaces() {
		return brasSubInterfaces;
	}

	public void setBrasSubInterfaces(String brasSubInterfaces) {
		this.brasSubInterfaces = brasSubInterfaces;
	}

	@Column(name = "MSAN_NAME")
	public String getMsanName() {
		return msanName;
	}

	public void setMsanName(String msanName) {
		this.msanName = msanName;
	}

	@Column(name = "MSAN_MANAGEMENT_IP")
	public String getMsanManagementIP() {
		return msanManagementIP;
	}

	public void setMsanManagementIP(String msanManagementIP) {
		this.msanManagementIP = msanManagementIP;
	}

	@Column(name = "MSAN_PORT")
	public String getMsanPort() {
		return msanPort;
	}

	public void setMsanPort(String msanPort) {
		this.msanPort = msanPort;
	}

	@Column(name = "SERVICE_VLAN")
	public Integer getServiceVlan() {
		return serviceVlan;
	}

	public void setServiceVlan(Integer serviceVlan) {
		this.serviceVlan = serviceVlan;
	}

	@Column(name = "INNER_VLAN")
	public Integer getInnerVlan() {
		return innerVlan;
	}

	public void setInnerVlan(Integer innerVlan) {
		this.innerVlan = innerVlan;
	}

	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Adsl copyFrom(Adsl newAdsl) {

		if (newAdsl.getCustomerTelephoneNo() != null)
			this.customerTelephoneNo = newAdsl.getCustomerTelephoneNo();

		if (newAdsl.getStaticIP() != null && !newAdsl.getStaticIP().isEmpty())
			this.staticIP = newAdsl.getStaticIP();

		if (newAdsl.getBras() != null && !newAdsl.getBras().isEmpty())
			this.bras = newAdsl.getBras();

		if (newAdsl.getBrasSubInterfaces() != null && !newAdsl.getBrasSubInterfaces().isEmpty())
			this.brasSubInterfaces = newAdsl.getBrasSubInterfaces();

		if (newAdsl.getMsanName() != null && !newAdsl.getMsanName().isEmpty())
			this.msanName = newAdsl.getMsanName();

		if (newAdsl.getMsanManagementIP() != null && !newAdsl.getMsanManagementIP().isEmpty())
			this.msanManagementIP = newAdsl.getMsanManagementIP();

		if (newAdsl.getMsanPort() != null && !newAdsl.getMsanPort().isEmpty())
			this.msanPort = newAdsl.getMsanPort();

		if (newAdsl.getServiceVlan() != null)
			this.serviceVlan = newAdsl.getServiceVlan();

		if (newAdsl.getInnerVlan() != null)
			this.innerVlan = newAdsl.getInnerVlan();

		if (newAdsl.getRemark() != null && !newAdsl.getRemark().isEmpty())
			this.remark = newAdsl.getRemark();

		return this;
	}

}