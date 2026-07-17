package com.nettom.ace.ucmdb.domain.model.network.fourg;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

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
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "ENODEB")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "ENodeB")
public class ENodeB extends BtsOrNodeB<ENodeB> implements DimQosNode, NodeCapacityProvider {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public final static String NODEB = "nodeb";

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
	
	private TreeMap<String, LteCell> lteCellsTreeMap = new TreeMap<String, LteCell>();
	private  HashMap<String, ENodeB> connectedEnodeB = new HashMap<String, ENodeB>();
	private  Map<String, RadioAntenna> connectedAntennas = new HashMap<String, RadioAntenna>();
	private HashMap<String, Set<Float>> fddBandList = new HashMap<String, Set<Float>>();
	private HashMap<String, Set<Float>> tddBandList = new HashMap<String, Set<Float>>();

	// Constructors

	/** default constructor */
	public ENodeB() {
		setNeType(PossibleNodeType.eNodeB);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public ENodeB(String id) {
		this();
		this.id = id;
	}

	public ENodeB(String id, String versionId, String nodeType, String site, String name, String objectId) {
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
	@Column(name = "ENODEBID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NAME", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OPERATORID")
	@XmlIDREF
	public String getOperator() {
		return this.operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "ENODEBTYPEID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String nodeBType) {
		this.instanceType = nodeBType;
	}

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "TRANSMISSIONARCHITECTUREMODE")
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

	@Column(name = "PRIORITYREQUIREMENTSRATE")
	public Long getAf11BwPriority() {
		return af11BwPriority;
	}

	public void setAf11BwPriority(Long af11BwPriority) {
		this.af11BwPriority = af11BwPriority;
	}

	@Column(name = "INTERACTIVEREQUIREMENTSRATE")
	public Long getAf12BwPriority() {
		return af12BwPriority;
	}

	public void setAf12BwPriority(Long af12BwPriority) {
		this.af12BwPriority = af12BwPriority;
	}

	@Column(name = "BEREQUIREMENTSRATE")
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
		return TrafficNode.ENODEB;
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
		return PointElementType.eNodeB;
	}

	@Column(name = "TDDSUPPORTED")
	public Boolean getTddSupported() {
		return tddSupported;
	}

	public void setTddSupported(Boolean tddSupported) {
		this.tddSupported = tddSupported;
	}

	@Column(name = "UPLINK64QAMSUPPORTED")
	public Boolean getUplink64QAMSupported() {
		return uplink64QAMSupported;

	}

	public void setUplink64QAMSupported(Boolean uplink64QAMSupported) {
		this.uplink64QAMSupported = uplink64QAMSupported;
	}

	@Column(name = "ICICSUPPORTED")
	public Boolean getIcicSupported() {
		return icicSupported;
	}

	public void setIcicSupported(Boolean icicSupported) {
		this.icicSupported = icicSupported;
	}

	@Column(name = "DOWNLINKPEAKTHROUGHPUT")
	public Float getDownlinkPeakThroughput() {
		Float val = null;

		if (downlinkPeakThroughput != null)
			val = downlinkPeakThroughput;

		return val;
	}

	public void setDownlinkPeakThroughput(Float downlinkPeakThroughput) {
		this.downlinkPeakThroughput = downlinkPeakThroughput;
	}

	@Column(name = "UPLINKPEAKTHROUGHPUT")
	public Float getUplinkPeakThroughput() {
		Float val = null;
		if (uplinkPeakThroughput != null)
			val = uplinkPeakThroughput;

		return val;
	}

	public void setUplinkPeakThroughput(Float uplinkPeakThroughput) {
		this.uplinkPeakThroughput = uplinkPeakThroughput;
	}

	@Column(name = "MAXNBUSERSSUPPORTED")
	public Long getMaxNbOfUsersSupp() {
		return maxNbOfUsersSupp;
	}

	public void setMaxNbOfUsersSupp(Long maxnbofusersSupp) {
		this.maxNbOfUsersSupp = maxnbofusersSupp;
	}

	@Column(name = "MAXNBOUTGOINGSPORTS")
	public Long getMaxNbOutgoingsPorts() {
		return maxNbOutgoingsPorts;
	}

	public void setMaxNbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		this.maxNbOutgoingsPorts = maxnbOutgoingsPorts;
	}

	@Column(name = "MAXNBCELLS")
	public Long getMaxNbOfCells() {
		return maxNbOfCells;
	}

	public void setMaxNbOfCells(Long maxnbofcells) {
		this.maxNbOfCells = maxnbofcells;
	}

	@Column(name = "MAXPOWERINDOWNLINK")
	public Float getMaxPowerInDownlink() {
		return maxPowerInDownlink;
	}

	public void setMaxPowerInDownlink(Float maxPowerinDownlink) {
		this.maxPowerInDownlink = maxPowerinDownlink;
	}

	@Column(name = "ELEMENTNODEID", length = 100)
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
	public ENodeB getNptView() {
		return this;
	}

	// ************************ Functions from bean

	public ENodeB copyViewPart() {
		ENodeB newInstance = new ENodeB();
		copyNodeProperties(newInstance);
		newInstance.setVersionId(getVersionId());
		newInstance.setId(getId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setEthVCMapping(getEthVCMapping());
		newInstance.setIpAddress(getIpAddress());
		newInstance.setTddSupported(getTddSupported());
		newInstance.setUplink64QAMSupported(uplink64QAMSupported);
		newInstance.setIcicSupported(icicSupported);
		newInstance.setMaxNbOfCells(getMaxnbofcells());
		newInstance.setMaxNbOutgoingsPorts(getMaxnbOutgoingsPorts());
		newInstance.setUplinkPeakThroughput(getUplinkPeakThroughput());
		newInstance.setDownlinkPeakThroughput(getDownlinkPeakThroughput());
		newInstance.setMaxPowerInDownlink(getMaxPowerInDownlink());
		newInstance.setElementNodeId(getElementNodeId());
		newInstance.setTransmissionArchitectureMode(getTransmissionArchitectureMode());
		newInstance.setHasDownStream(getHasDownStream());
		return newInstance;
	}

	public ENodeB copy() {
		ENodeB aNewNodeB = copyViewPart();

		return aNewNodeB;
	}

	@Transient
	@XmlTransient
	public String getENodeBType() {
		return getType();
	}

	public void setENodeBType(String NodeBType) {
		setType(NodeBType);
	}

	@Transient
	public long getENodeBVLANId() {
		if (getVlanId() != null)
			return getVlanId();
		return 0;
	}

	public void setEVlanId(Long vlanId) {
		setVlanId(vlanId);
	}

	@Override
	@Transient
	public String getParentTelecomComponent() {
		return null;
	}

	@Transient
	public HashMap<String, Set<Float>> getExportBandChannel() {
		HashMap<String, Set<Float>> vracs = new HashMap<String, Set<Float>>();

		return vracs;
	}

	@Transient
	@XmlTransient
	public Long getMaxnbofcells() {
		Long val = null;
		if (getMaxNbOfCells() != null)
			val = getMaxNbOfCells();

		return val;
	}

	public void setMaxnbofcells(Long maxnbofcells) {
		setMaxNbOfCells(maxnbofcells);
	}

	@Transient
	@XmlTransient
	public Long getMaxnbOutgoingsPorts() {
		Long val = null;
		if (getMaxNbOutgoingsPorts() != null)
			val = getMaxNbOutgoingsPorts();

		return val;
	}

	public void setMaxnbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		setMaxNbOutgoingsPorts(maxnbOutgoingsPorts);
	}

	@Transient
	@XmlTransient
	public Long getMaxnbofusersSupp() {
		Long val = null;
		if (getMaxNbOfUsersSupp() != null)
			val = getMaxNbOfUsersSupp();

		return val;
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

	@Transient
	public TreeMap<String, LteCell> getLteCellsTreeMap() {
		return lteCellsTreeMap;
	}

	public void setLteCellsTreeMap(TreeMap<String, LteCell> lteCellsTreeMap) {
		this.lteCellsTreeMap = lteCellsTreeMap;
	}

	@Transient
	public HashMap<String, ENodeB> getConnectedEnodeB() {
		return connectedEnodeB;
	}

	public void setConnectedEnodeB(HashMap<String, ENodeB> connectedEnodeB) {
		this.connectedEnodeB = connectedEnodeB;
	}
	@Transient
	public Map<String, RadioAntenna> getConnectedAntennas() {
		return connectedAntennas;
	}

	public void setConnectedAntennas(Map<String, RadioAntenna> connectedAntennas) {
		this.connectedAntennas = connectedAntennas;
	}

	@Transient
	public HashMap<String, Set<Float>> getFddBandList() {
		return fddBandList;
	}

	public void setFddBandList(HashMap<String, Set<Float>> fddBandList) {
		this.fddBandList = fddBandList;
	}

	@Transient
	public HashMap<String, Set<Float>> getTddBandList() {
		return tddBandList;
	}

	public void setTddBandList(HashMap<String, Set<Float>> tddBandList) {
		this.tddBandList = tddBandList;
	}

}
