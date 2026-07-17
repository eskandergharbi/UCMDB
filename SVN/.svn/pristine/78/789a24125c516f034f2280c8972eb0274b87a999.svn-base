package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.ipManagement.DhcpIp;
import com.nettom.ace.ucmdb.domain.model.utils.IPAddressValidationUtils;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.repository.version.DhcpIpRepository;

@Service
public class DhcpIpService extends FollowedEntityService<DhcpIp, String, DhcpIpRepository> {

	public void _validateDhcpIpFields(DhcpIp dhcpIp) {

	    if (dhcpIp == null) {
	        throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.dhcpip.exist"));
	    }

	    if (!IPAddressValidationUtils._validateAddressFormat(dhcpIp.getIpAggBlock1())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dhcpip.invalid",
	                " IP Aggregate Block 1 " + dhcpIp.getIpAggBlock1()));
	    }

	    if (!IPAddressValidationUtils._validateAddressFormat(dhcpIp.getIpAggBlock2())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.xception.dhcpip.invalid",
	                " IP Aggregate Block 2 " + dhcpIp.getIpAggBlock2()));
	    }

	    if (!IPAddressValidationUtils._validateAddressFormat(dhcpIp.getSubnets())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dhcpip.invalid", 
	                " Subnets " + dhcpIp.getSubnets()));
	    }

	    if (getRepository().existsByIpAggBlock1AndIdNot(dhcpIp.getIpAggBlock1(), dhcpIp.getId())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dhcpip.duplicate", 
	                "IP Aggregate Block 1"));
	    }

	    if (getRepository().existsByIpAggBlock2AndIdNot(dhcpIp.getIpAggBlock2(), dhcpIp.getId())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.dhcpip.duplicate", 
	                "IP Aggregate Block 2"));
	    }

	    if (getRepository().existsBySubnetsAndIdNot(dhcpIp.getSubnets(), dhcpIp.getId())) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.dhcpip.duplicate", 
	                "Subnets"));
	    }

	    if (dhcpIp.getServiceOrRegional() != null && dhcpIp.getServiceOrRegional().length() > NptUtils.DEFAULT_MAX_TEXT_LENGHT) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.dhcpip.maxsize", 
	                "Service or Regional", NptUtils.DEFAULT_MAX_TEXT_LENGHT));
	    }

	    if (dhcpIp.getRemark() != null && dhcpIp.getRemark().length() > NptUtils.DEFAULT_MAX_TEXT_LENGHT) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.dhcpip.maxsize", 
	                "Remark", NptUtils.DEFAULT_MAX_TEXT_LENGHT));
	    }
	}

}
