package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "LOGICALHOP")
public class LogicalHop extends Followed implements Comparable<LogicalHop>{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String logicalCircuitId;
	private String identifier;
	private int sequence;
	private String tribDetails;
	private String node1Id;
	private String node2Id;
	private PossibleNodeType node1Type;
	private PossibleNodeType node2Type;
	private String interface1Id; //npt Id
	private String interface2Id; //npt Id
	private InterfaceTypeForCircuit interface1Type;
	private InterfaceTypeForCircuit interface2Type;
	private String versionId;
		
	@Id
	@Column(name = "logicalHopId", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "logicalCircuitId")
	public String getLogicalCircuitId() {
	    return logicalCircuitId;
    }

	public void setLogicalCircuitId(String logicalCircuitId) {
	    this.logicalCircuitId = logicalCircuitId;
    }

	@Column(name = "identifier")
	public String getIdentifier() {
		return identifier;
	}
	
	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}
	
	@Column(name="sequence")
	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

	@Column(name = "tribDetails")
	public String getTribDetails() {
		return tribDetails;
	}

	public void setTribDetails(String tribDetails) {
		this.tribDetails = tribDetails;
	}

	@Column(name = "node1Id")
	public String getNode1Id() {
		return node1Id;
	}
	
	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}
	
	@Column(name = "node2Id")
	public String getNode2Id() {
		return node2Id;
	}
	
	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}
	
	@Column(name="node1Type")
	public PossibleNodeType getNode1Type() {
		return node1Type;
	}

	public void setNode1Type(PossibleNodeType node1Type) {
		this.node1Type = node1Type;
	}

	@Column(name="node2Type")
	public PossibleNodeType getNode2Type() {
		return node2Type;
	}

	public void setNode2Type(PossibleNodeType node2Type) {
		this.node2Type = node2Type;
	}

	@Column(name = "interface1Id")
	public String getInterface1Id() {
		return interface1Id;
	}

	public void setInterface1Id(String interface1Id) {
		this.interface1Id = interface1Id;
	}

	@Column(name = "interface2Id")
	public String getInterface2Id() {
		return interface2Id;
	}

	public void setInterface2Id(String interface2Id) {
		this.interface2Id = interface2Id;
	}

	@Column(name = "interface1Type")
	public InterfaceTypeForCircuit getInterface1Type() {
		return interface1Type;
	}

	public void setInterface1Type(InterfaceTypeForCircuit interface1Type) {
		this.interface1Type = interface1Type;
	}

	@Column(name = "interface2Type")
	public InterfaceTypeForCircuit getInterface2Type() {
		return interface2Type;
	}

	public void setInterface2Type(InterfaceTypeForCircuit interface2Type) {
		this.interface2Type = interface2Type;
	}
	
	@Column(name = "versionid")
	public String getVersionId() {
	    return versionId;
    }

	public void setVersionId(String versionId) {
	    this.versionId = versionId;
    }
	
	@Override
    public int compareTo(LogicalHop o) {
		double res = this.sequence - o.getSequence();
		if(res > 0)
		{
			return 1;
		}
		else if(res < 0)
		{
			return -1;
		}
		else if(res == 0)
			return 0;
		
		return 0;
    }

	public boolean isEqualTo(LogicalHop logicalHop) {
	    if(logicalHop == null)
	    	return false;
	    if(this.sequence != logicalHop.getSequence())
	    	return false;
	    if(!node1Id.equals(logicalHop.getNode1Id()))
	    	return false;
	    if(!node2Id.equals(logicalHop.getNode2Id()))
	    	return false;
	    if(!node1Type.equals(logicalHop.getNode1Type()))
	    	return false;
	    if(!node2Type.equals(logicalHop.getNode2Type()))
	    	return false;
	    if(!interface1Id.equals(logicalHop.getInterface1Id()))
	    	return false;
	    if(!interface2Id.equals(logicalHop.getInterface2Id()))
	    	return false;
	    if(!interface1Type.equals(logicalHop.getInterface1Type()))
	    	return false;
	    if(!interface2Type.equals(logicalHop.getInterface2Type()))
	    	return false;
	    return true;
    }

	public LogicalHop copy() {
		LogicalHop logicalHop = new LogicalHop();
		logicalHop.setId(id);
		logicalHop.setIdentifier(identifier);
		logicalHop.setLogicalCircuitId(logicalCircuitId);
		logicalHop.setSequence(sequence);
		logicalHop.setTribDetails(tribDetails);
		logicalHop.setNode1Id(node1Id);
		logicalHop.setNode2Id(node2Id);
		logicalHop.setNode1Type(node1Type);
		logicalHop.setNode2Type(node2Type);
		logicalHop.setInterface1Id(interface1Id);
		logicalHop.setInterface2Id(interface2Id);
		logicalHop.setInterface1Type(interface1Type);
		logicalHop.setInterface2Type(interface2Type);
		return logicalHop;
    }

	
}