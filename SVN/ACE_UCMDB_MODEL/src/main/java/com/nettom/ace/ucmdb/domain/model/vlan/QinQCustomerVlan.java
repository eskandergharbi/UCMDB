package com.nettom.ace.ucmdb.domain.model.vlan;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity(name = "QINQ_CUSTOMER_VLAN")
public class QinQCustomerVlan extends Followed implements java.io.Serializable{

	private static final long serialVersionUID = 7573764079206382609L;
	private Integer serviceVlan;
	private String customer;
	
	public QinQCustomerVlan(){
		
	}
	
	public QinQCustomerVlan(String id,Integer serviceVlan,String customer){
		this.id=id;
		this.serviceVlan=serviceVlan;
		this.customer=customer;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name ="SERVICE_VLAN")
	public Integer getServiceVlan() {
		return serviceVlan;
	}
	public void setServiceVlan(Integer serviceVlan) {
		this.serviceVlan = serviceVlan;
	}

	@Column(name = "CUSTOMER_ID")
 	public String getCustomer() {
		return customer;
	}
	
	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@Transient
	public static Map <String,QinQCustomerVlan> getQinQCustomerVlanIds(List<QinQCustomerVlan> qinqCustomerVlans){
		Map <String,QinQCustomerVlan> res= new HashMap<String,QinQCustomerVlan>();
		if(qinqCustomerVlans==null)
			return res;
		for(QinQCustomerVlan qinqCustomerVlan:qinqCustomerVlans){
			if(qinqCustomerVlan.getId()!=null)
				res.put(qinqCustomerVlan.getId(), qinqCustomerVlan);
		}
		return res;
		
	}
	
}
