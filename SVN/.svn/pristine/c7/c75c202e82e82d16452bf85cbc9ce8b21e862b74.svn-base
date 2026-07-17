package com.nettom.ace.ucmdb.domain.model.ipManagement;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ILL")
public class Ill extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String customerName;
	private String omanTelIP;
	private String customerIP;
	private String networkRouted;
	private String accountNumber;
	private LocalDateTime dateOfService;
	private String fullName;
	private String remark;

	public Ill() {
		super();
	}

	public Ill(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String customerName, String omanTelIP, String customerIP, String networkRouted, String accountNumber,
			LocalDateTime dateOfService, String fullName, String remark) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.customerName = customerName;
		this.omanTelIP = omanTelIP;
		this.customerIP = customerIP;
		this.networkRouted = networkRouted;
		this.accountNumber = accountNumber;
		this.dateOfService = dateOfService;
		this.fullName = fullName;
		this.remark = remark;
	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "CUSTOMER_NAME")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@Column(name = "OMANTEL_IP")
	public String getOmanTelIP() {
		return omanTelIP;
	}

	public void setOmanTelIP(String omanTelIP) {
		this.omanTelIP = omanTelIP;
	}

	@Column(name = "CUSTOMER_IP")
	public String getCustomerIP() {
		return customerIP;
	}

	public void setCustomerIP(String customerIP) {
		this.customerIP = customerIP;
	}

	@Column(name = "NETWORK_ROUTED")
	public String getNetworkRouted() {
		return networkRouted;
	}

	public void setNetworkRouted(String networkRouted) {
		this.networkRouted = networkRouted;
	}

	@Column(name = "ACCOUNT_NUMBER")
	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Column(name = "DATE_OF_SERVICE")
	public LocalDateTime getDateOfService() {
		return dateOfService;
	}

	public void setDateOfService(LocalDateTime dateOfService) {
		this.dateOfService = dateOfService;
	}

	@Column(name = "FULL_NAME")
	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
