package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;

public class CircuitCabling implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private TelecomNodeBean<?> sourceNode;
	private TelecomNodeBean<?> destinationNode;
	
	private NodeInterfaceBean sourceInterface;
	private NodeInterfaceBean destinationInterface;
	
	private String circuitTrafficId;
	
	public CircuitCabling() {
	}
	
	public CircuitCabling(TelecomNodeBean<?> sourceNode, TelecomNodeBean<?> destinationNode, NodeInterfaceBean sourceInterface, NodeInterfaceBean destinationInterface, String CircuitTrafficId) {
		
		this.sourceNode = sourceNode;
		this.destinationNode = destinationNode;
		
		this.sourceInterface = sourceInterface;
		this.destinationInterface = destinationInterface;
		this.circuitTrafficId = CircuitTrafficId;
	}
	
	public TelecomNodeBean<?> getSourceNode() {
		return sourceNode;
	}
	
	public void setSourceNode(TelecomNodeBean<?> sourceNode) {
		this.sourceNode = sourceNode;
	}
	
	public TelecomNodeBean<?> getDestinationNode() {
		return destinationNode;
	}
	
	public void setDestinationNode(TelecomNodeBean<?> destinationNode) {
		this.destinationNode = destinationNode;
	}
	
	public NodeInterfaceBean getSourceInterface() {
		return sourceInterface;
	}
	
	public void setSourceInterface(NodeInterfaceBean sourceInterface) {
		this.sourceInterface = sourceInterface;
	}
	
	public NodeInterfaceBean getDestinationInterface() {
		return destinationInterface;
	}
	
	public void setDestinationInterface(NodeInterfaceBean destinationInterface) {
		this.destinationInterface = destinationInterface;
	}
	
	public String getCircuitTrafficId() {
		return circuitTrafficId;
	}
	
	public void setCircuitTrafficId(String circuitTrafficId) {
		this.circuitTrafficId = circuitTrafficId;
	}
	
}