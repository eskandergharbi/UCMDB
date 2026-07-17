package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.Serializable;
import java.util.List;

public class CustomerServiceInfo implements Serializable{

	private static final long serialVersionUID = -2648345872715342452L;
	
	private String customerName;
	private String customerId;
	private List<String> serviceAccounts;
	private String slaConfiguration;
	
	public CustomerServiceInfo() {
		
	}
	
	public CustomerServiceInfo(String customerName,String customerId,List<String> serviceAccounts,String slaConfiguration) {
		this.customerName = customerName;
		this.customerId = customerId;
		this.serviceAccounts = serviceAccounts;
		this.slaConfiguration = slaConfiguration;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public List<String> getServiceAccounts() {
		if(serviceAccounts == null)
			return serviceAccounts;
		return serviceAccounts;
	}

	public void setServiceAccounts(List<String> serviceAccounts) {
		this.serviceAccounts = serviceAccounts;
	}

	public String getSlaConfiguration() {
		return slaConfiguration;
	}

	public void setSlaConfiguration(String slaConfiguration) {
		this.slaConfiguration = slaConfiguration;
	}
	
}

