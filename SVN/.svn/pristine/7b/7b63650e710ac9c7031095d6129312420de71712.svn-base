package com.nettom.ace.ucmdb.domain.model.network.fiveg;

import java.time.LocalDateTime;
import java.util.HashMap;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.DiscriminatorOptions;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.dimension.DimQosNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;
import com.nettom.ace.ucmdb.domain.model.network.BtsOrNodeB;
import com.nettom.ace.ucmdb.domain.model.network.NodeCapacityProvider;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.transientinfo.TransientGNodeB;

@Entity
@Table(name = "GNODEB")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "GNodeB")
public class GNodeB extends BtsOrNodeB<GNodeB> implements DimQosNode, NodeCapacityProvider {

	private static final long serialVersionUID = 1L;

	private Long vlanId;
	private Long af11BwPriority;
	private Long af12BwPriority;
	private Long beBwPriority;
	private VCMapping ethVCMapping;
	private String ipAddress;
	private Boolean tddSupported;
	private Boolean uplink64QAMSupported;
	private Boolean icicSupported;

	// Dimensioning
	private Long maxNbOfCells;
	private Long maxNbOutgoingsPorts;
	private Long maxNbOfUsersSupp;
	private Float uplinkPeakThroughput;
	private Float downlinkPeakThroughput;

	private Float maxPowerInDownlink;
	private String elementNodeId;
	
	private final TransientGNodeB transientGNodeB = new TransientGNodeB();

	public GNodeB() {
		setNeType(PossibleNodeType.gNodeB);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	public GNodeB(String id) {
		this();
		this.id = id;
	}

	public GNodeB(String id, String versionId, String nodeType, String site, String name, String objectId) {
		this(id);
		this.versionId = versionId;
		this.instanceType = nodeType;
		this.site = site;
		this.name = name;
		this.objectId = objectId;
	}

	@Transient
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	// Property accessors
	@Id
	@Column(name = "GNodeBID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OperatorID")
	@XmlIDREF
	public String getOperator() {
		return this.operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "GNodeBTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String nodeBType) {
		this.instanceType = nodeBType;
	}

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "TransmissionArchitectureMode")
	public TransmissionArchitecture getTransmissionArchitectureMode() {
		return transmissionArchitectureMode;
	}

	public void setTransmissionArchitectureMode(TransmissionArchitecture transmissionArchitectureMode) {
		this.transmissionArchitectureMode = transmissionArchitectureMode;
	}

	@Column(name = "VLANID")
	public Long getVlanId() {
		return vlanId;
	}

	public void setVlanId(Long vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "PriorityRequirementsRate")
	public Long getAf11BwPriority() {
		return af11BwPriority;
	}

	public void setAf11BwPriority(Long af11BwPriority) {
		this.af11BwPriority = af11BwPriority;
	}

	@Column(name = "InteractiveRequirementsRate")
	public Long getAf12BwPriority() {
		return af12BwPriority;
	}

	public void setAf12BwPriority(Long af12BwPriority) {
		this.af12BwPriority = af12BwPriority;
	}

	@Column(name = "BeRequirementsRate")
	public Long getBeBwPriority() {
		return beBwPriority;
	}

	public void setBeBwPriority(Long beBwPriority) {
		this.beBwPriority = beBwPriority;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.GNODEB;
	}

	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.gNodeB;
	}

	@Column(name = "TddSupported")
	public Boolean getTddSupported() {
		if (tddSupported != null)
			return tddSupported;
		else
			return false;
	}

	public void setTddSupported(Boolean tddSupported) {
		this.tddSupported = tddSupported;
	}

	@Column(name = "Uplink64QAMSupported")
	public Boolean getUplink64QAMSupported() {
		return uplink64QAMSupported;
	}

	public void setUplink64QAMSupported(Boolean uplink64QAMSupported) {
		this.uplink64QAMSupported = uplink64QAMSupported;
	}

	@Column(name = "IcicSupported")
	public Boolean getIcicSupported() {
		return icicSupported;

	}

	public void setIcicSupported(Boolean icicSupported) {
		this.icicSupported = icicSupported;
	}

	@Column(name = "DownlinkPeakThroughput")
	public Float getDownlinkPeakThroughput() {
		Float val = null;

		if (downlinkPeakThroughput != null)
			val = downlinkPeakThroughput;
		return val;
	}

	public void setDownlinkPeakThroughput(Float downlinkPeakThroughput) {
		this.downlinkPeakThroughput = downlinkPeakThroughput;
	}

	@Column(name = "UplinkPeakThroughput")
	public Float getUplinkPeakThroughput() {
		Float val = null;
		if (uplinkPeakThroughput != null)
			val = uplinkPeakThroughput;
		return val;
	}

	public void setUplinkPeakThroughput(Float uplinkPeakThroughput) {
		this.uplinkPeakThroughput = uplinkPeakThroughput;
	}

	@Column(name = "MaxNbUsersSupported")
	public Long getMaxNbOfUsersSupp() {
		return maxNbOfUsersSupp;
	}

	public void setMaxNbOfUsersSupp(Long maxnbofusersSupp) {
		this.maxNbOfUsersSupp = maxnbofusersSupp;
	}

	@Column(name = "MaxNbOutgoingsPorts")
	public Long getMaxNbOutgoingsPorts() {
		return maxNbOutgoingsPorts;
	}

	public void setMaxNbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		this.maxNbOutgoingsPorts = maxnbOutgoingsPorts;
	}

	@Column(name = "MaxNbCells")
	public Long getMaxNbOfCells() {
		return maxNbOfCells;
	}

	public void setMaxNbOfCells(Long maxnbofcells) {
		this.maxNbOfCells = maxnbofcells;
	}

	@Column(name = "maxPowerinDownlink")
	public Float getMaxPowerInDownlink() {
		return maxPowerInDownlink;
	}

	public void setMaxPowerInDownlink(Float maxPowerinDownlink) {
		this.maxPowerInDownlink = maxPowerinDownlink;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public GNodeB getNptView() {
		return this;
	}

	// ************************ Functions from bean

	@Transient
	public long getGNodeBVLANId() {
		if (getVlanId() != null)
			return getVlanId();
		return 0;
	}

	public void setEVlanId(Long vlanId) {
		setVlanId(vlanId);
	}

	public void setMaxnbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		setMaxNbOutgoingsPorts(maxnbOutgoingsPorts);
	}

	public void setMaxnbofusersSupp(Long maxnbofusersSupp) {
		setMaxNbOfUsersSupp(maxnbofusersSupp);
	}

	@Transient
	public String getOamIp() {
		return "";
	}

	@Override
	@Transient
	public Float getErlangMaxCapacity() {
		return null;
	}

	@Override
	@Transient
	public Float getThPtULMaxCapacity() {
		return getUplinkPeakThroughput();
	}

	@Override
	@Transient
	public Float getThPtDLMaxCapacity() {
		return getDownlinkPeakThroughput();
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}
	public void setMaxnbofcells(Long maxnbofcells) {
		setMaxNbOfCells(maxnbofcells);
	}
	
	@Transient
	@XmlTransient
	public HashMap<String, MME> getMmeList() {
		return transientGNodeB.getMmeList();
	}

	public void setMmeList(HashMap<String, MME> mmeList) {
		transientGNodeB.setMmeList(mmeList);
	}

	@Transient
	@XmlTransient
	public HashMap<String, SGW> getSgwList() {
		return transientGNodeB.getSgwList();
	}

	public void setSgwList(HashMap<String, SGW> sgwList) {
		transientGNodeB.setSgwList(sgwList);
	}

}
