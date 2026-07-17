package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Arrays;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PhysicalInterfaceAssociationType;

@Entity
public class MpGroupInterface extends PortChannelInterface {
	
	private static final long serialVersionUID = 1L;
	
	public MpGroupInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.MP_GROUP);
	}
	
	@Override
	@Transient
	public List<NodeInterfaceType> getSupportedPhysicalInterfaces() {
		return Arrays.asList(NodeInterfaceType.E1, NodeInterfaceType.STM1, NodeInterfaceType.POS, NodeInterfaceType.CPOS);
	}
	
	@Override
	public PhysicalInterfaceAssociationType getAssociatedPhysicalInterfaceType(NodeInterfaceType nodeInterfaceType) {
		if(NodeInterfaceType.STM1.equals(nodeInterfaceType) || NodeInterfaceType.POS.equals(nodeInterfaceType) || NodeInterfaceType.CPOS.equals(nodeInterfaceType))
			return PhysicalInterfaceAssociationType.SUBINTERFACE;
		else
			return PhysicalInterfaceAssociationType.PHYSICALINTERFACE;
	}
}