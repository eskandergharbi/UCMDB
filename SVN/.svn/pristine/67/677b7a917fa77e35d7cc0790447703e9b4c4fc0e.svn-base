package com.nettom.ace.ucmdb.domain.model.view.hq.ce;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.WOStatus;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.common.hq.ce.HqCeRelation;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;

@Entity()
@Table(name = "UCMDB_HQ_CE_RELATION_VW")
public class InvHqCeRelation extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String requestId;
	private String submitter;

	private String ceCustomerId;
	private String hqCustomerId;
	private PossibleNodeType hqType;
	private String hqId;
	private String hqName;
	private PossibleNodeType ceType;
	private String ceId;
	private String ceName;
	private String probe_Id;
	private String description;
	private String versionId;
	private NeInterfaceType neInterfaceType;
	private String interfaceId;
	private String interfaceKey;
	private String interfaceName;
	private String ceWanIp;

	private String ceCustomerName;
	private String hqCustomerName;
	private String hqCustomerNameId;
	private String ceCustomerNameId;
	private String ceNeName;
	private String hqNeName;
	
	private String hqLoopbackIp;
	//NE Object ID
	private String hqNeId;
	private String ceNeId;
	
	private String hqVendor;
	private String ceLoopbackIp;
	private String monitored;
	private String ceVendor;
	private WOStatus wostatusdescription;
	private String statusName;
	
	//NEID
	private String hqNodeId;
	private String ceNodeId;
	
	//probe
	private String probeId;
	private String probeName;
	private String probeOwner;
	private String routerProbeName;

	@Id
	@Column(name = "ID")
	/**
	 * returns HqCeRelation unique identifier
	 */
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCeCustomerId() {
		return ceCustomerId;
	}

	public void setCeCustomerId(String ceCustomerId) {
		this.ceCustomerId = ceCustomerId;
	}

	@Column(name = "HQ_CUSTOMER_ID")
	public String getHqCustomerId() {
		return hqCustomerId;
	}

	public void setHqCustomerId(String hqCustomerId) {
		this.hqCustomerId = hqCustomerId;
	}

	@Column(name = "HQ_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getHqType() {
		return hqType;
	}

	public void setHqType(PossibleNodeType hqType) {
		this.hqType = hqType;
	}

	@Column(name = "HQ_ID")
	public String getHqId() {
		return hqId;
	}

	public void setHqId(String hqId) {
		this.hqId = hqId;
	}

	@Column(name = "CE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getCeType() {
		return ceType;
	}

	public void setCeType(PossibleNodeType ceType) {
		this.ceType = ceType;
	}

	@Column(name = "CE_ID")
	public String getCeId() {
		return ceId;
	}

	public void setCeId(String ceId) {
		this.ceId = ceId;
	}

	@Column(name = "CE_WAN_IP")
	@PropertyUI(displayName = "CE WAN IP", order = 10)
	public String getCeWanIp() {
		return ceWanIp;
	}

	public void setCeWanIp(String ceWanIp) {
		this.ceWanIp = ceWanIp;
	}

	@Column(name = "PROBE_ID")
	public String getProbe_Id() {
		return probe_Id;
	}

	public void setProbe_Id(String probe_Id) {
		this.probe_Id = probe_Id;
	}

	@Column(name = "DESCRIPTION")
	@PropertyUI(displayName = "Description", order = 17)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NE_INTERFACE_TYPE")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getNeInterfaceType() {
		return neInterfaceType;
	}

	public void setNeInterfaceType(NeInterfaceType neInterfaceType) {
		this.neInterfaceType = neInterfaceType;
	}

	@Column(name = "INTERFACE_ID")
	public String getInterfaceId() {
		return interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	@Column(name = "INTERFACE_KEY")
	public String getInterfaceKey() {
		return interfaceKey;
	}

	public void setInterfaceKey(String interfaceKey) {
		this.interfaceKey = interfaceKey;
	}

	@Column(name = "INTERFACE_NAME")
	@PropertyUI(displayName = "Interface Name", order = 15)
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@PropertyUI(displayName = "HQ Name", order = 2)
	@Column(name = "HQ_NAME")
	public String getHqName() {
		return hqName;
	}

	public void setHqName(String hqName) {
		this.hqName = hqName;
	}

	@PropertyUI(displayName = "CE Name", order = 6)
	@Column(name = "CE_NAME")
	public String getCeName() {
		return ceName;
	}

	public void setCeName(String ceName) {
		this.ceName = ceName;
	}

	@Transient
	public String getKey() {
		if (hqId == null || hqId.isEmpty() || hqType == null || ceId == null || ceId.isEmpty() || ceType == null)
			return "";

		return probe_Id != null && !probe_Id.isEmpty() ? hqType + "_" + hqId + "_" + ceType + "_" + ceId + "_" + probe_Id
				: hqType + "_" + hqId + "_" + ceType + "_" + ceId;

	}

	@Transient
	public static Map<String, HqCeRelation> getHqCeRelationKeys(String versionId, Collection<HqCeRelation> relations) {
		if (versionId == null || relations == null)
			return new HashMap<>();
		return relations.stream()
				.collect(Collectors.toMap(HqCeRelation::getKey, Function.identity(), (key1, key2) -> key2));
	}

	public static String concatenateCeIds(List<HqCeRelation> relations) {
		if (relations == null)
			return null;
		String result = "";
		for (int index = 0; index < relations.size(); index++) {
			result += " " + relations.get(index).getRequestId() + " ";
			if (index != relations.size() - 1)
				result += " - ";
		}
		return result;
	}

	/**
	 * WORK ORDER ATTRIBUTE
	 */
	@Column(name = "REQUEST_ID")
	@PropertyUI(displayName = "Request ID", order = 18)
	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	/**
	 * WORK ORDER ATTRIBUTE
	 */
	@Column(name = "SUBMITTER")
	@PropertyUI(displayName = "Submitter", order = 19)
	public String getSubmitter() {
		return submitter;
	}

	public void setSubmitter(String submitter) {
		this.submitter = submitter;
	}
	@PropertyUI(displayName = "CE Customer Name",order = 0)
	@Column(name = "CE_CUSTOMER_NAME")
	public String getCeCustomerName() {
		return ceCustomerName;
	}

	public void setCeCustomerName(String ceCustomerName) {
		this.ceCustomerName = ceCustomerName;
	}
	@Column(name = "CE_NE_NAME")
	public String getCeNeName() {
		return ceNeName;
	}

	public void setCeNeName(String ceNeName) {
		this.ceNeName = ceNeName;
	}
	@PropertyUI(displayName = "HQ Customer Name",order = 1)
	@Column(name = "HQ_CUSTOMER_NAME")
	public String getHqCustomerName() {
		return hqCustomerName;
	}

	public void setHqCustomerName(String hqCustomerName) {
		this.hqCustomerName = hqCustomerName;
	}
	public void setHqNeName(String hqNeName) {
		this.hqNeName = hqNeName;
	}
	
	
	@Column(name = "HQ_NE_NAME")
	public String getHqNeName() {
		return hqNeName;
	}

	
	@PropertyUI(displayName = "HQ LoopBack IP",order = 3)
	@Column(name = "HQ_LOOPBACK_IP")
	public String getHqLoopbackIp() {
		return hqLoopbackIp;
	}

	public void setHqLoopbackIp(String hqLoopbackIp) {
		this.hqLoopbackIp = hqLoopbackIp;
	}

	@PropertyUI(displayName = "HQ NE ID",order = 4)
	@Column(name = "HQ_NE_ID")
	public String getHqNeId() {
		return hqNeId;
	}

	public void setHqNeId(String hqNeId) {
		this.hqNeId = hqNeId;
	}

	@PropertyUI(displayName = "HQ Vendor",order = 5)
	@Column(name = "HQ_VENDOR")
	public String getHqVendor() {
		return hqVendor;
	}

	public void setHqVendor(String hqVendor) {
		this.hqVendor = hqVendor;
	}

	@PropertyUI(displayName = "CE NE ID",order =7)
	@Column(name = "CE_NE_ID")
	public String getCeNeId() {
		return ceNeId;
	}

	public void setCeNeId(String ceNeId) {
		this.ceNeId = ceNeId;
	}

	@PropertyUI(displayName = "CE LoopBack IP",order = 9)
	@Column(name = "CE_LOOPBACK_IP")
	public String getCeLoopbackIp() {
		return ceLoopbackIp;
	}

	public void setCeLoopbackIp(String ceLoopbackIp) {
		this.ceLoopbackIp = ceLoopbackIp;
	}

	@PropertyUI(displayName = "Monitored",order =8)
	@Column(name = "MONITORED")
	public String getMonitored() {
		return monitored;
	}

	public void setMonitored(String monitored) {
		this.monitored = monitored;
	}

	@PropertyUI(displayName = "CE Vendor",order = 11)
	@Column(name = "CE_VENDOR")
	public String getCeVendor() {
		return ceVendor;
	}

	public void setCeVendor(String ceVendor) {
		this.ceVendor = ceVendor;
	}

	@Column(name = "WO_STATUS_DESCRIPTION")
	@PropertyUI(displayName = "WO Status Description", order = 23)
	@Enumerated(EnumType.STRING)
	public WOStatus getWostatusdescription() {
		return wostatusdescription;
	}

	public void setWostatusdescription(WOStatus wostatusdescription) {
		this.wostatusdescription = wostatusdescription;
	}
	
	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Override
	@Column(name = "CHANGEDBY")
	@PropertyUI(displayName = "Last Modified By", order = 21)
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	
	@Column(name = "HQ_CUSTOMER_NAMEID")
	public String getHqCustomerNameId() {
		return hqCustomerNameId;
	}

	public void setHqCustomerNameId(String hqCustomerNameId) {
		this.hqCustomerNameId = hqCustomerNameId;
	}
	@Column(name = "CE_CUSTOMER_NAMEID")
	public String getCeCustomerNameId() {
		return ceCustomerNameId;
	}

	public void setCeCustomerNameId(String ceCustomerNameId) {
		this.ceCustomerNameId = ceCustomerNameId;
	}
	
	@Column(name = "HQNODEID")
	public String getHqNodeId() {
		return hqNodeId;
	}

	public void setHqNodeId(String hqNodeId) {
		this.hqNodeId = hqNodeId;
	}
	
	@Column(name = "CENODEID")
	public String getCeNodeId() {
		return ceNodeId;
	}

	public void setCeNodeId(String ceNodeId) {
		this.ceNodeId = ceNodeId;
	}

	@Transient
	public LightCustomer getInvCustomerHQ() {
		if (getHqCustomerId() == null)
			return null;
		LightCustomer invCustomer = new LightCustomer();
		invCustomer.setId(getHqCustomerId());
		invCustomer.setCustomerName(getHqCustomerName());
		return invCustomer;
	}

	public void setInvCustomerHQ(LightCustomer invCustomer) {
		if (invCustomer != null) {
			setHqCustomerId(invCustomer.getId());
			setHqCustomerName(invCustomer.getCustomerName());
		}
	}
	
	@Transient
	public LightCustomer getInvCustomerCE() {
		if (getCeCustomerId() == null)
			return null;
		LightCustomer invCustomer = new LightCustomer();
		invCustomer.setId(getCeCustomerId());
		invCustomer.setCustomerName(getCeCustomerName());
		return invCustomer;
	}

	public void setInvCustomerCE(LightCustomer invCustomer) {
		if (invCustomer != null) {
			setCeCustomerId(invCustomer.getId());
			setCeCustomerName(invCustomer.getCustomerName());
		}
	}
	
	@Transient
	public InvRouter getHqNEs() {
		if(getHqNeId() ==null) return null;
		InvRouter hqNe = new InvRouter();
		
		hqNe.setId(getHqNodeId());
		hqNe.setName(getHqNeName());
		hqNe.setNodeType(getHqType());
		return hqNe;
	}
	
	public void setHqNEs(InvRouter hqNe) {
		if (hqNe != null) {
			setHqNodeId(hqNe.getId());
			setHqNeName(hqNe.getName());
			setHqType(hqNe.getNodeType());
		}
	}
	
	@Transient
	public InvRouter getCeNEs() {
		if(getHqNodeId() ==null) return null;
		InvRouter ceNe = new InvRouter();
		ceNe.setId(getCeNodeId());
		ceNe.setName(getCeNeName());
		ceNe.setNodeType(getCeType());
		return ceNe;
	}
	
	public void setCeNEs(InvRouter ceNe) {
		if (ceNe != null) {
			setCeNodeId(ceNe.getId());
			setCeNeName(ceNe.getName());
			setCeType(ceNe.getNodeType());
		}
	}
	
	@Transient
	public LightNodeInterface getLightNodeInterface() {
		if(getCeNodeId() ==null) return null;
		LightNodeInterface lightNodeInterface = new LightNodeInterface();
		lightNodeInterface.setId(getCeNodeId());
		lightNodeInterface.setInterfaceName(getInterfaceName());
		return lightNodeInterface;
	}
	
	public void setLightNodeInterface(LightNodeInterface lightNodeInterface) {
		if (lightNodeInterface != null) {
			setCeNodeId(lightNodeInterface.getId());
			setInterfaceName(lightNodeInterface.getInterfaceName());
		}
	}

	@Column(name = "PROBEID")
	@PropertyUI(displayName = "Probe ID", order = 12)
	public String getProbeId() {
		return probeId;
	}

	public void setProbeId(String probeId) {
		this.probeId = probeId;
	}

	@Column(name = "PROBENAME")
	@PropertyUI(displayName = "Probe Name", order = 13)
	public String getProbeName() {
		return probeName;
	}

	public void setProbeName(String probeName) {
		this.probeName = probeName;
	}

	@Column(name = "PROBEOWNER")
	@PropertyUI(displayName = "Probe Owner", order = 13)
	public String getProbeOwner() {
		return probeOwner;
	}

	public void setProbeOwner(String probeOwner) {
		this.probeOwner = probeOwner;
	}

	@Column(name = "ROUTERPROBENAME")
	@PropertyUI(displayName = "Router Probe Name", order = 14)
	public String getRouterProbeName() {
		return routerProbeName;
	}

	public void setRouterProbeName(String routerProbeName) {
		this.routerProbeName = routerProbeName;
	}

	@Column(name = "NET_STATUS_NAME")
	@PropertyUI(displayName = "Status", order = 16)
	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	
	
}
