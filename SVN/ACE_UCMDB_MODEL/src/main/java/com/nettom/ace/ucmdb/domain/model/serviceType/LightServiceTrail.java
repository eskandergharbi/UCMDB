package com.nettom.ace.ucmdb.domain.model.serviceType;


import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.transferred.TransferredFollowed;

@XmlType
public class LightServiceTrail extends TransferredFollowed{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3509413572679561891L;
	
	private String trailLabel;
	private String subscriberNo;
	private ServiceType serviceType;
	private ServiceTechnology serviceTechnology;
	private CustomerServiceNeRelationStatus status;
	private List<LightServiceTrailHop> hops = new ArrayList<>();
	private String versionId;
	private String woNo;
	private String requestNo;
	private String requestTag;
	private String exchange;
	private String exchange2;
	private String ontConnectivityStatus;
	private String ceObjectId;
	private PossibleNodeType ceType;


	
	public LightServiceTrail() {
		super();
	}
	
	public LightServiceTrail(String trailLabel, String subscriberNo, ServiceType serviceType, ServiceTechnology serviceTechnology, CustomerServiceNeRelationStatus status, String versionId,
	        String woNo, String requestNo, String requestTag,String ontConnectivityStatus) {
		this.trailLabel = trailLabel;
		this.subscriberNo = subscriberNo;
		this.serviceType = serviceType;
		this.serviceTechnology = serviceTechnology;
		this.status = status;
		this.versionId = versionId;
		this.woNo = woNo;
		this.requestNo = requestNo;
		this.requestTag = requestTag;
		this.ontConnectivityStatus = ontConnectivityStatus;
	}
	public String getTrailLabel() {
		return trailLabel;
	}
	public void setTrailLabel(String trailLabel) {
		this.trailLabel = trailLabel;
	}
	public String getSubscriberNo() {
		return subscriberNo;
	}
	public void setSubscriberNo(String subscriberNo) {
		this.subscriberNo = subscriberNo;
	}
	public ServiceType getServiceType() {
		return serviceType;
	}
	public void setServiceType(ServiceType serviceType) {
		this.serviceType = serviceType;
	}
	public ServiceTechnology getServiceTechnology() {
		return serviceTechnology;
	}
	public void setServiceTechnology(ServiceTechnology serviceTechnology) {
		this.serviceTechnology = serviceTechnology;
	}
	public CustomerServiceNeRelationStatus getStatus() {
		return status;
	}
	public void setStatus(CustomerServiceNeRelationStatus status) {
		this.status = status;
	}
	public List<LightServiceTrailHop> getHops() {
		return hops;
	}
	public void setHops(List<LightServiceTrailHop> hops) {
		this.hops = hops;
	}
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	public String getWoNo() {
		return woNo;
	}
	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}
	public String getRequestNo() {
		return requestNo;
	}
	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}
	public String getRequestTag() {
		return requestTag;
	}
	public void setRequestTag(String requestTag) {
		this.requestTag = requestTag;
	}
	public String getExchange() {
		return exchange;
	}
	public void setExchange(String exchange) {
		this.exchange = exchange;
	}
	public String getExchange2() {
		return exchange2;
	}
	public void setExchange2(String exchange2) {
		this.exchange2 = exchange2;
	}
	public String getOntConnectivityStatus() {
		return ontConnectivityStatus;
	}
	public void setOntConnectivityStatus(String ontConnectivityStatus) {
		this.ontConnectivityStatus = ontConnectivityStatus;
	}
	
	public String getCeObjectId() {
		return ceObjectId;
	}

	public void setCeObjectId(String ceObjectId) {
		this.ceObjectId = ceObjectId;
	}

	public PossibleNodeType getCeType() {
		return ceType;
	}

	public void setCeType(PossibleNodeType ceType) {
		this.ceType = ceType;
	}

	public boolean isFtpAvailble(){
		if(hops != null)
		{
			for(LightServiceTrailHop hop : hops)
			{
				if(hop.getFtp() != null && !hop.getFtp().isEmpty())
					return true;
			}
		}
		return false;
	}
	public boolean isAtbAvailable(){
		if(hops != null)
		{
			for(LightServiceTrailHop hop : hops)
			{
				if(hop.getAtbName() != null && !hop.getAtbName().isEmpty())
					return true;
			}
		}
		return false;
	}
	public boolean isBswAvailable(){
		if(hops != null)
		{
			for(LightServiceTrailHop hop : hops)
			{
				if(hop.getBsw() != null && !hop.getBsw().isEmpty())
					return true;
			}
		}
		return false;
	}
	public boolean isBswAutocreated() {
		return false;
	}

	public String getActiveVendor() {
		if(hops != null)
		{
			for(LightServiceTrailHop hop : hops)
			{
				if(hop.getOrder().equals(0) && (hop.getNode1Type() == PossibleNodeType.MultiTechnologyAccess || hop.getNode1Type() == PossibleNodeType.MDU || hop.getNode1Type() == PossibleNodeType.ONT ))
					return hop.getNode1Vendor();
				else if(hop.getOrder().equals(0) && (hop.getNode2Type() == PossibleNodeType.MultiTechnologyAccess || hop.getNode2Type() == PossibleNodeType.MDU || hop.getNode2Type() == PossibleNodeType.ONT ))
					return hop.getNode2Vendor();

			}
		}
		return null;
	}	
}