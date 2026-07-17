package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.ipManagement.DhcpIp;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDhcpIp;
import com.nettom.ace.ucmdb.domain.repository.view.InvDhcpIpRepository;
import com.nettom.ace.ucmdb.domain.service.DhcpIpService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
@Transactional(readOnly = true)
public class InvDhcpIpService extends UcmdbGenericEntityService<InvDhcpIp, String, InvDhcpIpRepository> {

	@Autowired
	private DhcpIpService dhcpIpService;

	@Override
	@Transactional
	public InvDhcpIp save(InvDhcpIp entity) {
		DhcpIp dhcpIp = new DhcpIp();
		if (entity.getId() != null) {
			dhcpIp = dhcpIpService.loadById(entity.getId());
		} else {
			dhcpIp.setId(getIdStatic());
		}
		dhcpIp.setIpAggBlock1(entity.getIpAggBlock1());
		dhcpIp.setIpAggBlock2(entity.getIpAggBlock2());
		dhcpIp.setSubnets(entity.getSubnets());
		dhcpIp.setServiceOrRegional(entity.getServiceOrRegional());
		dhcpIp.setRemark(entity.getRemark());

		dhcpIpService._validateDhcpIpFields(dhcpIp);
		dhcpIpService.save(dhcpIp);
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvDhcpIp entity) {
		dhcpIpService.deleteById(entity.getId());
	}

}