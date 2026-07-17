package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "UCMDB_CIRCUIT_TRAFFIC_VW")
public class InvCircuitTraffic extends InvNode {

	private static final long serialVersionUID = -3363417783917317211L;
	private String name;
	private String sourceNameName;
	private String destinationNodeName;
	private String inInterfaceName;
	private String outInterfaceName;
	private String inTribDetail;
	private String outTribDetail;
	private String circuitTypeName;
	private String vlan;
	private String versionId;
	private String objectId;
	private String description;
	private String requester;
	private TransmissionMode transmissionMode;
	private Float capacity;
	private String additionalInfo;
	private String protectedId;
	private String circuitTypeId;
	
	@Id
	@Column(name = "TRAFFICSOURCEID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@PropertyUI(displayName = "Circuit Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Start NE", order = 1)
	@Column(name = "SOURCE_NODE_NAME")
	public String getSourceNameName() {
		return sourceNameName;
	}

	public void setSourceNameName(String sourceNameName) {
		this.sourceNameName = sourceNameName;
	}

	@PropertyUI(displayName = "End NE", order = 2)
	@Column(name = "DESTINATION_NODE_NAME")
	public String getDestinationNodeName() {
		return destinationNodeName;
	}

	public void setDestinationNodeName(String destinationNodeName) {
		this.destinationNodeName = destinationNodeName;
	}

	@PropertyUI(displayName = "In Port", order = 3)
	@Column(name = "ININTERFACE_NAME")
	public String getInInterfaceName() {
		return inInterfaceName;
	}

	public void setInInterfaceName(String inInterfaceName) {
		this.inInterfaceName = inInterfaceName;
	}

	@PropertyUI(displayName = "Out Port", order = 4)
	@Column(name = "OUTINTERFACE_NAME")
	public String getOutInterfaceName() {
		return outInterfaceName;
	}

	public void setOutInterfaceName(String outInterfaceName) {
		this.outInterfaceName = outInterfaceName;
	}

	@PropertyUI(displayName = "In Trib", order = 5)
	@Column(name = "INTRIBDETAIL")
	public String getInTribDetail() {
		return inTribDetail;
	}

	public void setInTribDetail(String inTribDetail) {
		this.inTribDetail = inTribDetail;
	}

	@PropertyUI(displayName = "Out Trib", order = 6)
	@Column(name = "OUTTRIBDETAIL")
	public String getOutTribDetail() {
		return outTribDetail;
	}

	public void setOutTribDetail(String outTribDetail) {
		this.outTribDetail = outTribDetail;
	}

	@PropertyUI(displayName = "Circuit Type", order = 7)
	@Column(name = "CIRCUITTYPE_NAME")
	public String getCircuitTypeName() {
		return circuitTypeName;
	}

	public void setCircuitTypeName(String circuitTypeName) {
		this.circuitTypeName = circuitTypeName;
	}

	@PropertyUI(displayName = "Vlan", order = 8)
	@Column(name = "VLAN")
	public String getVlan() {
		return vlan;
	}

	public void setVlan(String vlan) {
		this.vlan = vlan;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "OBJECTID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	@Column(name = "TRAFFICTYPE")
	public TransmissionMode getTransmissionMode() {
		return transmissionMode;
	}

	@Column(name = "REQUESTER")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public void setTransmissionMode(TransmissionMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}

	@Column(name = "CAPACITY")
	public Float getCapacity() {
		return capacity;
	}

	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}

	@Column(name = "ADDITIONALINFO")
	public String getAdditionalInfo() {
		return additionalInfo;
	}

	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}

	@Column(name = "PROTECTEDID")
	public String getProtectedId() {
		return protectedId;
	}

	public void setProtectedId(String protectedId) {
		this.protectedId = protectedId;
	}

	@Transient
	public CircuitType getCircuitType() {
		CircuitType type=new CircuitType();
		type.setName(getCircuitTypeName());
		type.setId(getCircuitTypeId());
		return type;
	}
	
	public void setCircuitType(CircuitType circuitType) {
		if(circuitType != null) {
			setCircuitTypeName(circuitType.getName());
			setCircuitTypeId(circuitType.getId());
		}
		
	}

	@Column(name = "CIRCUITTYPE_ID")
	public String getCircuitTypeId() {
		return circuitTypeId;
	}

	public void setCircuitTypeId(String circuitTypeId) {
		this.circuitTypeId = circuitTypeId;
	}
	
	
}
