package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.transferred.TransferredFollowed;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;


public class TransferredServiceTypeConfiguration extends TransferredFollowed {

	private static final long serialVersionUID = -7768543056919354526L;
	private static final String  separator =",";
	
	private String serviceType;
	private List<SlaConfiguration> slas;
	private List<ServiceType> classOfService;
	private List<TransferredServiceTypeHardware>transferredServiceTypeHardwares;
	private ServiceTechnology serviceTechnology;
	
	public TransferredServiceTypeConfiguration() {
		super(null, null, null, null, null);
		this.transferredServiceTypeHardwares=new ArrayList<>();
	}

	public TransferredServiceTypeConfiguration(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.transferredServiceTypeHardwares=new ArrayList<>();
	}

	
	public TransferredServiceTypeConfiguration(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, String serviceType, List<SlaConfiguration> slas,List<ServiceType> classOfService,List<TransferredServiceTypeHardware>transferredServiceTypeHardwares,
			ServiceTechnology serviceTechnology) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.serviceType = serviceType;
		this.slas = slas;
		this.classOfService = classOfService;
		this.transferredServiceTypeHardwares = transferredServiceTypeHardwares;
		this.serviceTechnology = serviceTechnology;

	}






	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public List<SlaConfiguration> getSlas() {
		return slas;
	}

	public void setSlas(List<SlaConfiguration> slas) {
		this.slas = slas;
	}
	
	
	public List<ServiceType> getClassOfService() {
		return classOfService;
	}

	public void setClassOfService(List<ServiceType> classOfService) {
		this.classOfService = classOfService;
	}
	
	

	public List<TransferredServiceTypeHardware> getTransferredServiceTypeHardwares() {
		return transferredServiceTypeHardwares;
	}

	public void setTransferredServiceTypeHardwares(List<TransferredServiceTypeHardware> transferredServiceTypeHardwares) {
		this.transferredServiceTypeHardwares = transferredServiceTypeHardwares;
	}

	public static ServiceTypeConfiguration toServiceTypeConfiguration(TransferredServiceTypeConfiguration transferredServiceTypeConfiguration){
		String slaIds="";
		for(SlaConfiguration slaConfiguration :  transferredServiceTypeConfiguration.getSlas())
			if(slaConfiguration != null)
				slaIds+=slaConfiguration.getId()+separator;
		
		if(!slaIds.isEmpty())
			slaIds = slaIds.substring(0, slaIds.length()-1);
		
		return new ServiceTypeConfiguration(transferredServiceTypeConfiguration.getId(), transferredServiceTypeConfiguration.getInsertBy(), transferredServiceTypeConfiguration.getInsertdate(), transferredServiceTypeConfiguration.getChangedby(), transferredServiceTypeConfiguration.getChangedate(), transferredServiceTypeConfiguration.getServiceType(), slaIds,transferredServiceTypeConfiguration.getClassOfServicesAsString(), transferredServiceTypeConfiguration.getServiceTechnology());
	}
	
	public static Set<String> getNamesSetByUpperCase(List<TransferredServiceTypeConfiguration> serviceTypes){
		Set<String> serviceTypeNames=new HashSet<String>();
		if(serviceTypes==null)
			return serviceTypeNames;
		for (TransferredServiceTypeConfiguration serviceType : serviceTypes) {
			if(serviceType.getServiceType() != null)
				serviceTypeNames.add(serviceType.getServiceType().toUpperCase().trim());
		}
		return serviceTypeNames;
	}
	
	public TransferredServiceTypeConfiguration clone(){
		List<SlaConfiguration> clonedConfigurations= new ArrayList<SlaConfiguration>();
		if(slas!=null){
			clonedConfigurations.addAll(slas);
		}
		return new TransferredServiceTypeConfiguration(id, insertBy, insertdate, changedby,
			changedate, serviceType, clonedConfigurations,classOfService,transferredServiceTypeHardwares, serviceTechnology);
	}
	
	public void copyFrom(TransferredServiceTypeConfiguration srcObject){
		super.copyFromFollowed(srcObject);
		this.serviceType= srcObject.getServiceType();
		this.slas= srcObject.getSlas();
		this.classOfService = srcObject.getClassOfService();
		this.serviceTechnology = srcObject.getServiceTechnology();
	}
	
	public String getClassOfServicesAsString() {
		String classOfServiceString = "";
		if(this.classOfService != null && !this.classOfService.isEmpty())
			classOfServiceString = classOfService.stream().map(type -> type.name()).collect(Collectors.joining(separator));
		
		return classOfServiceString;
	}

	public Set<String> getPortTypes(ServiceTechnology serviceTechnology){
		
		Set<String>portTypes= new HashSet<>();
		if(serviceTechnology == null || transferredServiceTypeHardwares==null || transferredServiceTypeHardwares.isEmpty())
			return portTypes;
		
		for(TransferredServiceTypeHardware serviceTypeHardware: transferredServiceTypeHardwares)
			if(serviceTechnology.equals(serviceTypeHardware.getMediumType()))
				portTypes.addAll(serviceTypeHardware.getPortTypesAsSet());
		
		return portTypes;
	}
	
	public Set<ServiceTechnology> getMediumTypes(){
		
		Set<ServiceTechnology>mediumTypes= new HashSet<>();
		if(transferredServiceTypeHardwares==null || transferredServiceTypeHardwares.isEmpty())
			return mediumTypes;
		
		for(TransferredServiceTypeHardware serviceTypeHardware: transferredServiceTypeHardwares)
			mediumTypes.add(serviceTypeHardware.getMediumType());
		
		return mediumTypes;
	}
	
	public Boolean isHardwareConfigured(ServiceTechnology serviceTechnology){
		if(serviceTechnology==null)
			return false;
		
		if(transferredServiceTypeHardwares != null)
			for(TransferredServiceTypeHardware transferredServiceTypeHardware: transferredServiceTypeHardwares)
				if(serviceTechnology.equals(transferredServiceTypeHardware.getMediumType()))
					return true;

		return false;
	}
	
	public Set<String> getSelectedBoardKeys(TransferredServiceTypeHardware except){
		Set<String> result=new HashSet<>();
		if(transferredServiceTypeHardwares!=null){
			for (TransferredServiceTypeHardware hardware : transferredServiceTypeHardwares) {
				if(except!=null && hardware.equals(except))
					continue;
				if(hardware.getTransferredServiceTypeHardwareInfos()!=null){
					for (TransferredServiceTypeHardwareInfo info : hardware.getTransferredServiceTypeHardwareInfos()) {
						String hardwareInfoBoardkey = info.getHardwareInfoBoardkey(getServiceType(), hardware.getMediumType());
						if(hardwareInfoBoardkey!=null)
							result.add(hardwareInfoBoardkey);
					}
				}
			}
		}
		return result;
	}

	public ServiceTechnology getServiceTechnology() {
		return serviceTechnology;
	}

	public void setServiceTechnology(ServiceTechnology serviceTechnology) {
		this.serviceTechnology = serviceTechnology;
	}
	
	
}
