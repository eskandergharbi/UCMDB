package com.nettom.ace.ucmdb.domain.model.vlan;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity(name = "QINQ_SERVICE_OUTER_VLAN")
public class QinQServiceOuterVlan extends Followed {

	private static final long serialVersionUID = 6062911646666395773L;
	
	private OuterVlanType serviceType;
	private Integer outerVlan;

	public QinQServiceOuterVlan(){
		
	}
	
	public QinQServiceOuterVlan(String id,OuterVlanType serviceType,Integer outerVlan){
		this.id = id;
		this.serviceType = serviceType;
		this.outerVlan = outerVlan;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "SERVICE_TYPE")
	@Enumerated(EnumType.STRING)
	public OuterVlanType getServiceType() {
		return serviceType;
	}

	public void setServiceType(OuterVlanType serviceType) {
		this.serviceType = serviceType;
	}

	@Column(name = "OUTER_VLAN")
	public Integer getOuterVlan() {
		return outerVlan;
	}

	public void setOuterVlan(Integer outerVlan) {
		this.outerVlan = outerVlan;
	}
	
	@Transient
	public static Set <Integer> getOuterVlans(List <QinQServiceOuterVlan>serviceOuterVlans){
		Set <Integer> outerVlans = new HashSet<Integer>();
		if(serviceOuterVlans == null)
			return outerVlans;

		for(QinQServiceOuterVlan outerVlan:serviceOuterVlans){
			if(outerVlan.getOuterVlan() != null){
				outerVlans.add(outerVlan.getOuterVlan());
			}
		}
		return outerVlans;

	}
	
	@Transient
	public static Map <String, QinQServiceOuterVlan> getQinQServiceOuterVlanById(List<QinQServiceOuterVlan> serviceOuterVlans){
		Map <String, QinQServiceOuterVlan> res = new HashMap<String, QinQServiceOuterVlan>();
		if(serviceOuterVlans == null)
			return res;
		for(QinQServiceOuterVlan serviceOuterVlan:serviceOuterVlans){
			if(serviceOuterVlan.getId()!=null){
				res.put(serviceOuterVlan.getId(), serviceOuterVlan);
			}
		}
		return res;
	}
	
	@Transient
	public static Set <String> getOuterVlanIds(List <QinQServiceOuterVlan>serviceOuterVlans){
		Set <String> outerVlans = new HashSet<String>();
		if(serviceOuterVlans == null)
			return outerVlans;

		for(QinQServiceOuterVlan outerVlan:serviceOuterVlans){
			if(outerVlan.getId() != null){
				outerVlans.add(outerVlan.getId());
			}
		}
		return outerVlans;
	}
}
