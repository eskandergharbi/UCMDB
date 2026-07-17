package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;


@Entity
public class GlobalMpGroupInterface extends PortChannelInterface {
	
	private static final long serialVersionUID = 1L;
	
	public GlobalMpGroupInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.Global_MP_Group);
	}
	
	@Override
	@Transient
	public List<NodeInterfaceType> getSupportedPhysicalInterfaces() {
		List<NodeInterfaceType> list = new ArrayList<>(Arrays.asList(NodeInterfaceType.getEthernetInterfaceType()));
		list.add(NodeInterfaceType.CPOS);
		return list;
	}
	
	@Transient
	@Override
	public Collection<SubInterface> getSubInterfaces() {
		Collection<SubInterface> interfaces = super.getSubInterfaces();
		
		if(interfaces.size() == 0)
		{
			CPOSChannelType cposType = cposChannelType == null ? CPOSChannelType.CPOS_E1 : cposChannelType;
			for (int i = 1; i <= cposType.getChannelsNumber(); i++)
			{
				SubInterface subInterface = new SubInterface();
				subInterface.setId(generateGUID());
				subInterface.setNodeInterfaceId(getId());
				subInterface.setIndex(i);
				subInterface.setSubInterfaceName(getInterfaceName());
				
				interfaces.add(subInterface);
			}
		}
		return interfaces;
	}
	
	public static String generateGUID() {
		String idString = UUID.randomUUID().toString();
		idString = idString.toUpperCase();
		idString = idString.replaceAll("-", "");
		return idString;
	}
}