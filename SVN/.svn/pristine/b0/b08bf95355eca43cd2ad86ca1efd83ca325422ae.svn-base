package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.ipManagement.Ill;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIll;
import com.nettom.ace.ucmdb.domain.repository.view.InvIllRepository;
import com.nettom.ace.ucmdb.domain.service.IllService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
@Transactional(readOnly = true)
public class InvIllService extends UcmdbGenericEntityService<InvIll,String,InvIllRepository>{
	
	@Autowired
	private IllService illService;

	@Override
	@Transactional
	public InvIll save(InvIll entity) {
		Ill ill = new Ill();
		if (entity.getId() != null) {
			ill = illService.loadById(entity.getId());
		} else {
			ill.setId(getIdStatic());
		}
		ill.setOmanTelIP(entity.getOmanTelIP());
		ill.setCustomerIP(entity.getCustomerIP());
		ill.setNetworkRouted(entity.getNetworkRouted());
		ill.setAccountNumber(entity.getAccountNumber());
		ill.setCustomerName(entity.getCustomerName());
		ill.setDateOfService(entity.getDateOfService());
		ill.setFullName(entity.getFullName());
		ill.setRemark(entity.getRemark());

		illService._validateIllFields(ill);
		illService.save(ill);
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvIll entity) {
		illService.deleteById(entity.getId());
	}
	
}
