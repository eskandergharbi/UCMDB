package com.nettom.ace.ucmdb.domain.dto;

import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.view.CustomerCategory;

public class LightCustomer {
	private String id;
	protected String customerName;
	private String customerId;
	private CustomerCategory customerCategory;
	
	public LightCustomer() {
	}
	public LightCustomer(String id, String name) {
		super();
		this.id = id;
		this.customerName=name;
	}
	public LightCustomer(String id, String customerName,String customerId) {
		super();
		this.id = id;
		this.customerName = customerName;
		this.customerId=customerId;
	}
	public static LightCustomer toLightCustomer(Customer customer){
		LightCustomer lightCustomer = new LightCustomer(customer.getId(), customer.getCustomerName(),customer.getCustomerId());
		lightCustomer.setCustomerCategory(customer.getCustomerCategory());
		return lightCustomer;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String name) {
		this.customerName = name;
	}
	public CustomerCategory getCustomerCategory() {
		return customerCategory;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerCategory(CustomerCategory customerCategory) {
		this.customerCategory = customerCategory;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
}
