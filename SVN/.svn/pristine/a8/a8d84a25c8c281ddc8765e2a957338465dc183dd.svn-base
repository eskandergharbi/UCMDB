package com.nettom.ace.ucmdb.domain.model.common.hq.ce;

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
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.MplsWoObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;

/**
 * 
 * @author nsamman
 *
 */
@Entity(name = "HQ_CE_RELATION")
public class HqCeRelation extends MplsWoObject {
	

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 836708299531420997L;
	
	private String ceCustomerId;
	private String hqCustomerId;
	private PossibleNodeType hqType;
	private String hqId;
	private String hqName;
	private PossibleNodeType ceType;
	private String ceId;
	private String ceName;
	private String probeId;
	private String description;
	private String versionId;
	private NeInterfaceType neInterfaceType;
	private String interfaceId;
	private String interfaceKey;
	private String interfaceName;
	
	private String ceWanIp;
	
	//#################################################
	//        DEDUCIBLE CUSTOMIZED ATTRIBUTES
	//#################################################
	public static String MONITORED = "Monitored";
	public static String CUSTOMER_HQ_NE = "Customer_HQ_NE";
	public static String NE_NETWORK_POSITION = "NE_Network_Position";
	
	/**
	 * Default Constructor
	 */
	public HqCeRelation() {
		
	}
	
	/**
	 * Minimal Constructor
	 * @param id
	 */
	public HqCeRelation(String id) {
		this.id = id;
	}
	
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

	@Column(name="CUSTOMER_ID")
	public String getCeCustomerId() {
		return ceCustomerId;
	}

	public void setCeCustomerId(String ceCustomerId) {
		this.ceCustomerId = ceCustomerId;
	}
	
	
	@Column(name="HQ_CUSTOMER_ID")
	public String getHqCustomerId() {
		return hqCustomerId;
	}

	public void setHqCustomerId(String hqCustomerId) {
		this.hqCustomerId = hqCustomerId;
	}

	@Column(name="HQ_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getHqType() {
		return hqType;
	}

	public void setHqType(PossibleNodeType hqType) {
		this.hqType = hqType;
	}

	@Column(name="HQ_ID")
	public String getHqId() {
		return hqId;
	}

	public void setHqId(String hqId) {
		this.hqId = hqId;
	}

	@Column(name="CE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getCeType() {
		return ceType;
	}

	public void setCeType(PossibleNodeType ceType) {
		this.ceType = ceType;
	}

	@Column(name="CE_ID")
	public String getCeId() {
		return ceId;
	}

	public void setCeId(String ceId) {
		this.ceId = ceId;
	}
	
	@Column(name="CE_WAN_IP")
	public String getCeWanIp() {
		return ceWanIp;
	}

	public void setCeWanIp(String ceWanIp) {
		this.ceWanIp = ceWanIp;
	}

	@Column(name="PROBE_ID")
	public String getProbeId() {
		return probeId;
	}

	public void setProbeId(String probeId) {
		this.probeId = probeId;
	}

	@Column(name="DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name="VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name="NE_INTERFACE_TYPE")
	@Enumerated(EnumType.STRING)
	public NeInterfaceType getNeInterfaceType() {
		return neInterfaceType;
	}

	public void setNeInterfaceType(NeInterfaceType neInterfaceType) {
		this.neInterfaceType = neInterfaceType;
	}

	@Column(name="INTERFACE_ID")
	public String getInterfaceId() {
		return interfaceId;
	}

	public void setInterfaceId(String interfaceId) {
		this.interfaceId = interfaceId;
	}

	@Column(name="INTERFACE_KEY")
	public String getInterfaceKey() {
		return interfaceKey;
	}

	public void setInterfaceKey(String interfaceKey) {
		this.interfaceKey = interfaceKey;
	}

	@Column(name="INTERFACE_NAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	
	@Column(name="HQ_NAME")
	public String getHqName() {
		return hqName;
	}

	public void setHqName(String hqName) {
		this.hqName = hqName;
	}
	@Column(name="CE_NAME")
	public String getCeName() {
		return ceName;
	}

	public void setCeName(String ceName) {
		this.ceName = ceName;
	}

	@Transient
	public String getKey() {
		if(hqId == null || hqId.isEmpty() || hqType == null || ceId == null || ceId.isEmpty() || ceType == null)
			return "";
		
		return probeId != null && !probeId.isEmpty() ? hqType+"_"+hqId+"_"+ceType+"_"+ceId+"_"+probeId : hqType+"_"+hqId+"_"+ceType+"_"+ceId;


	}
	
	@Transient
	public static Map<String,HqCeRelation> getHqCeRelationKeys(String versionId, Collection<HqCeRelation> relations) {
		if(versionId == null || relations == null)
			return new HashMap<>();
		return relations.stream().collect(Collectors.toMap(HqCeRelation::getKey, Function.identity(),(key1,key2) -> key2));
	}
	public static String  concatenateCeIds(List<HqCeRelation> relations){
		if(relations==null)
			return null;
		String result="";
		for (int index=0; index< relations.size();index++) {
			result+=" "+relations.get(index).getRequestId()+" ";
			if(index!=relations.size()-1)
				result+=" - ";
		}
		return result;
	}
	
	

}
