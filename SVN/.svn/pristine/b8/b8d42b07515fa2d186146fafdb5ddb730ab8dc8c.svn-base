package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Arrays;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class IPTrunkInterface extends PortChannelInterface {
	
	private static final long serialVersionUID = 1L;
	
	public IPTrunkInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.IP_TRUNK);
	}
	
	@Override
	@Transient
	public List<NodeInterfaceType> getSupportedPhysicalInterfaces() {
		return Arrays.asList(NodeInterfaceType.STM1, NodeInterfaceType.POS,  NodeInterfaceType.CPOS);
	}
}