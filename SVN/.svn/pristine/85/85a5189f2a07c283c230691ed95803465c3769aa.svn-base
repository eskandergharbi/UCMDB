package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import java.io.Serializable;

public class LightSubscriber implements Serializable {


	private static final long serialVersionUID = -7028046395439831982L;

	private String id;
	private String subscriberNumber;
	private String fullName;
	private String contractNumber;
	private String customerCategory;
	private String customerId;
	private String customerGroup;
	private String accountNo;
	private Boolean hasSla;
	private String serviceTechnology;

	public LightSubscriber() {

	}

	public LightSubscriber(String id, String subscriberNumber, String fullName, String contractNumber, String customerCategory, String customerId, String customerGroup, String accountNo, boolean hasSla) {
		super();
		this.id = id;
		this.subscriberNumber = subscriberNumber;
		this.fullName = fullName;
		this.contractNumber = contractNumber;
		this.customerCategory = customerCategory;
		this.customerId = customerId;
		this.customerGroup = customerGroup;
		this.accountNo = accountNo;
		this.hasSla = hasSla;
	}



	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSubscriberNumber() {
		return subscriberNumber;
	}

	public void setSubscriberNumber(String subscriberNumber) {
		this.subscriberNumber = subscriberNumber;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getContractNumber() {
		return contractNumber;
	}

	public void setContractNumber(String contractNumber) {
		this.contractNumber = contractNumber;
	}

	public Subscriber toSubscriber() {
		return new Subscriber(id, subscriberNumber);
	}
	
	public static LightSubscriber toLightSubscriber(Subscriber subscriber){
		return new LightSubscriber(subscriber.getId(), subscriber.getSubscribreNumber(), subscriber.getFullName(), subscriber.getContractNumber(), 
				subscriber.getCustomerCategory(),subscriber.getCustomerId(),subscriber.getCustomerGroup(), subscriber.getAccountNo(), subscriber.isHasSla());
	}

	@Override
	public String toString() {
		return this.getSubscriberNumber();
	}

	public String getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getCustomerGroup() {
		return customerGroup;
	}

	public void setCustomerGroup(String customerGroup) {
		this.customerGroup = customerGroup;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public Boolean getHasSla() {
		return hasSla;
	}

	public void setHasSla(Boolean hasSla) {
		this.hasSla = hasSla;
	}

	public String getServiceTechnology() {
		return serviceTechnology;
	}

	public void setServiceTechnology(String serviceTechnology) {
		this.serviceTechnology = serviceTechnology;
	}
}
