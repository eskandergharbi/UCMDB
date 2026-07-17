package com.nettom.ace.ucmdb.domain.model.network;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;



@Entity
@Table(name = "PROVISIONNEDCIRCUIT")
public class ProvisionnedCircuit extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String versionId;
	private String sourceId;
	private String destinationId;
	private String name;
	private String type;
	private String description;
	private Float provisionedCapacity;
	private Float remainingCapacity;
	private TransmissionMode transmissionMode;
	
	private String inInterface;// in interface format rack/subrack/s/b/p
	private String outInterface;// out interface format rack/subrack/s/b/p
	
	private String inVc4;
	private String outVc4;
	private String inVc12;
	private String outVc12;
	
	private String vendor;
	private String circuitTrafficId;
//	private AbstractCircuitType circuitType;
	private Date circuitDate;
	private String requester;
	private String vlan;
	private Float capacity;
	
//	private List<ProvisionnedHop> provisionnedHops = new LinkedList<ProvisionnedHop>();
	
	// Constructors
	/** default constructor */
	public ProvisionnedCircuit() {
	}
	
	/** minimal constructor */
	public ProvisionnedCircuit(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "ProvisionnedCircuitId", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "SourceId")
	public String getSourceId() {
		return sourceId;
	}
	
	public void setSourceId(String sourceId) {
		this.sourceId = sourceId;
	}
	
	@Column(name = "DestinationId")
	public String getDestinationId() {
		return destinationId;
	}
	
	public void setDestinationId(String destinationId) {
		this.destinationId = destinationId;
	}
	
	@Column(name = "Name", length = 200)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "Type")
	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	
	@Column(name = "Description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "ProvisionedCapacity")
	public Float getProvisionedCapacity() {
		return provisionedCapacity;
	}
	
	public void setProvisionedCapacity(Float provisionedCapacity) {
		this.provisionedCapacity = provisionedCapacity;
	}
	
	@Column(name = "RemainingCapacity")
	public Float getRemainingCapacity() {
		return remainingCapacity;
	}
	
	public void setRemainingCapacity(Float remainingCapacity) {
		this.remainingCapacity = remainingCapacity;
	}
	
	@Column(name = "TransmissionMode")
	public TransmissionMode getTransmissionMode() {
		return transmissionMode;
	}
	
	public void setTransmissionMode(TransmissionMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}
	
//	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
//	@JoinColumn(name = "ProvisionnedCircuitId", nullable = false, insertable = true, updatable = true)
//	public List<ProvisionnedHop> getProvisionnedHops() {
//		return provisionnedHops;
//	}
	
//	public void setProvisionnedHops(List<ProvisionnedHop> provisionedHops) {
//		this.provisionnedHops = provisionedHops;
//	}
	
	@Column(name = "InVc4")
	public String getInVc4() {
		return inVc4;
	}
	
	public void setInVc4(String inVc4) {
		this.inVc4 = inVc4;
	}
	
	@Column(name = "OutVc4")
	public String getOutVc4() {
		return outVc4;
	}
	
	public void setOutVc4(String outVc4) {
		this.outVc4 = outVc4;
	}
	
	@Column(name = "InVc12")
	public String getInVc12() {
		return inVc12;
	}
	
	public void setInVc12(String inVc12) {
		this.inVc12 = inVc12;
	}
	
	@Column(name = "OutVc12")
	public String getOutVc12() {
		return outVc12;
	}
	
	public void setOutVc12(String outVc12) {
		this.outVc12 = outVc12;
	}
	
	@Column(name = "Vendor")
	public String getVendor() {
		return vendor;
	}
	
	public void setVendor(String vendor) {
		this.vendor = vendor;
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
	
	@Override
	public String toString() {
		return getName();
	}
	
	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
//	public boolean equals(Object obj) {
//		
//		if(obj instanceof ProvisionnedCircuit)
//		{
//			ProvisionnedCircuit pc = (ProvisionnedCircuit) obj;
//			
//			if(pc.getProvisionnedHops() != null && getProvisionnedHops() != null)
//			{
//				if(pc.getProvisionnedHops().size() == getProvisionnedHops().size())
//					return pc.getProvisionnedHops().containsAll(getProvisionnedHops());
//			}
//		}
//		return false;
//	}
	
	@Column(name = "circuitTrafficId")
	public String getCircuitTrafficId() {
		return circuitTrafficId;
	}
	
	public void setCircuitTrafficId(String circuitTrafficId) {
		this.circuitTrafficId = circuitTrafficId;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CircuitType", nullable = true, insertable = true, updatable = true)
//	public AbstractCircuitType getCircuitType() {
//		return circuitType;
//	}
//	
//	public void setCircuitType(AbstractCircuitType circuitType) {
//		this.circuitType = circuitType;
//	}
	
	@Column(name = "circuitDate")
	public Date getCircuitDate() {
		return circuitDate;
	}
	
	public void setCircuitDate(Date circuitDate) {
		this.circuitDate = circuitDate;
	}
	
	@Column(name = "requester")
	public String getRequester() {
		return requester;
	}
	
	public void setRequester(String requester) {
		this.requester = requester;
	}
	
	@Column(name = "vlan")
	public String getVlan() {
		return vlan;
	}
	
	public void setVlan(String vlan) {
		this.vlan = vlan;
	}
	
	@Column(name = "capacity")
	public Float getCapacity() {
		return capacity;
	}
	
	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}
	
}
