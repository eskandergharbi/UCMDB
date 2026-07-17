package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;

public class LightServiceAccount implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5825962527248454406L;
	
	private String id;
	private String accountNumber;
	private String customerName;
	private String bandwidth;
	private String serviceType;
	private LightSlaConfiguration slaConfiguration;

	private String bandwidthTx;
	private String bandwidthRx;
	private String technologyType;
	
	public LightServiceAccount(){
		
	}
	
	public LightServiceAccount(String id, String accountNumber,String bandwidth){
		this.id = id;
		this.accountNumber = accountNumber;
		this.bandwidth=bandwidth;
	}
	
	public LightServiceAccount(String id, String accountNumber, String bandwidth,String customerName){
		this.id = id;
		this.accountNumber = accountNumber;
		this.bandwidth=bandwidth;
		this.customerName=customerName;
	}
	
	public LightServiceAccount(String id, String accountNumber, String bandwidth,String customerName, String bandwidthTx, String bandwidthRx, String technologyType, LightSlaConfiguration slaConfiguration, String serviceType){
		this.id = id;
		this.accountNumber = accountNumber;
		this.bandwidth=bandwidth;
		this.customerName=customerName;
		this.bandwidthTx =bandwidthTx;
		this.bandwidthRx = bandwidthRx;
		this.technologyType = technologyType;
		this.slaConfiguration = slaConfiguration;
		this.serviceType = serviceType;
	}
	public static LightServiceAccount toLightServiceAccount(ServiceAccount serviceAccount){
		return new LightServiceAccount(serviceAccount.getId(), serviceAccount.getAccountNumber(),serviceAccount.getBandwidth());
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	public String getBandwidthTx() {
		return bandwidthTx;
	}

	public void setBandwidthTx(String bandwidthTx) {
		this.bandwidthTx = bandwidthTx;
	}

	public String getBandwidthRx() {
		return bandwidthRx;
	}

	public void setBandwidthRx(String bandwidthRx) {
		this.bandwidthRx = bandwidthRx;
	}

	public String getTechnologyType() {
		return technologyType;
	}

	public void setTechnologyType(String technologyType) {
		this.technologyType = technologyType;
	}
	
	public LightSlaConfiguration getSlaConfiguration() {
		return slaConfiguration;
	}

	public void setSlaConfiguration(LightSlaConfiguration slaConfiguration) {
		this.slaConfiguration = slaConfiguration;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

}
