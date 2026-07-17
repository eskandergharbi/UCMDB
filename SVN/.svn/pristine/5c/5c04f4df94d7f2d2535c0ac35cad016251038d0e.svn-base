package com.nettom.ace.ucmdb.domain.dto;

import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerGroup;

public class LightCustomerExtended extends LightCustomer {

	private static final long serialVersionUID = -152121057704611506L;

	private CustomerGroup group;
	private Boolean hasSla;
	
	public LightCustomerExtended(){
		
	}
	
	public LightCustomerExtended(String id,String customerId, String customerName,CustomerGroup group ){
		super(id,customerName,customerId);
		this.group = group;
	}

	public LightCustomerExtended(String id,String customerId, String customerName,CustomerGroup group,Boolean hasSla){
		super(id,customerName,customerId);
		this.group = group;
		this.hasSla=hasSla;
	}
	
	public CustomerGroup getGroup() {
		return group;
	}

	public void setGroup(CustomerGroup group) {
		this.group = group;
	}
	
	public Boolean getHasSla() {
		return hasSla;
	}

	public void setHasSla(Boolean hasSla) {
		this.hasSla = hasSla;
	}

	public static LightCustomerExtended toLightCustomerExtended(Customer customer){
		LightCustomerExtended lightCustomerExtended = new LightCustomerExtended(customer.getId(),customer.getCustomerId(),customer.getCustomerName(), customer.getCustomerGroup(),customer.isHasSla());
		lightCustomerExtended.setCustomerCategory(customer.getCustomerCategory());
		return lightCustomerExtended;
	}
	
	public Customer toCustomer (LightCustomerExtended lightCustomerExtended){
		return new Customer(lightCustomerExtended.getId(), lightCustomerExtended.getCustomerId(), lightCustomerExtended.getCustomerName(), lightCustomerExtended.getGroup());
	}
	
	public LightCustomerExtended clone(){
		LightCustomerExtended lightCustomerExtended = new LightCustomerExtended(getId(), getCustomerId(), customerName, group, hasSla);
		lightCustomerExtended.setCustomerCategory(getCustomerCategory());
		return lightCustomerExtended;
	}
	
	public void copyFrom(LightCustomerExtended srcObject){
		this.setId(srcObject.getId());
		this.setCustomerId(srcObject.getCustomerId());
		this.setCustomerName(srcObject.getCustomerName());
		this.setGroup(srcObject.getGroup());
		this.setHasSla(srcObject.getHasSla());		
	}
	
}
