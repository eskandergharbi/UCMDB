package com.nettom.ace.ucmdb.domain.service.view;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.repository.view.InvQinQP2PIllVlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.vlan.QinQP2PIllVlanService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
@Transactional(readOnly = true)
public class InvQinQP2PIllVlanService extends UcmdbGenericEntityService<InvQinQP2PIllVlan, String,InvQinQP2PIllVlanRepository> {
	

	@Autowired
	private QinQP2PIllVlanService qinQP2PIllVlanService;
	
	@Override
	public InvQinQP2PIllVlan save(InvQinQP2PIllVlan entity) {
		QinQP2PIllVlan qinqP2PIllVlan = new QinQP2PIllVlan();
		if (entity.getId() != null) {
			qinqP2PIllVlan = qinQP2PIllVlanService.loadById(entity.getId());
		} else {
			qinqP2PIllVlan.setId(getIdStatic());
		}
			qinqP2PIllVlan.setServiceVlan(entity.getServiceOuterId());
			qinqP2PIllVlan.setInnerVlan(entity.getInnerVlan());
			qinqP2PIllVlan.setCustomer(entity.getCustomer());
			qinqP2PIllVlan.setServiceAccount(entity.getServiceAccount());
			qinqP2PIllVlan.setExchange(entity.getExchange());
			qinqP2PIllVlan.setServiceBandwidth(entity.getServiceBandwidth());
			qinqP2PIllVlan.setServiceBandwidthStatus(entity.getServiceBandwidthStatus());
			qinqP2PIllVlan.setActivationStatus(entity.getActivationStatus());
			qinqP2PIllVlan.setProvisionedDate(entity.getProvisionedDate());
			qinqP2PIllVlan.setConnectionType(entity.getConnectionType());
			qinqP2PIllVlan.setCreatedDate(entity.getVlanCreatedDate());
			qinqP2PIllVlan.setRemark(entity.getRemark());
			
			qinqP2PIllVlan.setFollowedAttributes(AuthenticationUtils.getUserName(),LocalDateTime.now());
			qinQP2PIllVlanService.save(qinqP2PIllVlan);

		return entity;
	}
}
