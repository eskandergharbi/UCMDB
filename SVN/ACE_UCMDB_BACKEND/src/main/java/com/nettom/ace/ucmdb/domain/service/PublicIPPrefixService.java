package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.ipManagement.PublicIpPrefix;
import com.nettom.ace.ucmdb.domain.repository.version.PublicIpPrefixRepository;

@Service
public class PublicIPPrefixService extends FollowedEntityService<PublicIpPrefix, String, PublicIpPrefixRepository> {

	public void _validateIPPrefixFields(PublicIpPrefix publicIpPrefix) {

		if (publicIpPrefix == null) {
			throw new RuntimeException(UcmdbI18nManager.getText("ucmdb.exception.publicIpPrefix.exist"));
		}
		if (publicIpPrefix.getIp() == null || publicIpPrefix.getIp().isEmpty())
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.publicIpPrefix.missing.mandatory", "IP"));
		if (getRepository().existsByIpAndIdNot(publicIpPrefix.getIp(), publicIpPrefix.getId())) {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.publicIpPrefix.duplicate", "IP"));
		}
		if (getRepository().existsByProposalPrefixAndIdNot(publicIpPrefix.getProposalPrefix(), publicIpPrefix.getId())) {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.publicIpPrefix.duplicate", "Proposal Prefix"));
		}
		if (getRepository().existsByDetailPrefixAndIdNot(publicIpPrefix.getDetailPrefix(), publicIpPrefix.getId())) {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("ucmdb.exception.publicIpPrefix.duplicate", "Detail Prefix"));
		}
	}
}
