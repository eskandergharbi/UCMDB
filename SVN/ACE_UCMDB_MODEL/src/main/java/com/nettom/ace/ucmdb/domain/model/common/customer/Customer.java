package com.nettom.ace.ucmdb.domain.model.common.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.CustomerCategory;

@Entity
@Table(name = "CUSTOMER")
public class Customer  extends Followed{

	private static final long serialVersionUID = 8554221084129500181L;
	private static final String phoneSeparator="/";
	public static final String CUSTOMER_ID_PREFIX="CM";
	
	private String customerId;
	private String customerName;
	private String fisrtName;
	private String lastName;
	private CustomerGroup customerGroup;
	private String email;
	private String phones;
	private Boolean hasSla;
	private Boolean reportsIncluded;
	private String description;
	private ActivationStatus activationStatus;
	private CustomerCategory customerCategory;
	
	public Customer() {
		
	}
	
	public Customer(String id) {
		this.id = id;
	}
	
	public Customer(String id,String customerId,String customerName) {
		this.id=id;
		this.customerId=customerId;
		this.customerName=customerName;
	}
	public Customer(String id,String customerId,String customerName,CustomerGroup customerGroup) {
		this.id=id;
		this.customerId=customerId;
		this.customerName=customerName;
		this.customerGroup = customerGroup;
	}

	public Customer(String customerId, String customerName, String fisrtName, String lastName, CustomerGroup customerGroup,
			String email, String phones, Boolean hasSla, Boolean reportsIncluded, String description,ActivationStatus activationStatus){
		this.customerId = customerId;
		this.customerName = customerName;
		this.fisrtName = fisrtName;
		this.lastName = lastName;
		this.customerGroup = customerGroup;
		this.email = email;
		this.phones = phones;
		this.hasSla = hasSla;
		this.reportsIncluded = reportsIncluded;
		this.description = description;
		this.activationStatus=activationStatus; 
	}

	@Id
	public String getId(){
		return id;
	}
	
	@Column(name = "CUSTOMER_ID")
	public String getCustomerId() {
		return this.customerId ;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	@Column(name = "CUSTOMER_NAME")
	public String getCustomerName() {
		return this.customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@Column(name = "FISRT_NAME")
	public String getFisrtName() {
		return this.fisrtName;
	}

	public void setFisrtName(String fisrtName) {
		this.fisrtName = fisrtName;
	}

	@Column(name = "LAST_NAME")
	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	@Column(name = "CUSTOMER_GROUP")
	@Enumerated(EnumType.STRING)
	public CustomerGroup getCustomerGroup() {
		return this.customerGroup;
	}

	public void setCustomerGroup(CustomerGroup customerGroup) {
		this.customerGroup = customerGroup;
	}

	@Column(name = "EMAIL")
	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Column(name = "PHONES")
	public String getPhones() {
		return this.phones;
	}

	public void setPhones(String phones) {
		this.phones = phones;
	}

	@Column(name = "HAS_SLA")
	public Boolean isHasSla() {
		return this.hasSla;
	}

	public void setHasSla(Boolean hasSla) {
		this.hasSla = hasSla;
	}

	@Column(name = "REPORTS_INCLUDED")
	public Boolean isReportsIncluded() {
		return this.reportsIncluded;
	}

	public void setReportsIncluded(Boolean reportsIncluded) {
		this.reportsIncluded = reportsIncluded;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name="ACTIVATION_STATUS")
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Enumerated(EnumType.STRING)
	@Column(name="CUSTOMER_CATEGORY")
	public CustomerCategory getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(CustomerCategory category) {
		this.customerCategory = category;
	}
	
	@Override
	public String toString() {
		return customerName;
	}
	@Transient
	public List<String> getPhonesList() {
		if(phones!=null)
			return Arrays.asList(phones.split(phoneSeparator));
		else
			return new ArrayList<String>();
	}
	@Transient
	public void setPhonesList(List<String> phonesList) {
		String phonesres="";
		if(phonesList!=null && phonesList.size()>0){
			for(int i=0;i<phonesList.size();i++){
				if(i==0)
					phonesres+=phonesList.get(i);
				else
				phonesres+=phoneSeparator+phonesList.get(i);
			}
			setPhones(phonesres);
		}
		else{
		setPhones(null);}
	}
			
	@Transient
	public static Set<String> getCustomerIdsSetByUpperCase(List<Customer> customers){
		Set<String> customersIds=new HashSet<String>();
		if(customers==null)
			return customersIds;
		for (Customer customer : customers) {
			if(customer.getCustomerId()!=null)
				customersIds.add(customer.getCustomerId().toUpperCase().trim());
		}
		return customersIds;
	}
	
	@Transient
	public static Set<String> getNamesSetByUpperCase(List<Customer> customers){
		Set<String> customersNames=new HashSet<String>();
		if(customers==null)
			return customersNames;
		for (Customer customer : customers) {
			if(customer.getCustomerName()!=null)
				customersNames.add(customer.getCustomerName().toUpperCase().trim());
		}
		return customersNames;
	}

	
	@Transient
	public static Map<String, Customer> getCustomersById(List<Customer> customers){
		Map<String,Customer> res = new HashMap<String,Customer>();
		
		if(customers==null)
			return res;
		
		for (Customer customer : customers) {
			if(customer.getId()!=null){
				res.put(customer.getId(), customer);
			}
		}
		
		return res;
	}
	
	@Transient
	public static Map<String, Customer> getCustomersByUpperCustomerId(List<Customer> customers){
		Map<String,Customer> res = new HashMap<String,Customer>();
		
		if(customers==null)
			return res;
		
		for (Customer customer : customers) {
			if(customer.getId()!=null){
				res.put(customer.getCustomerId().toUpperCase(), customer);
			}
		}

		return res;
	}
	
	public static Map<String, Customer> getCustomersByUpperName(List<Customer> customers){
		Map<String,Customer> res = new HashMap<String,Customer>();
	
		if(customers==null)
			return res;
		
		for (Customer customer : customers) {
			if(customer.getCustomerName()!=null){
				res.put(customer.getCustomerName().toUpperCase(), customer);
			}
		}

		return res;
	}
	
	@Transient
	public  static Long getCustomerNumber(String customerId){
		if(customerId==null)
			return null;
		if (customerId.toUpperCase().startsWith(CUSTOMER_ID_PREFIX))
			return 	NptUtils.parseLong(StringUtils.stripStart(customerId.toUpperCase().substring(CUSTOMER_ID_PREFIX.length()),"0"));
		return null;
	}
	
	@Transient
	public void setEmailList(List<String> emailList) {
		String emailres="";
		if(emailList!=null && emailList.size()>0){
			for(int i=0;i<emailList.size();i++){
				if(i==0)
					emailres+=emailList.get(i);
				else
				emailres+=";"+emailList.get(i);
			}
			setEmail(emailres);
		}
		else{
		setEmail(null);}
	}
	
	@Transient
	public List<String> getEmailList() {
		if(email!=null)
			return Arrays.asList(email.split(";"));
		else
			return new ArrayList<String>();
	}
	
}
