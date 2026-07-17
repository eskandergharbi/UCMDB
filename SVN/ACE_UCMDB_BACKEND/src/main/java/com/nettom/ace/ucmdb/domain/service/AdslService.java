package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.ipManagement.Adsl;
import com.nettom.ace.ucmdb.domain.repository.version.AdslRepository;

@Service
public class AdslService extends FollowedEntityService<Adsl, String, AdslRepository> {

	public void _validateAdslFields(Adsl adsl) {
		if (adsl == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.adsl.exist"));

	    if (adsl.getStaticIP() != null && !adsl.getStaticIP().isEmpty()) {
	    	
	        Adsl existingAdsl = getRepository().findByStaticIP(adsl.getStaticIP());
	        
	        if (existingAdsl != null) {
	            if (adsl.getId() == null || !adsl.getId().equals(existingAdsl.getId())) {
	                throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.adsl.duplicate",
	                        adsl.getStaticIP() + " for BRAS: " + adsl.getBras() + ", Subscriber No: "
	                        + adsl.getCustomerTelephoneNo() + ", BRAS SubInterface: "
	                        + adsl.getBrasSubInterfaces()));
	            }
	        }
	    }
	}
}