package com.nettom.ace.ucmdb.domain.service.view;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQMplsVlan;
import com.nettom.ace.ucmdb.domain.repository.view.InvQinQMplsVlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.vlan.QinQMplsVlanService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
@Transactional(readOnly = true)
public class InvQinQMplsVlanService extends UcmdbGenericEntityService<InvQinQMplsVlan, String, InvQinQMplsVlanRepository> {

	
	@Autowired
	private QinQMplsVlanService qinQMplsVlanService;
	
	@Override
	public InvQinQMplsVlan save(InvQinQMplsVlan entity) {
		QinQMplsVlan qinQMplsVlan = new QinQMplsVlan();
		if(entity.getId() != null) qinQMplsVlan = qinQMplsVlanService.loadById(entity.getId());
		else {
			qinQMplsVlan.setId(getIdStatic());
		}
		
		qinQMplsVlan.setServiceAccount(entity.getServiceAccount());
		qinQMplsVlan.setCustomerVlan(entity.getCustomer());
		qinQMplsVlan.setInnerVlan(entity.getInnerVlan());
		qinQMplsVlan.setSiteId(entity.getSiteId());
		qinQMplsVlan.setSiteComment(entity.getSiteComment());
		qinQMplsVlan.setExchange(entity.getExchange());
		qinQMplsVlan.setBandwidth(entity.getServiceBandwidth());
		qinQMplsVlan.setBandwidthStatus(entity.getServiceBandwidthStatus());
		qinQMplsVlan.setVlanStatus(entity.getActivationStatus());
		qinQMplsVlan.setProvisionedDate(entity.getProvisionedDate());
		qinQMplsVlan.setConnectionType(entity.getConnectionType());
		qinQMplsVlan.setVlanCreateDate(entity.getVlanCreatedDate());
		qinQMplsVlan.setRemark(entity.getRemark());
		
		qinQMplsVlan.setFollowedAttributes(AuthenticationUtils.getUserName(),LocalDateTime.now());
		qinQMplsVlanService.save(qinQMplsVlan);
		return entity;
	}
}
