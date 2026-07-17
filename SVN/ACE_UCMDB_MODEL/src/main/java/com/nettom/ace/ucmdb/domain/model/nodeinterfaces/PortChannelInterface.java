package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Arrays;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PhysicalInterfaceAssociationType;

@Entity
public class PortChannelInterface extends LogicalInterface {
	
	private static final long serialVersionUID = 1L;
	
	public PortChannelInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.PORTCHANNEL);
	}
	
	@Transient
	public List<NodeInterfaceType> getSupportedPhysicalInterfaces() {
		return Arrays.asList(NodeInterfaceType.values());
	}
	
	public boolean validatePhysicalInterfaceType(NodeInterfaceType physicalInterfaceType) {
		List<NodeInterfaceType> supportedPhysicalInterfaceTypes = getSupportedPhysicalInterfaces();
		return supportedPhysicalInterfaceTypes.contains(physicalInterfaceType);
	}
	
	public PhysicalInterfaceAssociationType getAssociatedPhysicalInterfaceType(NodeInterfaceType physicalInterfaceType) {
		return PhysicalInterfaceAssociationType.PHYSICAL_SUBINTERFACE;
	}
}