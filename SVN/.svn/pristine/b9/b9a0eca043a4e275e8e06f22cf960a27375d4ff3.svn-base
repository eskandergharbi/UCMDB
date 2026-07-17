package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;

@Entity
@Table(name = "ENODEB_VW")
public class InvENodeB extends InvNode{

	private static final long serialVersionUID = 6575325859762823294L;
	private String externalCode;
	private String ipAddress;
	private String vlanId;
	private Long ethVcMapping;
	private Long priorityRequirementSrate;
	private Long interactiveRequirementSrate;
	private Long beRequirementSrate;
	private Long transmissionArchitectureMode;
	private Boolean uplink64QAMSupported;
	private Boolean icicSupported;
	private Boolean tddSupported;
	private Long maxNbOfCells;
	private Long maxNbOutgoingsPorts;
	private Float downlinkPeakThroughput;
	private Float uplinkPeakThroughput;
	private String dtype;
	private String roleContainer;
	private Float maxPowerInDownlink;
	private String elementNodeId;
	private Long maxNbUsersSupported;
	private Set<InvRadioAntenna> radioAntennas=new HashSet<InvRadioAntenna>();
	private Set<InvENodeB> connectedENodeB=new HashSet<InvENodeB>();
	private Set<InvMme> parentMme=new HashSet<InvMme>();
	private Set<InvSgw> parentSgw=new HashSet<InvSgw>();

	@Id
	@Column(name = "ENODEBID")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	@PropertyUI(displayName = "Object ID",order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "Enode Name",order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return name;
	}
	

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
 		return siteId;
	}
	
	@Override
	@Column(name = "SITE_OBJECTID", length = 100)
	@PropertyUI(displayName = "Site ID", order = 2)
	public String getSiteObjectId() {
		return siteObjectId;
	}
	
	@Override
	@PropertyUI(displayName = "EnodeB Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return typeName;
	}
	
	@Override
	@Column(name = "ENODEBTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
	@Override
	@PropertyUI(displayName = "Operator", order = 4)
	@Column(name = "OPERATOR_NAME", length = 100)
	public String getOperatorName() {
 		return operatorName;
	}
	
	@Override
	@PropertyUI(displayName = "Status",order = 5)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}
	
	@Override
	public LocalDateTime getProvisionedDate() {
 		return provisionedDate;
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
	
	@PropertyUI(displayName = "Site Name", order = 6)
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}
	 
	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}
	
	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@Column(name = "EXTERNAL_CODE")
	public String getExternalCode() {
		return externalCode;
	}

	public void setExternalCode(String externalCode) {
		this.externalCode = externalCode;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "IPADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "VLANID")
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "ETH_VC_MAPPING")
	public Long getEthVcMapping() {
		return ethVcMapping;
	}

	public void setEthVcMapping(Long ethVcMapping) {
		this.ethVcMapping = ethVcMapping;
	}

	@Column(name = "PRIORITYREQUIREMENTSRATE")
	public Long getPriorityRequirementSrate() {
		return priorityRequirementSrate;
	}

	public void setPriorityRequirementSrate(Long priorityRequirementSrate) {
		this.priorityRequirementSrate = priorityRequirementSrate;
	}

	@Column(name = "INTERACTIVEREQUIREMENTSRATE")
	public Long getInteractiveRequirementSrate() {
		return interactiveRequirementSrate;
	}

	public void setInteractiveRequirementSrate(Long interactiveRequirementSrate) {
		this.interactiveRequirementSrate = interactiveRequirementSrate;
	}

	@Column(name = "BEREQUIREMENTSRATE")
	public Long getBeRequirementSrate() {
		return beRequirementSrate;
	}

	public void setBeRequirementSrate(Long beRequirementSrate) {
		this.beRequirementSrate = beRequirementSrate;
	}

	@Column(name = "TRANSMISSIONARCHITECTUREMODE")
	public Long getTransmissionArchitectureMode() {
		return transmissionArchitectureMode;
	}

	public void setTransmissionArchitectureMode(Long transmissionArchitectureMode) {
		this.transmissionArchitectureMode = transmissionArchitectureMode;
	}

	@Column(name = "UPLINK64QAMSUPPORTED")
	public Boolean getUplink64QAMSupported() {
		return uplink64QAMSupported;
	}

	public void setUplink64QAMSupported(Boolean uplink64qamSupported) {
		uplink64QAMSupported = uplink64qamSupported;
	}

	@Column(name = "ICICSUPPORTED")
	public Boolean getIcicSupported() {
		return icicSupported;
	}

	public void setIcicSupported(Boolean icicSupported) {
		this.icicSupported = icicSupported;
	}

	@Column(name = "TDDSUPPORTED")
	public Boolean getTddSupported() {
		return tddSupported;
	}

	public void setTddSupported(Boolean tddSupported) {
		this.tddSupported = tddSupported;
	}

	@Column(name = "MAXNBCELLS")
	public Long getMaxNbOfCells() {
		return maxNbOfCells;
	}

	public void setMaxNbOfCells(Long maxNbOfCells) {
		this.maxNbOfCells = maxNbOfCells;
	}

	@Column(name = "MAXNBOUTGOINGSPORTS")
	public Long getMaxNbOutgoingsPorts() {
		return maxNbOutgoingsPorts;
	}

	public void setMaxNbOutgoingsPorts(Long maxNbOutgoingsPorts) {
		this.maxNbOutgoingsPorts = maxNbOutgoingsPorts;
	}

	@Column(name = "DOWNLINKPEAKTHROUGHPUT")
	public Float getDownlinkPeakThroughput() {
		return downlinkPeakThroughput;
	}

	public void setDownlinkPeakThroughput(Float downlinkPeakThroughput) {
		this.downlinkPeakThroughput = downlinkPeakThroughput;
	}

	@Column(name = "UPLINKPEAKTHROUGHPUT")
	public Float getUplinkPeakThroughput() {
		return uplinkPeakThroughput;
	}

	public void setUplinkPeakThroughput(Float uplinkPeakThroughput) {
		this.uplinkPeakThroughput = uplinkPeakThroughput;
	}

	@Column(name = "DTYPE")
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}

	@Column(name = "ROLE_CONTAINER")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	@Column(name = "MAXPOWERINDOWNLINK")
	public Float getMaxPowerInDownlink() {
		return maxPowerInDownlink;
	}

	public void setMaxPowerInDownlink(Float maxPowerInDownlink) {
		this.maxPowerInDownlink = maxPowerInDownlink;
	}

	@Column(name = "ELEMENTNODEID")
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "MAXNBUSERSSUPPORTED")
	public Long getMaxNbUsersSupported() {
		return maxNbUsersSupported;
	}

	public void setMaxNbUsersSupported(Long maxNbUsersSupported) {
		this.maxNbUsersSupported = maxNbUsersSupported;
	}
	
	@Override
	@Column(name = "MANUFACTUER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	@Transient
	 @Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.eNodeB;
	}
	
	@Override
	@Column(name= "type_model")
	public String getTypeModel() {
		return super.getTypeModel();
	}
	
	@Transient
	public Set<InvMme> getParentMme() {
		return parentMme;
	}
	public void setParentMme(Set<InvMme> parentMme) {
		this.parentMme = parentMme;
	}
	
	@Transient
	public Set<InvSgw> getParentSgw() {
		return parentSgw;
	}
	public void setParentSgw(Set<InvSgw> parentSgw) {
		this.parentSgw = parentSgw;
	}
	
	@Transient
	public Set<InvRadioAntenna> getRadioAntennas() {
		return radioAntennas;
	}
	public void setRadioAntennas(Set<InvRadioAntenna> radioAntennas) {
		this.radioAntennas = radioAntennas;
	}
	
	@Transient
	public Set<InvENodeB> getConnectedENodeB() {
		return connectedENodeB;
	}
	public void setConnectedENodeB(Set<InvENodeB> connectedENodeB) {
		this.connectedENodeB = connectedENodeB;
	}
	
}
