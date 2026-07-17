package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;

public class TransferredServiceTypeHardwareInfo implements Serializable{

	private static final long serialVersionUID = 862746020203867956L;
	
	private String separator =",";
	private TransferredServiceTypeBoardType boardType;
	private LightServiceTypeEquipmentType equipmentType;
	private INodeType iNodeType;
	private Set<String> portTypes;
	
	
	public TransferredServiceTypeHardwareInfo() {
		super();
		boardType = new TransferredServiceTypeBoardType();
		portTypes = new HashSet<>();
	}

	public TransferredServiceTypeHardwareInfo(TransferredServiceTypeBoardType boardType, LightServiceTypeEquipmentType equipmentType, INodeType iNodeType,Set<String> portType) {
		super();
		this.boardType = boardType;
		this.equipmentType = equipmentType;
		this.iNodeType = iNodeType;
		this.portTypes = portType;
	}

	public TransferredServiceTypeBoardType getBoardType() {
		return boardType;
	}

	public void setBoardType(TransferredServiceTypeBoardType boardType) {
		this.boardType = boardType;
	}

	public LightServiceTypeEquipmentType getEquipmentType() {
		return equipmentType;
	}

	public void setEquipmentType(LightServiceTypeEquipmentType equipmentType) {
		this.equipmentType = equipmentType;
	}

	public INodeType getiNodeType() {
		return iNodeType;
	}

	public void setiNodeType(INodeType iNodeType) {
		this.iNodeType = iNodeType;
	}
	
	public Set<String> getPortTypes() {
		return portTypes;
	}

	public void setPortTypes(Set<String> portTypes) {
		this.portTypes = portTypes;
	}

	
	public String getPortTypesValues(){
		if(portTypes!=null)
			return NptUtils.convertListToString(new ArrayList<>(portTypes), separator);
		else return "";

	}
	
	public List<ServiceTypeHardwareInfo> toServiceTypeHardwareInfo(String serviceTypeHardwareId){

		List<ServiceTypeHardwareInfo> result = new ArrayList<>();
		if(boardType==null||portTypes==null||portTypes.isEmpty())
			return result;
		
		PossibleNodeType nodeType = equipmentType!=null?equipmentType.getNodeType():null;
		String typeCategory = equipmentType!=null?equipmentType.getTypeCategory():null;
		String catalogId = iNodeType!=null?iNodeType.getId():null;

		for(String portType:portTypes)
			result.add(new ServiceTypeHardwareInfo(null,null,null,null,null, boardType.getBoardTypeId(),nodeType,typeCategory,catalogId, portType, serviceTypeHardwareId));
		
		return result;
	}
	
	public TransferredServiceTypeHardwareInfo clone(){
		Set<String> clonedPorts= new HashSet<>();
		clonedPorts.addAll(portTypes);
		
		return new TransferredServiceTypeHardwareInfo(boardType!= null ?boardType.clone():null, equipmentType!=null ?equipmentType.clone():null, iNodeType, clonedPorts);
	}
	public String getHardwareInfoBoardkey(String serviceType,ServiceTechnology mediumTyppe){
		if(serviceType!=null && mediumTyppe!=null && boardType!=null){
			return serviceType+separator+mediumTyppe.toString()+separator+boardType.getBoardTypeId();
		}
		return null;
	}
}
