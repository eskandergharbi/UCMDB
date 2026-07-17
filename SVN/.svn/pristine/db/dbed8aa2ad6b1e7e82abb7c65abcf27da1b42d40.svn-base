package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.ipManagement.NgoossIpManagement;
import com.nettom.ace.ucmdb.domain.model.utils.IPAddressValidationUtils;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.repository.version.NgoossIpManagementRepository;
@Transactional(readOnly = true)
@Service
public class NgoossIpManagementService
		extends FollowedEntityService<NgoossIpManagement, String, NgoossIpManagementRepository> {

	public void _validateNgoossIpManagementFields(NgoossIpManagement ngooss) {

		if (ngooss == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.missing.input", " Ip Management "));

		if (ngooss.getSubnetStatus() == null)
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.missing.mandatory", " SubnetStatus "));

		if (ngooss.getIpType() == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.missing.mandatory", " Ip Type "));

		if (ngooss.getCustomerEmail() != null && !ngooss.getCustomerEmail().isEmpty())
			if (!NptUtils.isValidEmail(ngooss.getCustomerEmail()))
				throw new RuntimeException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.invalid", ngooss.getCustomerEmail()));

		if (!IPAddressValidationUtils._validateAddressFormat(ngooss.getRipePrefix()))
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.invalid", "RipePrefix IP " + ngooss.getRipePrefix()));

		if (!IPAddressValidationUtils._validateAddressFormat(ngooss.getSubnetsAssignment()))
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.invalid",
					"Subnet Assignment " + ngooss.getSubnetsAssignment()));

		if (!IPAddressValidationUtils._validateAddressFormat(ngooss.getDetailSubnet()))
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.invalid",
					"Subnet Assignment " + ngooss.getDetailSubnet()));

		if (ngooss.getNodeDetails() != null
				&& !IPAddressValidationUtils.validateAddressFormat(ngooss.getNodeDetails()))
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.invalid",
					" Node Details " + ngooss.getNodeDetails()));

		if (ngooss.getMsanManagementIp() != null
				&& !IPAddressValidationUtils.validateAddressFormat(ngooss.getMsanManagementIp()))
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.ngooss.invalid",
					" MSAN Management IP " + ngooss.getMsanManagementIp()));
		
		if (ngooss.getServiceVlan() != null && ngooss.getServiceVlan() < 0 || ngooss.getServiceVlan() > 4049) {
			throw new RuntimeException("ucmdb.exception.ngooss.servicevlan.warning");
		}
		if (ngooss.getInnerVlan() != null && ngooss.getInnerVlan() < 0 || ngooss.getInnerVlan() > 4049) {
			throw new RuntimeException("ucmdb.exception.ngooss.innervlan.warning");
		}
	}
	public void _validateNgoossIpUniqueness(NgoossIpManagement ngooss) {
	    NgoossIpManagement existingNgoossIpManagement = getRepository().findByRipePrefix(ngooss.getRipePrefix());
	    
	    if (existingNgoossIpManagement != null) {
	        if (ngooss.getId() == null
	                || !ngooss.getId().equals(existingNgoossIpManagement.getId())) {
	            throw new RuntimeException(UcmdbI18nManager.getTextParam("general.exception.duplicate"));
	        }
	    }
	}

	
	@Transactional
	@Override
	public NgoossIpManagement save(NgoossIpManagement entity) {
 		return super.save(entity);
	}
}
