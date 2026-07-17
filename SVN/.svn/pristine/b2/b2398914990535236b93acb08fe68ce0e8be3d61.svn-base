package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.QServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.QServiceAccount;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.Dot1QVlan;
import com.nettom.ace.ucmdb.domain.repository.catalog.ServiceBandwidthRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ServiceBandwidthService extends UcmdbGenericEntityService<ServiceBandwidth, String, ServiceBandwidthRepository> {

	@Transactional
	public void deleteServiceBandwidth(List<InvServiceBandwidth> serviceBandwidths) throws UcmdbException {
	    
	    if (serviceBandwidths == null || serviceBandwidths.isEmpty()) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Service Bandwidths"));
	    }

	    StringBuffer errorMssgBuffer = new StringBuffer();
	    Set<String> serviceBandwidthIds = new HashSet<>();
	    
	    Map<String, List<String>> dot1QVlanByServiceBandwidth = new HashMap<>();
	    Map<String, List<String>> qinqP2PVlanByServiceBandwidth = new HashMap<>();
	    Map<String, List<String>> qinqMplsVlanByServiceBandwidth = new HashMap<>();

	    try {
	        serviceBandwidthIds = InvServiceBandwidth.getServiceBandwidthIds(serviceBandwidths);
	        
	        List<Dot1QVlan> dot1QVlanByServiceBandwidthIds = new ArrayList<>();
	        List<InvQinQP2PIllVlan> qinqP2PVlanByServiceBandwidthIds = new ArrayList<>();
	        List<InvQinQMplsVlan> qinqMplsVlanByServiceBandwidthIds = new ArrayList<>();

	        if (!serviceBandwidthIds.isEmpty()) {
	            String firstServiceBandwidthId = serviceBandwidthIds.iterator().next();

	            dot1QVlanByServiceBandwidthIds = UcmdbServiceProvider.getInstance()
	                .getDot1QVlanService()
	                .findBandwidth(Collections.singleton(firstServiceBandwidthId));
	        
	            
	            qinqP2PVlanByServiceBandwidthIds = UcmdbServiceProvider.getInstance()
		                .getQinQP2PIllVlanService()
		                .findBandwidth(Collections.singleton(firstServiceBandwidthId));
	            
	            
	            qinqMplsVlanByServiceBandwidthIds = UcmdbServiceProvider.getInstance()
		                .getQinQMplsVlanService()
		                .findBandwidth(Collections.singleton(firstServiceBandwidthId));
	        }

	        for (Dot1QVlan dot1QVlan : dot1QVlanByServiceBandwidthIds) {
	            dot1QVlanByServiceBandwidth
	                .computeIfAbsent(dot1QVlan.getBandwidth(), k -> new ArrayList<>())
	                .add(getDot1QVlanKey(dot1QVlan));
	        }

	        for (InvQinQP2PIllVlan qinQP2PIllVlan : qinqP2PVlanByServiceBandwidthIds) {
	        	qinqP2PVlanByServiceBandwidth
	                .computeIfAbsent(qinQP2PIllVlan.getServiceBandwidth(), k -> new ArrayList<>())
	                .add(getQinqP2pVlanKey(qinQP2PIllVlan));
	        }
	        
	        for (InvQinQMplsVlan qinQMplsVlan : qinqMplsVlanByServiceBandwidthIds) {
	        	qinqMplsVlanByServiceBandwidth
	                .computeIfAbsent(qinQMplsVlan.getServiceBandwidth(), k -> new ArrayList<>())
	                .add(getQinqMplsVlanKey(qinQMplsVlan));
	        }

	        boolean foundDot1QVlan = false;
	        boolean foundQinqP2P = false;
	        boolean foundQinqMpls = false;

	        for (InvServiceBandwidth serviceBandwidth : serviceBandwidths) {
	            String bandwidthId = serviceBandwidth.getId();
	            
	            if (!foundDot1QVlan && dot1QVlanByServiceBandwidth.containsKey(bandwidthId)) {
	                errorMssgBuffer.append(serviceBandwidth.getBwName())
	                        .append(" is already in use for Dot1Q Vlan ")
	                        .append(dot1QVlanByServiceBandwidth.get(bandwidthId).get(0))
	                        .append("\n");
	                foundDot1QVlan = true;
	            }
	            
	            else if (!foundQinqP2P && qinqP2PVlanByServiceBandwidth.containsKey(bandwidthId)) {
	                errorMssgBuffer.append(serviceBandwidth.getBwName())
	                        .append(" is already in use for QinQ P2P/Ill Vlan ")
	                        .append(qinqP2PVlanByServiceBandwidth.get(bandwidthId).get(0))
	                        .append(".\n");
	                foundQinqP2P = true;
	            }
	            
	            else if (!foundQinqMpls && qinqMplsVlanByServiceBandwidth.containsKey(bandwidthId)) {
	                errorMssgBuffer.append(serviceBandwidth.getBwName())
	                        .append(" is already in use for QinQ Mpls Vlan ")
	                        .append(qinqMplsVlanByServiceBandwidth.get(bandwidthId).get(0))
	                        .append("\n");
	                foundQinqMpls = true;
	            }
	            
	            if (foundDot1QVlan && foundQinqP2P && foundQinqMpls) {
	                break;
	            }
	        }


	        if (errorMssgBuffer.length() > 0) {
	            throw new UcmdbException(errorMssgBuffer.toString());
	        }

	        for (InvServiceBandwidth serviceBandwidth : serviceBandwidths) {
	            deleteById(serviceBandwidth.getId());
	        }

	    } catch (Exception e) {
//	        errorMssgBuffer.append(e.getMessage());
	        throw new UcmdbException("Error deleting service bandwidth: " + errorMssgBuffer.toString());
	    }
	}

	
	private String getDot1QVlanKey(Dot1QVlan dot1qVlan){
		if(dot1qVlan != null && dot1qVlan.getServiceType() != null && dot1qVlan.getCustomerVlan() != null){
			return dot1qVlan.getServiceType().toString()+"-"+dot1qVlan.getCustomerVlan().toString();
		}
		return "";
	}
	
	public String getQinqP2pVlanKey(InvQinQP2PIllVlan qinQP2PIllVlan){
		if(qinQP2PIllVlan != null && qinQP2PIllVlan.getServiceVlan() != null && qinQP2PIllVlan.getInnerVlan() != null){
			return qinQP2PIllVlan.getServiceType()+"("+qinQP2PIllVlan.getOuterVlan()+")"+"-"+qinQP2PIllVlan.getInnerVlan();
		}
		return "";
	}
	
	public String getQinqMplsVlanKey(InvQinQMplsVlan qinQMplsVlan){
		if(qinQMplsVlan != null && qinQMplsVlan.getCustomer() != null && qinQMplsVlan.getInnerVlan() != null){
			return qinQMplsVlan.getServiceVlan().toString()+"-"+qinQMplsVlan.getCustomerName()+"-"+qinQMplsVlan.getInnerVlan();
		}
		return "";
	}
	
	
	public void validateUniqueness(ServiceBandwidth serviceBandwidth) {
	    QServiceBandwidth serviceband = QServiceBandwidth.serviceBandwidth;
	    
	    List<String> existingBwnames = getJPAQueryFactory()
	        .select(serviceband.bwName)
	        .from(serviceband)
	        .where(serviceband.bwName.equalsIgnoreCase(serviceBandwidth.getBwName())
	               .and(serviceband.id.ne(serviceBandwidth.getId())))
	        .fetch();

	    if (!existingBwnames.isEmpty()) {
	        throw new RuntimeException(UcmdbI18nManager.getTextParam("general.exception.duplicate", serviceBandwidth.getBwName()));
	    }
	}


}
