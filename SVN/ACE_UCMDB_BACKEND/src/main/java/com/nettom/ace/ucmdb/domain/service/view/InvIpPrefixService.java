package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.ipManagement.PublicIpPrefix;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpPrefix;
import com.nettom.ace.ucmdb.domain.repository.view.InvIpPrefixRepository;
import com.nettom.ace.ucmdb.domain.service.PublicIPPrefixService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
@Transactional(readOnly = true)
public class InvIpPrefixService  extends UcmdbGenericEntityService<InvIpPrefix,String,InvIpPrefixRepository> {

	@Autowired
	private PublicIPPrefixService publicIPPrefixService;

	@Override
	@Transactional
	public InvIpPrefix save(InvIpPrefix entity) {
		PublicIpPrefix ipprefix = new PublicIpPrefix();
		if (entity.getId() != null) {
			ipprefix = publicIPPrefixService.loadById(entity.getId());
		} else {
			ipprefix.setId(getIdStatic());
		}
		ipprefix.setIp(entity.getIp());
		ipprefix.setProposalPrefix(entity.getProposalPrefix());
		ipprefix.setUseful(entity.getUseful());
		ipprefix.setDetailPrefix(entity.getDetailPrefix());
		ipprefix.setUpdate(entity.getUpdate());
		ipprefix.setFreeSubnet(entity.getFreeSubnet());
		ipprefix.setDialUp(entity.getDialup());
		ipprefix.setRemark(entity.getRemark());

		publicIPPrefixService._validateIPPrefixFields(ipprefix);
		publicIPPrefixService.save(ipprefix);
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvIpPrefix entity) {
		publicIPPrefixService.deleteById(entity.getId());
	}
	
}
