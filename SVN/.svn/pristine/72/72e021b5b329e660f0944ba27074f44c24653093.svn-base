package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.QServiceAccount;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.repository.ServiceAccountRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ServiceAccountService extends FollowedEntityService<ServiceAccount, String, ServiceAccountRepository> {

	public ServiceAccount findByAccountNumber(String accountNumber) {
		return getRepository().findByAccountNumber(accountNumber).orElse(null);
	}
	
	public InvServiceAccount saveServiceAccount(InvServiceAccount entity) {
		ServiceAccount serviceAccount = new ServiceAccount();
		
		if (entity.getId() != null)
			serviceAccount = loadById(entity.getId());
		else
			serviceAccount.setId(getIdStatic());

		serviceAccount.setAccountNumber(entity.getAccountNumber());
		serviceAccount.setExternalId(entity.getExternalId());
		serviceAccount.setCustomerId(entity.getCustomerId());
		serviceAccount.setServiceTypeConfigurationId(entity.getServiceTypeId());
		serviceAccount.setSlaConfigurationId(entity.getSlaId());
		serviceAccount.setDescription(entity.getDescription());
		serviceAccount.setBandwidth(entity.getBandwidth());
		serviceAccount.setNetStatus(entity.getNetStatus());
		serviceAccount.setActivationStatus(entity.getActivationStatus());
		serviceAccount.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		save(serviceAccount);
		return entity;
	}

	public ServiceAccount getServiceAccountByNumber(String serviceAccountNumber) throws UcmdbException {
		try {
			return findAnyMatching(QServiceAccount.serviceAccount.accountNumber.eq(serviceAccountNumber)).stream()
					.findFirst().orElse(null);
		} catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.loading", "Service Account")
					+ e.getMessage());
		}
	}

	public List<ServiceAccount> getActiveLightServiceAccountsByCustomerId(String customerId) throws UcmdbException {
		try {
			if (customerId == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerId"));
			return findAnyMatching(QServiceAccount.serviceAccount.customerId.equalsIgnoreCase(customerId)
					.and(QServiceAccount.serviceAccount.activationStatus.eq(ActivationStatus.ACTIVE)));

		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Service Accounts")
							+ e.getMessage());
		}
	}

	public List<LightServiceAccount> getActiveLightServiceAccounts(String customerId) throws UcmdbException {
		
		List <LightServiceAccount> lightServiceAccounts = new ArrayList<LightServiceAccount>();
		List <ServiceAccount> serviceAccounts = getActiveLightServiceAccountsByCustomerId(customerId);
		Map<String,ServiceTypeConfiguration>serviceTypeConfigurationById = UcmdbServiceProvider.getInstance()
				.getServiceTypeConfigurationService()
				.findAll()
				.stream()
				.collect(Collectors.toMap(ServiceTypeConfiguration::getId, e->e));	
		for(ServiceAccount service:serviceAccounts){
			LightServiceAccount lightService = LightServiceAccount.toLightServiceAccount(service);
			
			if(service.getServiceTypeConfigurationId()!=null && serviceTypeConfigurationById.containsKey(service.getServiceTypeConfigurationId()))
				lightService.setServiceType(serviceTypeConfigurationById.get(service.getServiceTypeConfigurationId())!=null?serviceTypeConfigurationById.get(service.getServiceTypeConfigurationId()).getServiceType():null);
			
			lightServiceAccounts.add(lightService);
		
		}
		return lightServiceAccounts;
	}

}
