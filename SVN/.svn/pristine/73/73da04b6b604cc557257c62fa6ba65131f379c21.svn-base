package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;

@Entity
public class CircuitTraffic extends Circuit {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

//	private AbstractCircuitType circuitType;

	private String inInterface;// in interface format rack/subrack/s/b/p
	private String outInterface;// out interface format rack/subrack/s/b/p
	private String description;
	private String inTribDetail;
	private String outTribDetail;
	private String addintionalInfo;

	private String assignedElementId;// BTS, NodeB or Misc ID
	private PossibleNodeType assignedElementType;// BTS, NodeB or Misc

	private LocalDateTime circuitDate;
	private String requester;

	private Boolean isMain;

	private String terminationSiteParam;
	private String collectionSiteParam;
	private String mplsVpnId;

	private Boolean locked;

	private Boolean isTdm = false;

	/** default constructor */
	public CircuitTraffic() {
		super();
		setNeType(PossibleNodeType.CircuitTraffic);
		setOnSiteNumber(0);
		setSelectedOnGis(false);

	}

	/** minimal constructor */
	public CircuitTraffic(String id) {
		this();
		this.id = id;
	}

	public CircuitTraffic(String _version, String id, String site, String parent) {
		this(id);
		setVersionId(_version);
		setSite(site);
		setParentTelecomComponent(parent);
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.Circuit_Traffic;
	}

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CircuitType", nullable = true, insertable = true, updatable = true)
//	@XmlElement(type=CustomCircuitType.class)
//	public AbstractCircuitType getCircuitType() {
//		return circuitType;
//	}
//	
//	public void setCircuitType(AbstractCircuitType circuitType) {
//		this.circuitType = circuitType;
//	}

	@Column(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "inInterface")
	public String getInInterface() {
		return inInterface;
	}

	public void setInInterface(String inInterface) {
		this.inInterface = inInterface;
	}

	@Column(name = "outInterface")
	public String getOutInterface() {
		return outInterface;
	}

	public void setOutInterface(String outInterface) {
		this.outInterface = outInterface;
	}

	@Column(name = "intribdetail")
	public String getInTribDetail() {
		return inTribDetail;
	}

	public void setInTribDetail(String inTribDetail) {
		this.inTribDetail = inTribDetail;
	}

	@Column(name = "outtribdetail")
	public String getOutTribDetail() {
		return outTribDetail;
	}

	public void setOutTribDetail(String outTribDetail) {
		this.outTribDetail = outTribDetail;
	}

	@Column(name = "addintionalInfo")
	public String getAddintionalInfo() {
		return addintionalInfo;
	}

	public void setAddintionalInfo(String addintionalInfo) {
		this.addintionalInfo = addintionalInfo;
	}

	@Transient
	public TrafficType getTrafficType() {

		if (transmissionMode != null) {
			switch (transmissionMode) {
			case E1:
				return TrafficType.E1;
			case E2:
				return TrafficType.E1;
			case E3:
				return TrafficType.ETH;
			case E4:
				return TrafficType.ETH;
			case STM1:
				return TrafficType.ETH;
			case STM4:
				return TrafficType.ETH;
			case STM16:
				return TrafficType.ETH;
			case STM64:
				return TrafficType.ETH;
			case STM256:
				return TrafficType.ETH;
			case ETHERNET:
				return TrafficType.ETH;

			default:
				return TrafficType.E1;
			}
		}

		return TrafficType.E1;
	}

	@Column(name = "assignedElementId")
	public String getAssignedElementId() {
		return assignedElementId;
	}

	public void setAssignedElementId(String assignedElementId) {
		this.assignedElementId = assignedElementId;
	}

	@Column(name = "assignedElementType")
	public PossibleNodeType getAssignedElementType() {
		return assignedElementType;
	}

	public void setAssignedElementType(PossibleNodeType assignedElementType) {
		this.assignedElementType = assignedElementType;
	}

	@Column(name = "CircuitDate")
	public LocalDateTime getCircuitDate() {
		return circuitDate;
	}

	public void setCircuitDate(LocalDateTime circuitDate) {
		this.circuitDate = circuitDate;
	}

	@Column(name = "Requester")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	@Column(name = "IsMain")
	public Boolean getIsMain() {
		return isMain;
	}

	public void setIsMain(Boolean isMain) {
		this.isMain = isMain;
	}

 	@Column(name = "terminationSiteParam")
	public String getTerminationSiteParam() {
		return terminationSiteParam;
	}

	public void setTerminationSiteParam(String terminationSiteParam) {
		this.terminationSiteParam = terminationSiteParam;
	}

	@Column(name = "collectionSiteParam")
	public String getCollectionSiteParam() {
		return collectionSiteParam;
	}

	public void setCollectionSiteParam(String collectionSiteParam) {
		this.collectionSiteParam = collectionSiteParam;
	}

	@Transient
	public VCMapping getEthVCMapping() {
		if (getTransmissionMode() != null)
			switch (getTransmissionMode()) {
			case E1:
				return VCMapping.VC12;
			case E3:
				return VCMapping.VC3;
			case STM1:
				return VCMapping.VC4;

			default:
				return VCMapping.VC12;
			}
		return VCMapping.VC12;
	}

	@Transient
	public Boolean isLocked() {
		return locked;
	}

	public void setLocked(Boolean locked) {
		this.locked = locked;
	}

	@Column(name = "MplsVpnId")
	public String getMplsVpnId() {
		return mplsVpnId;
	}

	public void setMplsVpnId(String mplsVpnId) {
		this.mplsVpnId = mplsVpnId;
	}

	@Column(name = "isTdm")
	public Boolean isTdm() {
		return isTdm != null ? isTdm : false;
	}

	public void setTdm(Boolean isTdm) {
		this.isTdm = isTdm;
	}

	@Transient
	public long getTypeID() {
		return 0;
	}

	@Transient
	public long getNbPcmLinkUpstreamReq() {
		return (long) getCapacity();
	}

	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Transient
	public String getCapacityStr() {
		if (getTrafficType() != null) {
			if (getTrafficType() == UserTypes.TrafficType.ETH) {
				return getCapacity() + " (Mbps)";
			}
		}
		return getCapacity() + " (TS)";
	}

	@Transient
	public Float getCapacityInMbps() {

		float circuitCapacity = 0f;

		if (getTrafficType() == TrafficType.E1)
			circuitCapacity = getCapacity() * 2;
		else
			circuitCapacity = getCapacity();

		return circuitCapacity;
	}

	public static CircuitTraffic buildCircuitTraffic(String id, String objectId, String name, String nodeId,
			String destination, float capacity, TransmissionMode transmissionMode, String inInterface,
			String outInterface, String description, String inTrib, String outTrib, String versionId) {

		CircuitTraffic circuitTraffic = new CircuitTraffic(id);
		circuitTraffic.setName(name);
		circuitTraffic.setObjectId(objectId);
		circuitTraffic.setNodeId(nodeId);
		circuitTraffic.setDestination(destination);
		circuitTraffic.setCapacity(capacity);
		circuitTraffic.setTransmissionMode(transmissionMode);
		circuitTraffic.setInInterface(inInterface);
		circuitTraffic.setOutInterface(outInterface);
		circuitTraffic.setDescription(description);
		circuitTraffic.setInTribDetail(inTrib);
		circuitTraffic.setOutTribDetail(outTrib);
		circuitTraffic.setVersionId(versionId);
		return circuitTraffic;
	}

}
