package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.ipManagement.Ill;
import com.nettom.ace.ucmdb.domain.repository.version.IllRepository;

@Service
public class IllService extends FollowedEntityService<Ill, String, IllRepository> {

	
	public void _validateIllFields(Ill ill) {

		if (ill == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.exist"));

		if (ill.getOmanTelIP() == null || ill.getOmanTelIP().isEmpty())
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.missing.mandatory", " OmanTel IP "));
	
		if (ill.getCustomerIP() == null || ill.getCustomerIP().isEmpty())
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.missing.mandatory", " Customer IP (WAN) "));
	
		
//		if(ill.getAccountNumber() != null)
//		{
//			if(serviceAccountService.loadById(ill.getAccountNumber())==null)
//				throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.missing.mandatory", " Account Number "));
//		}
		
		if (getRepository().existsByOmanTelIPAndIdNot(ill.getOmanTelIP(), ill.getId())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.duplicate", 
	                " OmanTel IP "));
	    }
		
		if (getRepository().existsByCustomerIPAndIdNot(ill.getCustomerIP(), ill.getId())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.duplicate", 
	                " Customer IP (WAN) "));
	    }
		
		if (getRepository().existsByAccountNumberAndIdNot(ill.getAccountNumber(), ill.getId())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ill.duplicate", 
	                " Account Number "));
	    }
		
	}
}
