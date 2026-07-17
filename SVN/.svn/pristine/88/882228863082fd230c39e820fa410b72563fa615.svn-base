package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;

@Entity
@Table(name = "NODEB_VW")
public class InvNodeB extends InvNode {

	private static final long serialVersionUID = -8764706193792786742L;

	private Float maxCsultrPut;
	private Float maxCsdltrPut;
	private Float maxUltrPut;
	private Float maxDltrPut;
	private Float maxPsultrPut;
	private Float maxPsdltrPut;
	private Long maxNbCells;
	private Float maxNbErlangs;
	private String dType;
	private String roleContainer;
	private Float controlActualDemandsMbps;
	private Float realTimeActualDemandsMbps;
	private Float csIubTrputKbps;
	private Float hsdpaIubTrputKbps;
	private Float priorityActualDemandsMbps;
	private Float interactiveActualDemandsMbps;
	private Float bestEffortActualDemandsMbps;
	private Integer availableCesPerCellIndl;
	private Integer availableCesPerCellInul;
	private Float maxTrPowerPerCell;
	private Float maxRtwpPerCell;
	private Float maxTrPower;
	private String elementNodeId;
	private Float totalIubTrPut100;
	private Float totalIubTrPut95;
	private Float totalIubTrPut98;
	private Float totalIubTrPutAvg;
	private Float totalIubTrPutMin;
	private Float totalIubTrPutStd;
	private Float trafficKbpsAverage;
	private Float csIubTrPut100;
	private Float csIubTrPut95;
	private Float csIubTrPut98;
	private Float csIubTrPutAvg;
	private Float csIubTrPutMin;
	private Float csIubTrPutStd;
	private Float hsdPaIubTrPut100;
	private Float hsdPaIubTrPut95;
	private Float hsdPaIubTrPut98;
	private Float iUbOverHeadFactor;
	private Float loadFactor4Dimensioning;
	private Float loadFactor4OverloadedAlarms;
	private Float maxHsdPatrPut100;
	private Float maxHsdPatrPut95;
	private Float maxHsdPatrPut98;
 	private VCMapping ethVcMapping;
 	private String jvco;
 	private Integer maxNbPsUsersSupp;
 	private Integer maxNbCsUsersSupp;
 	private Integer maxAvailableChannelDownlink;
 	private Integer maxAvailableChannelUplink;
 	private String oldRnc;
 	private Boolean mimoenabled;
 	private Boolean supportshspda;
 	private Boolean hsupaenabled;
 	private Boolean qam64enabled;
 	private String oamIp;
 	private Integer availableCesPerCellinDownLink;
 	private Integer availableCesPerCellinUpLink;
 	private Float maxTransmitPowerPerCell;
 	private Float maxTransmitPower;
	private Set<InvRadioAntenna> radioAntennas=new HashSet<InvRadioAntenna>();


	@Id
	@Column(name = "nodebid")
	@Override
	public String getId() {
		return super.getId();
	}

	
	@PropertyUI(displayName = "Object ID",order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@PropertyUI(displayName = "NodeB Name",order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	
	@Override
 	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	

	@Override
	@PropertyUI(displayName = "Site ID",order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
 		return super.getSiteObjectId();
	}
	
	@PropertyUI(displayName = "Latitude",order = 3)
	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@PropertyUI(displayName = "Longtitude",order = 4)
	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@PropertyUI(displayName = "NodeB Type",order = 5)
	@Column(name = "TYPE_NAME")
	public String getTypeName() {
 		return super.getTypeName();
	}
	
	
	@PropertyUI(displayName = "Parent RNC",order = 6)
	@Column(name = "rnc_objectid")
	public String getParentNodeObjectId() {
		return parentNodeObjectId;
	}

	@PropertyUI(displayName = "ETH VC Mapping",order = 7)
	@Column(name = "ETH_VC_MAPPING")
	@Enumerated(EnumType.STRING)
	public VCMapping getEthVcMapping() {
		return ethVcMapping;
	}

	@Override
	@PropertyUI(displayName = "Operator", order = 8)
	@Column(name = "OPERATOR_NAME", length = 100)
	public String getOperatorName() {
		return super.getOperatorName();
	}
	
	@Override
	public LocalDateTime getInsertdate() {
		
		return super.getInsertdate();
	}
	
	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@PropertyUI(displayName = "Site Name", order = 9)
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}
	
	
	@Override
	@PropertyUI(displayName = "Status",order = 10)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	@PropertyUI(displayName = "JVCO",order = 11)
	public String getJvco() {
		return jvco;
	}


	public void setJvco(String jvco) {
		this.jvco = jvco;
	}

	@PropertyUI(displayName = "Mimo Support",order = 12)
	public Boolean getMimoenabled() {
		return mimoenabled;
	}


	public void setMimoenabled(Boolean mimoenabled) {
		this.mimoenabled = mimoenabled;
	}

	@PropertyUI(displayName = "HSDPA Support",order = 13)
	public Boolean getSupportshspda() {
		return supportshspda;
	}


	public void setSupportshspda(Boolean supportshspda) {
		this.supportshspda = supportshspda;
	}

	@PropertyUI(displayName = "HSUPA Support",order = 14)
	public Boolean getHsupaenabled() {
		return hsupaenabled;
	}


	public void setHsupaenabled(Boolean hsupaenabled) {
		this.hsupaenabled = hsupaenabled;
	}

	@PropertyUI(displayName = "64-QAM Support",order = 15)
	public Boolean getQam64enabled() {
		return qam64enabled;
	}


	public void setQam64enabled(Boolean qam64enabled) {
		this.qam64enabled = qam64enabled;
	}

	@Column(name = "oam_ip")
	public String getOamIp() {
		return oamIp;
	}


	public void setOamIp(String oamIp) {
		this.oamIp = oamIp;
	}


	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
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
	
	
	public void setEthVcMapping(VCMapping ethVcMapping) {
		this.ethVcMapping = ethVcMapping;
	}

	public Float getMaxCsultrPut() {
		return maxCsultrPut;
	}

	public void setMaxCsultrPut(Float maxCsultrPut) {
		this.maxCsultrPut = maxCsultrPut;
	}

	public Float getMaxCsdltrPut() {
		return maxCsdltrPut;
	}

	public void setMaxCsdltrPut(Float maxCsdltrPut) {
		this.maxCsdltrPut = maxCsdltrPut;
	}

	public Float getMaxUltrPut() {
		return maxUltrPut;
	}

	public void setMaxUltrPut(Float maxUltrPut) {
		this.maxUltrPut = maxUltrPut;
	}

	public Float getMaxDltrPut() {
		return maxDltrPut;
	}

	public void setMaxDltrPut(Float maxDltrPut) {
		this.maxDltrPut = maxDltrPut;
	}

	public Float getMaxPsultrPut() {
		return maxPsultrPut;
	}

	public void setMaxPsultrPut(Float maxPsultrPut) {
		this.maxPsultrPut = maxPsultrPut;
	}

	public Float getMaxPsdltrPut() {
		return maxPsdltrPut;
	}

	public void setMaxPsdltrPut(Float maxPsdltrPut) {
		this.maxPsdltrPut = maxPsdltrPut;
	}

	public Long getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "ROLE_CONTAINER")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	public Float getControlActualDemandsMbps() {
		return controlActualDemandsMbps;
	}

	public void setControlActualDemandsMbps(Float controlActualDemandsMbps) {
		this.controlActualDemandsMbps = controlActualDemandsMbps;
	}

	public Float getRealTimeActualDemandsMbps() {
		return realTimeActualDemandsMbps;
	}

	public void setRealTimeActualDemandsMbps(Float realTimeActualDemandsMbps) {
		this.realTimeActualDemandsMbps = realTimeActualDemandsMbps;
	}

	public Float getCsIubTrputKbps() {
		return csIubTrputKbps;
	}

	public void setCsIubTrputKbps(Float csIubTrputKbps) {
		this.csIubTrputKbps = csIubTrputKbps;
	}

	public Float getHsdpaIubTrputKbps() {
		return hsdpaIubTrputKbps;
	}

	public void setHsdpaIubTrputKbps(Float hsdpaIubTrputKbps) {
		this.hsdpaIubTrputKbps = hsdpaIubTrputKbps;
	}

	public Float getPriorityActualDemandsMbps() {
		return priorityActualDemandsMbps;
	}

	public void setPriorityActualDemandsMbps(Float priorityActualDemandsMbps) {
		this.priorityActualDemandsMbps = priorityActualDemandsMbps;
	}

	public Float getInteractiveActualDemandsMbps() {
		return interactiveActualDemandsMbps;
	}

	public void setInteractiveActualDemandsMbps(Float interactiveActualDemandsMbps) {
		this.interactiveActualDemandsMbps = interactiveActualDemandsMbps;
	}

	public Float getBestEffortActualDemandsMbps() {
		return bestEffortActualDemandsMbps;
	}

	public void setBestEffortActualDemandsMbps(Float bestEffortActualDemandsMbps) {
		this.bestEffortActualDemandsMbps = bestEffortActualDemandsMbps;
	}

	public Integer getAvailableCesPerCellIndl() {
		return availableCesPerCellIndl;
	}

	public void setAvailableCesPerCellIndl(Integer availableCesPerCellIndl) {
		this.availableCesPerCellIndl = availableCesPerCellIndl;
	}

	public Integer getAvailableCesPerCellInul() {
		return availableCesPerCellInul;
	}

	public void setAvailableCesPerCellInul(Integer availableCesPerCellInul) {
		this.availableCesPerCellInul = availableCesPerCellInul;
	}

	public Float getMaxTrPowerPerCell() {
		return maxTrPowerPerCell;
	}

	public void setMaxTrPowerPerCell(Float maxTrPowerPerCell) {
		this.maxTrPowerPerCell = maxTrPowerPerCell;
	}
	
	@Column(name = "MAXRTWPPERCELL")
	public Float getMaxRtwpPerCell() {
		return maxRtwpPerCell;
	}

	public void setMaxRtwpPerCell(Float maxRtwpPerCell) {
		this.maxRtwpPerCell = maxRtwpPerCell;
	}

	public Float getMaxTrPower() {
		return maxTrPower;
	}

	public void setMaxTrPower(Float maxTrPower) {
		this.maxTrPower = maxTrPower;
	}

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	public Float getTotalIubTrPut100() {
		return totalIubTrPut100;
	}

	public void setTotalIubTrPut100(Float totalIubTrPut100) {
		this.totalIubTrPut100 = totalIubTrPut100;
	}

	public Float getTotalIubTrPut95() {
		return totalIubTrPut95;
	}

	public void setTotalIubTrPut95(Float totalIubTrPut95) {
		this.totalIubTrPut95 = totalIubTrPut95;
	}

	public Float getTotalIubTrPut98() {
		return totalIubTrPut98;
	}

	public void setTotalIubTrPut98(Float totalIubTrPut98) {
		this.totalIubTrPut98 = totalIubTrPut98;
	}

	public Float getTotalIubTrPutAvg() {
		return totalIubTrPutAvg;
	}

	public void setTotalIubTrPutAvg(Float totalIubTrPutAvg) {
		this.totalIubTrPutAvg = totalIubTrPutAvg;
	}

	public Float getTotalIubTrPutMin() {
		return totalIubTrPutMin;
	}

	public void setTotalIubTrPutMin(Float totalIubTrPutMin) {
		this.totalIubTrPutMin = totalIubTrPutMin;
	}

	public Float getTotalIubTrPutStd() {
		return totalIubTrPutStd;
	}

	public void setTotalIubTrPutStd(Float totalIubTrPutStd) {
		this.totalIubTrPutStd = totalIubTrPutStd;
	}

	public Float getTrafficKbpsAverage() {
		return trafficKbpsAverage;
	}

	public void setTrafficKbpsAverage(Float trafficKbpsAverage) {
		this.trafficKbpsAverage = trafficKbpsAverage;
	}

	@Column(name = "CSIUBTRPUT100")
	public Float getCsIubTrPut100() {
		return csIubTrPut100;
	}

	public void setCsIubTrPut100(Float csIubTrPut100) {
		this.csIubTrPut100 = csIubTrPut100;
	}

	@Column(name = "CSIUBTRPUT95")
	public Float getCsIubTrPut95() {
		return csIubTrPut95;
	}

	public void setCsIubTrPut95(Float csIubTrPut95) {
		this.csIubTrPut95 = csIubTrPut95;
	}

	@Column(name = "CSIUBTRPUT98")
	public Float getCsIubTrPut98() {
		return csIubTrPut98;
	}

	public void setCsIubTrPut98(Float csIubTrPut98) {
		this.csIubTrPut98 = csIubTrPut98;
	}

	@Column(name = "CSIUBTRPUTAVG")
	public Float getCsIubTrPutAvg() {
		return csIubTrPutAvg;
	}

	public void setCsIubTrPutAvg(Float csIubTrPutAvg) {
		this.csIubTrPutAvg = csIubTrPutAvg;
	}

	@Column(name = "CSIUBTRPUTMIN")
	public Float getCsIubTrPutMin() {
		return csIubTrPutMin;
	}

	public void setCsIubTrPutMin(Float csIubTrPutMin) {
		this.csIubTrPutMin = csIubTrPutMin;
	}

	@Column(name = "CSIUBTRPUTSTD")
	public Float getCsIubTrPutStd() {
		return csIubTrPutStd;
	}

	public void setCsIubTrPutStd(Float csIubTrPutStd) {
		this.csIubTrPutStd = csIubTrPutStd;
	}
    @Column(name = "HSDPAIUBTRPUT100")
	public Float getHsdPaIubTrPut100() {
		return hsdPaIubTrPut100;
	}

	public void setHsdPaIubTrPut100(Float hsdPaIubTrPut100) {
		this.hsdPaIubTrPut100 = hsdPaIubTrPut100;
	}

	@Column(name = "HSDPAIUBTRPUT95")
	public Float getHsdPaIubTrPut95() {
		return hsdPaIubTrPut95;
	}

	public void setHsdPaIubTrPut95(Float hsdPaIubTrPut95) {
		this.hsdPaIubTrPut95 = hsdPaIubTrPut95;
	}
	@Column(name = "HSDPAIUBTRPUT98")
	public Float getHsdPaIubTrPut98() {
		return hsdPaIubTrPut98;
	}

	public void setHsdPaIubTrPut98(Float hsdPaIubTrPut98) {
		this.hsdPaIubTrPut98 = hsdPaIubTrPut98;
	}

	@Column(name = "IUBOVERHEADFACTOR")
	public Float getiUbOverHeadFactor() {
		return iUbOverHeadFactor;
	}

	public void setiUbOverHeadFactor(Float iUbOverHeadFactor) {
		this.iUbOverHeadFactor = iUbOverHeadFactor;
	}

	@Column(name = "LOADFACTOR4DIMENSIONING")
	public Float getLoadFactor4Dimensioning() {
		return loadFactor4Dimensioning;
	}

	public void setLoadFactor4Dimensioning(Float loadFactor4Dimensioning) {
		this.loadFactor4Dimensioning = loadFactor4Dimensioning;
	}

	@Column(name = "LOADFACTOR4OVERLOADEDALARMS")
	public Float getLoadFactor4OverloadedAlarms() {
		return loadFactor4OverloadedAlarms;
	}

	public void setLoadFactor4OverloadedAlarms(Float loadFactor4OverloadedAlarms) {
		this.loadFactor4OverloadedAlarms = loadFactor4OverloadedAlarms;
	}

	@Column(name = "MAXHSDPATRPUT100")
	public Float getMaxHsdPatrPut100() {
		return maxHsdPatrPut100;
	}

	public void setMaxHsdPatrPut100(Float maxHsdPatrPut100) {
		this.maxHsdPatrPut100 = maxHsdPatrPut100;
	}

	@Column(name = "MAXHSDPATRPUT95")
	public Float getMaxHsdPatrPut95() {
		return maxHsdPatrPut95;
	}

	public void setMaxHsdPatrPut95(Float maxHsdPatrPut95) {
		this.maxHsdPatrPut95 = maxHsdPatrPut95;
	}

	@Column(name = "MAXHSDPATRPUT98")
	public Float getMaxHsdPatrPut98() {
		return maxHsdPatrPut98;
	}

	public void setMaxHsdPatrPut98(Float maxHsdPatrPut98) {
		this.maxHsdPatrPut98 = maxHsdPatrPut98;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "RNCID")
	@Override
	public String getParentNodeId() {
		return parentNodeId;
	}
 
	@Column(name="NODEBTYPEID")
	@Override
	public String getTypeId() {
 		return typeId;
	}

	public Integer getMaxNbPsUsersSupp() {
		return maxNbPsUsersSupp;
	}

	public void setMaxNbPsUsersSupp(Integer maxNbPsUsersSupp) {
		this.maxNbPsUsersSupp = maxNbPsUsersSupp;
	}

	public Integer getMaxNbCsUsersSupp() {
		return maxNbCsUsersSupp;
	}

	public void setMaxNbCsUsersSupp(Integer maxNbCsUsersSupp) {
		this.maxNbCsUsersSupp = maxNbCsUsersSupp;
	}

	public Integer getMaxAvailableChannelDownlink() {
		return maxAvailableChannelDownlink;
	}
	public void setMaxAvailableChannelDownlink(Integer maxAvailableChannelDownlink) {
		this.maxAvailableChannelDownlink = maxAvailableChannelDownlink;
	}


	public Integer getMaxAvailableChannelUplink() {
		return maxAvailableChannelUplink;
	}


	public void setMaxAvailableChannelUplink(Integer maxAvailableChannelUplink) {
		this.maxAvailableChannelUplink = maxAvailableChannelUplink;
	}


	public String getOldRnc() {
		return oldRnc;
	}


	public void setOldRnc(String oldRnc) {
		this.oldRnc = oldRnc;
	}
	@Transient
	 @Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.NodeB;
	}	
	
	@Transient
	public Set<InvRadioAntenna> getRadioAntennas() {
		return radioAntennas;
	}
	public void setRadioAntennas(Set<InvRadioAntenna> radioAntennas) {
		this.radioAntennas = radioAntennas;
	}
	
	@Transient
	public InvRnc getParentNodeRnc() {
		InvRnc parentNode = new InvRnc();
		parentNode.setId(getParentNodeId());
		parentNode.setObjectId(getParentNodeObjectId());
		return parentNode;
	}

	public void setParentNodeRnc(InvRnc invNode) {
		if(invNode!=null) {
			setParentNodeId(invNode.getId());
			setParentNodeObjectId(invNode.getObjectId());
		}

	}
	@Override
	@Column(name= "type_model")
	public String getTypeModel() {
		return super.getTypeModel();
	}
	
	@Override
	@Column(name= "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	@Column(name = "AVAILABLECESPERCELLINDL")
	public Integer getAvailableCesPerCellinDownLink() {
		return availableCesPerCellinDownLink;
	}


	public void setAvailableCesPerCellinDownLink(Integer availableCesPerCellinDownLink) {
		this.availableCesPerCellinDownLink = availableCesPerCellinDownLink;
	}

	@Column(name = "AVAILABLECESPERCELLINUL")
	public Integer getAvailableCesPerCellinUpLink() {
		return availableCesPerCellinUpLink;
	}


	public void setAvailableCesPerCellinUpLink(Integer availableCesPerCellinUpLink) {
		this.availableCesPerCellinUpLink = availableCesPerCellinUpLink;
	}

	@Column(name = "MAXTRPOWERPERCELL")
	public Float getMaxTransmitPowerPerCell() {
		return maxTransmitPowerPerCell;
	}


	public void setMaxTransmitPowerPerCell(Float maxTransmitPowerPerCell) {
		this.maxTransmitPowerPerCell = maxTransmitPowerPerCell;
	}

	@Column(name = "MAXTRPOWER")
	public Float getMaxTransmitPower() {
		return maxTransmitPower;
	}


	public void setMaxTransmitPower(Float maxTransmitPower) {
		this.maxTransmitPower = maxTransmitPower;
	}
	
	
}
