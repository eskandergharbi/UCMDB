package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.transferred.TransferredFollowed;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;

public class TransferredServiceTypeHardware extends TransferredFollowed{

	private static final long serialVersionUID = -839031084869751835L;
	private String separator =",";
	private ServiceTechnology mediumType;

	private List<TransferredServiceTypeHardwareInfo>transferredServiceTypeHardwareInfos;
	private String serviceTypeConfigurationId;
	
	
	public TransferredServiceTypeHardware() {
		super(null, null, null, null, null);
		transferredServiceTypeHardwareInfos= new ArrayList<>();
	}

	public TransferredServiceTypeHardware(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, ServiceTechnology mediumType,List<TransferredServiceTypeHardwareInfo> transferredServiceTypeHardwareInfos,String serviceTypeConfigurationId) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.mediumType = mediumType;
		this.transferredServiceTypeHardwareInfos = transferredServiceTypeHardwareInfos;
		this.serviceTypeConfigurationId = serviceTypeConfigurationId;
	}

	public ServiceTechnology getMediumType() {
		return mediumType;
	}

	public void setMediumType(ServiceTechnology mediumType) {
		this.mediumType = mediumType;
	}

	public List<TransferredServiceTypeHardwareInfo> getTransferredServiceTypeHardwareInfos() {
		if(transferredServiceTypeHardwareInfos!=null)
			return transferredServiceTypeHardwareInfos;
		return new ArrayList<>();
	}

	public void setTransferredServiceTypeHardwareInfos(
			List<TransferredServiceTypeHardwareInfo> transferredServiceTypeHardwareInfos) {
		this.transferredServiceTypeHardwareInfos = transferredServiceTypeHardwareInfos;
	}
	
	
	
	public String getServiceTypeConfigurationId() {
		return serviceTypeConfigurationId;
	}

	public void setServiceTypeConfigurationId(String serviceTypeConfigurationId) {
		this.serviceTypeConfigurationId = serviceTypeConfigurationId;
	}

	public String getBoardTypes(){
		
		List<String>boardTypesList = new ArrayList<>();
		Set<String>boardTypes= new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return "";
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos )
			if(serviceTypeHardwareInfo.getBoardType()!=null)
				boardTypes.add(serviceTypeHardwareInfo.getBoardType().getName());
		
		boardTypesList.addAll(boardTypes);
		
		return NptUtils.convertListToString(boardTypesList, separator);

	}
	
	public String getEquipmentTypes(){
		Set<String>equipmentTypesList = new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return "";
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos )
			if(serviceTypeHardwareInfo.getEquipmentType()!=null)
				equipmentTypesList.add(serviceTypeHardwareInfo.getEquipmentType().toString());
		
		return NptUtils.convertListToString(new ArrayList<>(equipmentTypesList), separator);
	}
	
	public String getNeModels(){
		Set<String>neModelsList = new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return "";
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos )
			if(serviceTypeHardwareInfo.getiNodeType()!=null)
				neModelsList.add(serviceTypeHardwareInfo.getiNodeType().getName());
		
		return NptUtils.convertListToString(new ArrayList<>(neModelsList), separator);
	
	}
	
	public List<INodeType> getINodeTypes(){
		
		List<INodeType>iNodeTypesList = new ArrayList<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return iNodeTypesList;
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos )
			if(serviceTypeHardwareInfo.getiNodeType()!=null)
				iNodeTypesList.add(serviceTypeHardwareInfo.getiNodeType());
		
		return iNodeTypesList;

	}
	
	
	public Set<TransferredNeModel> getNeModelsList(){
		
		Set<TransferredNeModel>neModelsList = new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return neModelsList;
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos )
			if(serviceTypeHardwareInfo.getiNodeType()!=null)
				neModelsList.add(new TransferredNeModel(serviceTypeHardwareInfo.getiNodeType(), serviceTypeHardwareInfo.getEquipmentType()));
		
		return neModelsList;

	}
	public Set<LightServiceTypeEquipmentType> getLightServiceTypeEquipmentType(){
		
		Set<LightServiceTypeEquipmentType>lightServiceTypeEquipmentTypes = new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return lightServiceTypeEquipmentTypes;
		Map<String,LightServiceTypeEquipmentType>lightServiceTypeEquipmentTypesByName= new HashMap<>();
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos )
			if(serviceTypeHardwareInfo.getEquipmentType()!=null && !lightServiceTypeEquipmentTypesByName.containsKey(serviceTypeHardwareInfo.getEquipmentType().toString()))
				lightServiceTypeEquipmentTypesByName.put(serviceTypeHardwareInfo.getEquipmentType().toString(),serviceTypeHardwareInfo.getEquipmentType());
		lightServiceTypeEquipmentTypes.addAll(lightServiceTypeEquipmentTypesByName.values());
		return lightServiceTypeEquipmentTypes;

	}
	
	public String getPortTypes(){
		List<String>portTypesList = new ArrayList<>();
		Set<String> portTypes = new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return "";
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos)
			if(serviceTypeHardwareInfo.getPortTypes()!=null){
				
				for(String portType:serviceTypeHardwareInfo.getPortTypes()){
						portTypes.add(portType);
				}
			}
		portTypesList.addAll(portTypes);
		
		return NptUtils.convertListToString(portTypesList, separator);

	}

	public Map<String,Set<String>> getBoardTypeMapping(){
		
		Map<String,Set<String>>result = new HashMap<>();
		if(transferredServiceTypeHardwareInfos==null ||transferredServiceTypeHardwareInfos.isEmpty())
			return result;
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos)
			if(serviceTypeHardwareInfo.getBoardType()!=null && serviceTypeHardwareInfo.getPortTypes()!=null){
				String catalogId = serviceTypeHardwareInfo.getiNodeType()!=null?serviceTypeHardwareInfo.getiNodeType().getId():null;
				result.put(serviceTypeHardwareInfo.getEquipmentType()+catalogId+serviceTypeHardwareInfo.getBoardType().getName(), serviceTypeHardwareInfo.getPortTypes());
			}
		
		return result;

	}

	public Set<String> getPortTypesAsSet(){

		Set<String>portTypesSet= new HashSet<>();
		if(transferredServiceTypeHardwareInfos==null || transferredServiceTypeHardwareInfos.isEmpty())
			return portTypesSet;
		
		for(TransferredServiceTypeHardwareInfo serviceTypeHardwareInfo:transferredServiceTypeHardwareInfos)
			if(serviceTypeHardwareInfo.getPortTypes()!=null)
				portTypesSet.addAll(serviceTypeHardwareInfo.getPortTypes());

		return portTypesSet;

	} 
	
	public ServiceTypeHardware toServiceTypeHardware(){
		return new ServiceTypeHardware(id, insertBy, insertdate, changedby, changedate, mediumType,serviceTypeConfigurationId);
	}
	
	public TransferredServiceTypeHardware clone(){
		List<TransferredServiceTypeHardwareInfo>clonedHardwareInfo= new ArrayList<>();
		
		for(TransferredServiceTypeHardwareInfo hardwareInfo: transferredServiceTypeHardwareInfos){
			if(hardwareInfo!=null)
				clonedHardwareInfo.add(hardwareInfo.clone());
		}
		return new TransferredServiceTypeHardware(id, insertBy, insertdate, changedby, changedate, mediumType, clonedHardwareInfo, serviceTypeConfigurationId);
	}
	
	public void copyFrom(TransferredServiceTypeHardware srcObject){
		super.copyFromFollowed(srcObject);
		this.setMediumType(srcObject.getMediumType());
		this.setServiceTypeConfigurationId(srcObject.getServiceTypeConfigurationId());
		List<TransferredServiceTypeHardwareInfo> harwareInfo=new ArrayList<>();
		harwareInfo.addAll(srcObject.getTransferredServiceTypeHardwareInfos());
		this.setTransferredServiceTypeHardwareInfos(harwareInfo);		
	}
}