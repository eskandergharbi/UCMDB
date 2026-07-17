package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Arrays;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class EthernetTrunkInterface extends PortChannelInterface {
	
	private static final long serialVersionUID = 1L;
	
	public EthernetTrunkInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.ETHERNET_TRUNK);
	}
	
	@Override
	@Transient
	public List<NodeInterfaceType> getSupportedPhysicalInterfaces() {
		return Arrays.asList(NodeInterfaceType.getEthernetInterfaceType());
	}
}