package com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance;

import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

public interface INodeInterface {
	public String getId();
	
	public String getPhysicalAddress();
	
	public boolean isDown();
	
	public boolean isShutdown();
	
	public String getIpData();
	
	public String getVlanId();
	
	public String getVlanSetTrunk();
	
	//public Collection<SubInterface> getSubInterfaces();
	
//	public String getCableId();
	
//	public PossibleCableType getCableType();
	public OspConnection getBackConnection();
	
	public OspConnection getFrontConnection();	
	
	public NodeInterfaceType getInterfaceType();
	
	public Integer getInterfaceIndex();
	
	public <T extends INodeBoard> T getBoardBean();
	
	public boolean hasConnection();
	
	public Set<String> getTrlinkIds();
	
	public int getCabinet(); // wrong for version one only
	
	public String getKey();
	
	public UserTypes.InterfaceState getNodeState();
	
	public void setNodeState(UserTypes.InterfaceState state);
	
	public AdminStatus getAdminStatus();
	
	public String getSfpDescription();
	
 	
	public boolean hasAdditionalInfo();
	
	public String getIpDataV6();
	
	public String getLinkLocalAddress();
}

