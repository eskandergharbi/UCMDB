package com.nettom.ace.ucmdb.domain.model.customer;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerGroup;
import com.nettom.ace.ucmdb.domain.model.view.CustomerCategory;

@Entity
@Table(name = "UCMDB_CUSTOMER_VW")
public class InvCustomer extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = 499348021851666603L;
	private static final String phoneSeparator="/";
	
	
	private String customerId;
	private CustomerGroup customerGroup;
	private String customerName;
	private String fisrtName;
	private String lastName;
	private String email;
	private String phones;
	private Boolean hasSla;
	private Boolean reportsIncluded;
	private String description;
	private ActivationStatus activationStatus;
	private CustomerCategory customerCategory;
	private List<String> phonesList;
	private List<String> emailsList;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@PropertyUI(displayName = "Customer ID", order = 0)
	@Column(name = "CUSTOMER_ID")
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	@PropertyUI(displayName = "Customer Name", order = 4)
	@Column(name = "CUSTOMER_NAME")
	public String getCustomerName() {
		return customerName;
	}
	
	@PropertyUI(displayName = "Customer Group", order = 5)
	@Column(name = "CUSTOMER_GROUP")
	@Enumerated(EnumType.STRING)
	public CustomerGroup getCustomerGroup() {
		return customerGroup;
	}

	
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public void setCustomerGroup(CustomerGroup customerGroup) {
		this.customerGroup = customerGroup;
	}
	
	@Column(name = "FISRT_NAME")
	@PropertyUI(displayName = "First Name", order = 1)
	public String getFisrtName() {
		return this.fisrtName;
	}

	public void setFisrtName(String fisrtName) {
		this.fisrtName = fisrtName;
	}

	@Column(name = "LAST_NAME")
	@PropertyUI(displayName = "Last Name", order = 2)
	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	@Column(name = "EMAIL")
	@PropertyUI(displayName = "Email", order = 3)
	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Column(name = "PHONES")
	@PropertyUI(displayName = "Phone(s)", order = 9)
	public String getPhones() {
		return this.phones;
	}

	public void setPhones(String phones) {
		this.phones = phones;
	}
	
	@Column(name = "HAS_SLA")
	@PropertyUI(displayName = "SLA Customer", order = 7)
	public Boolean getHasSla() {
		return hasSla;
	}

	public void setHasSla(Boolean hasSla) {
		this.hasSla = hasSla;
	}

	@Column(name = "REPORTS_INCLUDED")
	@PropertyUI(displayName = "Including Report", order = 8)
	public Boolean getReportsIncluded() {
		return reportsIncluded;
	}

	public void setReportsIncluded(Boolean reportsIncluded) {
		this.reportsIncluded = reportsIncluded;
	}

	@Column(name = "DESCRIPTION")
	@PropertyUI(displayName = "Description", order = 10)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name="ACTIVATION_STATUS")
	@PropertyUI(displayName = "Status", order = 11)
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}
	
	@Column(name="CUSTOMER_CATEGORY")
	@PropertyUI(displayName = "Customer Category", order = 6)
	@Enumerated(EnumType.STRING)
	public CustomerCategory getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(CustomerCategory category) {
		this.customerCategory = category;
	}
	
	@Override
	@Column(name = "INSERTEDBY")
	@PropertyUI(displayName = "Insert By", order = 12)
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	@PropertyUI(displayName = "Last Changed By", order = 14)
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	@PropertyUI(displayName = "Insert Date", order = 13)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@PropertyUI(displayName = "Last Change Date", order = 15)
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Override
	@Column(name = "NET_STATUS")
	public String getNetStatus() {
		return super.getNetStatus();
	}
	
	@Column(name = "SUBNETSTATUS")
	@Override
	public String getSubNetStatus() {
		return super.getSubNetStatus();
	}
	@Column(name = "EXTERNAL_CODE")
	@Override
	public String getExternalCode() {
		return super.getExternalCode();
	}
	
	@Transient
	public void setPhonesList(List<String> phonesList) {
		this.phonesList = phonesList;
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
	public List<String> getPhonesList() {
		if(phonesList== null)
			phonesList=new ArrayList<String>();
		if(phones!=null)
			return Arrays.asList(phones.split(phoneSeparator));
		else
			return phonesList ;
	}
	
	
	@Transient
	public void setEmailList(List<String> emailList) {
		this.emailsList = emailList;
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
		if(emailsList== null)
			emailsList=new ArrayList<String>();
		if(email!=null)
			return Arrays.asList(email.split(";"));
		else
			return emailsList;
	}

}
