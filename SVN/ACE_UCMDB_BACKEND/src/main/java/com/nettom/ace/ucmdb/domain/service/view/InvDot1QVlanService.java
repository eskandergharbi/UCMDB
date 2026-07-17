package com.nettom.ace.ucmdb.domain.service.view;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvDot1QVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.Dot1QVlan;
import com.nettom.ace.ucmdb.domain.repository.view.InvDot1QVlanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.vlan.Dot1QVlanService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class InvDot1QVlanService extends UcmdbGenericEntityService<InvDot1QVlan, String, InvDot1QVlanRepository> {
	
	@Autowired
	private Dot1QVlanService dot1QVlanService;

	@Override
	public InvDot1QVlan save(InvDot1QVlan entity)  {
		Dot1QVlan dot1qVlan = new Dot1QVlan();
		if(entity.getId()!=null) {
			dot1qVlan = dot1QVlanService.loadById(entity.getId());
		}else {
			dot1qVlan.setId(getIdStatic());
		}
		dot1qVlan.setServiceType(entity.getServiceType());
		dot1qVlan.setCustomer(entity.getCustomerId());
		dot1qVlan.setCustomerVlan(entity.getCustomerVlan());
		dot1qVlan.setServiceAccount(entity.getServiceAccountId());
		dot1qVlan.setVlanCreatedDate(entity.getVlanCreatedDate());
		dot1qVlan.setActivationStatus(entity.getActivationStatus());
		if(entity.getInvServiceBandwidth()!=null)
		dot1qVlan.setBandwidth(entity.getInvServiceBandwidth().getId());
		dot1qVlan.setConnectionType(entity.getConnectionType());
		dot1qVlan.setNetStatus(entity.getNetStatus());
		dot1qVlan.setExchange(entity.getExchange());
		dot1qVlan.setRemark(entity.getRemark());
		
		dot1QVlanService._validateDot1VlanFields(dot1qVlan);
		dot1QVlanService._validateDot1VlanFieldsUniqueness(dot1qVlan);
		dot1qVlan.setFollowedAttributes(AuthenticationUtils.getUserName(),LocalDateTime.now());
		dot1QVlanService.save(dot1qVlan);
		return entity;
	}
	@Override
	public void delete(InvDot1QVlan entity) {
		
		dot1QVlanService.deleteById(entity.getId());
	}
	
	public Set<Integer> existingDot1QCustomerVlans(){
		return getRepository().findAll().stream().map(object -> object.getCustomerVlan())  
	    .collect(Collectors.toSet()); 
	}
	public  Map <String, List<Integer>> getServiceAccountCustomerVlansByServiceAccountId(){
		Map <String, List<Integer>> res = new HashMap<String, List<Integer>>();
		List<InvDot1QVlan> dot1vlans = getRepository().findAll();
		if(dot1vlans == null)
			return res;
		
		for(InvDot1QVlan dot1qValn: dot1vlans){
			if(dot1qValn.getServiceAccountId()!=null && dot1qValn.getCustomerVlan()!=null){
				if(!res.containsKey(dot1qValn.getServiceAccountId())){
					res.put(dot1qValn.getServiceAccountId(), new ArrayList<Integer>());
				}
				res.get(dot1qValn.getServiceAccountId()).add(dot1qValn.getCustomerVlan());
			}
		}
		return res;
	}
}
