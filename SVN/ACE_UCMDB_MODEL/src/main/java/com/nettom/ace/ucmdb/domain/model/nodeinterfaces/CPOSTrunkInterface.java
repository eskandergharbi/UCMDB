package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class CPOSTrunkInterface extends PortChannelInterface {
	
	private static final long serialVersionUID = 1L;
	
	public CPOSTrunkInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.CPOS_Trunk);
	}
	
	@Override
	@Transient
	public List<NodeInterfaceType> getSupportedPhysicalInterfaces() {
		List<NodeInterfaceType> list = new ArrayList<>(Arrays.asList(NodeInterfaceType.getEthernetInterfaceType()));
		list.add(NodeInterfaceType.CPOS);
		return list;
	}
}