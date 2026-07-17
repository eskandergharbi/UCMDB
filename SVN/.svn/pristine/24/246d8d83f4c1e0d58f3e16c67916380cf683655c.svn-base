package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Lob;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TunnelType;

@Entity
public class ELineLogicalCircuit extends LogicalCircuit {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String inInterface;
	private String outInterface;
	private String inCVlan;
	private String inSVlan;
	private String outCVlan;
	private String outSVlan;
	private String  customerId;
	private String siteComment;
	private String serviceTypeId;
	
	public ELineLogicalCircuit() {
		super();
		setTunneltype(TunnelType.ELINE);
	}
	
	public ELineLogicalCircuit(String id) {
		super(id);
		setTunneltype(TunnelType.ELINE);
	}
	
	@Column(name = "ININTERFACE")
	public String getInInterface() {
		return inInterface;
	}
	
	public void setInInterface(String inInterface) {
		this.inInterface = inInterface;
	}
	
	@Column(name = "OUTINTERFACE")
	public String getOutInterface() {
		return outInterface;
	}
	
	public void setOutInterface(String outInterface) {
		this.outInterface = outInterface;
	}
	
	@Column(name = "INCVLAN")
	@Lob
	public String getInCVlan() {
		return inCVlan;
	}
	
	public void setInCVlan(String inCVlan) {
		this.inCVlan = inCVlan;
	}
	
	@Column(name = "INSVLAN")
	@Lob
	public String getInSVlan() {
		return inSVlan;
	}
	
	public void setInSVlan(String inSVlan) {
		this.inSVlan = inSVlan;
	}
	
	@Column(name = "OUTCVLAN")
	@Lob
	public String getOutCVlan() {
		return outCVlan;
	}
	
	public void setOutCVlan(String outCVlan) {
		this.outCVlan = outCVlan;
	}
	
	@Column(name = "OUTSVLAN")
	@Lob
	public String getOutSVlan() {
		return outSVlan;
	}
	
	public void setOutSVlan(String outSVlan) {
		this.outSVlan = outSVlan;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customer) {
		this.customerId = customer;
	}

	@Column(name="SITE_COMMENT")
	public String getSiteComment() {
		return siteComment;
	}

	public void setSiteComment(String siteComment) {
		this.siteComment = siteComment;
	}
	
	@Column(name = "SERVICE_TYPE_ID")
	public String getServiceTypeId() {
		return serviceTypeId;
	}

	public void setServiceTypeId(String serviceType) {
		this.serviceTypeId = serviceType;
	}

	
}
