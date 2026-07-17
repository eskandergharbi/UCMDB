package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.ipManagement.Adsl;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdsl;
import com.nettom.ace.ucmdb.domain.repository.view.InvAdslRepository;
import com.nettom.ace.ucmdb.domain.service.AdslService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
@Transactional(readOnly = true)
public class InvAdslService extends UcmdbGenericEntityService<InvAdsl,String,InvAdslRepository>{

	@Autowired
	private AdslService adslService;

	@Override
	@Transactional
	public InvAdsl save(InvAdsl entity) {
		Adsl adsl = new Adsl();
		if (entity.getId() != null) {
			adsl = adslService.loadById(entity.getId());
		} else {
			adsl.setId(getIdStatic());
		}
		adsl.setCustomerTelephoneNo(entity.getCustomerTelephoneNo());
		adsl.setStaticIP(entity.getStaticIP());
		adsl.setBras(entity.getBras());
		adsl.setBrasSubInterfaces(entity.getBrasSubInterface());
		adsl.setMsanName(entity.getMsanName());
		adsl.setMsanManagementIP(entity.getMsanManagementIp());
		adsl.setMsanPort(entity.getMsanPort());
		adsl.setServiceVlan(entity.getServiceVlan());
		adsl.setInnerVlan(entity.getInnerVlan());
		adsl.setRemark(entity.getRemark());

		adslService._validateAdslFields(adsl);
		adslService.save(adsl);
		return entity;
	}

	@Override
	@Transactional
	public void delete(InvAdsl entity) {
		adslService.deleteById(entity.getId());
	}
	
}
