package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;


@Entity
@Table(name = "SERVICE_ACCOUNT")
public class ServiceAccount extends Followed {

	private static final long serialVersionUID = 5664945071619199793L;
	
	public static final String serviceTypeSeperator="_#_";
	
	private String accountNumber;
	private String customerId;
	private String externalId;
	private String bandwidth;
	private String description;
	private ActivationStatus activationStatus; 
	private String slaConfigurationId;
	private String serviceTypeConfigurationId;
	
	public ServiceAccount(){
		
	}
	
	public ServiceAccount(String id) {
		this.id = id;
	}
	
	public ServiceAccount(String id,String accountNumber) {
		this.id = id;
		this.accountNumber=accountNumber;
	}
	
	
	public ServiceAccount(String id,String accountNumber, String customerId,String externalId, String description,String bandwidth ,ActivationStatus activationStatus,String slaConfigurationId,String serviceTypeConfigurationId,
			String insertBy, LocalDateTime insertdate, String changedby,LocalDateTime changedate) {
		this.id=id;
		this.accountNumber = accountNumber;
		this.customerId = customerId;
		this.externalId = externalId;
		this.description = description;
		this.bandwidth=bandwidth;
		this.activationStatus = activationStatus;
		this.slaConfigurationId = slaConfigurationId;
		this.serviceTypeConfigurationId = serviceTypeConfigurationId;
		this.insertBy = insertBy;
		this.insertdate = insertdate;
		this.changedby = changedby;
		this.changedate = changedate;

	}
	
	public ServiceAccount(String accountNumber, String customerId,String externalId, String description,String bandwidth,ActivationStatus activationStatus,String slaConfigurationId,String serviceTypeConfigurationId,
			String insertBy, LocalDateTime insertdate, String changedby,LocalDateTime changedate) {
		this(null, accountNumber, customerId,  externalId, description,bandwidth,activationStatus,slaConfigurationId,serviceTypeConfigurationId,
				 insertBy,  insertdate,  changedby, changedate);
	}
	
	@Id
	public String getId(){
		return id;
	}
	
	@Column(name="ACCOUNT_NUMBER")
	public String getAccountNumber(){
		return accountNumber;
	}
	
	public void setAccountNumber(String accountNumber){
		this.accountNumber = accountNumber;
	}

	@Column(name="CUSTOMER_ID")
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}


	@Column(name="EXTERNAL_ID")
	public String getExternalId() {
		return externalId;
	}

	public void setExternalId(String externalId) {
		this.externalId = externalId;
	}

	@Column(name="DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name="BANDWIDTH")
	public String getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name="ACTIVATION_STATUS")
	@Enumerated(EnumType.STRING) 
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}

	@Column(name="SLA_CONFIGURATION_ID")
	public String getSlaConfigurationId() {
		return slaConfigurationId;
	}

	public void setSlaConfigurationId(String slaConfigurationId) {
		this.slaConfigurationId = slaConfigurationId;
	}

	@Column(name="SERVICE_TYPE_CONFIGURATION_ID")
	public String getServiceTypeConfigurationId() {
		return serviceTypeConfigurationId;
	}

	public void setServiceTypeConfigurationId(String serviceTypeConfigurationId) {
		this.serviceTypeConfigurationId = serviceTypeConfigurationId;
	}

	@Override
	public String toString() {
		return this.getAccountNumber();
	}
	
	
	@Transient
	public static Set<String> getIdsSet(List<ServiceAccount> serviceAccounts){
		Set<String> serviceAccountsIds=new HashSet<String>();
		if(serviceAccounts==null)
			return serviceAccountsIds;
		for (ServiceAccount serviceAcc : serviceAccounts) {
			if(serviceAcc.getAccountNumber()!=null)
				serviceAccountsIds.add(serviceAcc.getId());
		}
		return serviceAccountsIds;
	}	
	
	@Transient
	public static Set <String> getServiceIdsByUpperCase(List <ServiceAccount> serviceAccounts){
		Set <String> serviceIds = new HashSet<String>();
		for(ServiceAccount serviceAcc:serviceAccounts){
			serviceIds.add(serviceAcc.getAccountNumber().toUpperCase());
		}
		return serviceIds;
	}
	
	@Transient
	public static Set <String> getServiceExternalIdsByUpperCase(List <ServiceAccount> serviceAccounts){
		Set <String> serviceExternalIds = new HashSet<String>();
		for(ServiceAccount serviceAcc:serviceAccounts){
			serviceExternalIds.add(serviceAcc.getExternalId().toUpperCase());
		}
		return serviceExternalIds;
	}
	
	@Transient
	public static Map<String, ServiceAccount> getServiceAccountsById(List<ServiceAccount> serviceAccounts){
		Map<String,ServiceAccount> res = new HashMap<String,ServiceAccount>();
		
		if(serviceAccounts==null)
			return res;
		
		for (ServiceAccount service : serviceAccounts) {
			if(service.getId()!=null){
				res.put(service.getId(), service);
			}
		}

		return res;
	}
	
	@Transient
	public static Map<String, ServiceAccount> getServiceAccountsByUpperExternalId(List<ServiceAccount> serviceAccounts){
		Map<String,ServiceAccount> res = new HashMap<String,ServiceAccount>();
		
		if(serviceAccounts==null)
			return res;
		
		for (ServiceAccount service : serviceAccounts) {
			if(service.getExternalId()!=null){
				res.put(service.getExternalId().toUpperCase(), service);
			}
		}

		return res;
	}	
	
	@Transient
	public static Map<String, ServiceAccount> getServiceAccountsByUpperAccountNumber(List<ServiceAccount> serviceAccounts){
		Map<String,ServiceAccount> res = new HashMap<String,ServiceAccount>();
		
		if(serviceAccounts==null)
			return res;
		
		for (ServiceAccount service : serviceAccounts) {
			if(service.getAccountNumber()!=null){
				res.put(service.getAccountNumber().toUpperCase(), service);
			}
		}

		return res;
	}
	
	@Transient
	public static String mergeServiceTypes(String oldServiceType,String newServiceType){
		List<String>oldServiceTypeList=NptUtils.convertStringToList(oldServiceType, serviceTypeSeperator);
		List<String>upperOldServiceTypeList=oldServiceTypeList.stream().map(String::toUpperCase).collect(Collectors.toList());
		List<String>newServiceTypeList=NptUtils.convertStringToList(newServiceType, serviceTypeSeperator);
		for (String string : newServiceTypeList) {
			if(!upperOldServiceTypeList.contains(string.toUpperCase())){
				oldServiceTypeList.add(string);
				upperOldServiceTypeList.add(string.toUpperCase());
			}
		}
		return NptUtils.convertListToString(oldServiceTypeList, serviceTypeSeperator);
	}

}

